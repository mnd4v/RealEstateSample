package nazari.mahdi.realestate

import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.impl.annotations.MockK
import io.mockk.junit5.MockKExtension
import kotlinx.coroutines.test.runTest
import nazari.mahdi.realestate.domain.FetchPolicy
import nazari.mahdi.realestate.domain.contract.FetchTimestampStore
import nazari.mahdi.realestate.domain.contract.TimeProvider
import nazari.mahdi.realestate.domain.repository.ListingRepository
import nazari.mahdi.realestate.domain.usecase.GetListingsUseCase
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import java.io.IOException

@ExtendWith(MockKExtension::class)
class GetListingsUseCaseTest {

    @MockK
    lateinit var listingRepo: ListingRepository
    @MockK
    lateinit var fetchStore: FetchTimestampStore
    @MockK
    lateinit var timeProvider: TimeProvider

    private val CACHE_TIMEOUT_MILLIS = 5 * 60 * 1000L

    private lateinit var useCase: GetListingsUseCase

    @BeforeEach
    fun setup() {
        val config = FetchPolicy(CACHE_TIMEOUT_MILLIS)

        useCase = GetListingsUseCase(
            listingRepo = listingRepo,
            fetchStore = fetchStore,
            timeProvider = timeProvider,
            config = config
        )
    }

    // -------------------------------------------------------------------------
    // (NO REFRESH NEEDED)
    // -------------------------------------------------------------------------
    @Test
    fun `refresh returns success and does NOT call repository when cache is NOT expired`() =
        runTest {
            val NOW = 1000000L
            val LAST_FETCH_TIME = NOW - 1000L

            coEvery { timeProvider.nowMillis() } returns NOW
            coEvery { fetchStore.getLastFetchTime() } returns LAST_FETCH_TIME

            val result = useCase.refresh()

            Assertions.assertTrue(result.isSuccess)

            coVerify(exactly = 0) { listingRepo.refreshListings() }
            coVerify(exactly = 0) { fetchStore.setCurrentFetchTime(any()) }
        }

    // -------------------------------------------------------------------------
    // (SUCCESS)
    // -------------------------------------------------------------------------
    @Test
    fun `refresh calls repository and updates fetch time when cache is expired and successful`() =
        runTest {
            val NOW = 2000000L
            val LAST_FETCH_TIME = NOW - (CACHE_TIMEOUT_MILLIS + 1000L)

            coEvery { timeProvider.nowMillis() } returns NOW
            coEvery { fetchStore.getLastFetchTime() } returns LAST_FETCH_TIME
            coEvery { listingRepo.refreshListings() } returns Result.success(
                Unit
            )
            coEvery { fetchStore.setCurrentFetchTime(any()) } returns Unit

            val result = useCase.refresh()

            Assertions.assertTrue(result.isSuccess)

            coVerify(exactly = 1) { listingRepo.refreshListings() }
            coVerify(exactly = 1) { fetchStore.setCurrentFetchTime(NOW) }
        }

    // -------------------------------------------------------------------------
    // (FAILURE)
    // -------------------------------------------------------------------------
    @Test
    fun `refresh returns failure and does NOT update fetch time when repository fails`() =
        runTest {
            val NOW = 3000000L
            val LAST_FETCH_TIME = NOW - (CACHE_TIMEOUT_MILLIS + 1000L)

            val expectedException = IOException("Network Error")
            coEvery { timeProvider.nowMillis() } returns NOW
            coEvery { fetchStore.getLastFetchTime() } returns LAST_FETCH_TIME
            coEvery { listingRepo.refreshListings() } returns Result.failure(
                expectedException
            )
            coEvery { fetchStore.setCurrentFetchTime(any()) } returns Unit

            val result = useCase.refresh()

            Assertions.assertFalse(result.isSuccess)
            val actualException = result.exceptionOrNull()
            Assertions.assertTrue(actualException is IOException)
            Assertions.assertTrue(actualException?.message == "Network Error")

            coVerify(exactly = 1) { listingRepo.refreshListings() }
            coVerify(exactly = 0) { fetchStore.setCurrentFetchTime(any()) }
        }
}
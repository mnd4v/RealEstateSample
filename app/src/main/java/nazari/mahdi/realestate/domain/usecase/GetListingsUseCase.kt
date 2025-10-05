package nazari.mahdi.realestate.domain.usecase

import nazari.mahdi.realestate.domain.FetchPolicy
import nazari.mahdi.realestate.domain.contract.FetchTimestampStore
import nazari.mahdi.realestate.domain.contract.TimeProvider
import nazari.mahdi.realestate.domain.repository.ListingRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GetListingsUseCase @Inject constructor(
    private val listingRepo: ListingRepository,
    private val fetchStore: FetchTimestampStore,
    private val timeProvider: TimeProvider,
    private val config: FetchPolicy,
) {

    operator fun invoke() = listingRepo.getListings()

    suspend fun refresh(): Result<Unit> {
        val lastFetch = fetchStore.getLastFetchTime()
        val now = timeProvider.nowMillis()
        if (now - lastFetch < config.cacheTimeoutMillis) {
            return Result.success(Unit)
        } else {
            val res = listingRepo.refreshListings()
            if (res.isSuccess) fetchStore.setCurrentFetchTime(now)
            return res
        }
    }
}
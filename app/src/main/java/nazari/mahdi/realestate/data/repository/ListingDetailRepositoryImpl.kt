package nazari.mahdi.realestate.data.repository

import nazari.mahdi.realestate.data.remote.api.ListingService
import nazari.mahdi.realestate.data.remote.dto.toDomain
import nazari.mahdi.realestate.domain.model.ListingDetails
import nazari.mahdi.realestate.domain.repository.ListingDetailsRepository
import javax.inject.Inject

class ListingDetailRepositoryImpl @Inject constructor(
    private val api: ListingService
) : ListingDetailsRepository {

    override suspend fun getListingDetails(id: Int): Result<ListingDetails> {
        return try {
            val detailsDto = api.getListingDetails(id)
            Result.success(detailsDto.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
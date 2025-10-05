package nazari.mahdi.realestate.domain.usecase

import nazari.mahdi.realestate.domain.model.ListingDetails
import nazari.mahdi.realestate.domain.repository.ListingDetailsRepository
import javax.inject.Inject

class GetListingDetailsUseCase @Inject constructor(
    private val repository: ListingDetailsRepository
) {
    suspend operator fun invoke(id:Int) : Result<ListingDetails> =
        repository.getListingDetails(id)
}
package nazari.mahdi.realestate.domain.repository

import nazari.mahdi.realestate.domain.model.ListingDetails

interface ListingDetailsRepository{
    suspend fun getListingDetails(id:Int) : Result<ListingDetails>
}
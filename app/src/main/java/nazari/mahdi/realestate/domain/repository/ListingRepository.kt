package nazari.mahdi.realestate.domain.repository

import kotlinx.coroutines.flow.Flow
import nazari.mahdi.realestate.domain.model.Listing

interface ListingRepository {
    fun getListings() : Flow<List<Listing>>
    suspend fun refreshListings(): Result<Unit>
}
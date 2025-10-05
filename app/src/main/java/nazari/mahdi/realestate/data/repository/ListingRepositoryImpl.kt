package nazari.mahdi.realestate.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import nazari.mahdi.realestate.data.local.db.dao.ListingDao
import nazari.mahdi.realestate.data.local.db.entity.toDomain
import nazari.mahdi.realestate.data.remote.api.ListingService
import nazari.mahdi.realestate.data.remote.dto.toEntity
import nazari.mahdi.realestate.domain.model.Listing
import nazari.mahdi.realestate.domain.repository.ListingRepository
import javax.inject.Inject

class ListingRepositoryImpl @Inject constructor(
    private val api: ListingService,
    private val dao: ListingDao,
) : ListingRepository {

    override fun getListings(): Flow<List<Listing>> {
        return dao.getAllListings()
            .map { list ->
                list.map { it.toDomain() } } }

    override suspend fun refreshListings() : Result<Unit> {
        try {
            val remote = api.getListing()
            val entities = remote.items.map { it.toEntity() }
            dao.clearAll()
            dao.insertAll(entities)
            return Result.success(Unit)
        }catch (e: Exception){
            return Result.failure(e)
        }
    }
}
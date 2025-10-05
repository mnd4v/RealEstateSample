package nazari.mahdi.realestate.data.local.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import nazari.mahdi.realestate.data.local.db.entity.ListingEntity

@Dao
interface ListingDao {
    @Query("SELECT * from listings")
    fun getAllListings(): Flow<List<ListingEntity>>

    @Insert(onConflict = OnConflictStrategy.Companion.REPLACE)
    suspend fun insertAll(listings: List<ListingEntity>)

    @Query("DELETE FROM listings")
    suspend fun clearAll()
}
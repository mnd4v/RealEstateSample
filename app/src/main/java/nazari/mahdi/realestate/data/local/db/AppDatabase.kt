package nazari.mahdi.realestate.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import nazari.mahdi.realestate.data.local.db.dao.ListingDao
import nazari.mahdi.realestate.data.local.db.entity.ListingEntity

@Database(entities = [ListingEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun listingDao(): ListingDao
}
package nazari.mahdi.realestate.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import nazari.mahdi.realestate.data.local.db.AppDatabase
import nazari.mahdi.realestate.data.repository.ListingRepositoryImpl
import nazari.mahdi.realestate.domain.repository.ListingRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "realestate.db",
        ).build()
    }

    @Provides
    @Singleton
    fun provideListingDao(db: AppDatabase) = db.listingDao()
}
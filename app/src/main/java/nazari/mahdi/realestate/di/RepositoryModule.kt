package nazari.mahdi.realestate.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import nazari.mahdi.realestate.data.local.pref.PreferencesFetchTimestampStore
import nazari.mahdi.realestate.data.repository.ListingDetailRepositoryImpl
import nazari.mahdi.realestate.data.repository.ListingRepositoryImpl
import nazari.mahdi.realestate.domain.contract.FetchTimestampStore
import nazari.mahdi.realestate.domain.repository.ListingDetailsRepository
import nazari.mahdi.realestate.domain.repository.ListingRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindListingRepository(
        impl: ListingRepositoryImpl,
    ): ListingRepository

    @Binds
    @Singleton
    abstract fun bindListingDetailsRepository(
        impl: ListingDetailRepositoryImpl,
    ): ListingDetailsRepository

    @Binds
    @Singleton
    abstract fun bindFetchTimestampStore(
        impl: PreferencesFetchTimestampStore,
    ): FetchTimestampStore
}
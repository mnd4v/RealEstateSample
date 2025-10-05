package nazari.mahdi.realestate.di

import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import nazari.mahdi.realestate.domain.contract.TimeProvider
import nazari.mahdi.realestate.framework.time.AndroidTimeProvider
import javax.inject.Qualifier
import javax.inject.Singleton

@Qualifier
@Retention(AnnotationRetention.RUNTIME)
annotation class CacheTimeout

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule{

    @Binds
    @Singleton
    abstract fun bindTimeProvider(
        impl: AndroidTimeProvider
    ): TimeProvider

    companion object{
        @CacheTimeout
        @Provides
        fun provideCacheTimeout(): Long = 5 * 60 * 1000L
    }
}
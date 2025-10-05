package nazari.mahdi.realestate.domain

import nazari.mahdi.realestate.di.CacheTimeout
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FetchPolicy @Inject constructor(
    @CacheTimeout val cacheTimeoutMillis: Long
)
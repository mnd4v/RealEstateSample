package nazari.mahdi.realestate.domain.contract

interface FetchTimestampStore {
    suspend fun getLastFetchTime(): Long
    suspend fun setCurrentFetchTime(currentTime: Long)
}
package nazari.mahdi.realestate.data.local.pref

import nazari.mahdi.realestate.domain.contract.FetchTimestampStore
import javax.inject.Inject

class PreferencesFetchTimestampStore @Inject constructor(
    private val pref: PreferencesManager
): FetchTimestampStore {
    override suspend fun getLastFetchTime() = pref.lastFetchTimestamp()

    override suspend fun setCurrentFetchTime(currentTime: Long) {
        pref.saveLastFetchTimestamp(currentTime)
    }
}
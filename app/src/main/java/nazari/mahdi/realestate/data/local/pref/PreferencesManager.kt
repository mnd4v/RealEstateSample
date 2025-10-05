package nazari.mahdi.realestate.data.local.pref

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.first
import javax.inject.Inject

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "app_pref")

class PreferencesManager @Inject constructor(
    @param:ApplicationContext private val context: Context
) {
    suspend fun lastFetchTimestamp(): Long {
        val preferences = context.dataStore.data.first()
        return preferences[LAST_FETCH_TIMESTAMP] ?: 0L
    }

    suspend fun saveLastFetchTimestamp(timestamp: Long) =
        context.dataStore.edit { preferences ->
            preferences[LAST_FETCH_TIMESTAMP] = timestamp
    }

    companion object{
        private val LAST_FETCH_TIMESTAMP = longPreferencesKey("last_fetch_timestamp")
    }
}
package com.littlegreeneats.app.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore("little_green_eats")

class LocalStore(private val context: Context) {

    private val json = Json { ignoreUnknownKeys = true }

    private val bookingsKey = stringPreferencesKey("bookings")
    private val profileKey = stringPreferencesKey("profile")
    private val themeKey = stringPreferencesKey("theme")
    private val favouritesKey = stringSetPreferencesKey("favourites")

    suspend fun loadBookings(): List<Booking> =
        context.dataStore.data.first()[bookingsKey]?.let {
            runCatching { json.decodeFromString<List<Booking>>(it) }.getOrNull()
        } ?: emptyList()

    suspend fun saveBookings(list: List<Booking>) {
        context.dataStore.edit { it[bookingsKey] = json.encodeToString(list) }
    }

    suspend fun loadProfile(): Profile =
        context.dataStore.data.first()[profileKey]?.let {
            runCatching { json.decodeFromString<Profile>(it) }.getOrNull()
        } ?: Profile()

    suspend fun saveProfile(profile: Profile) {
        context.dataStore.edit { it[profileKey] = json.encodeToString(profile) }
    }

    suspend fun loadTheme(): String =
        context.dataStore.data.first()[themeKey] ?: "system"

    suspend fun saveTheme(mode: String) {
        context.dataStore.edit { it[themeKey] = mode }
    }

    suspend fun loadFavourites(): Set<String> =
        context.dataStore.data.first()[favouritesKey] ?: emptySet()

    suspend fun saveFavourites(ids: Set<String>) {
        context.dataStore.edit { it[favouritesKey] = ids }
    }

    suspend fun clearAll() {
        context.dataStore.edit { it.clear() }
    }
}

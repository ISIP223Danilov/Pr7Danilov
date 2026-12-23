package com.example.passwordmanager.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

val Context.dataStore by preferencesDataStore(name = "passwords")

class PasswordRepository(private val context: Context) {

    private val KEY_LIST = stringPreferencesKey("entries_json")
    private val KEY_DARK = booleanPreferencesKey("dark_theme")

    val entries: Flow<List<PasswordEntry>> = context.dataStore.data.map { prefs ->
        parse(prefs[KEY_LIST] ?: "[]")
    }

    val darkTheme: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[KEY_DARK] ?: false
    }

    suspend fun add(entry: PasswordEntry) {
        context.dataStore.edit { prefs ->
            val current = parse(prefs[KEY_LIST] ?: "[]").toMutableList()
            current.add(entry)
            prefs[KEY_LIST] = serialize(current)
        }
    }

    suspend fun delete(id: String) {
        context.dataStore.edit { prefs ->
            val current = parse(prefs[KEY_LIST] ?: "[]").filterNot { it.id == id }
            prefs[KEY_LIST] = serialize(current)
        }
    }
// d
    suspend fun setDarkTheme(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[KEY_DARK] = enabled
        }
    }

    private fun parse(json: String): List<PasswordEntry> {
        val arr = JSONArray(json)
        val result = mutableListOf<PasswordEntry>()
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            result.add(
                PasswordEntry(
                    id = o.getString("id"),
                    site = o.getString("site"),
                    login = o.getString("login"),
                    password = o.getString("password")
                )
            )
        }
        return result
    }

    private fun serialize(list: List<PasswordEntry>): String {
        val arr = JSONArray()
        list.forEach {
            arr.put(JSONObject().apply {
                put("id", it.id)
                put("site", it.site)
                put("login", it.login)
                put("password", it.password)
            })
        }
        return arr.toString()
    }
}
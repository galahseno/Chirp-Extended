@file:OptIn(ExperimentalEncodingApi::class)

package com.seno.core.data.auth

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.seno.core.data.dto.AuthInfoSerializable
import com.seno.core.data.mappers.toDomain
import com.seno.core.data.mappers.toSerializable
import com.seno.core.data.security.EncryptionService
import com.seno.core.domain.auth.AuthInfo
import com.seno.core.domain.auth.SessionStorage
import io.ktor.utils.io.core.toByteArray
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.Json
import kotlin.io.encoding.Base64
import kotlin.io.encoding.ExperimentalEncodingApi

class DataStoreSessionStorage(
    private val dataStore: DataStore<Preferences>,
    private val encryptionService: EncryptionService,
) : SessionStorage {

    private val authInfoKey = stringPreferencesKey("KEY_AUTH_INFO")

    private val json = Json {
        ignoreUnknownKeys = true
    }

    override fun observeAuthInfo(): Flow<AuthInfo?> {
        return dataStore.data.map { preferences ->
            val encryptedAuthInfo = preferences[authInfoKey]
            encryptedAuthInfo?.let {
                val decryptedString = encryptionService.decrypt(
                    Base64.decode(it)
                ).decodeToString()

                json.decodeFromString<AuthInfoSerializable>(decryptedString).toDomain()
            }
        }
    }

    override suspend fun set(info: AuthInfo?) {
        if (info == null) {
            dataStore.edit {
                it.remove(authInfoKey)
            }
            return
        }

        val serialized = json.encodeToString(info.toSerializable())
        val encryptedAuthInfo = Base64.encode(
            encryptionService.encrypt(serialized.toByteArray())
        )

        dataStore.edit { prefs ->
            prefs[authInfoKey] = encryptedAuthInfo
        }
    }
}
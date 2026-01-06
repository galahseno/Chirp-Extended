package com.seno.core.data.di

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import com.seno.core.data.auth.createDataStore
import com.seno.core.data.security.AesEncryptionService
import com.seno.core.data.security.ChirpPassphrase
import com.seno.core.data.security.EncryptionService
import com.seno.core.data.security.KeyManager
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.okhttp.OkHttp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module
import javax.crypto.SecretKey

actual val platformCoreDataModule = module {
    single<HttpClientEngine> { OkHttp.create() }
    single<DataStore<Preferences>> {
        createDataStore(androidContext())
    }
    singleOf(::ChirpPassphrase)
    single<SecretKey> {
        val passphrase = get<ChirpPassphrase>().getPassphrase()
        KeyManager.getOrCreateSecretKey(passphrase)
    }
    singleOf(::AesEncryptionService) bind(EncryptionService::class)
}
package com.seno.core.data.di

import com.seno.core.data.auth.DataStoreSessionStorage
import com.seno.core.data.auth.KtorAuthService
import com.seno.core.data.logging.KermitLogger
import com.seno.core.data.network.HttpClientFactory
import com.seno.core.domain.auth.AuthService
import com.seno.core.domain.auth.SessionStorage
import com.seno.core.domain.logging.ChirpLogger
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

expect val platformCoreDataModule: Module

val coreDataModule = module {
    includes(platformCoreDataModule)

    single<ChirpLogger> { KermitLogger }
    single {
        HttpClientFactory(get(), get()).create(get())
    }
    singleOf(::KtorAuthService) bind AuthService::class
    singleOf(::DataStoreSessionStorage) bind SessionStorage::class
}
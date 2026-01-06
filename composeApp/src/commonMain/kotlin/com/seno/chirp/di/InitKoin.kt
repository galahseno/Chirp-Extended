package com.seno.chirp.di

import com.seno.auth.presentation.di.authPresentationModule
import com.seno.chat.data.di.chatDataModule
import com.seno.chat.presentation.di.chatPresentationModule
import com.seno.core.data.di.coreDataModule
import com.seno.core.presentation.di.corePresentationModule
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(
            appModule,
            coreDataModule,
            authPresentationModule,
            corePresentationModule,
            chatPresentationModule,
            chatDataModule
        )
    }
}
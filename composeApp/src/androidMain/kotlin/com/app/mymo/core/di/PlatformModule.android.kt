package com.app.mymo.core.di

import com.app.mymo.data.local.createDataStore
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

actual fun platformModule() = module {
    single { createDataStore(androidContext()) }
}

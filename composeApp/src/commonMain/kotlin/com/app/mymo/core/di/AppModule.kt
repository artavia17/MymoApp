package com.app.mymo.core.di

import com.app.mymo.data.local.PreferencesManager
import com.app.mymo.data.local.createDataStore
import com.app.mymo.data.remote.HttpClientFactory
import com.app.mymo.presentation.screens.home.HomeViewModel
import com.app.mymo.presentation.screens.settings.SettingsViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

expect fun platformModule(): org.koin.core.module.Module

val appModule = module {
    // Network
    single { HttpClientFactory.create() }

    // DataStore & Preferences
    single { PreferencesManager(get()) }

    // ViewModels
    viewModelOf(::HomeViewModel)
    single { SettingsViewModel(get()) }
}

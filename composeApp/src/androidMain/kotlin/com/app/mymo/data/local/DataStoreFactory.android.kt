package com.app.mymo.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences

actual fun createDataStore(context: Any?): DataStore<Preferences> {
    require(context is Context)
    return createDataStore {
        context.filesDir.resolve("settings.preferences_pb").absolutePath
    }
}

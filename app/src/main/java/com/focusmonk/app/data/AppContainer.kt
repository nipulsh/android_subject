package com.focusmonk.app.data

import android.content.Context
import androidx.room.Room
import com.focusmonk.app.data.local.database.FocusMonkDatabase
import java.util.concurrent.Executors

/**
 * Lightweight service locator for the offline-first data layer. Replaced with DI (e.g. Hilt) as the app grows.
 */
class AppContainer(context: Context) {
    private val appContext = context.applicationContext

    val database: FocusMonkDatabase by lazy {
        Room.databaseBuilder(
            appContext,
            FocusMonkDatabase::class.java,
            FocusMonkDatabase.NAME,
        )
            .setQueryExecutor(Executors.newSingleThreadExecutor())
            .fallbackToDestructiveMigration()
            .build()
    }
}

package com.focusmonk.app

import android.app.Application
import com.focusmonk.app.data.AppContainer

class FocusMonkApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}

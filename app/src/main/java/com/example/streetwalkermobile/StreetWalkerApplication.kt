package com.example.streetwalkermobile

import android.app.Application
import com.streetwalkermobile.core.logger.StreetWalkerLogger
import dagger.hilt.android.HiltAndroidApp
import org.maplibre.android.BuildConfig
import timber.log.Timber
import javax.inject.Inject

@HiltAndroidApp
class StreetWalkerApplication : Application() {

    @Inject
    lateinit var logger: StreetWalkerLogger

    override fun onCreate() {
        super.onCreate()
        logger.initialise(debugTree = if (BuildConfig.DEBUG) Timber.DebugTree() else null)
    }
}

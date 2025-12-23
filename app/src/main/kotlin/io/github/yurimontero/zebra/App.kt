package io.github.yurimontero.zebra

import android.app.Application
import android.utils.HyperlinkedLiteDebugTree
import android.utils.setupCrashHandler
import com.skydoves.compose.stability.runtime.ComposeStabilityAnalyzer
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.annotation.KoinApplication
import org.koin.ksp.generated.startKoin
import timber.log.Timber

@KoinApplication
class App : Application() {

    // Companion object to hold the singleton instance
    companion object {
        // Volatile ensures that the instance is visible to all threads
        @Volatile
        private var instance: App? = null

        // Synchronized method to get the singleton instance
        fun getInstance(): App =
            instance ?: synchronized(this) {
                instance ?: throw IllegalStateException("Application is not created yet!")
            }
    }

    override fun onCreate() {
        super.onCreate()
        // Initialize the instance variable when the application is created
        instance = this

        ComposeStabilityAnalyzer.setEnabled(BuildConfig.DEBUG)

        if (BuildConfig.DEBUG) {
            Timber.plant(HyperlinkedLiteDebugTree())

            setupCrashHandler()
        }

        startKoin {
            androidLogger()
            androidContext(this@App)
        }
    }
}

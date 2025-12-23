package io.github.yurimontero.zebra.scanner

import android.content.Intent
import io.github.yurimontero.zebra.App
import io.github.yurimontero.zebra.data.DataWedgeConstant.ACTION_DATAWEDGE
import io.github.yurimontero.zebra.data.DataWedgeConstant.EXTRA_ENUMERATE_SCANNERS
import io.github.yurimontero.zebra.data.DataWedgeConstant.EXTRA_GET_DATAWEDGE_STATUS
import io.github.yurimontero.zebra.data.DataWedgeConstant.dwIntentCallLock
import org.koin.core.annotation.Single
import timber.log.Timber

@Single
class QueryManager {

    // Sends a broadcast intent to DataWedge API in a thread-safe manner using a synchronization lock.
    private fun sendBroadcast(intent: Intent) {
        synchronized(dwIntentCallLock) {
            Timber.d("sendBroadcast [start]")
            App.getInstance().sendBroadcast(intent)
            Timber.d("sendBroadcast [end]")
        }
    }

    // Queries the current status of DataWedge by sending a broadcast intent.
    fun getDataWedgeStatus() {
        val intent = Intent(ACTION_DATAWEDGE).apply {
            putExtra(EXTRA_GET_DATAWEDGE_STATUS, "")
        }
        sendBroadcast(intent)
    }

    // Requests the enumeration of available scanners via DataWedge.
    fun enumerateScanners() {
        // Creates an intent to enumerate all available scanners.
        val intent = Intent(ACTION_DATAWEDGE).apply {
            putExtra(EXTRA_ENUMERATE_SCANNERS, "")
        }
        // Sends the broadcast to DataWedge.
        sendBroadcast(intent)
    }
}

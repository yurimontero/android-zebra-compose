package io.github.yurimontero.zebra

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import io.github.yurimontero.zebra.data.DataWedgeConstant.POLLING_WAIT_DELAY
import io.github.yurimontero.zebra.data.DataWedgeConstant.PROFILE_SWITCH
import io.github.yurimontero.zebra.data.DataWedgeConstant.SCANNER_STATUS
import io.github.yurimontero.zebra.data.DataWedgeConstant.DW_STATUS_POLLING_DELAY
import io.github.yurimontero.zebra.data.ScanStateHolder
import io.github.yurimontero.zebra.scanner.ConfigurationManager
import io.github.yurimontero.zebra.scanner.DWCommunicationWrapper
import io.github.yurimontero.zebra.scanner.QueryManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val queryManager: QueryManager,
    private val configurationManager: ConfigurationManager,
) : ViewModel() {

    val isLoading = ScanStateHolder.isLoading
    val scanViewStatus = ScanStateHolder.scanViewStatus

    fun getStatus() {
        if (!ScanStateHolder.isDataWedgeReady.value) {
            isLoading.value = true
            ScanStateHolder.initialConfigInProgression = true
        }

        // Continuously query DataWedge status until it receive response.
        viewModelScope.launch(Dispatchers.IO) {
            while (!ScanStateHolder.isDataWedgeReady.value) {
                queryManager.getDataWedgeStatus()
                delay(DW_STATUS_POLLING_DELAY) // Delay to prevent rapid polling.
            }
        }
    }

    fun createProfile() {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                while (!ScanStateHolder.isDataWedgeReady.value) {
                    // Wait until DataWedge is active.
                    delay(POLLING_WAIT_DELAY)
                }
                // Create the profile once DataWedge is ready.
                configurationManager.createProfile()
            }
        }
    }

    // Function to unregister notifications for DataWedge events.
    fun unregisterNotifications() {
        DWCommunicationWrapper.unregisterReceivers()

        viewModelScope.launch(Dispatchers.IO) {
            configurationManager.unregisterForNotifications(
                arrayListOf(
                    PROFILE_SWITCH,
                    SCANNER_STATUS
                )
            )
        }
    }

    fun registerReceivers() {
        DWCommunicationWrapper.registerReceivers()
    }
}


package io.github.yurimontero.zebra.ui.first

import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import io.github.yurimontero.zebra.data.DataWedgeConstant.PROFILE_SWITCH
import io.github.yurimontero.zebra.data.DataWedgeConstant.SCANNER_STATUS
import io.github.yurimontero.zebra.data.ScanStateHolder
import io.github.yurimontero.zebra.data.state.ScanViewState
import io.github.yurimontero.zebra.scanner.ConfigurationManager
import io.github.yurimontero.zebra.ui.base.BaseScreenModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class FirstViewModel @Inject constructor(
    private val configurationManager: ConfigurationManager,
) : BaseScreenModel<FirstContract.Event, FirstContract.State, FirstContract.Effect>() {

    override fun setInitialState() = FirstContract.State(null, null)

    override fun handleEvents(event: FirstContract.Event) {
        when (event) {
            FirstContract.Event.OnSoftScanClick -> onSoftScan()
            FirstContract.Event.OnNextClick -> onNextClick()
            is FirstContract.Event.OnListener -> onListener(event.data)
        }
    }

    private fun onListener(data: ScanViewState) {
        data.dwProfileCreate?.let { dwProfileCreate ->
            if (dwProfileCreate.isProfileCreated) {
                setConfig() // Configure DataWedge if the profile is created.
            } else {
                setEffect { FirstContract.Effect.Toast("Profile not created") }
            }
        }

        data.dwProfileUpdate?.let {
            isInitialConfigInProgress = false
        }

        data.dwScannerState?.let { dwScannerState ->
            setState {
                copy(scannerState = dwScannerState)
            }
        }

        data.dwOutputData?.let { dwOutputData ->
            setState {
                Timber.i(dwOutputData.data)
                copy(scannedData = dwOutputData)
            }
        }
    }

    // Tracks whether the initial configuration process is in progress, synced with ScanStateHolder.
    private var isInitialConfigInProgress: Boolean
        get() = ScanStateHolder.initialConfigInProgression
        set(value) {
            ScanStateHolder.initialConfigInProgression = value
        }

    // Toggles the soft scan trigger.
    private fun onSoftScan() {
        viewModelScope.launch(Dispatchers.IO) {
            configurationManager.softScanToggle()
        }
    }

    private fun onNextClick() {
        setEffect {
            FirstContract.Effect.Navigate.ToNext
        }
    }

    // Configures the DataWedge profile and registers for notifications.
    private fun setConfig() {
        viewModelScope.launch(Dispatchers.IO) {
            configurationManager.updateProfile() // Updates the DataWedge profile.
            configurationManager.registerForNotifications(
                arrayListOf(
                    PROFILE_SWITCH,
                    SCANNER_STATUS
                )
            )
        }
    }

    // Resets the configuration by updating the DataWedge profile.
    private fun resetConfig() {
        viewModelScope.launch {
            configurationManager.updateProfile()
        }
    }
}

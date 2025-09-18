package io.github.yurimontero.zebra.ui.second

import androidx.core.os.bundleOf
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import io.github.yurimontero.zebra.data.ScanStateHolder
import io.github.yurimontero.zebra.data.models.DWScanner
import io.github.yurimontero.zebra.scanner.ConfigurationManager
import io.github.yurimontero.zebra.scanner.QueryManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.let
import kotlin.to

@HiltViewModel
class SecondViewModel @Inject constructor(
    private val configurationManager: ConfigurationManager,
    private val queryManager: QueryManager,
) : ViewModel() {

    val scanViewStatus = ScanStateHolder.scanViewStatus

    // LiveData for storing the list of available scanners.
    val dwScanners: MutableLiveData<List<DWScanner>> = MutableLiveData(
        listOf(DWScanner("Loading...", false, "auto", ""))
    )

    val selectedPosition = MutableLiveData(0)

    var prevSelectedPosition = 0

    val isScanEnable: MutableLiveData<Boolean> = MutableLiveData()

    val isPicklistEnable: MutableLiveData<Boolean> = MutableLiveData()

    val isDecodeScreen: MutableLiveData<Boolean> = MutableLiveData()

    // Handles changes to the scanner enable/disable state from the UI switch.
    fun onCheckChanged(isChecked: Boolean) {
        isScanEnable.value = isChecked
        toggleScanner(isChecked)
        if (!isChecked) {
            isPicklistEnable.value = false
            isDecodeScreen.value = false
        }
    }

    // Toggles the scanner plugin state in DataWedge (enable/disable).
    fun toggleScanner(isEnable: Boolean = false) {
        viewModelScope.launch(Dispatchers.IO) {
            configurationManager.toggleScannerPlugin(isEnable)
        }
    }

    // Sets scanner configuration parameters like picklist and decode screen notification.
    fun setConfig() {
        val scanParams = bundleOf(
            "picklist" to if (isPicklistEnable.value == true) "1" else "0",
            "decode_screen_notification" to (isDecodeScreen.value == true).toString()
        )
        configurationManager.switchScanParams(scanParams)
    }

    // Initiates a soft scan using DataWedge.
    fun onSoftScan() {
        viewModelScope.launch(Dispatchers.IO) {
            configurationManager.softScanToggle()
        }
    }

    // Enumerates available scanners by querying DataWedge.
    fun enumerateScanners() {
        queryManager.enumerateScanners()
    }

    // Handles scanner selection changes from the UI dropdown or list.
    fun onScannerSelect(position: Int) {
        if (position == prevSelectedPosition) return // Ignore selection if the same scanner is reselected.
        dwScanners.value?.get(position)?.index?.let {
            configurationManager.switchScanner(it)
        }
    }
}

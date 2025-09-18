package io.github.yurimontero.zebra.data.state

import io.github.yurimontero.zebra.data.models.DWOutputData
import io.github.yurimontero.zebra.data.models.DWProfileCreate
import io.github.yurimontero.zebra.data.models.DWProfileUpdate
import io.github.yurimontero.zebra.data.models.DWScanner
import io.github.yurimontero.zebra.data.models.DWScannerState
import io.github.yurimontero.zebra.data.models.DWScannerSwitch
import io.github.yurimontero.zebra.data.models.DWStatus

data class ScanViewState(
    val dwStatus: DWStatus? = null,
    val dwOutputData: DWOutputData? = null,
    val dwProfileCreate: DWProfileCreate? = null,
    val dwProfileUpdate: DWProfileUpdate? = null,
    val dwScannerState: DWScannerState? = null,
    val swScannerList: List<DWScanner>? = null,
    val dwScannerSwitch: DWScannerSwitch? = null,
)

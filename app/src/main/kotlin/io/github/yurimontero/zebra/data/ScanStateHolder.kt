package io.github.yurimontero.zebra.data

import io.github.yurimontero.zebra.data.state.ScanViewState
import kotlinx.coroutines.flow.MutableStateFlow

object ScanStateHolder {
    val isLoading: MutableStateFlow<Boolean> = MutableStateFlow(false)

    val isDataWedgeReady: MutableStateFlow<Boolean> = MutableStateFlow(false)

    val scanViewStatus: MutableStateFlow<ScanViewState> = MutableStateFlow(ScanViewState())

    val isScannerIdle: MutableStateFlow<Boolean> = MutableStateFlow(false)

    val profileName: MutableStateFlow<String?> = MutableStateFlow(null)

    var initialConfigInProgression = false

}

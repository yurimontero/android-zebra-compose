package io.github.yurimontero.zebra.ui.first

import io.github.yurimontero.zebra.data.models.DWOutputData
import io.github.yurimontero.zebra.data.models.DWScannerState
import io.github.yurimontero.zebra.data.state.ScanViewState
import io.github.yurimontero.zebra.ui.base.ViewEvent
import io.github.yurimontero.zebra.ui.base.ViewSideEffect
import io.github.yurimontero.zebra.ui.base.ViewState

class FirstContract {

    sealed interface Event : ViewEvent {
        data object OnSoftScanClick : Event
        data object OnNextClick : Event
        data class OnListener(val data: ScanViewState) : Event
    }

    data class State(
        val scannedData: DWOutputData? = null,
        val scannerState: DWScannerState? = null,
    ) : ViewState

    sealed interface Effect : ViewSideEffect {
        data class Toast(val message: String) : Effect
        sealed interface Navigate : Effect {
            data object ToNext : Navigate
        }
    }

}

package io.github.yurimontero.zebra.ui.first

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.skydoves.compose.stability.runtime.TraceRecomposition
import io.github.yurimontero.zebra.data.ScanStateHolder
import io.github.yurimontero.zebra.ui.base.SIDE_EFFECTS_KEY
import io.github.yurimontero.zebra.utils.rememberFlowWithLifecycle

@TraceRecomposition
@Composable
fun FirstScreen(
    viewModel: FirstViewModel,
    onNext: () -> Unit
) {
    val context = LocalContext.current

    val state by viewModel.viewState.collectAsStateWithLifecycle()
    val effect = rememberFlowWithLifecycle(viewModel.effect)
    val onEventSent: (FirstContract.Event) -> Unit = { event -> viewModel.setEvent(event) }

    LaunchedEffect(SIDE_EFFECTS_KEY) {
        ScanStateHolder.scanViewStatus.collect {
            onEventSent(FirstContract.Event.OnListener(it))
        }
    }

    LaunchedEffect(effect) {
        effect.collect {
            when (it) {
                is FirstContract.Effect.Toast -> {
                    Toast.makeText(context, it.message, Toast.LENGTH_SHORT).show()
                }

                FirstContract.Effect.Navigate.ToNext -> {
                    onNext()
                }
            }
        }
    }

    FirstView(state, onEventSent)

}

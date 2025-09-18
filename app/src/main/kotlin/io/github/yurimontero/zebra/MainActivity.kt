package io.github.yurimontero.zebra

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dagger.hilt.android.AndroidEntryPoint
import io.github.yurimontero.zebra.ui.navigation.NavigationHelper
import io.github.yurimontero.zebra.ui.theme.ZebraTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    // Instantiates the ViewModel scoped to this activity using the Android ViewModel library.
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()

        super.onCreate(savedInstanceState)

        // Registers broadcast receivers to listen for DataWedge events.
        viewModel.registerReceivers()

        // Fetches the initial status from the ViewModel.
        viewModel.getStatus()

        // create DataWedge profile
        viewModel.createProfile()

        setContent {

            ZebraTheme {

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {

                    NavigationHelper()

                    // Observes changes in scanViewStatus from the ViewModel.
                    //RegisterObservers()

                    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()

                    if (isLoading) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color.Black.copy(alpha = 0.5f)),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                }
            }
        }
    }

    @Composable
    private fun RegisterObservers() {
        viewModel.scanViewStatus.collectAsStateWithLifecycle().value.let { it ->
            if (it.dwStatus?.isEnable != false) {
                // Shows a toast message with the current DataWedge status string.
                Toast.makeText(
                    this,
                    "DataWedge is ${it.dwStatus?.statusString}..!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        viewModel.unregisterNotifications()
    }
}
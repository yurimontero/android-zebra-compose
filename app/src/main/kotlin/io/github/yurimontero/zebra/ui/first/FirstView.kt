package io.github.yurimontero.zebra.ui.first

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.skydoves.compose.stability.runtime.TraceRecomposition
import io.github.yurimontero.zebra.data.models.DWOutputData
import io.github.yurimontero.zebra.data.models.DWScannerState
import io.github.yurimontero.zebra.ui.theme.ZebraTheme

@TraceRecomposition
@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun FirstView(
    state: FirstContract.State,
    onEventSent: (FirstContract.Event) -> Unit,
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(text = "First Screen") }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row {
                Text(text = "Scanner status: ")
                Text(text = state.scannerState?.statusStr ?: "")
            }

            Row {
                Text(text = "Profile: ")
                Text(text = state.scannerState?.profileName ?: "")
            }

            Row {
                Text(text = "data: ")
                Text(text = state.scannedData.toString())
            }

            Spacer(modifier = Modifier.weight(1F))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Button(
                    onClick = {
                        onEventSent(FirstContract.Event.OnSoftScanClick)
                    },
                    modifier = Modifier.width(128.dp),
                    colors = ButtonDefaults.buttonColors()
                        .copy(containerColor = MaterialTheme.colorScheme.primary)
                ) {
                    Text(text = "Soft scan")
                }
                Button(
                    onClick = {
                        onEventSent(FirstContract.Event.OnNextClick)
                    },
                    modifier = Modifier.width(128.dp),
                ) {
                    Text(text = "Next")
                }
            }
        }
    }
}

@Preview(
    device = "id:Galaxy Nexus",
    showSystemUi = true,
    showBackground = true
)
@Composable
fun FirstViewPreview() {
    ZebraTheme {
        val state = FirstContract.State(
            scannedData = DWOutputData(
                data = "123456789",
                label = "LABEL-TYPE-CODE128"
            ), scannerState = DWScannerState("ZebraCompose", "WAITING")
        )
        FirstView(
            state = state,
            onEventSent = {}
        )
    }
}

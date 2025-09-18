package io.github.yurimontero.zebra.ui.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation3.runtime.entry
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import io.github.yurimontero.zebra.ui.first.FirstScreen
import io.github.yurimontero.zebra.ui.second.SecondScreen

@Composable
fun NavigationHelper() {
    val backStack = rememberNavBackStack(First)

    NavDisplay(
        backStack = backStack,
        entryProvider = entryProvider {
            entry<First> {
                FirstScreen(
                    viewModel = hiltViewModel(),
                    onNext = { backStack.add(Second) })
            }

            entry<Second> {
                SecondScreen(viewModel = hiltViewModel())
            }
        }
    )
}

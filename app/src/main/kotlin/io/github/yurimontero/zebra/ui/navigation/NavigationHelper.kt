package io.github.yurimontero.zebra.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import io.github.yurimontero.zebra.ui.first.FirstScreen
import io.github.yurimontero.zebra.ui.second.SecondScreen
import org.koin.androidx.compose.koinViewModel

@Composable
fun NavigationHelper() {
    val backStack = rememberNavBackStack(First)

    NavDisplay(
        backStack = backStack,
        entryProvider = entryProvider {
            entry<First> {
                FirstScreen(
                    viewModel = koinViewModel(),
                    onNext = { backStack.add(Second) })
            }

            entry<Second> {
                SecondScreen(viewModel = koinViewModel())
            }
        }
    )
}

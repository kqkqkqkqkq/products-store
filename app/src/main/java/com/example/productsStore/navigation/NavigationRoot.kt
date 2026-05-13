package com.example.productsStore.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.productsStore.feature.details.impl.DetailsScreen
import com.example.productsStore.feature.main.impl.MainScreen

@Composable
fun NavigationRoot() {
    val backStack = rememberNavBackStack(ScreenObject.MainScreenObject)
    val twoPaneSceneStrategy = rememberTwoPaneSceneStrategy<NavKey>()

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        sceneStrategies = listOf(twoPaneSceneStrategy),
        entryProvider = entryProvider {
            entry<ScreenObject.MainScreenObject>(
                metadata = TwoPaneSceneStrategy.mainPane(),
            ) {
                MainScreen() { id ->
                    backStack.addDetail(ScreenObject.DetailsScreenObject(id))
                }
            }
            entry<ScreenObject.DetailsScreenObject>(
                metadata = TwoPaneSceneStrategy.detailPane(),
            ) { key ->
                DetailsScreen(key.id) {
                    backStack.removeLastOrNull()
                }
            }
        }
    )
}

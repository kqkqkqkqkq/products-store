package com.example.productsStore.navigation

import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.productsStore.feature.details.DetailsScreen
import com.example.productsStore.feature.main.MainScreen

@Composable
fun NavigationRoot() {
    val backStack = rememberNavBackStack(ScreenObject.MainScreenObject)
    val windowClass = currentWindowAdaptiveInfo().windowSizeClass

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        sceneStrategies = listOf(TwoPaneSceneStrategy(windowClass)),
        entryProvider = { key ->
            when (key) {
                is ScreenObject.DetailsScreenObject -> NavEntry(
                    key = key,
                    metadata = TwoPaneScene.twoPane(),
                ) {
                    DetailsScreen(key.id) {
                        backStack.removeLastOrNull()
                    }
                }
                ScreenObject.MainScreenObject -> NavEntry(
                    key = key,
                    metadata = TwoPaneScene.twoPane(),
                ) {
                    MainScreen() { id ->
                        backStack.add(ScreenObject.DetailsScreenObject(id))
                    }
                }
                else -> throw RuntimeException("Invalid nav key: $key")
            }
        }
    )
}

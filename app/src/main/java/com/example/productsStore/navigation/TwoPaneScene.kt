package com.example.productsStore.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.scene.Scene
import com.example.productsStore.feature.details.EmptyDetails

class TwoPaneScene<T : Any>(
    override val key: Any,
    override val previousEntries: List<NavEntry<T>>,
    val mainEntry: NavEntry<T>,
    val detailsEntry: NavEntry<T>? = null,
) : Scene<T> {
    override val entries: List<NavEntry<T>> = listOfNotNull(mainEntry, detailsEntry)
    override val content: @Composable (() -> Unit)
        get() = {
            Row(modifier = Modifier.fillMaxSize()) {
                Box(modifier = Modifier.weight(0.4f)) {
                    mainEntry.Content()
                }
                Box(modifier = Modifier.weight(0.6f)) {
                    detailsEntry?.Content() ?: EmptyDetails()
                }
            }
        }
}

@Composable
fun <T : Any> rememberTwoPaneSceneStrategy(): TwoPaneSceneStrategy<T> {
    val windowSizeClass = currentWindowAdaptiveInfo().windowSizeClass

    return remember(windowSizeClass) {
        TwoPaneSceneStrategy(windowSizeClass)
    }
}

fun NavBackStack<NavKey>.addDetail(detailRoute: ScreenObject.DetailsScreenObject) {
    removeIf { it is ScreenObject.DetailsScreenObject }
    add(detailRoute)
}

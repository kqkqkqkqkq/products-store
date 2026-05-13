package com.example.productsStore.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.scene.Scene

class TwoPaneScene<T: Any> (
    override val key: Any,
    override val previousEntries: List<NavEntry<T>>,
    val firstEntry: NavEntry<T>,
    val secondEntry: NavEntry<T>,
): Scene<T> {

    override val content: @Composable (() -> Unit)
        get() = {
            Row(
                modifier = Modifier
                    .fillMaxSize()
            ) {
                Box(
                    modifier = Modifier
                        .weight(0.4f)
                ) {
                    firstEntry.Content()
                }
                Box(
                    modifier = Modifier
                        .weight(0.6f)
                ) {
                    secondEntry.Content()
                }
            }
        }

    override val entries: List<NavEntry<T>>
        get() = listOf(firstEntry, secondEntry)

    companion object {
        const val TWO_PANE_KEY = "TwoPaneKey"
        fun twoPane() = mapOf(TWO_PANE_KEY to true)
    }
}


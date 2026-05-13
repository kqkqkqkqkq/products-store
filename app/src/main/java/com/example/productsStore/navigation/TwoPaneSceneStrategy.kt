package com.example.productsStore.navigation

import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavMetadataKey
import androidx.navigation3.runtime.metadata
import androidx.navigation3.scene.Scene
import androidx.navigation3.scene.SceneStrategy
import androidx.navigation3.scene.SceneStrategyScope
import androidx.window.core.layout.WindowSizeClass
import androidx.window.core.layout.WindowSizeClass.Companion.WIDTH_DP_MEDIUM_LOWER_BOUND

class TwoPaneSceneStrategy<T : Any>(
    val windowSizeClass: WindowSizeClass,
) : SceneStrategy<T> {

    override fun SceneStrategyScope<T>.calculateScene(entries: List<NavEntry<T>>): Scene<T>? {

        if (!windowSizeClass.isWidthAtLeastBreakpoint(WIDTH_DP_MEDIUM_LOWER_BOUND)) {
            return null
        }

        val mainEntry = entries.findLast {
            it.metadata.contains(MainKey.toString())
        } ?: return null

        val detailEntry = entries.lastOrNull()?.takeIf {
            it.metadata.contains(DetailsKey.toString())
        }

        val sceneKey = mainEntry.contentKey

        return TwoPaneScene(
            key = sceneKey,
            previousEntries = entries.dropLast(1),
            mainEntry = mainEntry,
            detailsEntry = detailEntry,
        )
    }

    object MainKey : NavMetadataKey<Boolean>
    object DetailsKey : NavMetadataKey<Boolean>
    companion object {

        fun mainPane() = metadata {
            put(MainKey, true)
        }

        fun detailPane() = metadata {
            put(DetailsKey, true)
        }
    }
}

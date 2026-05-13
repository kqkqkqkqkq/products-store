package com.example.productsStore.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable


sealed interface ScreenObject {
    @Serializable data class DetailsScreenObject(val id: Long) : ScreenObject, NavKey
    @Serializable data object MainScreenObject : ScreenObject, NavKey
}

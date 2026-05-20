package com.example.productsStore.navigation

import androidx.navigation3.runtime.NavKey
import com.example.productsStore.R
import kotlinx.serialization.Serializable


sealed interface ScreenObject: NavKey {
    @Serializable data class ProductDetailsScreenObject(val id: Long) : ScreenObject
    @Serializable data class CartDetailsScreenObject(val id: Long): ScreenObject
    sealed interface BottomScreen: ScreenObject {
        val iconRes: Int
        val labelRes: Int

        @Serializable data object ProductMainScreenObject : BottomScreen {
            override val iconRes = R.drawable.ic_bag
            override val labelRes = R.string.products_screen_title
        }

        @Serializable data object CartMainScreenObject : BottomScreen {
            override val iconRes = R.drawable.ic_cart
            override val labelRes = R.string.cart_screen_title
        }

        companion object {
            val items = listOf(ProductMainScreenObject, CartMainScreenObject)
        }
    }
}

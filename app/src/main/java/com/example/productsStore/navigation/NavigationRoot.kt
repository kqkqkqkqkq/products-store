package com.example.productsStore.navigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.productsStore.core.ui.component.navigation.bars.bottom.BottomNavigationBar
import com.example.productsStore.feature.cart.main.impl.CartMainScreen
import com.example.productsStore.feature.products.details.impl.ProductsDetailsScreen
import com.example.productsStore.feature.products.main.impl.ProductsMainScreen

@Composable
fun NavigationRoot() {
    val backStack = rememberNavBackStack(ScreenObject.BottomScreen.ProductMainScreenObject)
    val twoPaneSceneStrategy = rememberTwoPaneSceneStrategy<NavKey>()

    val currentDestination = backStack.lastOrNull()
    val bottomNavigationBarIsVisible = ScreenObject.BottomScreen.items.any { screen ->
        currentDestination?.let { it::class == screen::class } ?: false
    }

    Scaffold(
        bottomBar = {
            AnimatedVisibility(
                visible = bottomNavigationBarIsVisible,
                enter = slideInVertically(
                    initialOffsetY = { it }
                ) + fadeIn(),
                exit = slideOutVertically(
                    targetOffsetY = { it }
                ) + fadeOut(),
            ) {
                BottomNavigationBar(
                    currentDestination = currentDestination,
                    onNavigate = { screen ->
                        backStack.replaceBottomNavigation(screen)
                    }
                )
            }
        },
    ) { padding ->
        NavDisplay(
            backStack = backStack,
            modifier = Modifier
                .padding(
                    top = padding.calculateTopPadding(),
                ),
            onBack = { backStack.removeLastOrNull() },
            entryDecorators = listOf(
                rememberSaveableStateHolderNavEntryDecorator(),
                rememberViewModelStoreNavEntryDecorator(),
            ),
            sceneStrategies = listOf(twoPaneSceneStrategy),
            entryProvider = entryProvider {
                entry<ScreenObject.BottomScreen.ProductMainScreenObject>(
                    metadata = TwoPaneSceneStrategy.mainPane(),
                ) {
                    ProductsMainScreen() { id ->
                        backStack.addDetail(ScreenObject.ProductDetailsScreenObject(id))
                    }
                }
                entry<ScreenObject.ProductDetailsScreenObject>(
                    metadata = TwoPaneSceneStrategy.detailPane(),
                ) { key ->
                    ProductsDetailsScreen(key.id) {
                        backStack.removeLastOrNull()
                    }
                }
                entry<ScreenObject.BottomScreen.CartMainScreenObject> {
                    CartMainScreen()
                }
            }
        )
    }
}

private fun NavBackStack<NavKey>.addDetail(detailRoute: ScreenObject.ProductDetailsScreenObject) {
    removeIf { it is ScreenObject.ProductDetailsScreenObject }
    add(detailRoute)
}

private fun NavBackStack<NavKey>.replaceBottomNavigation(route: ScreenObject) {
    val lastItem = lastOrNull()
    if (lastItem is ScreenObject.BottomScreen) {
        removeLastOrNull()
    }
    add(route)
}

package com.example.productsStore.feature.cart.main.impl

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.productsStore.feature.cart.main.api.CartMainEvent
import com.example.productsStore.feature.cart.main.api.CartMainState
import com.example.productsStore.feature.cart.main.impl.state.CartMainStateContent
import com.example.productsStore.feature.cart.main.impl.state.CartMainStateError
import com.example.productsStore.feature.products.main.api.ProductsMainEvent
import com.example.productsStore.feature.products.main.api.ProductsMainState
import com.example.productsStore.feature.products.main.impl.state.MainStateError
import com.example.productsStore.feature.products.main.impl.state.MainStateInitial
import com.example.productsStore.feature.products.main.impl.state.ProductsMainStateContent
import com.example.productsStore.feature.products.main.impl.state.ProductsMainStateLoading
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun CartMainScreen() {
    val viewModel: CartMainViewModel = koinViewModel()
    CartMainScreenUi(viewModel)
}

@Composable
internal fun CartMainScreenUi(
    viewModel: CartMainViewModel,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Box(
        modifier = Modifier.fillMaxSize(),
    ) {
        when (val currentState = state) {
            is CartMainState.Content -> CartMainStateContent(
                content = currentState.content,
                onCartChange = { cart ->
                    viewModel.onEvent(CartMainEvent.UpdateCartToCreate(cart))
                },
                onCreateCart = { cart ->
                    viewModel.onEvent(CartMainEvent.CreateCart(cart))
                },
                onDeleteCart = { cart ->
                    viewModel.onEvent(CartMainEvent.DeleteCart(cart))
                }
            )
            is CartMainState.Error -> CartMainStateError(currentState.message)
            CartMainState.Initial -> {}
            CartMainState.Loading -> {}
        }
    }
}

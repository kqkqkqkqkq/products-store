package com.example.productsStore.feature.products.details.impl

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.productsStore.feature.products.details.api.ProductsDetailsEvent
import com.example.productsStore.feature.products.details.api.ProductsDetailsState
import com.example.productsStore.feature.products.details.impl.state.ProductsDetailsStateContent
import com.example.productsStore.feature.products.details.impl.state.ProductsDetailsStateError
import com.example.productsStore.feature.products.details.impl.state.ProductsDetailsStateInitial
import com.example.productsStore.feature.products.details.impl.state.ProductsDetailsStateLoading
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ProductsDetailsScreen(
    id: Long,
    navigateBack: () -> Unit,
) {
    val viewModel: ProductsDetailsViewModel = koinViewModel()
    LaunchedEffect(Unit) {
        viewModel.onEvent(ProductsDetailsEvent.LoadProductById(id))
    }
    ProductsDetailsScreenUi(id, navigateBack, viewModel)
}

@Composable
internal fun ProductsDetailsScreenUi(
    id: Long,
    navigateBack: () -> Unit,
    viewModel: ProductsDetailsViewModel,
) {

    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets.safeContent,
        containerColor = MaterialTheme.colorScheme.background,
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
        ) {
            when (val currentState = state) {
                is ProductsDetailsState.Content -> ProductsDetailsStateContent(currentState.content) {
                    navigateBack()
                }

                is ProductsDetailsState.Error -> ProductsDetailsStateError(currentState.message)
                ProductsDetailsState.Initial -> ProductsDetailsStateInitial()
                ProductsDetailsState.Loading -> ProductsDetailsStateLoading()
            }
        }
    }
}

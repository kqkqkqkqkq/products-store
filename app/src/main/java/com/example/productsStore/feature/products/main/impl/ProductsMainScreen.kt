package com.example.productsStore.feature.products.main.impl

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.productsStore.feature.products.main.api.ProductsMainEvent
import com.example.productsStore.feature.products.main.api.ProductsMainState
import com.example.productsStore.feature.products.main.api.getContent
import com.example.productsStore.feature.products.main.impl.state.ProductsMainStateContent
import com.example.productsStore.feature.products.main.impl.state.MainStateError
import com.example.productsStore.feature.products.main.impl.state.MainStateInitial
import com.example.productsStore.feature.products.main.impl.state.ProductsMainStateLoading
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ProductsMainScreen(
    navigateToDetails: (Long) -> Unit,
) {
    val viewModel: ProductsMainViewModel = koinViewModel()
    ProductsMainScreenUi(viewModel, navigateToDetails)
}

@Composable
internal fun ProductsMainScreenUi(
    viewModel: ProductsMainViewModel,
    navigateToDetails: (Long) -> Unit,
) {

    val state by viewModel.state.collectAsStateWithLifecycle()
    val pullToRefreshState = rememberPullToRefreshState()

    val content = state.getContent()
    val isRefreshing = content?.isRefreshing ?: false

    PullToRefreshBox(
        isRefreshing = isRefreshing,
        onRefresh = {
            viewModel.onEvent(ProductsMainEvent.Refresh)
        },
        modifier = Modifier,
        state = pullToRefreshState,
        contentAlignment = Alignment.Center,
        indicator = {
            Indicator(
                modifier = Modifier.align(Alignment.TopCenter),
                isRefreshing = isRefreshing,
                state = pullToRefreshState,
                containerColor = MaterialTheme.colorScheme.surface,
                color = MaterialTheme.colorScheme.primary,
            )
        }
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
        ) {
            when (val currentState = state) {
                is ProductsMainState.Content -> ProductsMainStateContent(
                    content = currentState.content,
                    navigateToDetails = navigateToDetails,
                    loadNextPage = { viewModel.onEvent(ProductsMainEvent.LoadNextPage) }
                )

                is ProductsMainState.Error -> MainStateError(currentState.message)
                ProductsMainState.Initial -> MainStateInitial()
                ProductsMainState.Loading -> ProductsMainStateLoading()
            }
        }
    }
}

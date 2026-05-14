package com.example.productsStore.feature.main.impl

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.productsStore.core.ui.modifiers.meshGradient
import com.example.productsStore.feature.main.api.MainEvent
import com.example.productsStore.feature.main.api.MainState
import com.example.productsStore.feature.main.impl.state.MainStateContent
import com.example.productsStore.feature.main.impl.state.MainStateError
import com.example.productsStore.feature.main.impl.state.MainStateInitial
import com.example.productsStore.feature.main.impl.state.MainStateLoading
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MainScreen(
    navigateToDetails: (Long) -> Unit,
) {
    val viewModel: MainViewModel = koinViewModel()
    MainScreenUi(viewModel, navigateToDetails)
}

@Composable
internal fun MainScreenUi(
    viewModel: MainViewModel,
    navigateToDetails: (Long) -> Unit,
) {

    val state by viewModel.state.collectAsStateWithLifecycle()
    val pullToRefreshState = rememberPullToRefreshState()
    val isRefreshing = state is MainState.Loading

    PullToRefreshBox(
        isRefreshing = isRefreshing,
        onRefresh = { viewModel.onEvent(MainEvent.GetProducts) },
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
                    is MainState.Content -> MainStateContent(currentState.content) { id ->
                        navigateToDetails(id)
                    }

                    is MainState.Error -> MainStateError(currentState.message)
                    MainState.Initial -> MainStateInitial()
                    MainState.Loading -> MainStateLoading()
                }
            }
        }
    }
}

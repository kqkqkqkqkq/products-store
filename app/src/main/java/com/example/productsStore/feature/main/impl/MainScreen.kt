package com.example.productsStore.feature.main.impl

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContent
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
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
    val mainViewModel = koinViewModel<MainViewModel>()
    LaunchedEffect(Unit) {
        mainViewModel.onEvent(MainEvent.GetProducts)
    }
    MainScreenUi(mainViewModel, navigateToDetails)
}

@Composable
internal fun MainScreenUi(
    viewModel: MainViewModel,
    navigateToDetails: (Long) -> Unit,
) {

    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets.safeContent,
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            when (val currentState = state) {
                is MainState.Content -> MainStateContent(currentState.content) { id ->
                    navigateToDetails(id)
                }

                is MainState.Error -> MainStateError()
                MainState.Initial -> MainStateInitial()
                MainState.Loading -> MainStateLoading()
            }
        }
    }
}

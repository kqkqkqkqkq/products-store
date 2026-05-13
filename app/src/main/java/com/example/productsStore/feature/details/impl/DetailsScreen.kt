package com.example.productsStore.feature.details.impl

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
import com.example.productsStore.feature.details.api.DetailsEvent
import com.example.productsStore.feature.details.api.DetailsState
import com.example.productsStore.feature.details.impl.state.DetailsStateContent
import com.example.productsStore.feature.details.impl.state.DetailsStateError
import com.example.productsStore.feature.details.impl.state.DetailsStateInitial
import com.example.productsStore.feature.details.impl.state.DetailsStateLoading
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun DetailsScreen(
    id: Long,
    navigateBack: () -> Unit,
) {
    val viewModel: DetailsViewModel = koinViewModel()
    LaunchedEffect(Unit) {
        viewModel.onEvent(DetailsEvent.LoadProductById(id))
    }
    DetailsScreenUi(id, navigateBack, viewModel)
}

@Composable
internal fun DetailsScreenUi(
    id: Long,
    navigateBack: () -> Unit,
    viewModel: DetailsViewModel,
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
                is DetailsState.Content -> DetailsStateContent(currentState.content) {
                    navigateBack()
                }

                is DetailsState.Error -> DetailsStateError(currentState.message)
                DetailsState.Initial -> DetailsStateInitial()
                DetailsState.Loading -> DetailsStateLoading()
            }
        }
    }
}

package com.example.productsStore.feature.main.impl

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContent
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.productsStore.core.data.products.ProductsRepositoryImpl
import com.example.productsStore.core.data.products.remote.ProductsDataSourceImpl
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MainScreen(
    navigateToDetails: (Long) -> Unit,
) {
    val mainViewModel = viewModel {
        MainViewModel(
            TODO("Init dependencies")
        )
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
        LazyColumn(
            modifier = Modifier.padding(padding)
        ) {
            items(60) {
                Row(
                    modifier = Modifier
                        .padding(padding)
                        .background(Color.Blue.copy(0.6f))
                        .fillMaxWidth()
                        .clickable {
                            navigateToDetails(it.toLong())
                        },
                ) {
                    Text(
                        text = "Item $it",
                    )
                }
            }
        }
    }
}

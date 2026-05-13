package com.example.productsStore.feature.main.impl.state

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.productsStore.feature.main.api.MainContent
import com.example.productsStore.feature.main.impl.components.ProductCard

@Composable
fun MainStateContent(
    content: MainContent,
    navigateToDetails: (Long) -> Unit,
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        items(content.products) { product ->
            ProductCard(product) { id ->
                navigateToDetails(id)
            }
        }
    }
}

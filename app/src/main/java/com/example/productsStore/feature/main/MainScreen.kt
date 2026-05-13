package com.example.productsStore.feature.main

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContent
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun MainScreen(
    navigateToDetails: (Long) -> Unit,
) {
    Scaffold(
        contentWindowInsets = WindowInsets.safeContent
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding)
        ) {
            items(60) {
                Text(
                    text = "Item $it",
                    modifier = Modifier
                        .padding(padding)
                        .clickable {
                            navigateToDetails(it.toLong())
                        },
                )
            }
        }
    }
}

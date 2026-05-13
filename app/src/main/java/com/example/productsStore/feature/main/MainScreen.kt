package com.example.productsStore.feature.main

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
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun MainScreen(
    navigateToDetails: (Long) -> Unit,
) {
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

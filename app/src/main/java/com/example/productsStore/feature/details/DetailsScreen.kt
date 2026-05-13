package com.example.productsStore.feature.details

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContent
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun DetailsScreen(
    id: Long,
    navigateBack: () -> Unit,
) {
    Scaffold(
        contentWindowInsets = WindowInsets.safeContent
    ) { padding ->
        Text(
            text = "Details: $id",
            modifier = Modifier
                .padding(padding)
                .clickable {
                    navigateBack()
                },
        )
    }
}

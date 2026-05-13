package com.example.productsStore.feature.main.impl.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.productsStore.R
import com.example.productsStore.core.ui.theme.ProductStoreTheme
import com.example.productsStore.feature.main.api.model.ProductShortUio

@Composable
internal fun ProductCard(
    product: ProductShortUio,
    onProductClick: (Long) -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(

        ),
        elevation = CardDefaults.cardElevation(

        ),
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary.copy(0.3f))
    ) {
        AsyncImage(
            model = product.images.firstOrNull(),
            contentDescription = "Product image",
            modifier = Modifier.size(64.dp),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ProductCardPreview(
    @PreviewParameter(ProductCardPreviewProvider::class) product : ProductShortUio,
) {
    ProductStoreTheme {
        ProductCard(product) {}
    }
}

class ProductCardPreviewProvider : PreviewParameterProvider<ProductShortUio> {
    override val values: Sequence<ProductShortUio>
        get() = sequenceOf(
            ProductShortUio(
                id = 1L,
                title = "iPhone 13 Pro",
                price = 999.99,
                brand = "Apple",
                images = emptyList(),
            ),
            ProductShortUio(
                id = 2L,
                title = "Samsung Galaxy S21",
                price = 799.99,
                brand = "Apple",
                images = emptyList(),
            ),
            ProductShortUio(
                id = 3L,
                title = "Very Long Product Name That Should Be Truncated",
                price = 149.99,
                brand = "Apple",
                images = emptyList(),
            )
        )
}

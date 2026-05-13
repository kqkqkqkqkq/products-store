package com.example.productsStore.domain

import com.example.productsStore.domain.model.ProductDetails
import com.example.productsStore.domain.model.ProductsPage

interface ProductsRepository {
    suspend fun getProductsPage(): Result<ProductsPage>
    suspend fun getProductById(id: Long): Result<ProductDetails>
}

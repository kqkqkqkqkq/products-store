package com.example.productsStore.domain.products

import com.example.productsStore.domain.products.model.ProductDetails
import com.example.productsStore.domain.products.model.ProductsPage

interface ProductsRepository {
    suspend fun getProductsPage(skip: Int = 0, limit: Int = 30): Result<ProductsPage>
    suspend fun getProductById(id: Long): Result<ProductDetails>
}
package com.example.productsStore.domain.products

import com.example.productsStore.domain.products.model.ProductDetails
import com.example.productsStore.domain.products.model.ProductsPage

interface ProductsRepository {
    suspend fun getProductsPage(skip: Int, limit: Int): ProductsPage
    suspend fun getProductById(id: Long): ProductDetails
}
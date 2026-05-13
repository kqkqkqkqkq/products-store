package com.example.productsStore.core.data.products

import com.example.productsStore.core.data.products.remote.ProductsDataSource
import com.example.productsStore.domain.ProductsRepository

class ProductsRepositoryImpl(
    private val productsDataSource: ProductsDataSource,
) : ProductsRepository {

}

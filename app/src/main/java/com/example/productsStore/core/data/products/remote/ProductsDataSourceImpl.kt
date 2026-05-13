package com.example.productsStore.core.data.products.remote

import com.example.productsStore.core.api.products.ProductsApi

class ProductsDataSourceImpl(
    private val api: ProductsApi,
) : ProductsDataSource {

}

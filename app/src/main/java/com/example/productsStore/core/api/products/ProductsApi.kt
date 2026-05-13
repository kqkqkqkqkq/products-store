package com.example.productsStore.core.api.products

import com.example.productsStore.core.api.products.schema.ProductDetailsDto
import com.example.productsStore.core.api.products.schema.ProductsPageDto
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * [API Documentation](https://dummyjson.com/products)
 */
interface ProductsApi {

    @GET("products")
    suspend fun getProductsPage(): ProductsPageDto

    @GET("products/{id}")
    suspend fun getProductById(@Path("id") id: Long): ProductDetailsDto

}

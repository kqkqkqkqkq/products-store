package com.example.productsStore.core.api.products

import com.example.productsStore.core.api.products.schema.ProductDetailsDto
import com.example.productsStore.core.api.products.schema.ProductsPageDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * [API Documentation](https://dummyjson.com/products)
 */
interface ProductsApi {

    @GET("products")
    suspend fun getProductsPage(
        @Query("skip") skip: Int = 0,
        @Query("limit") limit: Int = 30,
    ): ProductsPageDto

    @GET("products/{id}")
    suspend fun getProductById(
        @Path("id") id: Long,
    ): ProductDetailsDto

}

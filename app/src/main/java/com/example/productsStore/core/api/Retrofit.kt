package com.example.productsStore.core.api

import com.example.productsStore.core.api.products.ProductsApi
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.create

fun ProductsApi(
    baseUrl: String,
    okHttpClient: OkHttpClient? = null,
    json: Json = Json
): ProductsApi = retrofit(baseUrl, okHttpClient, json).create()

private fun retrofit(
    baseUrl: String,
    okHttpClient: OkHttpClient?,
    json: Json
): Retrofit {
    val jsonConverterFactory = json.asConverterFactory("application/json".toMediaType())

    checkNotNull(okHttpClient)

    return Retrofit.Builder()
        .baseUrl(baseUrl)
        .addConverterFactory(jsonConverterFactory)
        .client(okHttpClient)
        .build()
}

package com.example.productsStore.di

import com.example.productsStore.BuildConfig
import com.example.productsStore.core.api.ProductsApi
import com.example.productsStore.core.api.products.ProductsApi
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import org.koin.dsl.module
import java.util.concurrent.TimeUnit

val networkModule = module {
    single<Json> {
        Json {
            ignoreUnknownKeys = true
            explicitNulls = false
        }
    }
    single<OkHttpClient> {
        OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }
    single<ProductsApi> {
        ProductsApi(
            baseUrl = BuildConfig.PRODUCTS_API_BASE_URL,
            okHttpClient = get(),
            json = get()
        )
    }
}

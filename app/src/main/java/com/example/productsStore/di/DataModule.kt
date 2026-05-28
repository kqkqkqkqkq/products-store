package com.example.productsStore.di

import androidx.room.Room
import com.example.productsStore.BuildConfig
import com.example.productsStore.core.api.ProductsApi
import com.example.productsStore.core.api.products.ProductsApi
import com.example.productsStore.core.database.DATABASE_NAME
import com.example.productsStore.core.database.ProductStoreRoomDatabase
import com.example.productsStore.core.database.cart.CartDao
import com.example.productsStore.core.database.products.cache.ProductCacheDao
import com.example.productsStore.data.cart.CartRepositoryImpl
import com.example.productsStore.data.products.ProductsRepositoryImpl
import com.example.productsStore.domain.cart.CartRepository
import com.example.productsStore.domain.products.ProductsRepository
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import org.koin.dsl.module
import java.util.concurrent.TimeUnit

private val networkModule = module(createdAtStart = true) {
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

private val databaseModule = module(createdAtStart = true) {
    single<ProductStoreRoomDatabase> {
        Room
            .databaseBuilder(
                get(),
                ProductStoreRoomDatabase::class.java,
                DATABASE_NAME,
            )
            .enableMultiInstanceInvalidation()
            .build()
    }
    single<CartDao> {
        val database = get<ProductStoreRoomDatabase>()
        database.cartDao()
    }
    single<ProductCacheDao> {
        val database = get<ProductStoreRoomDatabase>()
        database.productCacheDao()
    }
}

val dataModule = module {
    includes(networkModule, databaseModule)
    single<ProductsRepository> { ProductsRepositoryImpl(get(), get(), get()) }
    single<CartRepository> { CartRepositoryImpl(get(), get()) }
}

package com.example.productsStore.di

import com.example.productsStore.core.data.products.ProductsRepositoryImpl
import com.example.productsStore.domain.ProductsRepository
import org.koin.dsl.module

val dataModule = module {
    includes(networkModule)
    single<ProductsRepository> { ProductsRepositoryImpl(get(), get()) }
}

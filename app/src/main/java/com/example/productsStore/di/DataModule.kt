package com.example.productsStore.di

import com.example.productsStore.core.data.products.ProductsRepositoryImpl
import com.example.productsStore.domain.ProductsRepository
import org.koin.dsl.module
import ru.koroutines.provider.DefaultDispatcherProvider
import ru.koroutines.provider.DispatcherProvider

val dataModule = module {
    single<DispatcherProvider> { DefaultDispatcherProvider() }
    single<ProductsRepository> { ProductsRepositoryImpl(get(), get()) }
}

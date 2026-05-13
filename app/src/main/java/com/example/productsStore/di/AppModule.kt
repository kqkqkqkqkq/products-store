package com.example.productsStore.di

import org.koin.dsl.module
import ru.koroutines.provider.DefaultDispatcherProvider
import ru.koroutines.provider.DispatcherProvider

val appModule = module {
    includes(dataModule, viewModelModule)
    single<DispatcherProvider> { DefaultDispatcherProvider() }
}

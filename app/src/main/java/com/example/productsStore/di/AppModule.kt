package com.example.productsStore.di

import org.koin.dsl.module
import ru.koroutines.provider.DefaultDispatcherProvider
import ru.koroutines.provider.DispatcherProvider

val appModule = module {
    includes(dataModule, domainModule, presentationModule)
    single<DispatcherProvider> { DefaultDispatcherProvider() }
}

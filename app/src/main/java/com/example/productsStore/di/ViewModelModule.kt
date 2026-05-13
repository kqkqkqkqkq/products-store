package com.example.productsStore.di

import com.example.productsStore.feature.main.impl.MainViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {
    viewModel<MainViewModel> {
        MainViewModel(get(), get())
    }
}

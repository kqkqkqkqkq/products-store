package com.example.productsStore.di

import com.example.productsStore.feature.products.details.impl.ProductsDetailsViewModel
import com.example.productsStore.feature.products.main.impl.ProductsMainViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {
    viewModel<ProductsMainViewModel> {
        ProductsMainViewModel(get(), get())
    }
    viewModel<ProductsDetailsViewModel> {
        ProductsDetailsViewModel(get(), get())
    }
}

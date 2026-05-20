package com.example.productsStore.di

import com.example.productsStore.domain.cart.usecase.CreateCartUseCase
import com.example.productsStore.domain.cart.usecase.DeleteCartUseCase
import com.example.productsStore.domain.cart.usecase.GetCartByIdUseCase
import com.example.productsStore.domain.cart.usecase.GetCartsUseCase
import com.example.productsStore.domain.products.usecase.GetProductByIdUseCase
import com.example.productsStore.domain.products.usecase.GetProductsPageUseCase
import org.koin.dsl.module

private val productModule = module {
    factory<GetProductByIdUseCase> {
        GetProductByIdUseCase(get())
    }
    factory<GetProductsPageUseCase> {
        GetProductsPageUseCase(get())
    }
}

private val cartModule = module {
    factory<CreateCartUseCase> {
        CreateCartUseCase(get())
    }
    factory<DeleteCartUseCase> {
        DeleteCartUseCase(get())
    }
    factory<GetCartByIdUseCase> {
        GetCartByIdUseCase(get())
    }
    factory<GetCartsUseCase> {
        GetCartsUseCase(get())
    }
}

val domainModule = module {
    includes(productModule, cartModule)
}

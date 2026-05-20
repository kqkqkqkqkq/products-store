package com.example.productsStore.domain.products.usecase

import com.example.productsStore.domain.products.ProductsRepository
import ru.koroutines.runSuspendCatching

class GetProductsPageUseCase(
    private val productsRepository: ProductsRepository,
) {
    suspend operator fun invoke(skip: Int = 0, limit: Int = 30) = runSuspendCatching {
        productsRepository.getProductsPage(skip, limit)
    }
}

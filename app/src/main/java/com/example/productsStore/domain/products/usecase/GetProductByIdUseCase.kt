package com.example.productsStore.domain.products.usecase

import com.example.productsStore.domain.products.ProductsRepository
import ru.koroutines.runSuspendCatching

class GetProductByIdUseCase (
    private val productsRepository: ProductsRepository,
) {
    suspend operator fun invoke(id: Long) = runSuspendCatching {
        productsRepository.getProductById(id)
    }
}

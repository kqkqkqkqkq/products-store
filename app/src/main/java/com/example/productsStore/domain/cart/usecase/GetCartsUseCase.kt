package com.example.productsStore.domain.cart.usecase

import com.example.productsStore.domain.cart.CartRepository
import ru.koroutines.runSuspendCatching

class GetCartsUseCase(
    private val cartRepository: CartRepository,
) {
    suspend operator fun invoke() = runSuspendCatching {
        cartRepository.getCarts()
    }
}

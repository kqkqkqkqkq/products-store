package com.example.productsStore.domain.cart.usecase

import com.example.productsStore.domain.cart.CartRepository
import ru.koroutines.runSuspendCatching

class GetCartByIdUseCase(
    private val cartRepository: CartRepository,
) {
    suspend operator fun invoke(id: Long) = runSuspendCatching {
        cartRepository.getCartById(id)
    }
}

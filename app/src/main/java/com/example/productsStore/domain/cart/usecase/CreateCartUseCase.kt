package com.example.productsStore.domain.cart.usecase

import com.example.productsStore.domain.cart.CartRepository
import com.example.productsStore.domain.cart.model.Cart
import ru.koroutines.runSuspendCatching

class CreateCartUseCase(
    private val cartRepository: CartRepository,
) {
    suspend operator fun invoke(cart: Cart) = runSuspendCatching {
        cartRepository.createCart(cart)
    }
}

package com.example.productsStore.data.cart

import com.example.productsStore.core.database.cart.CartDao
import com.example.productsStore.data.cart.mapper.toCart
import com.example.productsStore.data.cart.mapper.toCartDbo
import com.example.productsStore.data.cart.mapper.toCartProductDbo
import com.example.productsStore.domain.cart.CartRepository
import com.example.productsStore.domain.cart.model.Cart
import kotlinx.coroutines.withContext
import ru.koroutines.provider.DispatcherProvider

class CartRepositoryImpl(
    private val cartDao: CartDao,
    private val dispatcherProvider: DispatcherProvider,
) : CartRepository {
    override suspend fun getCarts() = withContext(dispatcherProvider.io) {
        cartDao.getCartWithProducts().map { it.toCart() }
    }

    override suspend fun getCartById(id: Long) = withContext(dispatcherProvider.io) {
        cartDao.getCartWithProductsById(id)?.toCart()
    }

    override suspend fun createCart(cart: Cart) = withContext(dispatcherProvider.io) {
        val newCardId = cartDao.insertCart(cart.toCartDbo())
        cartDao.insertProductToCart(cart.products.map { it.toCartProductDbo(newCardId) })
        val cart = requireNotNull(cartDao.getCartWithProductsById(newCardId))
        cart.toCart()
    }

    override suspend fun deleteCart(cart: Cart) = withContext(dispatcherProvider.io) {
        cart.products.forEach { product ->
            cartDao.deleteProductFromCart(product.toCartProductDbo(cart?.id))
        }
        cartDao.deleteCart(cart.toCartDbo())
    }
}

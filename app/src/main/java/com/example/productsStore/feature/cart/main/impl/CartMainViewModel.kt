package com.example.productsStore.feature.cart.main.impl

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productsStore.domain.cart.usecase.CreateCartUseCase
import com.example.productsStore.domain.cart.usecase.DeleteCartUseCase
import com.example.productsStore.domain.cart.usecase.GetCartByIdUseCase
import com.example.productsStore.domain.cart.usecase.GetCartsUseCase
import com.example.productsStore.feature.cart.main.api.CartMainContent
import com.example.productsStore.feature.cart.main.api.CartMainEvent
import com.example.productsStore.feature.cart.main.api.CartMainState
import com.example.productsStore.feature.cart.main.api.getContent
import com.example.productsStore.feature.cart.main.api.mapper.toCart
import com.example.productsStore.feature.cart.main.api.mapper.toCartUio
import com.example.productsStore.feature.cart.main.api.model.CartUio
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.koroutines.provider.DispatcherProvider
import kotlin.collections.plus

class CartMainViewModel(
    private val createCartUseCase: CreateCartUseCase,
    private val deleteCartUseCase: DeleteCartUseCase,
    private val getCartsUseCase: GetCartsUseCase,
    private val getCartByIdUseCase: GetCartByIdUseCase,
    private val dispatcherProvider: DispatcherProvider,
) : ViewModel() {

    private val _state = MutableStateFlow<CartMainState>(CartMainState.Initial)
    val state = _state.asStateFlow()

    init {
        getCarts()
    }

    fun onEvent(event: CartMainEvent) {
        when (event) {
            CartMainEvent.GetCarts -> getCarts()
            is CartMainEvent.CreateCart -> createCart(event.cart)
            is CartMainEvent.UpdateCartToCreate -> updateCartToCreate(event.cart)
            is CartMainEvent.DeleteCart -> deleteCart(event.cart)
        }
    }

    private fun getCarts() {
        viewModelScope.launch(dispatcherProvider.default) {
            getCartsUseCase().onSuccess { carts ->
                _state.emit(CartMainState.Content(CartMainContent(carts.map { it.toCartUio() })))
            }.onFailure { e ->
                _state.emit(CartMainState.Error(e.message))
            }
        }
    }

    private fun createCart(cart: CartUio) {
        val currentContent = requireNotNull(_state.value.getContent())
        viewModelScope.launch(dispatcherProvider.default) {
            createCartUseCase(cart.toCart()).onSuccess { cart ->
                _state.emit(
                    CartMainState.Content(
                        currentContent.copy(
                            carts = currentContent.carts + cart.toCartUio(),
                            cartToCreate = null,
                        )
                    )
                )
            }.onFailure { e ->
                _state.emit(CartMainState.Error(e.message))
            }
        }
    }

    private fun updateCartToCreate(cart: CartUio?) {
        val currentContent = requireNotNull(_state.value.getContent())
        viewModelScope.launch(dispatcherProvider.default) {
            _state.emit(
                CartMainState.Content(
                    currentContent.copy(cartToCreate = cart)
                )
            )
        }
    }

    private fun deleteCart(cart: CartUio) {
        val currentContent = requireNotNull(_state.value.getContent())
        viewModelScope.launch(dispatcherProvider.default) {
            deleteCartUseCase(cart.toCart()).onSuccess {
                _state.emit(
                    CartMainState.Content(
                        currentContent.copy(
                            carts = currentContent.carts - cart,
                        )
                    )
                )
            }.onFailure { e ->
                _state.emit(CartMainState.Error(e.message))
            }
        }
    }
}

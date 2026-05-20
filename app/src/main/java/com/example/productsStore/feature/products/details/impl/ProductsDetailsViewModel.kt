package com.example.productsStore.feature.products.details.impl

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productsStore.domain.products.ProductsRepository
import com.example.productsStore.domain.products.usecase.GetProductByIdUseCase
import com.example.productsStore.feature.products.details.api.ProductsDetailsContent
import com.example.productsStore.feature.products.details.api.ProductsDetailsEvent
import com.example.productsStore.feature.products.details.api.ProductsDetailsState
import com.example.productsStore.feature.products.main.api.mapper.toProductDetailsUio
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.koroutines.provider.DispatcherProvider

class ProductsDetailsViewModel(
    private val getProductByIdUseCase: GetProductByIdUseCase,
    private val dispatcherProvider: DispatcherProvider,
): ViewModel() {

    private val _state = MutableStateFlow<ProductsDetailsState>(ProductsDetailsState.Initial)
    val state = _state.asStateFlow()

    fun onEvent(event : ProductsDetailsEvent) {
        when (event){
            is ProductsDetailsEvent.LoadProductById -> loadProductById(event.id)
        }
    }

    private fun loadProductById(id: Long) {
        viewModelScope.launch(dispatcherProvider.default) {
            _state.emit(ProductsDetailsState.Loading)
            getProductByIdUseCase(id).onSuccess { product ->
                _state.emit(ProductsDetailsState.Content(ProductsDetailsContent(product.toProductDetailsUio())))
            }.onFailure { e ->
                _state.emit(ProductsDetailsState.Error(e.message))
            }
        }
    }
}

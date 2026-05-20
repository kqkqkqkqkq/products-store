package com.example.productsStore.feature.details.impl

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productsStore.domain.products.ProductsRepository
import com.example.productsStore.feature.details.api.DetailsContent
import com.example.productsStore.feature.details.api.DetailsEvent
import com.example.productsStore.feature.details.api.DetailsState
import com.example.productsStore.feature.main.api.MainState
import com.example.productsStore.feature.main.api.mapper.toProductDetailsUio
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.koroutines.provider.DispatcherProvider

class DetailsViewModel(
    private val repository: ProductsRepository,
    private val dispatcherProvider: DispatcherProvider,
): ViewModel() {

    private val _state = MutableStateFlow<DetailsState>(DetailsState.Initial)
    val state = _state.asStateFlow()

    fun onEvent(event : DetailsEvent) {
        when (event){
            is DetailsEvent.LoadProductById -> loadProductById(event.id)
        }
    }

    private fun loadProductById(id: Long) {
        viewModelScope.launch(dispatcherProvider.default) {
            _state.emit(DetailsState.Loading)
            repository.getProductById(id).onSuccess { product ->
                _state.emit(DetailsState.Content(DetailsContent(product.toProductDetailsUio())))
            }.onFailure { e ->
                _state.emit(DetailsState.Error(e.message))
            }
        }
    }
}

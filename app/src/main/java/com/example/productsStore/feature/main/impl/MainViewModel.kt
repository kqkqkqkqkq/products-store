package com.example.productsStore.feature.main.impl

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productsStore.domain.ProductsRepository
import com.example.productsStore.feature.main.api.MainContent
import com.example.productsStore.feature.main.api.MainEvent
import com.example.productsStore.feature.main.api.MainState
import com.example.productsStore.feature.main.api.mapper.toProductShortUio
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.koroutines.provider.DispatcherProvider

class MainViewModel(
    private val repository: ProductsRepository,
    private val dispatcherProvider: DispatcherProvider,
) : ViewModel() {

    private val _state = MutableStateFlow<MainState>(MainState.Initial)
    val state = _state.asStateFlow()

    init {
        getProducts()
    }

    fun onEvent(event: MainEvent) {
        when (event) {
            MainEvent.GetProducts -> getProducts()
        }
    }

    // TODO("add pagination")
    private fun getProducts() {
        viewModelScope.launch(dispatcherProvider.default) {
            _state.emit(MainState.Loading)
            repository.getProductsPage().onSuccess { page ->
                _state.emit(MainState.Content(
                    MainContent(
                        currentSkip = page.skip,
                        currentLimit = page.limit,
                        currentTotal = page.total,
                        products = page.products.map { it.toProductShortUio() })
                )
                )
            }.onFailure { e ->
                _state.emit(MainState.Error(e.message))
            }
        }
    }
}

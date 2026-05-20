package com.example.productsStore.feature.products.main.impl

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productsStore.domain.products.ProductsRepository
import com.example.productsStore.domain.products.usecase.GetProductsPageUseCase
import com.example.productsStore.feature.products.main.api.ProductsMainContent
import com.example.productsStore.feature.products.main.api.ProductsMainEvent
import com.example.productsStore.feature.products.main.api.ProductsMainState
import com.example.productsStore.feature.products.main.api.getContent
import com.example.productsStore.feature.products.main.api.mapper.toProductShortUio
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.koroutines.provider.DispatcherProvider

class ProductsMainViewModel(
    private val getProductsPageUseCase: GetProductsPageUseCase,
    private val dispatcherProvider: DispatcherProvider,
) : ViewModel() {

    private val _state = MutableStateFlow<ProductsMainState>(ProductsMainState.Initial)
    val state = _state.asStateFlow()

    init {
        loadFirstPage()
    }

    fun onEvent(event: ProductsMainEvent) {
        when (event) {
            ProductsMainEvent.LoadFirstPage -> loadFirstPage()
            ProductsMainEvent.LoadNextPage -> loadNextPage()
            ProductsMainEvent.Refresh -> refresh()
        }
    }

    private fun loadFirstPage() {
        viewModelScope.launch(dispatcherProvider.default) {
            _state.emit(ProductsMainState.Loading)
            getProductsPageUseCase().onSuccess { page ->
                _state.emit(
                    ProductsMainState.Content(
                        ProductsMainContent(
                            skip = page.skip,
                            limit = page.limit,
                            total = page.total,
                            products = page.products.map { it.toProductShortUio() },
                            error = null,
                            isRefreshing = false,
                        )
                    )
                )
            }.onFailure { e ->
                _state.emit(ProductsMainState.Error(e.message))
            }
        }
    }

    private fun loadNextPage() {
        val content = requireNotNull(_state.value.getContent())

        if (content.products.size >= content.total) return

        val skip = content.products.size
        val limit = minOf(content.limit, content.total - skip)

        viewModelScope.launch(dispatcherProvider.default) {
            getProductsPageUseCase(
                skip = skip,
                limit = limit,
            ).onSuccess { page ->
                val products = content.products + page.products.map { it.toProductShortUio() }
                _state.emit(
                    ProductsMainState.Content(
                        content.copy(
                            products = products,
                            skip = skip + page.products.size,
                            error = null,
                            isRefreshing = false,
                        )
                    )
                )
            }.onFailure { e ->
                _state.emit(ProductsMainState.Content(content.copy(error = e.message)))
            }
        }
    }

    private fun refresh() {
        val content = requireNotNull(_state.value.getContent()) // TODO("crash in refreshing from error state")
        viewModelScope.launch(dispatcherProvider.default) {
            _state.emit(ProductsMainState.Content(content.copy(isRefreshing = true)))
            getProductsPageUseCase().onSuccess { page ->
                _state.emit(
                    ProductsMainState.Content(
                        ProductsMainContent(
                            skip = page.skip,
                            limit = page.limit,
                            total = page.total,
                            products = page.products.map { it.toProductShortUio() },
                            error = null,
                            isRefreshing = false,
                        )
                    )
                )
            }.onFailure { e ->
                _state.emit(
                    ProductsMainState.Content(
                        content.copy(
                            error = e.message,
                            isRefreshing = false,
                        )
                    )
                )
            }
        }
    }
}

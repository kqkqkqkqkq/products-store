package com.example.productsStore.feature.main.impl

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productsStore.domain.products.ProductsRepository
import com.example.productsStore.feature.main.api.MainContent
import com.example.productsStore.feature.main.api.MainEvent
import com.example.productsStore.feature.main.api.MainState
import com.example.productsStore.feature.main.api.getContent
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
        loadFirstPage()
    }

    fun onEvent(event: MainEvent) {
        when (event) {
            MainEvent.LoadFirstPage -> loadFirstPage()
            MainEvent.LoadNextPage -> loadNextPage()
            MainEvent.Refresh -> refresh()
        }
    }

    private fun loadFirstPage() {
        viewModelScope.launch(dispatcherProvider.default) {
            _state.emit(MainState.Loading)
            repository.getProductsPage().onSuccess { page ->
                _state.emit(
                    MainState.Content(
                        MainContent(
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
                _state.emit(MainState.Error(e.message))
            }
        }
    }

    private fun loadNextPage() {
        val content = requireNotNull(_state.value.getContent())

        if (content.products.size >= content.total) return

        val skip = content.products.size
        val limit = minOf(content.limit, content.total - skip)

        viewModelScope.launch(dispatcherProvider.default) {
            repository.getProductsPage(
                skip = skip,
                limit = limit,
            ).onSuccess { page ->
                val products = content.products + page.products.map { it.toProductShortUio() }
                _state.emit(
                    MainState.Content(
                        content.copy(
                            products = products,
                            skip = skip + page.products.size,
                            error = null,
                            isRefreshing = false,
                        )
                    )
                )
            }.onFailure { e ->
                _state.emit(MainState.Content(content.copy(error = e.message)))
            }
        }
    }

    private fun refresh() {
        val content = requireNotNull(_state.value.getContent()) // TODO("crash in refreshing from error state")
        viewModelScope.launch(dispatcherProvider.default) {
            _state.emit(MainState.Content(content.copy(isRefreshing = true)))
            repository.getProductsPage().onSuccess { page ->
                _state.emit(
                    MainState.Content(
                        MainContent(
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
                    MainState.Content(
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

package com.example.productsStore.feature.main.impl

import androidx.lifecycle.ViewModel
import com.example.productsStore.domain.ProductsRepository
import com.example.productsStore.feature.main.api.MainEvent
import com.example.productsStore.feature.main.api.MainState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class MainViewModel(
    private val repository: ProductsRepository,
) : ViewModel() {

    private val _state = MutableStateFlow<MainState>(MainState.Initial)
    val state = _state.asStateFlow()

    fun onEvent(event: MainEvent) {
        when (event) {
            MainEvent.GetProducts -> TODO()
        }
    }
}

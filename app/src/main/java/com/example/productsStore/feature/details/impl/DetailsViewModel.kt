package com.example.productsStore.feature.details.impl

import androidx.lifecycle.ViewModel
import com.example.productsStore.domain.ProductsRepository
import com.example.productsStore.feature.details.api.DetailsState
import com.example.productsStore.feature.main.api.MainState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import ru.koroutines.provider.DispatcherProvider

class DetailsViewModel(
    private val repository: ProductsRepository,
    private val dispatcherProvider: DispatcherProvider,
): ViewModel() {

    private val _state = MutableStateFlow<DetailsState>(DetailsState.Initial)
    val state = _state.asStateFlow()
}

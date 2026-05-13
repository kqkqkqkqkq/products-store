package com.example.productsStore.feature.details.api

sealed class DetailsState {
    object Initial : DetailsState()
    object Loading : DetailsState()
    data class Error(val message: String?) : DetailsState()
    data class Content(val content: DetailsContent) : DetailsState()
}

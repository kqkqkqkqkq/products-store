package com.example.productsStore.feature.main.api

sealed class MainState {
    object Initial : MainState()
    object Loading : MainState()
    data class Error(val message: String?) : MainState()
    data class Content(val content: MainContent) : MainState()
}

fun MainState.getContent() = when (this) {
    is MainState.Content -> this.content
    else -> throw IllegalStateException("Invalid state")
}

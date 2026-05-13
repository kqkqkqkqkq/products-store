package com.example.productsStore.feature.details.api

sealed interface DetailsEvent {
    data class LoadProductById(val id: Long) : DetailsEvent
}

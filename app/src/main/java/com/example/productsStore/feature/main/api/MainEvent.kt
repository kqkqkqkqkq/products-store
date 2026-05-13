package com.example.productsStore.feature.main.api

sealed interface MainEvent {
    object GetProducts : MainEvent
}

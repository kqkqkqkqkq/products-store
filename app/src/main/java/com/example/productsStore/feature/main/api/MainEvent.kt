package com.example.productsStore.feature.main.api

sealed interface MainEvent {
    object LoadFirstPage : MainEvent
    object Refresh: MainEvent
    object LoadNextPage: MainEvent
}

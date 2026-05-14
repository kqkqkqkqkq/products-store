package com.example.productsStore.core.ui.extensions

import androidx.compose.foundation.lazy.LazyListState

fun LazyListState.reachedBottom(buffer: Int = 1): Boolean {
    return if (layoutInfo.totalItemsCount == 0) {
        false
    } else {
        val lastVisibleItem = layoutInfo.visibleItemsInfo.last()
        val viewportHeight = layoutInfo.viewportEndOffset + layoutInfo.viewportStartOffset

        (lastVisibleItem.index >= layoutInfo.totalItemsCount - buffer &&
                lastVisibleItem.offset + lastVisibleItem.size <= viewportHeight)
    }
}

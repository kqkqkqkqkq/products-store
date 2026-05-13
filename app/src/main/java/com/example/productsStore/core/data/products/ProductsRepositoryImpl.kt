package com.example.productsStore.core.data.products

import com.example.productsStore.core.api.products.ProductsApi
import com.example.productsStore.core.data.products.mapper.toProductDetails
import com.example.productsStore.core.data.products.mapper.toProductsPage
import com.example.productsStore.domain.ProductsRepository
import kotlinx.coroutines.withContext
import ru.koroutines.provider.DispatcherProvider
import ru.koroutines.runSuspendCatching

class ProductsRepositoryImpl(
    private val api: ProductsApi,
    private val dispatcherProvider: DispatcherProvider,
) : ProductsRepository {
    override suspend fun getProductsPage(skip: Int, limit: Int) = runSuspendCatching {
        withContext(dispatcherProvider.io) {
            api.getProductsPage(skip, limit).toProductsPage()
        }
    }

    override suspend fun getProductById(id: Long) = runSuspendCatching {
        withContext(dispatcherProvider.io) {
            api.getProductById(id).toProductDetails()
        }
    }
}

package com.example.productsStore.data.products

import com.example.productsStore.core.api.products.ProductsApi
import com.example.productsStore.data.products.mapper.toProductDetails
import com.example.productsStore.data.products.mapper.toProductsPage
import com.example.productsStore.domain.products.ProductsRepository
import kotlinx.coroutines.withContext
import ru.koroutines.provider.DispatcherProvider

class ProductsRepositoryImpl(
    private val api: ProductsApi,
    private val dispatcherProvider: DispatcherProvider,
) : ProductsRepository {
    override suspend fun getProductsPage(skip: Int, limit: Int) =
        withContext(dispatcherProvider.io) {
            api.getProductsPage(skip, limit).toProductsPage()
        }

    override suspend fun getProductById(id: Long) = withContext(dispatcherProvider.io) {
        api.getProductById(id).toProductDetails()
    }
}

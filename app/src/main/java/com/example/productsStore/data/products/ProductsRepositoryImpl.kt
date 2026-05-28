package com.example.productsStore.data.products

import com.example.productsStore.core.api.products.ProductsApi
import com.example.productsStore.core.database.products.cache.ProductCacheDao
import com.example.productsStore.data.products.mapper.toPage
import com.example.productsStore.data.products.mapper.toProductDetails
import com.example.productsStore.data.products.mapper.toProductsPage
import com.example.productsStore.domain.products.ProductsRepository
import com.example.productsStore.domain.products.model.ProductsPage
import kotlinx.coroutines.withContext
import kotlinx.datetime.TimeZone
import kotlinx.datetime.todayIn
import ru.koroutines.provider.DispatcherProvider
import kotlin.time.Clock

class ProductsRepositoryImpl(
    private val api: ProductsApi,
    private val dao: ProductCacheDao,
    val dispatcherProvider: DispatcherProvider,
) : ProductsRepository {
    override suspend fun getProductsPage(skip: Int, limit: Int) =
        withContext(dispatcherProvider.io) {
            val result = merge(skip, limit)
            result
        }

    override suspend fun getProductById(id: Long) = withContext(dispatcherProvider.io) {
        api.getProductById(id).toProductDetails()
    }

    private suspend fun getAllFromApi(skip: Int, limit: Int): ProductsPage {
        return api.getProductsPage(skip, limit).toProductsPage()
    }

    private suspend fun getAllFromDatabase(skip: Int, limit: Int): ProductsPage {
        val total = dao.getTotal()
        return dao.getProductsPage(skip, limit).toPage(skip, limit, total)
    }

    private suspend fun merge(skip: Int, limit: Int): ProductsPage {
        val result = getAllFromApi(skip, limit)
        // TODO("add cache")
//            if (shouldUpdateCache()) {
//            dao.clearCache()
//            getAllFromApi(skip, limit)
//        } else {
//            getAllFromApi(skip, limit)
//            getAllFromDatabase(skip, limit)
//        }
        return result
    }

    private suspend fun shouldUpdateCache(): Boolean {
        val lifeTime = dao.getCacheLifeTime()

        val today = Clock.System.todayIn(TimeZone.currentSystemDefault())

        return lifeTime.day < today.day - 1
    }
}

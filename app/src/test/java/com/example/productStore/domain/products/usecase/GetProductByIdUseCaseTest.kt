package com.example.productStore.domain.products.usecase

import com.example.productsStore.domain.products.ProductsRepository
import com.example.productsStore.domain.products.model.ProductDetails
import com.example.productsStore.domain.products.model.ProductsPage
import com.example.productsStore.domain.products.usecase.GetProductByIdUseCase
import io.kotest.core.spec.style.BehaviorSpec
import io.kotest.matchers.shouldBe

class GetProductByIdUseCaseTest : BehaviorSpec({

    class FakeProductsRepository(
        private val products: Map<Long, ProductDetails> = emptyMap()
    ) : ProductsRepository {
        override suspend fun getProductsPage(skip: Int, limit: Int): ProductsPage {
            error("Not needed for this test")
        }

        override suspend fun getProductById(id: Long): ProductDetails {
            return products[id] ?: throw NoSuchElementException("Product with id $id not found")
        }
    }

    Given("GetProductByIdUseCase") {
        val productId = 1L
        val expectedProduct = ProductDetails(
            id = productId,
            title = "Test Product",
            description = "Test Description",
            rating = 4.5,
            price = 99.99,
            weight = 1.5,
            availabilityStatus = "In Stock",
            warrantyInformation = "1 year warranty",
            images = listOf("image1.jpg", "image2.jpg")
        )

        val repository = FakeProductsRepository(
            products = mapOf(productId to expectedProduct)
        )
        val useCase = GetProductByIdUseCase(repository)

        When("invoked with an existing product id") {
            val result = useCase(productId)

            Then("should return a successful result with product details") {
                val product = result.getOrNull()
                product shouldBe expectedProduct
            }
        }
    }
})

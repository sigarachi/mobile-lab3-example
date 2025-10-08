package com.example.laba3.data.repository

import com.example.laba3.R
import com.example.laba3.data.models.ProductDataSpec

class ProductRepository : List<ProductDataSpec> {
    val mockProducts = listOf<ProductDataSpec>(
        ProductDataSpec(
            id="1",
            name="Товар 1",
            description = "Описание товара 1",
            price = 199.9,
            imageRes = R.drawable.ic_launcher_foreground
        ),
        ProductDataSpec(
            id="1",
            name="Товар 2",
            description = "Описание товара 2",
            price = 199.9,
            imageRes = R.drawable.ic_launcher_foreground
        ),
        ProductDataSpec(
            id="1",
            name="Товар 3",
            description = "Описание товара 3",
            price = 199.9,
            imageRes = R.drawable.ic_launcher_foreground
        ),
        ProductDataSpec(
            id="1",
            name="Товар 4",
            description = "Описание товара 4",
            price = 199.9,
            imageRes = R.drawable.ic_launcher_foreground
        ),
        ProductDataSpec(
            id="1",
            name="Товар 5",
            description = "Описание товара 5",
            price = 199.9,
            imageRes = R.drawable.ic_launcher_foreground
        ),
    )

    fun getProducts(): List<ProductDataSpec> {
        return mockProducts
    }

    fun getProductById(id: String): ProductDataSpec? {
        return mockProducts.find { it.id  == id}
    }

    override val size: Int
        get() = TODO("Not yet implemented")

    override fun contains(element: ProductDataSpec): Boolean {
        TODO("Not yet implemented")
    }

    override fun containsAll(elements: Collection<ProductDataSpec>): Boolean {
        TODO("Not yet implemented")
    }

    override fun get(index: Int): ProductDataSpec {
        TODO("Not yet implemented")
    }

    override fun indexOf(element: ProductDataSpec): Int {
        TODO("Not yet implemented")
    }

    override fun isEmpty(): Boolean {
        TODO("Not yet implemented")
    }

    override fun iterator(): Iterator<ProductDataSpec> {
        TODO("Not yet implemented")
    }

    override fun lastIndexOf(element: ProductDataSpec): Int {
        TODO("Not yet implemented")
    }

    override fun listIterator(): ListIterator<ProductDataSpec> {
        TODO("Not yet implemented")
    }

    override fun listIterator(index: Int): ListIterator<ProductDataSpec> {
        TODO("Not yet implemented")
    }

    override fun subList(
        fromIndex: Int,
        toIndex: Int
    ): List<ProductDataSpec> {
        TODO("Not yet implemented")
    }
}
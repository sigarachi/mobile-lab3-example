package com.example.laba3.data.repository


import com.example.laba3.data.models.CartItemSpec
import com.example.laba3.data.models.ProductDataSpec

object CartRepository {
    private val _cartItems = mutableListOf<CartItemSpec>();
    val cartItems: List<CartItemSpec> get() = _cartItems

    fun addToCart(product: ProductDataSpec) {
        val existingItem = _cartItems.find { it.product.id == product.id }
        if (existingItem != null) {
            existingItem.quantity++
        } else {
            _cartItems.add(CartItemSpec(product))
        }

    }

    fun removeFromCart(product: ProductDataSpec) {
        _cartItems.removeAll { it.product.id == product.id }
    }

    fun updateQuantity(product: ProductDataSpec, quantity: Int) {
        val item = _cartItems.find { it.product.id == product.id }
        item?.quantity = quantity
    }

    fun getTotalPrice(): Double {
        return _cartItems.sumOf { it.product.price * it.quantity }
    }

    fun clearCart() {
        _cartItems.clear()
    }

    fun getCartItemsCount(): Int {
        return _cartItems.sumOf { it.quantity }
    }
}
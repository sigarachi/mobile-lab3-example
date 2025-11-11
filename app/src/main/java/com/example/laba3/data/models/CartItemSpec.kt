package com.example.laba3.data.models

import java.io.Serializable

data class CartItemSpec (
    val product: ProductDataSpec,
    var quantity: Int = 1
) : Serializable
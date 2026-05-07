package com.example.mobileshop.data

data class Product(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val imageRes: Int,
    val category: String
)

data class CartItem(
    val product: Product,
    var quantity: Int = 1
)

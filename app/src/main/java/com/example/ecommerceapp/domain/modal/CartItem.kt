package com.example.ecommerceapp.domain.modal

data class CartItem(
    val productId: Int,
    val title: String,
    val price: Double,
    val imageUrl: String?,
    val quantity: Int
) {
    val totalPrice: Double
        get() = quantity * price
}

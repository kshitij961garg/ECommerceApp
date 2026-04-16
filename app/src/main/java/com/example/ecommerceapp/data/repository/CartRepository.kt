package com.example.ecommerceapp.data.repository

import com.example.ecommerceapp.domain.modal.CartItem
import com.example.ecommerceapp.domain.modal.Product
import kotlinx.coroutines.flow.Flow

interface CartRepository {

    fun getAllCartItems(): Flow<List<CartItem>>
    suspend fun getCartItemCount(): Int
    suspend fun getTotalAmount(): Double
    suspend fun addToCart(product: Product, quantity: Int)
    suspend fun updateQuantity(productId: Int, quantity: Int)
    suspend fun clearCart()
    suspend fun removeFromCart(productId:Int)
    suspend fun isInCart(productId: Int): Boolean
}
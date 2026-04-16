package com.example.ecommerceapp.data.repository

import com.example.ecommerceapp.data.local.dao.CartDao
import com.example.ecommerceapp.data.local.entity.CartItemEntity
import com.example.ecommerceapp.data.local.preferences.SharedPreferencesManager
import com.example.ecommerceapp.domain.modal.CartItem
import com.example.ecommerceapp.domain.modal.Product
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CartRepositoryImpl @Inject constructor(
    private val cartDao: CartDao,
    private val sharedPreferencesManager: SharedPreferencesManager
) : CartRepository {
    override fun getAllCartItems(): Flow<List<CartItem>> {
        return cartDao.getAllCartItems().map { entities ->
            entities.map { entity ->
                CartItem(
                    productId = entity.productId,
                    title = entity.title,
                    price = entity.price,
                    imageUrl = entity.imageUrl,
                    quantity = entity.quantity
                )
            }
        }
    }

    override suspend fun getCartItemCount(): Int {
        val count = cartDao.getCartItemCount()
        sharedPreferencesManager.saveCartCount(count)
        return count
    }

    override suspend fun getTotalAmount(): Double {
        return cartDao.getTotalAmount() ?: 0.0
    }

    override suspend fun addToCart(
        product: Product,
        quantity: Int
    ) {
        val existingItem = cartDao.getCartItem(product.id)
        if (existingItem != null) {
            cartDao.updateQuantity(product.id, existingItem.quantity + quantity)
        } else {
            val cartItem = CartItemEntity(
                productId = product.id,
                title = product.title,
                price = product.price,
                imageUrl = product.imageUrl,
                quantity = quantity
            )
            cartDao.addToCart(cartItem)
        }
        sharedPreferencesManager.saveCartCount(cartDao.getCartItemCount())
        sharedPreferencesManager.setLastCartUpdateTime(System.currentTimeMillis())
    }

    override suspend fun updateQuantity(productId: Int, quantity: Int) {
        if (quantity <= 0) {
            cartDao.removeFromCart(productId)
        } else {
            cartDao.updateQuantity(productId, quantity)
        }
        sharedPreferencesManager.saveCartCount(cartDao.getCartItemCount())
    }

    override suspend fun clearCart() {
        cartDao.clearCart()
        sharedPreferencesManager.saveCartCount(0)
    }

    override suspend fun removeFromCart(productId: Int) {
        cartDao.removeFromCart(productId)
    }

    override suspend fun isInCart(productId: Int): Boolean {
        return cartDao.getCartItem(productId) != null
    }
}
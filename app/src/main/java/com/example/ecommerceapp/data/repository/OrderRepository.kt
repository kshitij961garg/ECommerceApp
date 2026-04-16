package com.example.ecommerceapp.data.repository

import com.example.ecommerceapp.domain.modal.Order
import kotlinx.coroutines.flow.Flow

interface OrderRepository {

    fun getAllOrders(): Flow<List<Order>>
    suspend fun getOrderById(id: Int): Order?
    suspend fun placeOrder(totalAmount: Double, itemCount: Int, address: String): Long
    suspend fun updateOrderStatus(id: Int, status: String)
    suspend fun clearAllOrders()
}
package com.example.ecommerceapp.data.repository

import com.example.ecommerceapp.data.local.dao.OrderDao
import com.example.ecommerceapp.data.local.entity.OrderEntity
import com.example.ecommerceapp.domain.modal.Order
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class OrderRepositoryImpl @Inject constructor(
    private val orderDao: OrderDao
) : OrderRepository {
    override fun getAllOrders(): Flow<List<Order>> {
        return orderDao.getAllOrders().map { entities ->
            entities.map { entity ->
                Order(
                    orderId = entity.orderId,
                    totalAmount = entity.totalAmount,
                    itemCount = entity.itemCount,
                    orderDate = entity.orderDate,
                    status = entity.status,
                    deliveryAddress = entity.deliveryAddress
                )
            }
        }
    }

    override suspend fun getOrderById(id: Int): Order? {
        val entity = orderDao.getOrderById(id) ?: return null
        return Order(
            orderId = entity.orderId,
            totalAmount = entity.totalAmount,
            itemCount = entity.itemCount,
            orderDate = entity.orderDate,
            status = entity.status,
            deliveryAddress = entity.deliveryAddress
        )
    }

    override suspend fun placeOrder(
        totalAmount: Double,
        itemCount: Int,
        address: String
    ): Long {
        val order = OrderEntity(
            deliveryAddress = address,
            totalAmount = totalAmount,
            itemCount = itemCount,
            status = "Pending"
        )
        return orderDao.insertOrder(order)
    }

    override suspend fun updateOrderStatus(id: Int, status: String) {
        orderDao.updateOrderStatus(id, status)
    }

    override suspend fun clearAllOrders() {
        orderDao.clearAllOrders()
    }
}
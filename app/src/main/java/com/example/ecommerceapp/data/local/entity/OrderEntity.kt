package com.example.ecommerceapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey(autoGenerate = true)
    val orderId: Int = 0,
    val totalAmount: Double,
    val itemCount: Int,
    val orderDate: Long = System.currentTimeMillis(),
    val status: String = "Pending",
    val deliveryAddress: String
)

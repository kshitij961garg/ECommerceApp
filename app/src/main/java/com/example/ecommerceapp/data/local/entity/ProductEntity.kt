package com.example.ecommerceapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val imageUrl: String?,
    val category: String,
    val rating: Double,
    val stock: Int,
    val timestamp: Long = System.currentTimeMillis()
)

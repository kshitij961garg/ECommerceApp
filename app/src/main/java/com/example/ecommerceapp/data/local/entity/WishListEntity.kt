package com.example.ecommerceapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "wishlist")
data class WishListEntity(

    @PrimaryKey
    val productId: Int,
    val title: String,
    val price: Double,
    val imageUrl: String?,
    val addedAt: Long? = System.currentTimeMillis()
)

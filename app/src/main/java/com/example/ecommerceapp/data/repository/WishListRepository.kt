package com.example.ecommerceapp.data.repository

import com.example.ecommerceapp.domain.modal.Product
import kotlinx.coroutines.flow.Flow

interface WishListRepository {

    fun getAllWishListItems() : Flow<List<Product>>

    suspend fun addToWishList(product:Product)

    suspend fun removeFromWishList(productId:Int)

    suspend fun isInWishList(productId:Int) : Boolean

    suspend fun clearWishList()
}
package com.example.ecommerceapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.ecommerceapp.data.local.entity.WishListEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WishListDao {

    @Query("SELECT * FROM wishlist ORDER BY addedAt DESC")
    fun getAllWishListItems() : Flow<List<WishListEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addToWishList(entity: WishListEntity)

    @Query("DELETE FROM wishlist WHERE productId = :id")
    suspend fun removeFromWishList(id:Int)

    @Query("SELECT EXISTS(SELECT 1 FROM wishlist WHERE productId = :productId)")
    suspend fun isInWishList(productId:Int) : Boolean

    @Query("DELETE FROM wishlist")
    suspend fun clearWishList()
}
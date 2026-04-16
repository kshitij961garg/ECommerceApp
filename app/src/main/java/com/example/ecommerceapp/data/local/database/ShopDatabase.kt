package com.example.ecommerceapp.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.ecommerceapp.data.local.dao.CartDao
import com.example.ecommerceapp.data.local.dao.OrderDao
import com.example.ecommerceapp.data.local.dao.ProductDao
import com.example.ecommerceapp.data.local.dao.WishListDao
import com.example.ecommerceapp.data.local.entity.CartItemEntity
import com.example.ecommerceapp.data.local.entity.OrderEntity
import com.example.ecommerceapp.data.local.entity.ProductEntity
import com.example.ecommerceapp.data.local.entity.WishListEntity


@Database(
    entities = [CartItemEntity::class, OrderEntity::class, ProductEntity::class, WishListEntity::class],
    version = 1,
    exportSchema = false
)
abstract class ShopDatabase : RoomDatabase() {

    abstract val cartDao: CartDao
    abstract val orderDao: OrderDao
    abstract val productDao: ProductDao
    abstract val wishListDao: WishListDao

}
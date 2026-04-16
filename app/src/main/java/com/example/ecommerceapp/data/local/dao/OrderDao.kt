package com.example.ecommerceapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.ecommerceapp.data.local.entity.OrderEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface OrderDao {

    @Query("SELECT * FROM orders ORDER BY orderDate DESC")
    fun getAllOrders() : Flow<List<OrderEntity>>

    @Query("SELECT * FROM orders WHERE orderId = :id")
    suspend fun getOrderById(id:Int) : OrderEntity

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrder(order: OrderEntity) : Long

    @Update
    suspend fun updateOrder(order: OrderEntity)

    @Query("UPDATE orders SET status = :status WHERE orderId = :orderId")
    suspend fun updateOrderStatus(orderId:Int,status:String)

    @Query("DELETE FROM orders WHERE orderDate < :timestamp")
    suspend fun deleteOldOrders(timestamp:Int)

    @Query("DELETE FROM orders")
    suspend fun clearAllOrders()
}
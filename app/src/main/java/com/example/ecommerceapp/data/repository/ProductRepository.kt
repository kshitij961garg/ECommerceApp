package com.example.ecommerceapp.data.repository

import androidx.paging.PagingData
import com.example.ecommerceapp.domain.modal.Product
import kotlinx.coroutines.flow.Flow

interface ProductRepository {

    fun getProducts(): Flow<PagingData<Product>>

    fun searchProducts(query: String): Flow<PagingData<Product>>

    suspend fun getProductById(productId: Int): Result<Product>
}
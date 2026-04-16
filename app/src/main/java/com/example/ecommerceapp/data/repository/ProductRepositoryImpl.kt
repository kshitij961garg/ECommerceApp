package com.example.ecommerceapp.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.ecommerceapp.data.local.dao.ProductDao
import com.example.ecommerceapp.data.mapper.toDomain
import com.example.ecommerceapp.data.paging.ProductPagingSource
import com.example.ecommerceapp.data.remote.api.ShopApiService
import com.example.ecommerceapp.domain.modal.Product
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val apiService: ShopApiService,
    private val productDao: ProductDao
) : ProductRepository {
    override fun getProducts(): Flow<PagingData<Product>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false,
                prefetchDistance = 3
            ),
            pagingSourceFactory = {
                ProductPagingSource(
                    apiService,
                    productDao,
                    ""
                )
            }
        ).flow
    }

    override fun searchProducts(query: String): Flow<PagingData<Product>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                prefetchDistance = 3,
                enablePlaceholders = false
            ),
            pagingSourceFactory = {
                ProductPagingSource(
                    apiService,
                    productDao,
                    query
                )
            }
        ).flow
    }

    override suspend fun getProductById(productId: Int): Result<Product> {
        return try {
            val response = apiService.getProductById(productId)
            if (response.isSuccessful && response.body() != null) {
                val product = response.body()!!.toDomain()
                Result.success(product)

            } else {
                Result.failure(Exception("Error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

}
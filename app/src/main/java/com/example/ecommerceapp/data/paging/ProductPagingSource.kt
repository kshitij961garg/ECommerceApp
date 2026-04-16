package com.example.ecommerceapp.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import coil.network.HttpException
import com.example.ecommerceapp.data.local.dao.ProductDao
import com.example.ecommerceapp.data.mapper.toDomain
import com.example.ecommerceapp.data.mapper.toEntity
import com.example.ecommerceapp.data.remote.api.ShopApiService
import com.example.ecommerceapp.domain.modal.Product
import okio.IOException

class ProductPagingSource(
    private val apiService: ShopApiService,
    private val productDao: ProductDao,
    private val query: String
) : PagingSource<Int, Product>() {
    override fun getRefreshKey(state: PagingState<Int, Product>): Int? {
        TODO("Not yet implemented")
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Product> {
        val page = params.key ?: 0
        val skip = page * 20
        return try {
            if (query.isNullOrBlank()) {
                val productResponse = apiService.getProducts(20, skip)
                if (productResponse.isSuccessful && productResponse.body() != null) {
                    val products = productResponse.body()!!.products
                    val productEntity = products.map {
                        it.toEntity()
                    }
                    productDao.insertProducts(productEntity)
                    val domainProducts = productEntity.map {
                        it.toDomain()
                    }
                    return LoadResult.Page(
                        data = domainProducts,
                        prevKey = if (page == 0) null else page - 1,
                        nextKey = if (products.isEmpty()) null else page + 1
                    )

                } else {
                    LoadResult.Error(Exception("API Error: ${productResponse.code()}"))
                }
            } else {
                val productsResponse = apiService.searchProducts(query, 20, skip)
                if (productsResponse.isSuccessful && productsResponse.body() != null) {
                    val products = productsResponse.body()!!.products
                    val productEntities = products.map {
                        it.toEntity()
                    }
                    val productDomain = products.map {
                        it.toDomain()
                    }
                    productDao.insertProducts(productEntities)
                    return LoadResult.Page(
                        data = productDomain,
                        prevKey = if (page == 0) null else page - 1,
                        nextKey = if (products.isEmpty()) null else page + 1
                    )
                } else {
                    LoadResult.Error(Exception("API Error: ${productsResponse.code()}"))
                }
            }
        } catch (e: IOException) {
            return LoadResult.Error(e)
        } catch (e: HttpException) {
            return LoadResult.Error(e)
        } catch (e: Exception) {
            return LoadResult.Error(e)
        }
    }

}
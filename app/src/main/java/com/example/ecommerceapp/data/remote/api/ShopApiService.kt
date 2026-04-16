package com.example.ecommerceapp.data.remote.api


import com.example.ecommerceapp.data.remote.dto.ProductDto
import com.example.ecommerceapp.data.remote.dto.ProductResponse
import retrofit2.Response

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ShopApiService {


    @GET("products")
    suspend fun getProducts(
        @Query("limit") limit: Int = 20,
        @Query("skip") skip: Int = 0
    ) : Response<ProductResponse>

    @GET("products/search")
    suspend fun searchProducts(
        @Query("q") query : String,
        @Query("limit") limit : Int = 20,
        @Query("skip") skip : Int = 0
    ) : Response<ProductResponse>

    @GET("products/{id}")
    suspend fun getProductById(
        @Path("id") productId: Int
    ) : Response<ProductDto>


    @GET("products/category/{category}")
    suspend fun getProductsByCategory(
        @Path("category") category: String,
        @Query("limit") limit: Int = 20
    ) : Response<ProductResponse>

}
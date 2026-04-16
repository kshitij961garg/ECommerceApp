package com.example.ecommerceapp.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ProductResponse(

    @SerializedName("products")
    val products: List<ProductDto>,

    @SerializedName("total")
    val total: Int,

    @SerializedName("skip")
    val skip: Int,

    @SerializedName("limit")
    val limit: Int
)

data class ProductDto(

    @SerializedName("id")
    val id: Int,

    @SerializedName("title")
    val title: String,

    @SerializedName("description")
    val description: String,

    @SerializedName("price")
    val price: Double,

    @SerializedName("thumbnail")
    val thumbnail: String?,

    @SerializedName("category")
    val category: String,

    @SerializedName("rating")
    val rating: Double,

    @SerializedName("stock")
    val stock: Int
)
package com.example.ecommerceapp.domain.modal

data class Product(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val imageUrl: String?,
    val category: String,
    val rating: Double,
    val stock: Int
)

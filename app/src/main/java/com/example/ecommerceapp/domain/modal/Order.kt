package com.example.ecommerceapp.domain.modal

data class Order(
    val orderId : Int,
    val totalAmount : Double,
    val itemCount : Int,
    val orderDate : Long,
    val status : String,
    val deliveryAddress : String
)

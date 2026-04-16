package com.example.ecommerceapp.data.mapper

import com.example.ecommerceapp.data.local.entity.ProductEntity
import com.example.ecommerceapp.data.remote.dto.ProductDto
import com.example.ecommerceapp.domain.modal.Product

fun ProductDto.toEntity(): ProductEntity {

    return ProductEntity(
        id = id,
        title = title,
        description = description,
        price = price,
        imageUrl = thumbnail,
        category = category,
        rating = rating,
        stock = stock
    )
}

fun ProductEntity.toDomain(): Product {
    return Product(
        id = id,
        title = title,
        description = description,
        price = price,
        imageUrl = imageUrl,
        category = category,
        rating = rating,
        stock = stock
    )
}

fun ProductDto.toDomain(): Product {
    return Product(
        id = id,
        title = title,
        description = description,
        price = price,
        imageUrl = thumbnail,
        category = category,
        rating = rating,
        stock = stock
    )
}
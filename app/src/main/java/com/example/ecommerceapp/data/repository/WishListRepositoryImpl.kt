package com.example.ecommerceapp.data.repository

import com.example.ecommerceapp.data.local.dao.WishListDao
import com.example.ecommerceapp.data.local.entity.WishListEntity
import com.example.ecommerceapp.domain.modal.Product
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class WishListRepositoryImpl @Inject constructor(
    private val wishListDao: WishListDao
) : WishListRepository {
    override fun getAllWishListItems(): Flow<List<Product>> {
        //transforming flow emissions
        return wishListDao.getAllWishListItems().map { entities ->
            entities.map { entity ->
                Product(
                    id = entity.productId,
                    title = entity.title,
                    description = "",
                    price = entity.price,
                    imageUrl = entity.imageUrl,
                    category = "",
                    rating = 0.0,
                    stock = 0
                )
            }
        }
    }

    override suspend fun addToWishList(product: Product) {
        wishListDao.addToWishList(
            WishListEntity(
                productId = product.id,
                title = product.title,
                imageUrl = product.imageUrl,
                price = product.price
            )
        )
    }

    override suspend fun removeFromWishList(productId: Int) {
        wishListDao.removeFromWishList(productId)
    }

    override suspend fun isInWishList(productId: Int): Boolean {
        return wishListDao.isInWishList(productId)
    }

    override suspend fun clearWishList() {
        wishListDao.clearWishList()
    }
}
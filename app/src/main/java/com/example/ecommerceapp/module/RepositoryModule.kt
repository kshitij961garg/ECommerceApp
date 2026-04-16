package com.example.ecommerceapp.module

import com.example.ecommerceapp.data.repository.CartRepository
import com.example.ecommerceapp.data.repository.CartRepositoryImpl
import com.example.ecommerceapp.data.repository.OrderRepository
import com.example.ecommerceapp.data.repository.OrderRepositoryImpl
import com.example.ecommerceapp.data.repository.ProductRepository
import com.example.ecommerceapp.data.repository.ProductRepositoryImpl
import com.example.ecommerceapp.data.repository.WishListRepository
import com.example.ecommerceapp.data.repository.WishListRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {


    @Binds
    @Singleton
    abstract fun bindProductRepository(productRepositoryImpl: ProductRepositoryImpl): ProductRepository

    @Binds
    @Singleton
    abstract fun bindCartRepository(cartRepositoryImpl: CartRepositoryImpl): CartRepository

    @Binds
    @Singleton
    abstract fun bindOrderRepository(orderRepositoryImpl: OrderRepositoryImpl): OrderRepository

    @Binds
    @Singleton
    abstract fun bindWishListRepository(wishListRepositoryImpl: WishListRepositoryImpl): WishListRepository
}
package com.example.ecommerceapp.module

import android.app.Application
import android.content.Context
import androidx.room.Room
import com.example.ecommerceapp.data.local.dao.CartDao
import com.example.ecommerceapp.data.local.dao.OrderDao
import com.example.ecommerceapp.data.local.dao.ProductDao
import com.example.ecommerceapp.data.local.dao.WishListDao
import com.example.ecommerceapp.data.local.database.ShopDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {


    @Singleton
    @Provides
    fun provideDatabase(@ApplicationContext context: Context): ShopDatabase {
        return Room.databaseBuilder(context, ShopDatabase::class.java, "shop_database")
            .fallbackToDestructiveMigration()
            .build()
    }

    @Singleton
    @Provides
    fun provideCartDao(database: ShopDatabase): CartDao {
        return database.cartDao
    }

    @Singleton
    @Provides
    fun provideOrderDao(database: ShopDatabase): OrderDao {
        return database.orderDao
    }

    @Singleton
    @Provides
    fun provideProductDao(database: ShopDatabase): ProductDao {
        return database.productDao
    }

    @Singleton
    @Provides
    fun provideWishListDao(database: ShopDatabase): WishListDao {
        return database.wishListDao
    }
}
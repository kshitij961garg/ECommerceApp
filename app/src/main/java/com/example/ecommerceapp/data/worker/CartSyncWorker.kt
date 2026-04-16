package com.example.ecommerceapp.data.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.ecommerceapp.data.local.dao.CartDao
import com.example.ecommerceapp.data.local.preferences.SharedPreferencesManager
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class CartSyncWorker @AssistedInject constructor(
    @Assisted private val context: Context,
    @Assisted private val workerParameters: WorkerParameters,
    private val sharedPreferencesManager: SharedPreferencesManager,
    private val cartDao: CartDao
) : CoroutineWorker(context, workerParameters) {
    override suspend fun doWork(): Result {
        return try {
            val cartCount = cartDao.getCartItemCount()
            sharedPreferencesManager.saveCartCount(cartCount)
            sharedPreferencesManager.setLastCartUpdateTime(System.currentTimeMillis())
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }

}
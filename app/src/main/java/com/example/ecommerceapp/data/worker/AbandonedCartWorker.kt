package com.example.ecommerceapp.data.worker

import android.Manifest
import android.content.Context
import androidx.annotation.RequiresPermission
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.ecommerceapp.data.local.dao.CartDao
import com.example.ecommerceapp.data.local.preferences.SharedPreferencesManager
import com.example.ecommerceapp.notification.NotificationHelper
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject


@HiltWorker
class AbandonedCartWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val notificationHelper: NotificationHelper,
    private val cartDao: CartDao,
    private val preferencesManager: SharedPreferencesManager
) : CoroutineWorker(context, params) {
    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    override suspend fun doWork(): Result {
        return try {
            if (!preferencesManager.getNotificationsEnabled()) {
                return Result.success()
            }
            val lastUpdateTime = preferencesManager.getLastCartUpdateTime()
            val oneHourBefore = System.currentTimeMillis() - (60 * 60 * 1000)
            val itemCount = cartDao.getCartItemCount()

            if (itemCount > 0 && lastUpdateTime < oneHourBefore) {
                notificationHelper.showAbandonedCartNotification(itemCount)
            }
            Result.success()

        } catch (e: Exception) {
            Result.failure()
        }
    }

}
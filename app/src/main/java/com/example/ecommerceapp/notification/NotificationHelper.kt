package com.example.ecommerceapp.notification

import android.Manifest
import android.R
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class NotificationHelper @Inject constructor(
    @ApplicationContext private val context: Context
) {

    companion object {
        const val CHANNEL_ID = "shop_channel"
        const val NOTIFICATION_ID_ORDER = 1001
        const val NOTIFICATION_ID_CART = 1002
    }

    private fun createNotificationChannel() {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            val notificationChannel = NotificationChannel(
                CHANNEL_ID,
                "Shop Notifications",
                NotificationManager.IMPORTANCE_DEFAULT
            )
            val manager = context.getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(notificationChannel)
        }
    }


    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    fun showOrderPlacedNotification(orderId: Int, amount: Double) {
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setContentTitle("Order Placed Successfully!")
            .setContentText("Order $orderId - Total: $amount")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()

        NotificationManagerCompat.from(context)
            .notify(NOTIFICATION_ID_ORDER, notification)
    }

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    fun showAbandonedCartNotification(itemCount: Int) {

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setContentTitle("Complete your purchase")
            .setContentText("You have ${itemCount} items in your cart")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()

        NotificationManagerCompat.from(context)
            .notify(NOTIFICATION_ID_CART, notification)
    }
}
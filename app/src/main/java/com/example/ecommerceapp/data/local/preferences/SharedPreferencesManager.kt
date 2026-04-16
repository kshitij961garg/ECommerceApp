package com.example.ecommerceapp.data.local.preferences

import android.content.Context
import android.content.SharedPreferences
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SharedPreferencesManager @Inject constructor(
    @ApplicationContext context: Context
) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("shop_prefs", Context.MODE_PRIVATE)

    fun saveUserName(name: String) {
        prefs.edit().putString("user_name", name).apply()
    }

    fun getUserName(): String {
        return prefs.getString("user_name", "Guest") ?: "Guest"
    }

    fun saveUserEmail(email: String) {
        prefs.edit().putString("user_email", email).apply()
    }

    fun getUserEmail(): String {
        return prefs.getString("user_email", "") ?: ""
    }

    fun saveCartCount(count: Int) {
        prefs.edit().putInt("cart_count", count).apply()
    }

    fun getCartCount(): Int {
        return prefs.getInt("cart_count", 0) ?: 0
    }

    fun saveAddress(address: String) {
        prefs.edit().putString("address", address).apply()
    }

    fun getAddress(): String {
        return prefs.getString("address", "") ?: ""
    }

    fun setNotificationsEnabled(enabled: Boolean) {
        prefs.edit().putBoolean("notifications_enabled", enabled).apply()
    }

    fun getNotificationsEnabled(): Boolean {
        return prefs.getBoolean("notifications_enabled", true)
    }

    fun setLastCartUpdateTime(timestamp: Long) {
        prefs.edit().putLong("last_cart_update", timestamp).apply()
    }

    fun getLastCartUpdateTime(): Long {
        return prefs.getLong("last_cart_update", 0L)
    }

    fun clearAll() {
        prefs.edit().clear().apply()
    }
}
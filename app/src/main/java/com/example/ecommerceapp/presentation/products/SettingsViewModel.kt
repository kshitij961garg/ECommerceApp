package com.example.ecommerceapp.presentation.products

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommerceapp.data.local.preferences.SharedPreferencesManager
import com.example.ecommerceapp.data.repository.CartRepository
import com.example.ecommerceapp.data.repository.OrderRepository
import com.example.ecommerceapp.data.repository.WishListRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


data class SettingsState(
    val username: String = "",
    val userEmail: String = "",
    val notificationsEnabled: Boolean = true,
    val cartCount: Int = 0
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val cartRepository: CartRepository,
    private val orderRepository: OrderRepository,
    private val wishListRepository: WishListRepository,
    private val prefsManager: SharedPreferencesManager
) : ViewModel() {

    private val _state = MutableStateFlow<SettingsState>(SettingsState())
    //converting normal mutableStateFlow into Flow
    val state : StateFlow<SettingsState> = _state.asStateFlow()

    init{
        loadUserSettings()
    }

    fun loadUserSettings(){
        _state.value = SettingsState(
            userEmail = prefsManager.getUserEmail(),
            username = prefsManager.getUserName(),
            notificationsEnabled = prefsManager.getNotificationsEnabled(),
            cartCount = prefsManager.getCartCount()
        )
    }

    fun saveUserInfo(userName:String,userEmail:String){
        prefsManager.saveUserName(userName)
        prefsManager.saveUserEmail(userEmail)
        loadUserSettings()
    }

    fun toggleNotifications(enabled: Boolean){
        prefsManager.setNotificationsEnabled(enabled)
        _state.value = _state.value.copy(notificationsEnabled = enabled)
    }

    fun clearWishList(){
        viewModelScope.launch {
            wishListRepository.clearWishList()
        }
    }

    fun clearOrderList(){
        viewModelScope.launch {
            orderRepository.clearAllOrders()
        }
    }

    fun clearCart(){
        viewModelScope.launch {
            cartRepository.clearCart()
        }
        loadUserSettings()
    }

    fun logout(){
        viewModelScope.launch {
            cartRepository.clearCart()
            wishListRepository.clearWishList()
            orderRepository.clearAllOrders()
        }
        prefsManager.clearAll()
    }
}
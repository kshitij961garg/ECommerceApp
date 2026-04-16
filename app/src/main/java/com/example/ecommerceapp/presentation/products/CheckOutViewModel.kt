package com.example.ecommerceapp.presentation.products

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommerceapp.data.local.preferences.SharedPreferencesManager
import com.example.ecommerceapp.data.repository.CartRepository
import com.example.ecommerceapp.data.repository.OrderRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


data class CheckOutState(
    val totalAmount: Double = 0.0,
    val itemCount: Int = 0,
    val address: String = "",
    val isPlacingOrder: Boolean = false,
    val orderPlaced: Boolean = false,
    val orderId: Int? = null,
    val error: String? = null
)

@HiltViewModel
class CheckOutViewModel @Inject constructor(
    private val cartRepository: CartRepository,
    private val orderRepository: OrderRepository,
    private val prefsManager: SharedPreferencesManager
) : ViewModel() {

    private val _state = MutableStateFlow<CheckOutState>(CheckOutState())
    val state = _state.asStateFlow()

    init {
        loadCheckOutData()
    }

    private fun loadCheckOutData() {
        viewModelScope.launch {
            val totalAmount = cartRepository.getTotalAmount()
            val itemCount = cartRepository.getCartItemCount()
            val address = prefsManager.getAddress()
            _state.update {
                it.copy(
                    totalAmount = totalAmount,
                    itemCount = itemCount,
                    address = address
                )
            }
        }
    }

    fun updateAddress(address: String) {
        _state.update {
            it.copy(
                address = address
            )
        }
    }

    fun placeOrder() {
        viewModelScope.launch {
            val currentState = _state.value

            if (currentState.address.isBlank()) {
                _state.update {
                    it.copy(error = "Please enter delivery address!")
                }
                return@launch
            }

            _state.update {
                it.copy(
                    isPlacingOrder = true,
                    error = null
                )
            }

            try {

                prefsManager.saveAddress(currentState.address)
                val orderId = orderRepository.placeOrder(
                    totalAmount = currentState.totalAmount,
                    itemCount = currentState.itemCount,
                    address = currentState.address
                )

                cartRepository.clearCart()
                _state.update {
                    it.copy(
                        isPlacingOrder = false,
                        orderPlaced = true,
                        orderId = orderId.toInt()
                    )
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        isPlacingOrder = false,
                        error = e.message ?: "Failed to place order"
                    )
                }
            }
        }
    }

    fun clearError() {
        _state.update {
            it.copy(
                error = null
            )
        }
    }
}
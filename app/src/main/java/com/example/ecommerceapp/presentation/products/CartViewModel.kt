package com.example.ecommerceapp.presentation.products

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommerceapp.data.repository.CartRepository
import com.example.ecommerceapp.domain.modal.CartItem
import com.example.ecommerceapp.domain.modal.Product
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CartState(
    val items: List<CartItem> = emptyList(),
    val totalAmount: Double = 0.0,
    val isLoading: Boolean = false
)

@HiltViewModel
class CartViewModel @Inject constructor(
    private val cartRepository: CartRepository
) : ViewModel() {

    private val _state = MutableStateFlow<CartState>(CartState())
    val state = _state.asStateFlow()

    private fun loadItems() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }

            cartRepository.getAllCartItems().combine(
                flow{
                    emit(cartRepository.getTotalAmount())
                }
            ){ items, total->
                CartState(
                    items = items,
                    totalAmount = total,
                    isLoading = false
                )
            }.collect {
                _state.value = it
            }
        }

        fun incrementQuantity(product: Product) {
            viewModelScope.launch {
                cartRepository.addToCart(product, 1)
            }
        }

        fun decrementQuantity(productId: Int, currentQuantity: Int) {
            viewModelScope.launch {
                if (currentQuantity > 1) {
                    cartRepository.updateQuantity(productId, currentQuantity - 1)
                }
            }
        }

        fun removeProduct(productId: Int) {
            viewModelScope.launch {
                cartRepository.removeFromCart(productId)
            }
        }

        fun clearCart() {
            viewModelScope.launch {
                cartRepository.clearCart()
            }
        }
    }
}
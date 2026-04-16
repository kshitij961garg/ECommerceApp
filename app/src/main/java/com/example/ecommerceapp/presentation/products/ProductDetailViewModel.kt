package com.example.ecommerceapp.presentation.products

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommerceapp.data.repository.CartRepository
import com.example.ecommerceapp.data.repository.ProductRepository
import com.example.ecommerceapp.data.repository.WishListRepository
import com.example.ecommerceapp.domain.modal.Product
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


sealed class ProductDetailState {
    object Loading : ProductDetailState()
    data class Success(
        val product: Product,
        val isInWishList: Boolean,
        val isInCartList: Boolean
    ) : ProductDetailState()

    data class Error(val message: String) : ProductDetailState()
}

@HiltViewModel
class ProductDetailViewModel @Inject constructor(
    val cartRepository: CartRepository,
    val wishListRepository: WishListRepository,
    val productRepository: ProductRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow<ProductDetailState>(ProductDetailState.Loading)
    val state: StateFlow<ProductDetailState> = _state.asStateFlow()

    private val _quantity = MutableStateFlow<Int>(1)
    val quantity: StateFlow<Int> = _quantity.asStateFlow()

    private val productId: Int = checkNotNull(savedStateHandle["productId"])

    fun loadProductDetails() {
        viewModelScope.launch {
            val result = productRepository.getProductById(productId)
            _state.value = ProductDetailState.Loading
            _state.value = result.fold(
                onSuccess = { product ->
                    val isInWishList = wishListRepository.isInWishList(productId)
                    val isInCartList = cartRepository.isInCart(productId)
                    ProductDetailState.Success(product, isInWishList, isInCartList)
                },
                onFailure = {
                    ProductDetailState.Error(it.message ?: "Unknown error")
                }
            )
        }
    }

    fun incrementQuantity() {

        val currentState = _state.value
        if (currentState is ProductDetailState.Success) {
            if (_quantity.value < currentState.product.stock) {
                _quantity.value += 1
            }
        }
    }

    fun decrementQuantity() {
        if (_quantity.value > 1) {
            _quantity.value -= 1
        }
    }

    fun addToCart() {
        viewModelScope.launch {
            val currentState = _state.value
            if (currentState is ProductDetailState.Success) {
                cartRepository.addToCart(currentState.product, quantity.value)
                _state.value = currentState.copy(isInCartList = true)
            }
        }
    }

    fun toggleWishList() {
        viewModelScope.launch {
            val currentState = _state.value
            if (currentState is ProductDetailState.Success) {
                if (currentState.isInWishList) {
                    wishListRepository.removeFromWishList(currentState.product.id)
                    _state.value = currentState.copy(isInWishList = false)
                } else {
                    wishListRepository.addToWishList(currentState.product)
                    _state.value = currentState.copy(isInWishList = true)
                }
            }
        }
    }

    fun retry() {
        loadProductDetails()
    }
}
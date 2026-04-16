package com.example.ecommerceapp.presentation.products

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.ecommerceapp.data.repository.CartRepository
import com.example.ecommerceapp.data.repository.ProductRepository
import com.example.ecommerceapp.data.repository.WishListRepository
import com.example.ecommerceapp.domain.modal.Product
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductsListViewModel @Inject constructor(
    private val productRepository: ProductRepository,
    private val cartRepository: CartRepository,
    private val wishListRepository: WishListRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing = _isRefreshing.asStateFlow()

    private val _cartCount = MutableStateFlow(0)
    val cartCount = _cartCount.asStateFlow()

    val products: Flow<PagingData<Product>> = searchQuery
        .debounce(300)
        .distinctUntilChanged()
        .flatMapLatest { query ->
            if (query.isBlank()) {
                productRepository.getProducts()
            } else {
                productRepository.searchProducts(query)
            }
        }
        .cachedIn(viewModelScope)

    init {
        loadCartCount()
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun addToCart(product: Product, quantity: Int = 1) {
        viewModelScope.launch {
            cartRepository.addToCart(product, quantity)
        }
        loadCartCount()
    }

    fun toggleWishList(product: Product) {
        viewModelScope.launch {
            val isInWishList = wishListRepository.isInWishList(product.id)
            if (isInWishList) {
                wishListRepository.removeFromWishList(product.id)
            } else {
                wishListRepository.addToWishList(product)
            }
        }
    }

    private fun loadCartCount() {
        viewModelScope.launch {
            _cartCount.value = cartRepository.getCartItemCount()
        }
    }

    fun refresh() {
        _isRefreshing.value = true
        val currentQuery = _searchQuery.value
        //retriggering the searchQuery so that api call is being made again to fetch fresh data from api instead of cached data
        _searchQuery.value = ""
        _searchQuery.value = currentQuery
        _isRefreshing.value = false
    }
}
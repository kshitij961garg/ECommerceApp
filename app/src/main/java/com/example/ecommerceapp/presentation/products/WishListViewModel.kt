package com.example.ecommerceapp.presentation.products

import com.example.ecommerceapp.data.repository.CartRepository
import com.example.ecommerceapp.data.repository.WishListRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommerceapp.domain.modal.Product
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class WishListViewModel @Inject constructor(
    private val cartRepository: CartRepository,
    private val wishListRepository: WishListRepository
)  : ViewModel(){

    val wishListItems = wishListRepository.getAllWishListItems()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    fun removeFromWishList(productId:Int){
        viewModelScope.launch{
            wishListRepository.removeFromWishList(productId)
        }
    }

    fun moveToCart(product : Product){
        viewModelScope.launch {
            cartRepository.addToCart(product,1)
            wishListRepository.removeFromWishList(product.id)
        }
    }

    fun clearWishList(){
        viewModelScope.launch {
            wishListRepository.clearWishList()
        }
    }
}
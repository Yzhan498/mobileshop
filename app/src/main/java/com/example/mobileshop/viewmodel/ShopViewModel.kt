package com.example.mobileshop.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.mobileshop.R
import com.example.mobileshop.data.CartItem
import com.example.mobileshop.data.Product

class ShopViewModel : ViewModel() {

    // Sample product list
    val products = listOf(
        Product(
            id = 1,
            name = "Wireless Headphones",
            description = "Premium noise-cancelling headphones",
            price = 149.99,
            imageRes = android.R.drawable.ic_menu_gallery,
            category = "Electronics"
        ),
        Product(
            id = 2,
            name = "Smart Watch",
            description = "Fitness tracker with heart rate monitor",
            price = 299.99,
            imageRes = android.R.drawable.ic_menu_call,
            category = "Electronics"
        ),
        Product(
            id = 3,
            name = "Running Shoes",
            description = "Lightweight athletic shoes",
            price = 89.99,
            imageRes = android.R.drawable.ic_menu_save,
            category = "Sports"
        ),
        /*Product(
            id = 4,
            name = "Backpack",
            description = "Water-resistant laptop backpack",
            price = 59.99,
            imageRes = android.R.drawable.ic_menu_directions,
            category = "Accessories"
        ),
        Product(
            id = 5,
            name = "Coffee Maker",
            description = "Programmable 12-cup coffee maker",
            price = 79.99,
            imageRes = android.R.drawable.ic_menu_preferences,
            category = "Home"
        ),
        Product(
            id = 6,
            name = "Bluetooth Speaker",
            description = "Portable waterproof speaker",
            price = 49.99,
            imageRes = android.R.drawable.ic_lock_silent_mode_off,
            category = "Electronics"
        ),
        Product(
            id = 7,
            name = "Yoga Mat",
            description = "Non-slip exercise mat",
            price = 29.99,
            imageRes = android.R.drawable.ic_menu_edit,
            category = "Sports"
        ),
        Product(
            id = 8,
            name = "Sunglasses",
            description = "UV protection polarized lenses",
            price = 119.99,
            imageRes = android.R.drawable.ic_menu_view,
            category = "Accessories"
        )*/
    )

    // Shopping cart
    private val _cartItems = mutableStateListOf<CartItem>()
    val cartItems: List<CartItem> = _cartItems

    // Cart total
    val cartTotal = mutableStateOf(0.0)

    // Cart item count
    val cartItemCount = mutableStateOf(0)

    fun addToCart(product: Product) {
        val existingItem = _cartItems.find { it.product.id == product.id }
        if (existingItem != null) {
            existingItem.quantity++
            // Force recomposition
            val index = _cartItems.indexOf(existingItem)
            _cartItems[index] = existingItem.copy(quantity = existingItem.quantity)
        } else {
            _cartItems.add(CartItem(product, 1))
        }
        updateCartTotal()
    }

    fun removeFromCart(product: Product) {
        val existingItem = _cartItems.find { it.product.id == product.id }
        if (existingItem != null) {
            if (existingItem.quantity > 1) {
                existingItem.quantity--
                val index = _cartItems.indexOf(existingItem)
                _cartItems[index] = existingItem.copy(quantity = existingItem.quantity)
            } else {
                _cartItems.remove(existingItem)
            }
        }
        updateCartTotal()
    }

    fun clearCart() {
        _cartItems.clear()
        updateCartTotal()
    }

    private fun updateCartTotal() {
        cartTotal.value = _cartItems.sumOf { it.product.price * it.quantity }
        cartItemCount.value = _cartItems.sumOf { it.quantity }
    }

    fun getQuantityInCart(productId: Int): Int {
        return _cartItems.find { it.product.id == productId }?.quantity ?: 0
    }
}

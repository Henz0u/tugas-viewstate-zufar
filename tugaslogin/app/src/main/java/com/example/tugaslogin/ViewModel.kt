package com.example.tugaslogin

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow

data class LoginState(
    val username: String = "",
    //val password: String = "",
    val isLoggedIn: Boolean = false
)

data class Item(
    val name: String,
    val quantity: Int
)

data class ItemState(
    val name: String = "",
    val quantity: String = ""
)

class LoginViewModel : ViewModel() {
    var loginState by mutableStateOf(LoginState())
    var itemState by mutableStateOf(ItemState())
    var items by mutableStateOf<List<Item>>(emptyList())
    private val _currentUser = MutableStateFlow<String?>(null)
    fun updateUsername(newUsername: String) {
        loginState = loginState.copy(username = newUsername)
    }

//    fun updatePassword(newPassword: String) {
//        loginState = loginState.copy(password = newPassword)
//    }

    fun login() {
        _currentUser.value = loginState.username
        loginState = loginState.copy(isLoggedIn = true)
    }

    fun addItem(name: String, quantity: Int) {
        val newItem = Item(name = name, quantity = quantity)
        items = items + newItem
        itemState = ItemState()
    }

    fun updateItemName(newName: String) {
        itemState = itemState.copy(name = newName)
    }

    fun updateItemQuantity(newQuantity: String) {
        itemState = itemState.copy(quantity = newQuantity)
    }
}

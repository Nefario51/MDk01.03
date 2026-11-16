package com.example.pr1.ui.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pr1.data.AuthRequest
import com.example.pr1.data.RegisterRequest
import com.example.pr1.services.RetrofitClient
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    fun fetchProductsWithAuth() {
        viewModelScope.launch {
            val email = "AlExPoshta@mail.com"
            val password = "AlExPor01"

            try {
                // 1. Пробуем зарегистрировать пользователя (если уже есть — просто пойдём дальше)
                try {
                    RetrofitClient.localProApi.registerUser(
                        RegisterRequest(
                            firstName = "Andropov",
                            lastName = "Alex",
                            email = email,
                            password = password,
                            passwordConfirm = password
                        )
                    )
                    Log.d("ProductViewModel", "Пользователь зарегистрирован")
                } catch (e: Exception) {
                    Log.d("ProductViewModel", "Регистрация пропущена (возможно, пользователь уже существует)")
                }

                // 2. Авторизуемся и получаем токен
                val authResponse = RetrofitClient.localProApi.authUser(
                    AuthRequest(identity = email, password = password)
                )
                val token = authResponse.token
                Log.d("ProductViewModel", "Токен получен: $token")

                // 3. Получаем список товаров с передачей токена
                val response = RetrofitClient.localProApi.getProducts(token = token)
                Log.d("ProductViewModel", "Всего товаров: ${response.totalItems}, на странице: ${response.items.size}")

                response.items.forEach { product ->
                    Log.d(
                        "ProductViewModel",
                        "ID: ${product.id} | Название: ${product.title} | Цена: ${product.price} | Создан: ${product.created}"
                    )
                }
            } catch (e: Exception) {
                Log.e("ProductViewModel", "Ошибка: ${e.message}", e)
            }
        }
    }
}

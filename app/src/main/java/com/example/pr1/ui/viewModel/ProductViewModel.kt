package com.example.pr1.ui.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pr1.data.Product
import com.example.pr1.services.RetrofitClient
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {
    fun addNewProduct() {
        viewModelScope.launch {
            try {
                val targetProduct = Product(
                    title = "Беспроводные наушники SoundWave Pro",
                    description = "Наушники с активным шумоподавлением, влагозащитой IPX4 и автономностью до 30 часов работы вместе с кейсом",
                    category = "Аудиотехника",
                    tags = listOf("Наушники", "bluetooth", "шумоподавление", "беспроводные наушники", "гаджеты")
                )

                Log.d("UserViewModel", "Отправка запроса на добавление товара...")
                val responseProduct = RetrofitClient.proApi.addProduct(targetProduct)

                Log.d("ProductViewModel", " Товар успешно добавлен!")
                Log.d("ProductViewModel", "ID товара: ${responseProduct.id}")
                Log.d("ProductViewModel", "Название: ${responseProduct.title}")
                Log.d("ProductViewModel", "Описание: ${responseProduct.description}")
                Log.d("ProductViewModel", "Категория: ${responseProduct.category}")
                Log.d("ProductViewModel", "Тэги: ${responseProduct.tags}")

            } catch (e: Exception) {
                Log.e("UserViewModel", "Ошибка при добавлении товара: ${e.message}")
            }
        }
    }
}
package com.example.pr1.ui.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pr1.data.ProductRecord
import com.example.pr1.services.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    private val _products = MutableStateFlow<List<ProductRecord>>(emptyList())
    val products: StateFlow<List<ProductRecord>> = _products.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun fetchProducts(token: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = RetrofitClient.localProApi.getProducts(token = token)
                _products.value = response.items
                Log.d("ProductViewModel", "Загружено товаров: ${response.items.size}")
            } catch (e: Exception) {
                Log.e("ProductViewModel", "Ошибка при загрузке товаров: ${e.message}", e)
            } finally {
                _isLoading.value = false
            }
        }
    }
}

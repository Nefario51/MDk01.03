package com.example.pr1.ui.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pr1.data.Product
import com.example.pr1.services.RetrofitClient
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {

    fun fetchUsers() {
        viewModelScope.launch {
            try {
                val usersResponse = RetrofitClient.userApi.getAllUsers()
                for (user in usersResponse.users) {
                    Log.d(
                        "UserViewModel",
                        "Имя - ${user.firstName} ${user.lastName}  " +
                                "Email - ${user.email}  " +
                                "Дата рождения - ${user.birthDate}"
                    )
                }
            } catch (e: Exception) {
                Log.e("UserViewModel", "Ошибка Users: ${e.message}")
            }
        }
    }


}

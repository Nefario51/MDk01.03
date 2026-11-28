package com.example.pr1.ui.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pr1.data.AuthRequest
import com.example.pr1.data.RegisterRequest
import com.example.pr1.data.User
import com.example.pr1.services.RetrofitClient
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {

    fun authenticateLocalUser(
        email: String = "AlExPoshta@mail.com",
        password: String = "AlExPor01",
        onTokenReceived: (String) -> Unit
    ) {
        viewModelScope.launch {
            try {


                val authResponse = RetrofitClient.localUserApi.authUser(
                    AuthRequest(identity = email, password = password)
                )

                onTokenReceived(authResponse.token)
            } catch (e: Exception) {
                Log.e("UserViewModel", "Ошибка авторизации: ${e.message}", e)
            }
        }
    }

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

    fun deleteUser(id: Int) {
        viewModelScope.launch {
            try {
                val deletedUser: User = RetrofitClient.userApi.deleteUserBuId(id)
                Log.d("API_DELETE_SUCCESS", "Пользователь успешно удален!")
                Log.d("API_DELETE_SUCCESS", "ID: ${deletedUser.id}")
                Log.d("API_DELETE_SUCCESS", "Имя: ${deletedUser.firstName} ${deletedUser.lastName}")
                Log.d("API_DELETE_SUCCESS", "Пользователь удалён: ${deletedUser.isDeleted}")
                Log.d("API_DELETE_SUCCESS", "Дата удаления: ${deletedUser.deletedOn}")
            } catch (e: Exception) {
                Log.e("API_DELETE_ERROR", "Ошибка: ${e.message}", e)
            }
        }
    }
}

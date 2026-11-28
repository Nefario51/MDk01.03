package com.example.pr1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.lifecycle.ViewModelProvider
import com.example.pr1.ui.screen.ProductsListScreen
import com.example.pr1.ui.viewModel.ProductViewModel
import com.example.pr1.ui.viewModel.UserViewModel


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val userViewModel = ViewModelProvider(this)[UserViewModel::class.java]
        val productViewModel = ViewModelProvider(this)[ProductViewModel::class.java]

        userViewModel.authenticateLocalUser { token ->
            productViewModel.fetchProducts(token)
        }

        setContent {
            MaterialTheme {
                ProductsListScreen(productViewModel)
            }
        }
    }
}




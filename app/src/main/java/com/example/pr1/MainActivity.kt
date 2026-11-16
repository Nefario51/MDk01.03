package com.example.pr1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.pr1.services.RecipeViewModel
import com.example.pr1.ui.viewModel.ProductViewModel
import com.example.pr1.ui.viewModel.UserViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val userViewModel = ViewModelProvider(this)[UserViewModel::class.java]
        val productViewModel = ViewModelProvider(this)[ProductViewModel::class.java]
        val recipeViewModel = ViewModelProvider(this)[RecipeViewModel::class.java]

        productViewModel.fetchProductsWithAuth()

    }
}

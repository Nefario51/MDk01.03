package com.example.pr1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import com.example.pr1.services.RecipeViewModel
import com.example.pr1.ui.viewModel.ProductViewModel
import com.example.pr1.ui.viewModel.UserViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val userViewModel = androidx.lifecycle.ViewModelProvider(this)[UserViewModel::class.java]
        val productViewModel = androidx.lifecycle.ViewModelProvider(this)[ProductViewModel::class.java]
        val recipeViewModel = androidx.lifecycle.ViewModelProvider(this)[RecipeViewModel::class.java]
        recipeViewModel.updateRecipeWorkflow()

//        userViewModel.fetchUsers()
//
//        productViewModel.addNewProduct()
    }
}

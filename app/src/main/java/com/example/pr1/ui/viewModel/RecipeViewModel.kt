package com.example.pr1.services

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pr1.data.Recipe
import kotlinx.coroutines.launch

class RecipeViewModel : ViewModel() {

    fun updateRecipeWorkflow() {
        viewModelScope.launch {
            val recipeId = 37
            val logTag = "RecipeWorkflow"

            try {
                Log.d(logTag, ">>> ЗАПРОС: Получение рецепта ДО изменения...")
                val beforeRecipe = RetrofitClient.recipeApi.getRecipeById(recipeId)

                Log.d(logTag, "=== РЕЦЕПТ ДО РЕДАКТИРОВАНИЯ ===")
                Log.d(logTag, "ID: ${beforeRecipe.id}")
                Log.d(logTag, "Название: ${beforeRecipe.name}")
                Log.d(logTag, "Сложность: ${beforeRecipe.difficulty}")
                Log.d(logTag, "Калории: ${beforeRecipe.caloriesPerServing} ккал")
                Log.d(logTag, "Ингредиенты: ${beforeRecipe.ingredients.joinToString(", ")}")

                val updatedData = beforeRecipe.copy(
                    name = "Запеченный лосось в лимонно-горчичном маринаде",
                    ingredients = listOf(
                        "Стейк или филе лосося", "лимонный сок", "горчица дижонская",
                        "оливковое масло", "мед", "чеснок", "соль", "свежемолотый черный перец"
                    ),
                    difficulty = "Легкая",
                    caloriesPerServing = 420
                )

                Log.d(logTag, ">>> ЗАПРОС: Отправка изменений (PUT)...")
                val afterRecipe = RetrofitClient.recipeApi.updateRecipe(recipeId, updatedData)

                Log.d(logTag, "=== РЕЦЕПТ ПОСЛЕ РЕДАКТИРОВАНИЯ ===")
                Log.d(logTag, "ID: ${afterRecipe.id}")
                Log.d(logTag, "Название: ${afterRecipe.name}")
                Log.d(logTag, "Сложность: ${afterRecipe.difficulty}")
                Log.d(logTag, "Калории: ${afterRecipe.caloriesPerServing} ккал")
                Log.d(logTag, "Ингредиенты: ${afterRecipe.ingredients.joinToString(", ")}")

            } catch (e: Exception) {
                Log.e(logTag, "Ошибка при редактировании рецепта: ${e.message}")
            }
        }
    }
}

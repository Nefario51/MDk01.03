package com.example.pr1.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.pr1.ui.component.ProductCardItem
import com.example.pr1.ui.viewModel.ProductViewModel

@Composable
fun ProductsListScreen(viewModel: ProductViewModel) {
    val products by viewModel.products.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    Scaffold(
        containerColor = Color(0xFFFFFFFF) // Чисто белый фон экрана Review (#FFFFFF)
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues) // Автоматический учет высоты статус-бара
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = Color(0xFF242424)
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    // Точные отступы из Figma: 20dp от статус-бара сверху, 20dp слева и справа
                    contentPadding = PaddingValues(
                        start = 20.dp,
                        end = 20.dp,
                        top = 20.dp,
                        bottom = 20.dp
                    ),
                    // Точный интервал между карточками из Figma: 20dp
                    verticalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    items(products) { product ->
                        ProductCardItem(product = product)
                    }
                }
            }
        }
    }
}
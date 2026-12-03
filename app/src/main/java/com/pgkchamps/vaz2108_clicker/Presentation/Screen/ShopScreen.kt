package com.pgkchamps.vaz2108_clicker.Presentation.Screen

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.pgkchamps.vaz2108_clicker.Data.GameState

@Composable
fun ShopScreen() {
    // Системная кнопка "Назад" на телефоне вернет в кликер
    BackHandler {
        GameState.isShopOpened = false
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Верхняя панель с кнопкой "Назад" и заголовком
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(onClick = { GameState.isShopOpened = false }) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Назад"
                )
            }
            Title(text = "Магазин тюнинга")
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Список всех модификаций
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(GameState.modifications) { mod ->
                ModCard(mod = mod)
            }

            item {
                Spacer(modifier = Modifier.height(26.dp))
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Button(
                        onClick = { GameState.resetProgress() },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF281111), // тёмно-красный цвет для сброса
                            contentColor = Color.White
                        )
                    ) {
                        Text(text = "Сброс")
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }

    }
}

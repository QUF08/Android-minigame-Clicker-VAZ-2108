package com.pgkchamps.vaz2108_clicker.Presentation.Screen

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.pgkchamps.vaz2108_clicker.Data.GameState
import com.pgkchamps.vaz2108_clicker.Data.Modification

@Composable
fun DetailScreen(mod: Modification) {
    BackHandler {
        GameState.modificationOpened = null
    }
    val isEquipped = GameState.currentCarImage == mod.imageRes
    val canAfford = GameState.isAdmin || GameState.balance >= mod.price


    Column(modifier = Modifier.fillMaxSize()) {
        // Шапка со стрелкой назад
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { GameState.modificationOpened = null }) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Назад"
                )
            }
            Title(text = "Детали тюнинга")
        }

        // Картинка машины на всю ширину экрана сразу под стрелкой
        Image(
            painter = painterResource(id = mod.imageRes),
            contentDescription = mod.name,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp) // добавит аккуратный воздух по бокам, чтобы бамперы не упирались в края экрана
                .height(210.dp)
        )

        // Нижняя часть с описанием и кнопкой (с отступами по краям)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Title(text = mod.name)
            Spacer(modifier = Modifier.height(8.dp))
//            Text(
//                text = "Бонус: +${mod.bonus} к клику",
//                style = MaterialTheme.typography.titleMedium
//            )
            Text(
                text = "Цена: ${mod.price} кликов",
                style = MaterialTheme.typography.bodyLarge
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = mod.description,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.weight(1f))

            val buttonText = when {
                isEquipped -> "Установлено"
                mod.isBought -> "Установить"
                canAfford -> "Купить за ${mod.price}"
                else -> "Не хватает тапов (${GameState.balance}/${mod.price})"
            }

            Button(
                onClick = { GameState.SelectMyModif(mod) },
                enabled = (mod.isBought && !isEquipped) || (!mod.isBought && canAfford),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = buttonText)
            }
        }
    }
}

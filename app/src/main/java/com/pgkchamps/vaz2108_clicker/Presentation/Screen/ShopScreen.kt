package com.pgkchamps.vaz2108_clicker.Presentation.Screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.pgkchamps.vaz2108_clicker.Data.GameState
import com.pgkchamps.vaz2108_clicker.Data.strings
import com.pgkchamps.vaz2108_clicker.Presentation.ui.theme.AppTheme

@Composable
fun ShopScreen() {
    val s = strings

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Title(text = s.shopTitle)
            Spacer(modifier = Modifier.weight(1f))
            BalanceBadge()
        }

        Spacer(modifier = Modifier.height(12.dp))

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
                            containerColor = AppTheme.colors.dangerContainer,
                            contentColor = AppTheme.colors.dangerContent
                        )
                    ) {
                        Text(text = s.resetBtn)
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}
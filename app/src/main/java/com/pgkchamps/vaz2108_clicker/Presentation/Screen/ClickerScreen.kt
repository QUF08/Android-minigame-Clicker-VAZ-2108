package com.pgkchamps.vaz2108_clicker.Presentation.Screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.pgkchamps.vaz2108_clicker.Data.GameState
import com.pgkchamps.vaz2108_clicker.Data.SignUp

@Composable
fun Clicker() {
    var showAuthSheet by remember {mutableStateOf(false)}

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                val balanceText = if (GameState.isAdmin) "∞" else "${GameState.balance}"
                Text(
                    text = "Баланс: $balanceText",
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = "+ ${GameState.clickPower} клик",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            Spacer(modifier = Modifier.weight(1f))

            if (SignUp.currentUser == null) {
                Button(onClick = { showAuthSheet = true }) {
                    Text(text = "Вход")
                }
            } else {
                Button(onClick = {SignUp.logout()}) {
                    Text(text = "${SignUp.currentUser} (Выйти)")
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Image(
            painter = painterResource(id = GameState.currentCarImage),
            contentDescription = "ВАЗ 2108",
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth(0.85f)
                .height(180.dp)
                .clickable { GameState.onTap() }
        )


        Spacer(modifier = Modifier.weight(1f))

        AppButton(
            text = "Магазин тюнинга",
            action = { GameState.isShopOpened = true }
        )

        Spacer(modifier = Modifier.height(16.dp))
    }

    if (showAuthSheet) {
        SignUpSheet(onClose = { showAuthSheet = false })
    }
}



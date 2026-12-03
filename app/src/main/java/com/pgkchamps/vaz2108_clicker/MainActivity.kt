package com.pgkchamps.vaz2108_clicker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.pgkchamps.vaz2108_clicker.Data.GameState
import com.pgkchamps.vaz2108_clicker.Data.SignUp
import com.pgkchamps.vaz2108_clicker.Presentation.Screen.Clicker
import com.pgkchamps.vaz2108_clicker.Presentation.Screen.DetailScreen
import com.pgkchamps.vaz2108_clicker.Presentation.Screen.ShopScreen
import com.pgkchamps.vaz2108_clicker.Presentation.ui.theme.Vaz2108_ClickerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        SignUp.initStorage(this)
        GameState.initStorage(this)
        enableEdgeToEdge()
        setContent {
            Vaz2108_ClickerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(Modifier.padding(innerPadding)) {
                        when {
                            GameState.modificationOpened != null -> DetailScreen(mod = GameState.modificationOpened!!)
                            GameState.isShopOpened -> ShopScreen()
                            else -> Clicker()
                        }

                        if (GameState.showWinDialog) {
                            Dialog(
                                onDismissRequest = { GameState.showWinDialog = false },
                                properties = DialogProperties(usePlatformDefaultWidth = false)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(16.dp),
                                    color = Color(0xFF23252A),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 12.dp)
                                ) {
                                    Column(
                                        modifier = Modifier.padding(20.dp)
                                    ) {
                                        Text(
                                            text = "Достижение открыто! 🏆",
                                            style = MaterialTheme.typography.titleLarge,
                                            color = Color.White
                                        )
                                        Spacer(modifier = Modifier.height(12.dp))
                                        Text(
                                            text = "Поздравляем, вы прошли игру!",
                                            style = MaterialTheme.typography.bodyLarge,
                                            color = Color(0xFFB0B3B8)
                                        )
                                        Spacer(modifier = Modifier.height(20.dp))
                                        Button(
                                            onClick = {
                                                GameState.showWinDialog = false
                                                GameState.modificationOpened = null
                                                GameState.isShopOpened = false
                                            },
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Text(text = "Круто!")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

package com.pgkchamps.vaz2108_clicker

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.pgkchamps.vaz2108_clicker.Data.*
import com.pgkchamps.vaz2108_clicker.Presentation.Screen.*
import com.pgkchamps.vaz2108_clicker.Presentation.ui.theme.AppTheme
import com.pgkchamps.vaz2108_clicker.Presentation.ui.theme.Vaz2108_ClickerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppSettings.initStorage(context = this)
        SignUp.initStorage(context = this)
        GameState.initStorage(context = this)
        enableEdgeToEdge()

        setContent {
            val currentStrings = if (AppSettings.language == AppLanguage.RU) RuStrings else EnStrings

            CompositionLocalProvider(LocalStrings provides currentStrings) {
                Vaz2108_ClickerTheme(darkTheme = AppSettings.isDarkTheme) {
                    MainAppContent()
                }
            }
        }
    }
}

@Composable
private fun MainAppContent() {
    val s = strings
    val context = LocalContext.current
    var showExitDialog by remember { mutableStateOf(false) }

    if (GameState.modificationOpened == null) {
        if (GameState.currentTab != AppTab.Clicker) {
            BackHandler {
                GameState.currentTab = AppTab.Clicker
            }
        } else {
            BackHandler {
                showExitDialog = true
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            bottomBar = {
                if (GameState.modificationOpened == null) {
                    BottomNavBar(
                        currentTab = GameState.currentTab,
                        onSelectTab = { GameState.currentTab = it }
                    )
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (GameState.modificationOpened != null) {
                    DetailScreen(mod = GameState.modificationOpened!!)
                } else {
                    when (GameState.currentTab) {
                        AppTab.Settings -> SettingsScreen()
                        AppTab.Achievements -> AchievementsScreen()
                        AppTab.Clicker -> Clicker()
                        AppTab.Shop -> ShopScreen()
                        AppTab.Account -> AccountScreen()
                    }
                }
            }
        }

        GameState.bannerQueue.firstOrNull()?.let { ach ->
            AchievementBanner(
                achievement = ach,
                onClick = { GameState.openUnlockedAchievements(ach) },
                onDismiss = { GameState.dismissBanner(ach) },
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 10.dp)
            )
        }

        if (showExitDialog) {
            Dialog(onDismissRequest = { showExitDialog = false }) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = AppTheme.colors.cardContainer,
                    tonalElevation = 8.dp
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp)
                    ) {
                        Text(
                            text = s.exitDialogTitle,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            OutlinedButton(
                                onClick = { showExitDialog = false },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(text = s.cancelBtn)
                            }
                            Button(
                                onClick = {
                                    showExitDialog = false
                                    (context as? Activity)?.finish()
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = AppTheme.colors.dangerContainer,
                                    contentColor = AppTheme.colors.dangerContent
                                ),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(text = s.exitBtn)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BottomNavBar(
    currentTab: AppTab,
    onSelectTab: (AppTab) -> Unit
) {
    val s = strings

    val items = listOf(
        Triple(AppTab.Settings, Icons.Default.Settings, s.navSettings),
        Triple(AppTab.Achievements, Icons.Default.Star, s.navAchievements),
        Triple(AppTab.Clicker, Icons.Default.Home, s.navHome),
        Triple(AppTab.Shop, Icons.Default.Build, s.navShop),
        Triple(AppTab.Account, Icons.Default.Person, s.navAccount)
    )

    NavigationBar(containerColor = AppTheme.colors.navBarContainer) {
        items.forEach { (tab, icon, label) ->
            NavigationBarItem(
                selected = currentTab == tab,
                onClick = { onSelectTab(tab) },
                icon = {
                    Icon(
                        imageVector = icon,
                        contentDescription = label
                    )
                },
                label = {
                    Text(
                        text = label,
                        fontSize = 10.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            )
        }
    }
}
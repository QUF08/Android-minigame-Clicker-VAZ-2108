package com.pgkchamps.vaz2108_clicker.Presentation.Screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.pgkchamps.vaz2108_clicker.Data.AppLanguage
import com.pgkchamps.vaz2108_clicker.Data.AppSettings
import com.pgkchamps.vaz2108_clicker.Data.strings
import com.pgkchamps.vaz2108_clicker.Presentation.ui.theme.AppTheme

@Composable
fun SettingsScreen() {
    val s = strings
    val context = LocalContext.current
    val versionName = remember {
        runCatching {
            context.packageManager.getPackageInfo(context.packageName, 0).versionName ?: "1.0"
        }.getOrDefault("1.0")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Title(text = s.settingsTitle)

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = s.appearanceSection,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Карточка настроек темы и языка
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = AppTheme.colors.cardContainer),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = s.themeLabel,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    FilterChip(
                        selected = AppSettings.isDarkTheme,
                        onClick = { AppSettings.setTheme(true) },
                        label = { Text(s.darkThemeName) }
                    )
                    FilterChip(
                        selected = !AppSettings.isDarkTheme,
                        onClick = { AppSettings.setTheme(false) },
                        label = { Text(s.lightThemeName) }
                    )
                }

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 14.dp),
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f)
                )

                Text(
                    text = s.languageLabel,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    FilterChip(
                        selected = AppSettings.language == AppLanguage.RU,
                        onClick = { AppSettings.setLanguage(AppLanguage.RU) },
                        label = { Text("Русский") }
                    )
                    FilterChip(
                        selected = AppSettings.language == AppLanguage.EN,
                        onClick = { AppSettings.setLanguage(AppLanguage.EN) },
                        label = { Text("English") }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = s.infoSection,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = AppTheme.colors.cardContainer),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = s.localDataNotice,
                style = MaterialTheme.typography.bodyMedium,
                color = AppTheme.colors.secondaryText,
                modifier = Modifier.padding(16.dp)
            )
        }

        Spacer(modifier = Modifier.weight(1f))
        Spacer(modifier = Modifier.height(24.dp))

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = s.appVersionLabel(versionName),
                style = MaterialTheme.typography.bodySmall,
                color = AppTheme.colors.secondaryText
            )
        }
    }
}
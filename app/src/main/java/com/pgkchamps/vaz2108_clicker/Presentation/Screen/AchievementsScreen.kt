package com.pgkchamps.vaz2108_clicker.Presentation.Screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.pgkchamps.vaz2108_clicker.Data.*
import com.pgkchamps.vaz2108_clicker.Presentation.ui.theme.AppTheme

@Composable
fun AchievementsScreen() {
    val s = strings
    val selectedFilter = GameState.achievementFilter

    val filteredList = GameState.achievements.filter { ach ->
        when (selectedFilter) {
            AchievementFilter.UNLOCKED -> ach.isUnlocked
            AchievementFilter.AVAILABLE -> !ach.isUnlocked
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Title(text = s.achievementsTitle)

        Spacer(modifier = Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            FilterChip(
                selected = selectedFilter == AchievementFilter.UNLOCKED,
                onClick = { GameState.achievementFilter = AchievementFilter.UNLOCKED },
                label = { Text(s.filterUnlocked) }
            )
            FilterChip(
                selected = selectedFilter == AchievementFilter.AVAILABLE,
                onClick = { GameState.achievementFilter = AchievementFilter.AVAILABLE },
                label = { Text(s.filterAvailable) }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (filteredList.isEmpty()) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxSize()
            ) {
                Text(
                    text = if (selectedFilter == AchievementFilter.UNLOCKED) {
                        s.emptyUnlockedAchievements
                    } else {
                        s.emptyAvailableAchievements
                    },
                    style = MaterialTheme.typography.bodyLarge,
                    color = AppTheme.colors.secondaryText
                )
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filteredList, key = { it.id.name }) { achievement ->
                    AchievementCard(achievement = achievement)
                }
            }
        }
    }
}

@Composable
private fun AchievementCard(achievement: Achievement) {
    val s = strings
    val lang = AppSettings.language
    val unlocked = achievement.isUnlocked

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = AppTheme.colors.cardContainer),
        modifier = Modifier
            .fillMaxWidth()
            .alpha(if (unlocked) 1f else 0.78f)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(52.dp)
                    .background(
                        color = if (unlocked) {
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)
                        } else {
                            MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f)
                        },
                        shape = CircleShape
                    )
            ) {
                Icon(
                    imageVector = if (unlocked) Icons.Default.Star else Icons.Default.Lock,
                    contentDescription = null,
                    tint = if (unlocked) {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    } else {
                        AppTheme.colors.secondaryText
                    },
                    modifier = Modifier.size(26.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = achievement.title(lang),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )
                    achievement.tag(lang)?.let { tag ->
                        StatusBadge(
                            text = tag,
                            backgroundColor = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                    }
                    StatusBadge(
                        text = if (unlocked) s.unlockedLabel else s.lockedLabel,
                        backgroundColor = if (unlocked) AppTheme.colors.accentGreen else AppTheme.colors.accentRed
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = achievement.description(lang),
                    style = MaterialTheme.typography.bodyMedium,
                    color = AppTheme.colors.secondaryText
                )
            }
        }
    }
}
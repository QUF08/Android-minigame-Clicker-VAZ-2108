package com.pgkchamps.vaz2108_clicker.Presentation.Screen

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pgkchamps.vaz2108_clicker.Data.*
import com.pgkchamps.vaz2108_clicker.Presentation.ui.theme.AppTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@Composable
fun Title(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onBackground
    )
}

@Composable
fun AppButton(text: String, action: () -> Unit) {
    Button(onClick = action, shape = MaterialTheme.shapes.extraSmall) {
        Text(text)
    }
}

@Composable
fun FormField(
    value: String,
    label: String,
    onChange: (String) -> Unit,
    visualTransformation: VisualTransformation = VisualTransformation.None
) {
    val textColor = MaterialTheme.colorScheme.onSurface
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        label = { Text(label) },
        singleLine = true,
        visualTransformation = visualTransformation,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = textColor,
            focusedLabelColor = textColor,
            focusedTextColor = textColor,
            cursorColor = textColor,
            unfocusedBorderColor = AppTheme.colors.fieldUnfocusedBorder,
            unfocusedLabelColor = AppTheme.colors.fieldUnfocusedLabel,
            unfocusedTextColor = AppTheme.colors.secondaryText
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun StatusBadge(
    text: String,
    backgroundColor: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .background(color = backgroundColor, shape = CircleShape)
            .padding(horizontal = 9.dp, vertical = 2.dp)
    ) {
        Text(
            text = text,
            fontSize = 11.sp,
            lineHeight = 12.sp,
            color = Color.White
        )
    }
}

@Composable
fun SelectedBadge(
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.onSurfaceVariant
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .background(color = color.copy(alpha = 0.14f), shape = CircleShape)
            .border(width = 1.dp, color = color.copy(alpha = 0.65f), shape = CircleShape)
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Icon(
            imageVector = Icons.Outlined.CheckCircle,
            contentDescription = strings.selectedBadge,
            tint = color,
            modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(5.dp))
        Text(
            text = strings.selectedBadge,
            color = color,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun ModCard(mod: Modification) {
    val s = strings
    val displayName = mod.localizedName(s)
    val canAfford = GameState.isAdmin || GameState.balance >= mod.price
    val isEquipped = GameState.currentCarImage == mod.imageRes
    val badgeColor = if (mod.isBought || canAfford) AppTheme.colors.accentGreen else AppTheme.colors.accentRed
    val badgeText = if (mod.isBought) s.boughtBadge else "${mod.price}"

    Card(
        onClick = { GameState.modificationOpened = mod },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = AppTheme.colors.cardContainer
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (isEquipped) {
                    SelectedBadge()
                }
                Spacer(modifier = Modifier.weight(1f))
                StatusBadge(
                    text = badgeText,
                    backgroundColor = badgeColor
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Image(
                    painter = painterResource(id = mod.imageRes),
                    contentDescription = displayName,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .width(205.dp)
                        .height(120.dp)
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        text = displayName,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = s.perClickSuffix(mod.clickPower),
                        style = MaterialTheme.typography.bodyLarge,
                        color = AppTheme.colors.secondaryText
                    )
                }
            }
        }
    }
}

@Composable
fun BalanceBadge() {
    val s = strings
    val balanceText = if (GameState.isAdmin) "∞" else "${GameState.balance}"

    Box(
        modifier = Modifier
            .background(
                color = AppTheme.colors.cardContainer,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(
            text = "${s.balanceLabel}: $balanceText",
            style = MaterialTheme.typography.bodyMedium,
            color = AppTheme.colors.secondaryText
        )
    }
}

@Composable
fun AchievementBanner(
    achievement: Achievement,
    onClick: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    val s = strings
    val lang = AppSettings.language
    val scope = rememberCoroutineScope()

    val offsetY = remember(achievement.id) { Animatable(-250f) }
    val offsetX = remember(achievement.id) { Animatable(0f) }
    var dismissed by remember(achievement.id) { mutableStateOf(false) }

    fun triggerDismissRight() {
        if (dismissed) return
        dismissed = true
        scope.launch {
            offsetX.animateTo(1200f, animationSpec = tween(250))
            onDismiss()
        }
    }

    LaunchedEffect(achievement.id) {
        offsetY.animateTo(
            targetValue = 0f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessMediumLow
            )
        )
        delay(3500L)
        if (!dismissed) {
            dismissed = true
            offsetY.animateTo(-250f, animationSpec = tween(280))
            onDismiss()
        }
    }

    val fadeAlpha = (1f - (offsetX.value / 700f)).coerceIn(0f, 1f)

    Surface(
        onClick = {
            if (!dismissed) {
                dismissed = true
                onClick()
            }
        },
        shape = RoundedCornerShape(16.dp),
        color = AppTheme.colors.cardContainer,
        tonalElevation = 8.dp,
        shadowElevation = 8.dp,
        modifier = modifier
            .fillMaxWidth()
            .offset { IntOffset(offsetX.value.roundToInt(), offsetY.value.roundToInt()) }
            .alpha(fadeAlpha)
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f),
                shape = RoundedCornerShape(16.dp)
            )
            .pointerInput(achievement.id) {
                detectHorizontalDragGestures(
                    onHorizontalDrag = { change, dragAmount ->
                        change.consume()
                        scope.launch {
                            val next = (offsetX.value + dragAmount).coerceAtLeast(0f)
                            offsetX.snapTo(next)
                        }
                    },
                    onDragEnd = {
                        if (offsetX.value > 140f) {
                            triggerDismissRight()
                        } else {
                            scope.launch {
                                offsetX.animateTo(0f, spring())
                            }
                        }
                    }
                )
            }
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(40.dp)
                    .background(
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.25f),
                        shape = CircleShape
                    )
            ) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = s.achievementBannerHeader,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = FontWeight.SemiBold
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = achievement.title(lang),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    achievement.tag(lang)?.let { tag ->
                        Spacer(modifier = Modifier.width(8.dp))
                        StatusBadge(
                            text = tag,
                            backgroundColor = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}
package com.pgkchamps.vaz2108_clicker.Presentation.Screen

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pgkchamps.vaz2108_clicker.Data.AppTab
import com.pgkchamps.vaz2108_clicker.Data.GameState
import com.pgkchamps.vaz2108_clicker.Data.SignUp
import com.pgkchamps.vaz2108_clicker.Data.localizedName
import com.pgkchamps.vaz2108_clicker.Data.strings
import kotlinx.coroutines.launch
import kotlin.math.roundToInt
import kotlin.random.Random

private data class TapParticle(
    val id: Long,
    val amount: Int,
    val startX: Float,
    val targetX: Float
)

@Composable
fun Clicker() {
    val s = strings
    val balanceText = if (GameState.isAdmin) "∞" else "${GameState.balance}"
    val currentMod = GameState.modifications.find { it.imageRes == GameState.currentCarImage }
    val currentModName = currentMod?.localizedName(s) ?: s.stockName
    val particles = remember { mutableStateListOf<TapParticle>() }

    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.94f else 1f,
        label = "carScale"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Верхняя шапка с балансом и кнопкой перехода в аккаунт
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "${s.balanceLabel}: $balanceText",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "+ ${GameState.clickPower} ${s.clickSuffix}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.75f)
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(onClick = { GameState.currentTab = AppTab.Account }) {
                Text(text = SignUp.currentUser ?: s.loginBtn)
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = currentModName,
            fontSize = 32.sp,
            fontWeight = FontWeight.Normal,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.weight(1f))

        // Контейнер с машиной и вылетающими циферками поверх неё
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Image(
                painter = painterResource(id = GameState.currentCarImage),
                contentDescription = "ВАЗ 2108",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxWidth(0.85f)
                    .height(180.dp)
                    .scale(scale)
                    .clickable(
                        interactionSource = interactionSource,
                        indication = null
                    ) {
                        GameState.onTap()
                        val randomStartX = Random.nextInt(-100, 100).toFloat()
                        val randomDriftX = randomStartX + Random.nextInt(-80, 80).toFloat()
                        particles.add(
                            TapParticle(
                                id = System.nanoTime(),
                                amount = GameState.clickPower,
                                startX = randomStartX,
                                targetX = randomDriftX
                            )
                        )
                    }
            )

            particles.forEach { particle ->
                FloatingTapText(
                    particle = particle,
                    onFinished = { particles.remove(particle) }
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        AppButton(
            text = s.shopBtn,
            action = { GameState.currentTab = AppTab.Shop }
        )

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun FloatingTapText(
    particle: TapParticle,
    onFinished: () -> Unit
) {
    val offsetY = remember { Animatable(0f) }
    val offsetX = remember { Animatable(particle.startX) }
    val alpha = remember { Animatable(1f) }

    LaunchedEffect(particle.id) {
        launch {
            offsetY.animateTo(
                targetValue = -280f,
                animationSpec = tween(durationMillis = 700)
            )
        }
        launch {
            offsetX.animateTo(
                targetValue = particle.targetX,
                animationSpec = tween(durationMillis = 700)
            )
        }
        launch {
            alpha.animateTo(
                targetValue = 0f,
                animationSpec = tween(durationMillis = 700)
            )
            onFinished()
        }
    }

    Text(
        text = "+${particle.amount}",
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onBackground,
        modifier = Modifier
            .offset { IntOffset(offsetX.value.roundToInt(), offsetY.value.roundToInt()) }
            .alpha(alpha.value)
    )
}
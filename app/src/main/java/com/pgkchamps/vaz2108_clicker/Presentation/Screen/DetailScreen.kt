package com.pgkchamps.vaz2108_clicker.Presentation.Screen

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.pgkchamps.vaz2108_clicker.Data.GameState
import com.pgkchamps.vaz2108_clicker.Data.Modification
import com.pgkchamps.vaz2108_clicker.Data.localizedName
import com.pgkchamps.vaz2108_clicker.Data.strings
import com.pgkchamps.vaz2108_clicker.Presentation.ui.theme.AppTheme

@Composable
fun DetailScreen(mod: Modification) {
    val s = strings
    val displayName = mod.localizedName(s)

    BackHandler {
        GameState.modificationOpened = null
    }

    val isEquipped = GameState.currentCarImage == mod.imageRes
    val canAfford = GameState.isAdmin || GameState.balance >= mod.price
    val priceColor = if (mod.isBought || canAfford) AppTheme.colors.accentGreen else AppTheme.colors.accentRed

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp, start = 16.dp, end = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { GameState.modificationOpened = null }) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = s.backDesc,
                    tint = MaterialTheme.colorScheme.onBackground
                )
            }
            Title(text = s.detailTitle)
            Spacer(modifier = Modifier.weight(1f))
            BalanceBadge()
        }

        Spacer(modifier = Modifier.height(16.dp))

        Image(
            painter = painterResource(id = mod.imageRes),
            contentDescription = displayName,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(210.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Title(text = displayName)
                if (isEquipped) {
                    Spacer(modifier = Modifier.width(12.dp))
                    SelectedBadge()
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = buildAnnotatedString {
                    append("${s.priceLabel} ")
                    withStyle(
                        style = SpanStyle(
                            color = priceColor,
                            fontWeight = FontWeight.Bold
                        )
                    ) {
                        append("${mod.price}")
                    }
                    append(" ${s.clicksWord}")
                },
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = s.modDescription(mod.clickPower),
                style = MaterialTheme.typography.bodyLarge,
                color = AppTheme.colors.secondaryText
            )

            Spacer(modifier = Modifier.weight(1f))

            val buttonText = when {
                isEquipped -> s.equippedBtn
                mod.isBought -> s.equipBtn
                canAfford -> s.buyFor(mod.price)
                else -> s.notEnoughTaps(GameState.balance, mod.price)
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
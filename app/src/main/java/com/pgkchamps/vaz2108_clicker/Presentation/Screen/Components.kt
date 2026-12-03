package com.pgkchamps.vaz2108_clicker.Presentation.Screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.pgkchamps.vaz2108_clicker.Data.GameState
import com.pgkchamps.vaz2108_clicker.Data.Modification

@Composable
fun Title (text: String){
    Text(text, style = MaterialTheme.typography.titleLarge)
}
@Composable
fun AppButton(text: String, action: () -> Unit){
    Button(onClick=action, shape = MaterialTheme.shapes.extraSmall) {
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
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        label = { Text(label) },
        singleLine = true,
        visualTransformation = visualTransformation,
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun ModCard(mod: Modification) {
    Card(
        onClick = { GameState.modificationOpened = mod },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF23252A) // аккуратный тёмно-серый фон карточки
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        ListItem(
            colors = ListItemDefaults.colors(
                containerColor = Color.Transparent // делаем ListItem прозрачным, чтобы просвечивал серый цвет Card
            ),
            leadingContent = {
                Image(
                    painter = painterResource(id = mod.imageRes),
                    contentDescription = mod.name,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .width(180.dp)
                        .height(100.dp)
                )
            },
            headlineContent = {
                Text(
                    text = mod.name,
                    style = MaterialTheme.typography.titleMedium
                )
            },
            supportingContent = {
                Text(
                    text = "+${mod.clickPower} за клик",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFFB0B3B8)
                )
            }
        )
    }
}

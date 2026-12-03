package com.pgkchamps.vaz2108_clicker.Presentation.Screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.pgkchamps.vaz2108_clicker.Data.SignUp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignUpSheet(onClose: () -> Unit) {
    var isLoginMode by remember { mutableStateOf(true) }
    var login by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var errorText by remember { mutableStateOf<String?>(null) }

    ModalBottomSheet(
        onDismissRequest = onClose,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Title(text = if (isLoginMode) "Вход" else "Регистрация")

            Spacer(modifier = Modifier.height(16.dp))

            FormField(
                value = login,
                label = "Логин",
                onChange = { login = it; errorText = null }
            )

            Spacer(modifier = Modifier.height(8.dp))

            FormField(
                value = password,
                label = "Пароль",
                onChange = { password = it; errorText = null },
                visualTransformation = if (passwordVisible) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation('*')
                }
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { passwordVisible = !passwordVisible }
            ) {
                Checkbox(
                    checked = passwordVisible,
                    onCheckedChange = { passwordVisible = it }
                )
                Text(
                    text = "Показывать пароль",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            if (errorText != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = errorText!!,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            AppButton(
                text = if (isLoginMode) "Войти" else "Зарегистрироваться",
                action = {
                    val success = if (isLoginMode) {
                        SignUp.login(login.trim(), password)
                    } else {
                        SignUp.register(login.trim(), password)
                    }

                    if (success) {
                        onClose()
                    } else {
                        errorText = if (isLoginMode) {
                            "Неверный логин или пароль"
                        } else {
                            "Логин занят или поля пустые"
                        }
                    }
                }
            )

            TextButton(
                onClick = {
                    isLoginMode = !isLoginMode
                    errorText = null
                }
            ) {
                Text(
                    text = if (isLoginMode) {
                        "Зарегистрироваться"
                    } else {
                        "Войти"
                    }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
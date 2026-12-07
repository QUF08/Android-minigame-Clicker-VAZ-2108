package com.pgkchamps.vaz2108_clicker.Presentation.Screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.pgkchamps.vaz2108_clicker.Data.GameState
import com.pgkchamps.vaz2108_clicker.Data.SignUp
import com.pgkchamps.vaz2108_clicker.Data.strings
import com.pgkchamps.vaz2108_clicker.Presentation.ui.theme.AppTheme

@Composable
fun AccountScreen() {
    val user = SignUp.currentUser
    if (user != null) {
        LoggedInProfileContent(userName = user)
    } else {
        AuthFormContent()
    }
}

@Composable
private fun LoggedInProfileContent(userName: String) {
    val s = strings
    val roleText = if (GameState.isAdmin) s.roleAdmin else s.rolePlayer
    val roleBgColor = if (GameState.isAdmin) AppTheme.colors.accentRed else AppTheme.colors.accentGreen
    val boughtCount = GameState.modifications.count { it.isBought }
    val totalCars = GameState.modifications.size
    val unlockedAchCount = GameState.achievements.count { it.isUnlocked }
    val totalAchCount = GameState.achievements.size
    val balanceText = if (GameState.isAdmin) "∞" else "${GameState.balance}"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Title(text = s.accountTitle)
        }

        Spacer(modifier = Modifier.weight(1f))

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = AppTheme.colors.cardContainer),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.padding(top = 18.dp)
                ) {
                    Title(text = userName)
                    StatusBadge(
                        text = roleText,
                        backgroundColor = roleBgColor,
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .offset(x = (-40).dp, y = (-22).dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = s.balanceClicksStat(balanceText),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = s.carsOpenedStat(boughtCount, totalCars),
                    style = MaterialTheme.typography.titleMedium,
                    color = AppTheme.colors.secondaryText
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = s.achievementsOpenedStat(unlockedAchCount, totalAchCount),
                    style = MaterialTheme.typography.titleMedium,
                    color = AppTheme.colors.secondaryText
                )

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = { SignUp.logout() },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AppTheme.colors.dangerContainer,
                        contentColor = AppTheme.colors.dangerContent
                    ),
                    modifier = Modifier.width(200.dp)
                ) {
                    Text(text = s.logoutBtn)
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))
    }
}

@Composable
private fun AuthFormContent() {
    val s = strings
    var isLoginMode by remember { mutableStateOf(true) }
    var login by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .imePadding()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Title(text = s.accountTitle)
        }

        Spacer(modifier = Modifier.weight(1f))

        Title(text = if (isLoginMode) s.authLoginTitle else s.authRegisterTitle)

        Spacer(modifier = Modifier.height(16.dp))

        FormField(
            value = login,
            label = s.loginField,
            onChange = {
                login = it.replace(" ", "")
                SignUp.clearError()
            }
        )

        Spacer(modifier = Modifier.height(8.dp))

        FormField(
            value = password,
            label = s.passwordField,
            onChange = {
                password = it.replace(" ", "")
                SignUp.clearError()
            },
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
                text = s.showPassword,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        val errorText = SignUp.getErrorText(s)
        if (errorText.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = errorText,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        AppButton(
            text = if (isLoginMode) s.signInBtn else s.signUpBtn,
            action = {
                if (isLoginMode) {
                    SignUp.login(login, password)
                } else {
                    SignUp.register(login, password)
                }
            }
        )

        TextButton(
            onClick = {
                isLoginMode = !isLoginMode
                SignUp.clearError()
            },
            colors = ButtonDefaults.textButtonColors(
                contentColor = AppTheme.colors.secondaryText
            )
        ) {
            Text(text = if (isLoginMode) s.signUpBtn else s.signInBtn)
        }

        Spacer(modifier = Modifier.weight(1f))
    }
}
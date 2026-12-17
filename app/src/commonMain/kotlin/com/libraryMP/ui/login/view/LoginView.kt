package com.libraryMP.ui.login.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.libraryMP.ui.common.view.PreviewWrapper
import com.libraryMP.ui.common.component.ParseState
import com.libraryMP.ui.common.status.Status
import com.libraryMP.ui.login.state.LoginEvent
import com.libraryMP.ui.login.state.LoginViewState
import com.libraryMP.ui.login.viewmodel.LoginViewModel
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun Login(
    onLogin: () -> Unit,
    modifier: Modifier = Modifier,
    loginViewModel: LoginViewModel = koinViewModel()
) {
    val state by loginViewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        loginViewModel.uiEvent.collect { event ->
            when(event){
                LoginEvent.NavigateToMainView -> onLogin()
            }
        }
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        LoginLayout(
            state = state.data,
            onLogin = loginViewModel::login,
            onChangeUsername = loginViewModel::setUsername,
            onChangePassword = loginViewModel::setPw,
        )

    }

    ParseState(state.status, loginViewModel::resetError)
}

@Composable
fun LoginLayout(
    state: LoginViewState,
    onLogin: () -> Unit,
    onChangeUsername: (String) -> Unit,
    onChangePassword: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    ElevatedCard(
        modifier = modifier
            .padding(16.dp)
            .widthIn(max = 400.dp)
            .fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Iniciar Sesión",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            OutlinedTextField(
                value = state.username,
                onValueChange = onChangeUsername,
                label = { Text("Username") },
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Next
                ),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = state.pw,
                onValueChange = onChangePassword,
                label = { Text("Password") },
                visualTransformation = PasswordVisualTransformation(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = { onLogin() }
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = onLogin,
                enabled = state.status !is Status.Loading,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Sign Up")
            }
        }
    }
}

@Preview
@Composable
private fun LoginPreview() = PreviewWrapper(isDarkMode = true) {
    LoginLayout(
        state = LoginViewState(
            username = "Username Test",
            pw = "Password Test"
        ),
        onLogin = { },
        onChangeUsername = { },
        onChangePassword = { }
    )
}
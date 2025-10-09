package com.santosh.vedamandir.presentation.nav.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.santosh.vedamandir.presentation.nav.auth.AuthViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.material3.TextField
import androidx.compose.runtime.remember

import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.santosh.vedamandir.presentation.nav.auth.AuthResult

@Composable
fun LoginScreen(navController: NavHostController, viewModel: AuthViewModel = hiltViewModel()) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val state by viewModel.loginState.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.Center) {
        TextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(8.dp))
        TextField(value = password, onValueChange = { password = it }, label = { Text("Password") }, modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(12.dp))
        Button(onClick = { viewModel.signIn(email, password) }, modifier = Modifier.fillMaxWidth()) {
            Text("Login")
        }
        Spacer(Modifier.height(8.dp))
        OutlinedButton(onClick = { viewModel.createAccount(email, password) }, modifier = Modifier.fillMaxWidth()) {
            Text("Create account")
        }

        when (state) {
            is AuthResult.Success -> {
                // no manual navigation to Home here — MainActivity's auth listener will navigate
                Text("Logged in")
            }
            is AuthResult.Error -> {
                Text((state as AuthResult.Error).message ?: "Error", color = MaterialTheme.colorScheme.error)
            }
            AuthResult.Loading -> CircularProgressIndicator()
            else -> {}
        }
    }
}





package com.example.erronka4taldea.ui.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.erronka4taldea.data.model.Erabiltzailea

@Composable
fun LoginScreen(
    onLoginOk: (Erabiltzailea) -> Unit,
    viewModel: LoginViewModel = viewModel()
){
    val uiState = viewModel.uiState
    LaunchedEffect(uiState.erabiltzailea) {
        uiState.erabiltzailea?.let { onLoginOk(it) }
    }
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Saioa hasi", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(24.dp))
        OutlinedTextField(
            value = uiState.pasahitza,
            onValueChange = { viewModel.onPasahitzaChange(it)},
            label = {Text("Pasahitza")},
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
            singleLine = true,
            enabled = !uiState.isLoading,
            modifier = Modifier.fillMaxWidth()
        )
        if (uiState.error != null){
            Spacer(Modifier.height(8.dp))
            Text(uiState.error, color = MaterialTheme.colorScheme.error)
        }
        Spacer(Modifier.height(16.dp))
        if(uiState.isLoading){
            CircularProgressIndicator()
        } else {
            Button(onClick = {  viewModel.login()}, modifier = Modifier.fillMaxWidth()) {
                Text("Sartu")
            }
        }

    }
}
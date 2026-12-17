package com.example.erronka4taldea.ui.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.erronka4taldea.data.model.Rolak
import com.example.erronka4taldea.data.repository.AuthRepository
import kotlinx.coroutines.launch

class LoginViewModel: ViewModel (){
    private val repository = AuthRepository()

    var uiState by mutableStateOf(LoginUiState())
    private set
    fun onPasahitzaChange(berria: String){
        if (berria.all { it.isDigit() }){
            uiState = uiState.copy(pasahitza = berria, error = null)
        }
    }
    fun login(){
        val pin = uiState.pasahitza
        if (pin.isBlank()){
            uiState = uiState.copy(error = "Sartu pasahitza")
            return
        }
        uiState = uiState.copy (isLoading = true, error = null)
        viewModelScope.launch {
            repository.login(pin)
                .onSuccess { erabiltzailea ->
                    if (erabiltzailea.rol == Rolak.ZERBITZARIA || erabiltzailea.rol == Rolak.BILTEGIA) {
                        uiState = uiState.copy(isLoading = false, erabiltzailea = erabiltzailea)
                    } else {
                        uiState = uiState.copy(isLoading = false, error = "Rol ezezaguna")
                    }
                }
                .onFailure { e -> uiState=uiState.copy(isLoading = false, error = e.message)
                }
        }
    }
    }


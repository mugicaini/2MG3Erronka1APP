package com.example.erronka4taldea.ui.mahaiak

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.erronka4taldea.data.repository.MahaiaRepository
import kotlinx.coroutines.launch

class MahaiakViewModel : ViewModel () {
    private val repository = MahaiaRepository()
    var uiState by mutableStateOf(MahaiakUiState())
        private set
    init {
        mahaiakKargatu()
    }
    fun mahaiakKargatu(){
        uiState = uiState.copy(isLoading = true, error = null)
        viewModelScope.launch {
            repository.mahaiakLortu().onSuccess { mahaiak -> uiState = uiState.copy(isLoading = false, mahaiak = mahaiak) }
                .onFailure { e-> uiState = uiState.copy(isLoading = false, error = e.message) }
        }
    }
}
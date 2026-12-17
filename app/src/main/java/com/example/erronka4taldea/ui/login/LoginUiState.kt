package com.example.erronka4taldea.ui.login

import com.example.erronka4taldea.data.model.Erabiltzailea

data class LoginUiState(
    val pasahitza: String ="",
    val isLoading: Boolean = false,
    val error: String? = null,
    val erabiltzailea: Erabiltzailea? = null
)

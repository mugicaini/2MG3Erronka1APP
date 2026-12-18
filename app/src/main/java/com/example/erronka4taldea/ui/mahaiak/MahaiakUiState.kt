package com.example.erronka4taldea.ui.mahaiak

import com.example.erronka4taldea.data.model.Mahaia

data class MahaiakUiState(
    val mahaiak:  List<Mahaia> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

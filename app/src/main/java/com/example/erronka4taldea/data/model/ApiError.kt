package com.example.erronka4taldea.data.model


data class ApiError(
    val status: String?,
    val type: String?,
    val code: Int?,
    val message: String?,
    val detail: String?
)

package com.example.erronka4taldea.data.model



data class ApiResponse<T>(
    val status: String,
    val code:Int,
    val message: String?,
    val type: String?,
    val data: T?,
    val dataList: List<T>?

)

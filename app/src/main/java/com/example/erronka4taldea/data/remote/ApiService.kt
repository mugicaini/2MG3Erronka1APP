package com.example.erronka4taldea.data.remote

import com.example.erronka4taldea.data.model.ApiResponse
import com.example.erronka4taldea.data.model.Erabiltzailea
import com.example.erronka4taldea.data.model.LoginRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST("api/erabiltzailea")
    suspend fun login(@Body request: LoginRequest): Response<ApiResponse<Erabiltzailea>>
}
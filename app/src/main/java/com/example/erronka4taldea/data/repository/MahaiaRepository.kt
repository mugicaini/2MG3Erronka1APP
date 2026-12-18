package com.example.erronka4taldea.data.repository

import android.util.Log
import com.example.erronka4taldea.data.model.ApiError
import com.example.erronka4taldea.data.model.Mahaia
import com.example.erronka4taldea.data.remote.RetrofitClient
import com.google.gson.Gson

class MahaiaRepository {

    private val api = RetrofitClient.apiService

    suspend fun mahaiakLortu(): Result<List<Mahaia>> {
        return try {
            val response = api.getMahaiak()
            val mahaiak = response.body()?.dataList

            if (response.isSuccessful && mahaiak != null) {
                Result.success(mahaiak)
            } else {
                val error = Gson().fromJson(response.errorBody()?.string(), ApiError::class.java)
                Result.failure(Exception(error?.message ?: "Errore ezezaguna"))
            }
        } catch (e: Exception) {
            Log.e("MahaiaRepository", "Mahaiak lortzean errorea", e)
            Result.failure(Exception("Ezin da zerbitzariarekin konektatu"))
        }
    }
}
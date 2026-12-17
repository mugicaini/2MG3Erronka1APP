package com.example.erronka4taldea.data.repository
import android.util.Log
import com.example.erronka4taldea.data.model.ApiError
import com.example.erronka4taldea.data.model.Erabiltzailea
import com.example.erronka4taldea.data.model.LoginRequest
import com.example.erronka4taldea.data.remote.RetrofitClient
import com.google.gson.Gson


class AuthRepository {

    private val api = RetrofitClient.apiService

    suspend fun login(pasahitza: String): Result<Erabiltzailea> {
        return try {
            val response = api.login(LoginRequest(pasahitza))
            val usuario = response.body()?.data

            if (response.isSuccessful && usuario != null) {
                Result.success(usuario)
            } else {
                val error = Gson().fromJson(response.errorBody()?.string(), ApiError::class.java)
                Result.failure(Exception(error?.message ?: "Errore ezezaguna"))
            }
        } catch (e: Exception) {
            Log.e("AuthRepository", "Login errorea", e)
            Result.failure(Exception("Ezin da zerbitzariarekin konektatu"))
        }
    }
}
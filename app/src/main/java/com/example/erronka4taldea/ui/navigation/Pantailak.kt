package com.example.erronka4taldea.ui.navigation

object Pantailak {
    const val LOGIN = "login"
    const val MAHAIAK = "mahaiak"
    const val BILTEGIA = "biltegia"
    const val BEZEROAK = "bezeroak/{mahaiaId}/{kapazitatea}"
    fun bezeroak(mahaiaId: Int, kapazitatea: Int) = "bezeroak/$mahaiaId/$kapazitatea"
}
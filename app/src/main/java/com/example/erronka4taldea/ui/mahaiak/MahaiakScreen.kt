package com.example.erronka4taldea.ui.mahaiak

import android.R.attr.onClick
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.erronka4taldea.data.model.Mahaia
import com.example.erronka4taldea.data.model.MahaiakEgoera

@Composable
fun MahaiakScreen(
    izena: String,
    onSaioaItxi: () -> Unit,
    onMahaiaAukeratu: (Mahaia) -> Unit,
    viewModel: MahaiakViewModel = viewModel()
) {
    val uiState = viewModel.uiState
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp)
    ) {
        // Goiko errenkada: izenburua ezkerrean, botoiak eskuinean
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Zerbitzaria: $izena", style = MaterialTheme.typography.titleLarge)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = { viewModel.mahaiakKargatu() }) {
                    Text("Freskatu")
                }
                OutlinedButton(onClick = onSaioaItxi) {
                    Text("Saioa itxi")
                }
            }
        }

        Spacer(Modifier.height(16.dp))
        Legenda()
        Spacer(Modifier.height(16.dp))

        when {
            uiState.isLoading -> {
                CircularProgressIndicator()
            }
            uiState.error != null -> {
                Text(uiState.error, color = MaterialTheme.colorScheme.error)
                Spacer(Modifier.height(8.dp))
                Button(onClick = { viewModel.mahaiakKargatu() }) {
                    Text("Berriro saiatu")
                }
            }
            else -> {
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = 150.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(uiState.mahaiak) { mahaia ->
                        MahaiaTxartela(
                            mahaia = mahaia,
                            onClick = {
                                if (mahaia.egoera?.lowercase() == MahaiakEgoera.LIBRE) {
                                    onMahaiaAukeratu(mahaia)
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

fun egoeraKolorea(egoera: String?): Color = when (egoera?.lowercase()) {
    MahaiakEgoera.LIBRE -> Color(0xFFA5D6A7)
    MahaiakEgoera.OKUPATUTA -> Color(0xFFEF9A9A)
    MahaiakEgoera.ERRESERBATUTA -> Color(0xFFFFE082)
    else -> Color.Gray
}

@Composable
fun MahaiaTxartela(mahaia: Mahaia, onClick:() -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.aspectRatio(1f),
        colors = CardDefaults.cardColors(
            containerColor = egoeraKolorea(mahaia.egoera),
            contentColor = Color.Black
        )
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("${mahaia.id}.mahaia", style = MaterialTheme.typography.titleLarge)
            Text("${mahaia.kapazitate_max} pertsona")
        }
    }
}

@Composable
fun Legenda() {
    Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
        KoloreEsanNahia(MahaiakEgoera.LIBRE, "Libre")
        KoloreEsanNahia(MahaiakEgoera.ERRESERBATUTA, "Erreserbatuta")
        KoloreEsanNahia(MahaiakEgoera.OKUPATUTA, "Okupatuta")
    }
}

@Composable
fun KoloreEsanNahia(egoera: String, testua: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(20.dp)
                .background(egoeraKolorea(egoera), RoundedCornerShape(4.dp))
        )
        Spacer(Modifier.width(8.dp))
        Text(testua)
    }
}

package com.example.erronka4taldea.ui.mahaiak

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.material3.Button
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.erronka4taldea.data.model.Mahaia
import com.example.erronka4taldea.data.model.MahaiakEgoera

@Composable
fun MahaiakScreen(
    izena: String,
    onSaioaItxi: () -> Unit,
    viewModel: MahaiakViewModel = viewModel()
){
    val uiState = viewModel.uiState
    Column(modifier = Modifier.fillMaxSize().padding(24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Zerbitzaria: $izena", style = MaterialTheme.typography.titleLarge)
            OutlinedButton(onClick = onSaioaItxi  ) {
                Text ("Saioa itxi")
            }
        }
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
                        MahaiaTxartela(mahaia)
                    }
                }
            }
        }
    }
}
fun egoeraKolorea(egoera: String?): Color = when (egoera?.lowercase()){
    MahaiakEgoera.LIBRE -> Color(0xFFA5D6A7)
    MahaiakEgoera.OKUPATUTA-> Color(0xFFEF9A9A)
    MahaiakEgoera.ERRESERBATUTA -> Color(0xFFFFE082)
    else -> Color.Gray
}

@Composable
fun MahaiaTxartela(mahaia: Mahaia){
    Card(
        modifier = Modifier.aspectRatio(1f),
        colors = CardDefaults.cardColors(
            containerColor =  egoeraKolorea(mahaia.egoera),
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

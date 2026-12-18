package com.example.erronka4taldea.ui.bezeroak

import android.R
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.material3.OutlinedButton
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.Button

import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp

@Composable
fun BezeroakScreen(
    mahaiaId: Int,
    kapazitatea: Int,
    onAtzera: () -> Unit,
    onBaieztatu: (Int) -> Unit
) {
    var kopurua by rememberSaveable { mutableIntStateOf(1) }
    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        Text("$mahaiaId. mahaia", style = MaterialTheme.typography.titleLarge)
        Text("Gehienez $kapazitatea pertsona")
        Spacer(Modifier.height(16.dp))
        OutlinedButton(onClick = onAtzera) {
            Text("Atzera")
        }
        Spacer(Modifier.height(32.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedButton(
                onClick = { kopurua-- },
                enabled = kopurua > 1
            ) { Text("–", style = MaterialTheme.typography.headlineMedium) }

            Text(
                "$kopurua",
                style = MaterialTheme.typography.displayMedium,
                modifier = Modifier.padding(horizontal = 32.dp)
            )

            OutlinedButton(
                onClick = { kopurua++ },
                enabled = kopurua < kapazitatea
            ) { Text("+", style = MaterialTheme.typography.headlineMedium) }
        }

        Spacer(Modifier.height(32.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            OutlinedButton(onClick = onAtzera) { Text("Atzera") }
            Button(onClick = { onBaieztatu(kopurua) }) { Text("Baieztatu") }
        }

    }
}
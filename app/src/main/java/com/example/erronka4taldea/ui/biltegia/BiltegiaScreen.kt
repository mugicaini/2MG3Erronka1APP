package com.example.erronka4taldea.ui.biltegia

import android.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun BiltegiaScreen(
    izena: String,
    onSaioaItxi: () -> Unit
){
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Biltegiko Langilea: $izena", style = MaterialTheme.typography.titleLarge)
            OutlinedButton(onClick = onSaioaItxi) {
                Text("Saioa itxi")
            }
        }
        Spacer(Modifier.height(24.dp))
        Text("hemen biltegiko gauzak agertuko dira")

    }
}
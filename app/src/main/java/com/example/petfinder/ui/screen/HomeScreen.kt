package com.example.petfinder.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onCreateReportClick: () -> Unit,
    onReportClick: () -> Unit,
    onProfileClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            text = "Reportes activos",
            style = MaterialTheme.typography.headlineMedium
        )

        Button(
            onClick = onProfileClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        ) {
            Text("Mi perfil")
        }

        Button(
            onClick = onCreateReportClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ) {
            Text("Crear reporte")
        }

        Spacer(modifier = Modifier.height(20.dp))

        ReportCard(
            name = "Max",
            type = "Perro perdido",
            location = "Carretera a Masaya",
            onClick = onReportClick
        )

        Spacer(modifier = Modifier.height(12.dp))

        ReportCard(
            name = "Luna",
            type = "Perro encontrado",
            location = "Galerías Santo Domingo",
            onClick = onReportClick
        )
    }
}

@Composable
fun ReportCard(
    name: String,
    type: String,
    location: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(MaterialTheme.colorScheme.secondaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Text("Foto")
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text("$name - $type")
                Text("Ubicación: $location")
                Text("Tocar para ver detalles")
            }
        }
    }
}
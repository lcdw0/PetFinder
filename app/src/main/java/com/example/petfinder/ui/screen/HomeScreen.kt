package com.example.petfinder.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.petfinder.R

data class DogReport(
    val name: String,
    val type: String,
    val location: String,
    val date: String,
    val time: String
)

@Composable
fun HomeScreen(
    onReportClick: () -> Unit
) {
    var selectedFilter by remember { mutableStateOf("Todos") }

    val reports = listOf(
        DogReport("Max", "Perdido", "Carretera a Masaya", "2026-05-03", "10:35 AM"),
        DogReport("Luna", "Encontrado", "Galerías Santo Domingo", "2026-05-02", "4:20 PM"),
        DogReport("Rocky", "Perdido", "Villa Fontana", "2026-05-01", "8:15 AM"),
        DogReport("Nina", "Encontrado", "Metrocentro", "2026-04-29", "6:45 PM")
    )

    val filteredReports = when (selectedFilter) {
        "Perdidos" -> reports.filter { it.type == "Perdido" }
        "Encontrados" -> reports.filter { it.type == "Encontrado" }
        "Recientes" -> reports.sortedWith(
            compareByDescending<DogReport> { it.date }.thenByDescending { it.time }
        )
        else -> reports
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF6FAF8))
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.petfinder_logo),
                contentDescription = "Logo PetFinder",
                modifier = Modifier
                    .size(58.dp)
                    .clip(CircleShape)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = "PetFinder",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1B5E4B)
                )

                Text(
                    text = "Ayudando a reunir mascotas con sus dueños",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF5F7D73)
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("Todos", "Perdidos", "Encontrados", "Recientes").forEach { filter ->
                FilterChip(
                    selected = selectedFilter == filter,
                    onClick = { selectedFilter = filter },
                    label = { Text(filter) }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        filteredReports.forEach { report ->
            ReportCard(
                name = report.name,
                type = report.type,
                location = report.location,
                date = report.date,
                time = report.time,
                onClick = onReportClick
            )

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun ReportCard(
    name: String,
    type: String,
    location: String,
    date: String,
    time: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(82.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(0xFFDDEFE7)),
                contentAlignment = Alignment.Center
            ) {
                Text("Foto")
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column {
                Text(
                    text = "$name - $type",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1B5E4B)
                )

                Text("Ubicación: $location")
                Text("Fecha: $date")
                Text("Hora: $time")

                Text(
                    text = "Ver detalles",
                    color = Color(0xFF1976D2),
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}
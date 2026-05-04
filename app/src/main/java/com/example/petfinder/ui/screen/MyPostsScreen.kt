package com.example.petfinder.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class MyPost(
    val name: String,
    val type: String,
    val location: String,
    val status: String,
    val date: String
)

@Composable
fun MyPostsScreen(
    onBackClick: () -> Unit,
    onEditPostClick: () -> Unit
) {
    var selectedFilter by remember { mutableStateOf("Activas") }

    val myPosts = listOf(
        MyPost("Max", "Perdido", "Carretera a Masaya", "Activa", "2026-05-03"),
        MyPost("Luna", "Encontrado", "Galerías Santo Domingo", "Entregado", "2026-05-02"),
        MyPost("Rocky", "Perdido", "Villa Fontana", "Encontrado", "2026-04-28")
    )

    val filteredPosts = when (selectedFilter) {
        "Activas" -> myPosts.filter { it.status == "Activa" }
        "Pasadas" -> myPosts.filter { it.status != "Activa" }
        else -> myPosts
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF6FAF8))
            .padding(20.dp)
    ) {
        Text(
            text = "Mis publicaciones",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1B5E4B)
        )

        Text(
            text = "Administra los reportes que has publicado.",
            color = Color(0xFF5F7D73),
            modifier = Modifier.padding(top = 4.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("Activas", "Pasadas", "Todas").forEach { filter ->
                FilterChip(
                    selected = selectedFilter == filter,
                    onClick = { selectedFilter = filter },
                    label = { Text(filter) }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (filteredPosts.isEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(30.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No hay publicaciones para mostrar",
                        color = Color(0xFF5F7D73)
                    )
                }
            }
        } else {
            filteredPosts.forEach { post ->
                MyPostCard(
                    post = post,
                    onClick = onEditPostClick
                )

                Spacer(modifier = Modifier.height(12.dp))
            }
        }

        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp)
        ) {
            Text("Volver")
        }
    }
}

@Composable
fun MyPostCard(
    post: MyPost,
    onClick: () -> Unit
) {
    val statusColor = when (post.status) {
        "Activa" -> Color(0xFF1B5E4B)
        "Encontrado" -> Color(0xFF1976D2)
        "Entregado" -> Color(0xFFD97706)
        else -> Color.Gray
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(82.dp)
                    .background(
                        Color(0xFFDDEFE7),
                        RoundedCornerShape(16.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text("Foto")
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column {
                Text(
                    text = "${post.name} - ${post.type}",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF263238)
                )

                Text(
                    text = post.location,
                    color = Color(0xFF5F7D73)
                )

                Text(
                    text = "Fecha: ${post.date}",
                    color = Color(0xFF5F7D73)
                )

                Text(
                    text = "Estado: ${post.status}",
                    fontWeight = FontWeight.SemiBold,
                    color = statusColor
                )

                Text(
                    text = "Tocar para editar",
                    color = Color(0xFF1976D2),
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}
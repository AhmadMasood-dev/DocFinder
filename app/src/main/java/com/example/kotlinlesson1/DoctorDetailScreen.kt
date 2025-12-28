package com.example.kotlinlesson1

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DoctorDetailScreen(navController: NavController, doctor: Doctor?) {
    if (doctor == null) {
        // Handle case where doctor is not found, though this shouldn't happen with proper navigation
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Doctor not found.", style = MaterialTheme.typography.bodyLarge)
        }
        return
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(doctor.name, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .background(MaterialTheme.colorScheme.background)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(doctor.name, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Text(doctor.specialty, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.secondary)
                    Text(doctor.qualification, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                }
                AvailabilityStatus(isAvailable = doctor.isAvailable)
            }

            Divider(modifier = Modifier.padding(vertical = 16.dp))

            // Details Section
            InfoRow("Clinic:", doctor.clinicName)
            InfoRow("Distance:", "${doctor.distance} km")
            InfoRow("Rating:", "${doctor.rating} ⭐")
            InfoRow("Fee:", "$${doctor.fee.toInt()}")
            InfoRow("Working Hours:", doctor.workingHours)
            InfoRow("Phone:", doctor.phone)

        }
    }
}

@Composable
fun InfoRow(label: String, value: String) {
    Row(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(
            text = label,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.width(120.dp),
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f)
        )
        Text(text = value, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.9f))
    }
}

// Re-usable component, kept here for simplicity but could be in its own file
@Composable
fun AvailabilityStatus(isAvailable: Boolean) {
    val (text, color) = if (isAvailable) {
        "Open" to Color(0xFF388E3C) // Green
    } else {
        "Closed" to Color(0xFFD32F2F) // Red
    }

    Box(
        modifier = Modifier
            .clip(CircleShape)
            .background(color)
            .padding(horizontal = 16.dp, vertical = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(text, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
    }
}

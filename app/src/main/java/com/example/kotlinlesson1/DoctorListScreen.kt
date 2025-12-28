package com.example.kotlinlesson1

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kotlinlesson1.ui.theme.KotlinLesson1Theme

@Composable
fun DoctorListScreen(
    doctors: List<Doctor>,
    onDoctorClick: (Doctor) -> Unit,
    onAddDoctorClick: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedSpecialty by remember { mutableStateOf<String?>(null) }

    // Added "General Physician" to the list
    // Added "General Physician" to the list
    val specialties = listOf("All") + DoctorData.specialties

    val filteredDoctors = doctors.filter {
        it.name.contains(searchQuery, ignoreCase = true) &&
                (selectedSpecialty == null || selectedSpecialty == "All" || it.specialty == selectedSpecialty)
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddDoctorClick,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Doctor")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Header
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shadowElevation = 8.dp,
                color = MaterialTheme.colorScheme.primary
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Find Your Doctor",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    // Search Bar
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        label = { Text("Search by name...", color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f)) },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search Icon", tint = MaterialTheme.colorScheme.onPrimary) },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.onPrimary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.5f),
                            cursorColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        singleLine = true
                    )
                }
            }

            Column(modifier = Modifier.padding(16.dp)) {
                // Filter Chips
                Text("Filter by Specialty", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(specialties) { specialty ->
                        FilterChip(
                            selected = (specialty == selectedSpecialty) || (specialty == "All" && selectedSpecialty == null),
                            onClick = { selectedSpecialty = specialty },
                            label = { Text(specialty) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Doctors List
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(filteredDoctors) { doctor ->
                        DoctorCard(doctor = doctor, onClick = { onDoctorClick(doctor) })
                    }
                }
            }
        }
    }
}

@Composable
fun DoctorCard(doctor: Doctor, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick), // Make card clickable
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(doctor.name, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = MaterialTheme.colorScheme.onSurface)
                Text(doctor.specialty, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.secondary)
                Spacer(modifier = Modifier.height(4.dp))
                Text("${doctor.clinicName} • ${doctor.distance} km away", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            }
            Column(horizontalAlignment = Alignment.End) {
                AvailabilityStatus(isAvailable = doctor.isAvailable)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Fee: $${doctor.fee.toInt()}", fontWeight = FontWeight.Medium, color = MaterialTheme.colorScheme.onSurface)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DoctorListScreenPreview() {
    KotlinLesson1Theme {
        DoctorListScreen(doctors = sampleDoctors, onDoctorClick = {}, onAddDoctorClick = {})
    }
}
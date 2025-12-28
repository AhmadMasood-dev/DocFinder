package com.example.kotlinlesson1

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.firebase.firestore.FirebaseFirestore
import java.util.UUID
import com.example.kotlinlesson1.DoctorViewModel
import com.example.kotlinlesson1.Doctor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddDoctorScreen(navController: NavController, viewModel: DoctorViewModel) {
    var name by remember { mutableStateOf("") }
    var specialty by remember { mutableStateOf("") }
    var qualification by remember { mutableStateOf("") }
    var clinicName by remember { mutableStateOf("") }
    var fee by remember { mutableStateOf("") }
    var rating by remember { mutableStateOf("") }
    var distance by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var workingHours by remember { mutableStateOf("") }
    var isAvailable by remember { mutableStateOf(true) }
    val isLoading by viewModel.isLoading.collectAsState()

    // Dropdown options
    // Dropdown options
    val specialties = DoctorData.specialties
    val qualifications = DoctorData.qualifications
    val distances = DoctorData.distances

    // Validation
    val isFormValid = name.isNotBlank() &&
            specialty.isNotBlank() &&
            qualification.isNotBlank() &&
            clinicName.isNotBlank() &&
            fee.isNotBlank() &&
            phone.isNotBlank() &&
            workingHours.isNotBlank()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add New Doctor") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Doctor Name *") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Specialty Dropdown
            DropdownField(
                label = "Specialty *",
                options = specialties,
                selectedOption = specialty,
                onOptionSelected = { specialty = it }
            )

            // Qualification Dropdown
            DropdownField(
                label = "Qualification *",
                options = qualifications,
                selectedOption = qualification,
                onOptionSelected = { qualification = it }
            )

            OutlinedTextField(
                value = clinicName,
                onValueChange = { clinicName = it },
                label = { Text("Clinic Name *") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = fee,
                onValueChange = { fee = it },
                label = { Text("Fee *") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = rating,
                onValueChange = { rating = it },
                label = { Text("Rating (0.0 - 5.0)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Distance Dropdown
            DropdownField(
                label = "Distance (km)",
                options = distances,
                selectedOption = distance,
                onOptionSelected = { distance = it }
            )

            OutlinedTextField(
                value = phone,
                onValueChange = { phone = it },
                label = { Text("Phone Number *") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = workingHours,
                onValueChange = { workingHours = it },
                label = { Text("Working Hours *") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Availability Switch
            Row(
                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = if (isAvailable) "Status: Open" else "Status: Closed",
                    style = MaterialTheme.typography.bodyLarge
                )
                Switch(
                    checked = isAvailable,
                    onCheckedChange = { isAvailable = it }
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = { navController.popBackStack() },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Cancel")
                }

                Button(
                    onClick = {
                        val doctor = Doctor(
                            doctorID = UUID.randomUUID().toString(),
                            name = name,
                            specialty = specialty,
                            qualification = qualification,
                            clinicName = clinicName,
                            fee = fee.toDoubleOrNull() ?: 0.0,
                            rating = rating.toDoubleOrNull() ?: 0.0,
                            distance = distance.replace("+", "").toDoubleOrNull() ?: 0.0,
                            isAvailable = isAvailable,
                            phone = phone,
                            workingHours = workingHours
                        )

                        viewModel.addDoctor(doctor,
                            onSuccess = {
                                navController.popBackStack()
                            },
                            onFailure = {
                                // Handle error
                            }
                        )
                    },
                    modifier = Modifier.weight(1f),
                    enabled = !isLoading && isFormValid
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(modifier = Modifier.size(24.dp))
                    } else {
                        Text("Save Doctor")
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownField(
    label: String,
    options: List<String>,
    selectedOption: String,
    onOptionSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = selectedOption,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor()
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        onOptionSelected(option)
                        expanded = false
                    }
                )
            }
        }
    }
}

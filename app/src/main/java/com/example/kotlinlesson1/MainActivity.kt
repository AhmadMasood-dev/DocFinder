package com.example.kotlinlesson1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.kotlinlesson1.ui.theme.KotlinLesson1Theme
import com.example.kotlinlesson1.Doctor
import com.example.kotlinlesson1.DoctorDetailScreen
import com.example.kotlinlesson1.DoctorListScreen
import com.example.kotlinlesson1.sampleDoctors
import com.example.kotlinlesson1.AddDoctorScreen
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinLesson1Theme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    DocFinderApp()
                }
            }
        }
    }
}

@Composable
fun DocFinderApp(viewModel: DoctorViewModel = androidx.lifecycle.viewmodel.compose.viewModel()) {
    val navController = rememberNavController()
    val doctors by viewModel.doctors.collectAsState()

    NavHost(navController = navController, startDestination = "doctor_list") {
        // Route for the Doctor List Screen
        composable("doctor_list") {
            DoctorListScreen(
                doctors = doctors,
                onDoctorClick = { doctor ->
                    // Set the clicked doctor object for the detail screen
                    navController.currentBackStackEntry?.savedStateHandle?.set("doctor", doctor)
                    navController.navigate("doctor_detail")
                },
                onAddDoctorClick = {
                    navController.navigate("add_doctor")
                }
            )
        }

        // Route for the Doctor Detail Screen
        composable("doctor_detail") {
            // Retrieve the doctor object
            val doctor = navController.previousBackStackEntry?.savedStateHandle?.get<Doctor>("doctor")
            DoctorDetailScreen(navController = navController, doctor = doctor)
        }

        // Route for the Add Doctor Screen
        composable("add_doctor") {
            AddDoctorScreen(navController = navController, viewModel = viewModel)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    KotlinLesson1Theme {
        DocFinderApp()
    }
}

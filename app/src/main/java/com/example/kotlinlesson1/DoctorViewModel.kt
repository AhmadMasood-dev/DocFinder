package com.example.kotlinlesson1

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import com.example.kotlinlesson1.sampleDoctors

class DoctorViewModel : ViewModel() {
    private val repository = DoctorRepository()
    
    private val _doctors = MutableStateFlow<List<Doctor>>(emptyList())
    val doctors: StateFlow<List<Doctor>> = _doctors

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    init {
        fetchDoctors()
    }

    fun fetchDoctors() {
        viewModelScope.launch {
            _isLoading.value = true
            // Check and seed data if empty
            repository.checkAndSeedData(sampleDoctors)
            
            // Collect real-time updates
            repository.getDoctors().collect { list ->
                _doctors.value = list
                _isLoading.value = false
            }
        }
    }

    fun addDoctor(doctor: Doctor, onSuccess: () -> Unit, onFailure: (Exception) -> Unit) {
        _isLoading.value = true
        repository.addDoctor(doctor, 
            onSuccess = { 
                _isLoading.value = false
                onSuccess() 
            }, 
            onFailure = { e ->
                _isLoading.value = false
                onFailure(e)
            }
        )
    }
}

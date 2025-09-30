package com.smartcane.guardian.ui.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.android.gms.maps.model.LatLng

class MainViewModel : ViewModel() {
    
    private val _userLocation = MutableLiveData<LatLng>()
    val userLocation: LiveData<LatLng> = _userLocation
    
    private val _hazardAlerts = MutableLiveData<List<HazardAlert>>()
    val hazardAlerts: LiveData<List<HazardAlert>> = _hazardAlerts
    
    private val _sosTriggered = MutableLiveData<Boolean>()
    val sosTriggered: LiveData<Boolean> = _sosTriggered
    
    data class HazardAlert(
        val id: String,
        val type: String,
        val location: LatLng,
        val severity: String,
        val timestamp: Long,
        val description: String
    )
    
    init {
        // Initialize with default data
        _userLocation.value = LatLng(37.7749, -122.4194)
        _hazardAlerts.value = listOf(
            HazardAlert(
                id = "1",
                type = "Pothole",
                location = LatLng(37.7759, -122.4184),
                severity = "Medium",
                timestamp = System.currentTimeMillis() - 78000, // 1.3 minutes ago
                description = "What intersections were walked past yesterday?"
            )
        )
    }
    
    fun updateUserLocation(location: LatLng) {
        _userLocation.value = location
    }
    
    fun addHazardAlert(alert: HazardAlert) {
        val currentAlerts = _hazardAlerts.value?.toMutableList() ?: mutableListOf()
        currentAlerts.add(alert)
        _hazardAlerts.value = currentAlerts
    }
    
    fun triggerSOS() {
        _sosTriggered.value = true
        
        // Reset after handling
        _sosTriggered.value = false
    }
}
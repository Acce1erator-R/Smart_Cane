package com.smartcane.guardian.data.models

import java.util.Date

data class AlertItem(
    val id: String,
    val type: AlertType,
    val title: String,
    val description: String,
    val timestamp: Date,
    val location: String,
    val severity: AlertSeverity,
    val isRead: Boolean = false,
    val actionTaken: String? = null
)

enum class AlertType {
    HAZARD_DETECTED,
    TRAFFIC_WARNING,
    NAVIGATION_UPDATE,
    DEVICE_STATUS,
    EMERGENCY
}

enum class AlertSeverity {
    LOW,
    MEDIUM,
    HIGH,
    CRITICAL
}

data class RoutePoint(
    val latitude: Double,
    val longitude: Double,
    val timestamp: Date,
    val speed: Float,
    val accuracy: Float
)

data class HazardZone(
    val id: String,
    val name: String,
    val type: HazardType,
    val coordinates: List<RoutePoint>,
    val severity: AlertSeverity,
    val description: String,
    val isActive: Boolean = true
)

enum class HazardType {
    STATIC_OBSTACLE,
    CONSTRUCTION_ZONE,
    TRAFFIC_AREA,
    UNSAFE_SURFACE,
    MOVING_VEHICLE
}

data class EmergencyContact(
    val id: String,
    val name: String,
    val phoneNumber: String,
    val relationship: String,
    val isPrimary: Boolean = false,
    val canReceiveLocation: Boolean = true
)

data class DeviceSensor(
    val name: String,
    val status: SensorStatus,
    val value: String,
    val lastUpdate: Date
)

enum class SensorStatus {
    NORMAL,
    WARNING,
    ERROR,
    OFFLINE
}
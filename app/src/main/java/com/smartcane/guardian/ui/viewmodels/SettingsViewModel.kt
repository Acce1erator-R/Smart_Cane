package com.smartcane.guardian.ui.viewmodels

import android.content.Context
import android.content.SharedPreferences
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import java.util.*

class SettingsViewModel : ViewModel() {
    
    private val _currentLanguage = MutableLiveData<String>()
    val currentLanguage: LiveData<String> = _currentLanguage
    
    private val _fontSize = MutableLiveData<Float>()
    val fontSize: LiveData<Float> = _fontSize
    
    private val _highContrastMode = MutableLiveData<Boolean>()
    val highContrastMode: LiveData<Boolean> = _highContrastMode
    
    private val _voiceFeedback = MutableLiveData<Boolean>()
    val voiceFeedback: LiveData<Boolean> = _voiceFeedback
    
    private val _vibrationFeedback = MutableLiveData<Boolean>()
    val vibrationFeedback: LiveData<Boolean> = _vibrationFeedback
    
    private val _locationSharing = MutableLiveData<Boolean>()
    val locationSharing: LiveData<Boolean> = _locationSharing
    
    private lateinit var sharedPreferences: SharedPreferences
    
    fun initialize(context: Context) {
        sharedPreferences = context.getSharedPreferences("smart_cane_settings", Context.MODE_PRIVATE)
        loadSettings()
    }
    
    fun setLanguage(language: String) {
        _currentLanguage.value = language
        saveSettings()
    }
    
    fun setFontSize(size: Float) {
        _fontSize.value = size
        saveSettings()
    }
    
    fun setHighContrastMode(enabled: Boolean) {
        _highContrastMode.value = enabled
        saveSettings()
    }
    
    fun setVoiceFeedback(enabled: Boolean) {
        _voiceFeedback.value = enabled
        saveSettings()
    }
    
    fun setVibrationFeedback(enabled: Boolean) {
        _vibrationFeedback.value = enabled
        saveSettings()
    }
    
    fun setLocationSharing(enabled: Boolean) {
        _locationSharing.value = enabled
        saveSettings()
    }
    
    fun resetToDefaults() {
        _currentLanguage.value = "zh"
        _fontSize.value = 16f
        _highContrastMode.value = false
        _voiceFeedback.value = true
        _vibrationFeedback.value = true
        _locationSharing.value = false
        saveSettings()
    }
    
    private fun loadSettings() {
        _currentLanguage.value = sharedPreferences.getString("language", getSystemLanguage()) ?: "zh"
        _fontSize.value = sharedPreferences.getFloat("font_size", 16f)
        _highContrastMode.value = sharedPreferences.getBoolean("high_contrast", false)
        _voiceFeedback.value = sharedPreferences.getBoolean("voice_feedback", true)
        _vibrationFeedback.value = sharedPreferences.getBoolean("vibration_feedback", true)
        _locationSharing.value = sharedPreferences.getBoolean("location_sharing", false)
    }
    
    private fun saveSettings() {
        sharedPreferences.edit().apply {
            putString("language", _currentLanguage.value)
            putFloat("font_size", _fontSize.value ?: 16f)
            putBoolean("high_contrast", _highContrastMode.value ?: false)
            putBoolean("voice_feedback", _voiceFeedback.value ?: true)
            putBoolean("vibration_feedback", _vibrationFeedback.value ?: true)
            putBoolean("location_sharing", _locationSharing.value ?: false)
            apply()
        }
    }
    
    private fun getSystemLanguage(): String {
        val locale = Locale.getDefault()
        return if (locale.language == "zh") "zh" else "en"
    }
}
package com.smartcane.guardian.ui.activities

import android.content.res.Configuration
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.smartcane.guardian.databinding.ActivitySettingsBinding
import com.smartcane.guardian.ui.viewmodels.SettingsViewModel
import java.util.*

class SettingsActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivitySettingsBinding
    private lateinit var viewModel: SettingsViewModel
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        viewModel = ViewModelProvider(this)[SettingsViewModel::class.java]
        viewModel.initialize(this)
        
        setupToolbar()
        setupLanguageToggle()
        setupAccessibilitySettings()
        observeViewModel()
    }
    
    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }
    
    private fun setupLanguageToggle() {
        binding.btnChinese.setOnClickListener {
            setLanguage("zh")
        }
        
        binding.btnEnglish.setOnClickListener {
            setLanguage("en")
        }
    }
    
    private fun setupAccessibilitySettings() {
        binding.sliderFontSize.addOnChangeListener { _, value, _ ->
            viewModel.setFontSize(value)
        }
        
        binding.switchHighContrast.setOnCheckedChangeListener { _, isChecked ->
            viewModel.setHighContrastMode(isChecked)
        }
        
        binding.switchVoiceFeedback.setOnCheckedChangeListener { _, isChecked ->
            viewModel.setVoiceFeedback(isChecked)
        }
        
        binding.switchVibrationFeedback.setOnCheckedChangeListener { _, isChecked ->
            viewModel.setVibrationFeedback(isChecked)
        }
    }
    
    private fun observeViewModel() {
        viewModel.currentLanguage.observe(this) { language ->
            updateLanguageButtons(language)
        }
        
        viewModel.fontSize.observe(this) { size ->
            binding.sliderFontSize.value = size
        }
        
        viewModel.highContrastMode.observe(this) { enabled ->
            binding.switchHighContrast.isChecked = enabled
        }
        
        viewModel.voiceFeedback.observe(this) { enabled ->
            binding.switchVoiceFeedback.isChecked = enabled
        }
        
        viewModel.vibrationFeedback.observe(this) { enabled ->
            binding.switchVibrationFeedback.isChecked = enabled
        }
    }
    
    private fun setLanguage(language: String) {
        viewModel.setLanguage(language)
        recreateActivity()
    }
    
    private fun updateLanguageButtons(currentLanguage: String) {
        if (currentLanguage == "zh") {
            binding.btnChinese.setBackgroundResource(com.smartcane.guardian.R.drawable.language_button_selected)
            binding.btnEnglish.setBackgroundResource(com.smartcane.guardian.R.drawable.language_button_unselected)
        } else {
            binding.btnChinese.setBackgroundResource(com.smartcane.guardian.R.drawable.language_button_unselected)
            binding.btnEnglish.setBackgroundResource(com.smartcane.guardian.R.drawable.language_button_selected)
        }
    }
    
    private fun recreateActivity() {
        val locale = if (viewModel.currentLanguage.value == "zh") {
            Locale.CHINESE
        } else {
            Locale.ENGLISH
        }
        
        val config = Configuration(resources.configuration)
        config.setLocale(locale)
        resources.updateConfiguration(config, resources.displayMetrics)
        
        recreate()
    }
}
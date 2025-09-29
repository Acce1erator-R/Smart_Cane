package com.smartcane.guardian.ui.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.smartcane.guardian.R
import com.smartcane.guardian.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupBottomNavigation()
        setupClickListeners()
    }
    
    private fun setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    // Already on home
                    true
                }
                R.id.nav_monitor -> {
                    startActivity(Intent(this, AlertDetailActivity::class.java))
                    true
                }
                R.id.nav_devices -> {
                    startActivity(Intent(this, DeviceStatusActivity::class.java))
                    true
                }
                R.id.nav_reports -> {
                    startActivity(Intent(this, AnalyticsActivity::class.java))
                    true
                }
                R.id.nav_profile -> {
                    startActivity(Intent(this, SettingsActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
    
    private fun setupClickListeners() {
        // SOS FAB
        binding.fabSos.setOnClickListener {
            startActivity(Intent(this, SOSContactsActivity::class.java))
        }
        
        // Quick access cards
        binding.cardAlerts.setOnClickListener {
            startActivity(Intent(this, AlertDetailActivity::class.java))
        }
        
        binding.cardRoutePlayback.setOnClickListener {
            startActivity(Intent(this, RoutePlaybackActivity::class.java))
        }
        
        binding.cardHazardZones.setOnClickListener {
            startActivity(Intent(this, HazardZonesActivity::class.java))
        }
        
        binding.cardSemanticQuery.setOnClickListener {
            startActivity(Intent(this, SemanticQueryActivity::class.java))
        }
        
        // AI Agent quick access
        binding.btnDecisionLog.setOnClickListener {
            startActivity(Intent(this, DecisionLogActivity::class.java))
        }
        
        binding.btnModelTraining.setOnClickListener {
            startActivity(Intent(this, ModelTrainingActivity::class.java))
        }
        
        binding.btnHabitConfig.setOnClickListener {
            startActivity(Intent(this, HabitConfigActivity::class.java))
        }
    }
}
package com.smartcane.guardian.ui.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.smartcane.guardian.databinding.ActivityHabitConfigBinding

class HabitConfigActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityHabitConfigBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHabitConfigBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupToolbar()
        setupDragDropLists()
        setupSaveButton()
    }
    
    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }
    
    private fun setupDragDropLists() {
        // Setup priority preferences list
        binding.recyclerViewPriorities.layoutManager = LinearLayoutManager(this)
        // TODO: Setup drag-and-drop adapter for priority list
        
        val itemTouchHelper = ItemTouchHelper(object : ItemTouchHelper.SimpleCallback(
            ItemTouchHelper.UP or ItemTouchHelper.DOWN,
            0
        ) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean {
                // TODO: Handle item move in priority list
                return true
            }
            
            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                // Not used for priority list
            }
        })
        
        itemTouchHelper.attachToRecyclerView(binding.recyclerViewPriorities)
        
        // Setup route preferences
        setupRoutePreferences()
        
        // Setup notification preferences
        setupNotificationPreferences()
    }
    
    private fun setupRoutePreferences() {
        binding.switchAvoidCrowds.setOnCheckedChangeListener { _, isChecked ->
            // TODO: Update avoid crowds preference
        }
        
        binding.switchAvoidConstruction.setOnCheckedChangeListener { _, isChecked ->
            // TODO: Update avoid construction preference
        }
        
        binding.switchPreferSidewalks.setOnCheckedChangeListener { _, isChecked ->
            // TODO: Update prefer sidewalks preference
        }
        
        binding.sliderWalkingSpeed.addOnChangeListener { _, value, _ ->
            binding.tvWalkingSpeedValue.text = "${value.toInt()} km/h"
            // TODO: Update walking speed preference
        }
    }
    
    private fun setupNotificationPreferences() {
        binding.switchVoiceAlerts.setOnCheckedChangeListener { _, isChecked ->
            // TODO: Update voice alerts preference
        }
        
        binding.switchVibrationAlerts.setOnCheckedChangeListener { _, isChecked ->
            // TODO: Update vibration alerts preference
        }
        
        binding.switchLocationSharing.setOnCheckedChangeListener { _, isChecked ->
            // TODO: Update location sharing preference
        }
    }
    
    private fun setupSaveButton() {
        binding.btnSaveHabits.setOnClickListener {
            saveHabitConfiguration()
        }
        
        binding.btnResetDefaults.setOnClickListener {
            resetToDefaults()
        }
    }
    
    private fun saveHabitConfiguration() {
        // TODO: Save all habit configuration changes
        finish()
    }
    
    private fun resetToDefaults() {
        // TODO: Reset all preferences to default values
    }
}
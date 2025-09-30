package com.smartcane.guardian.ui.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.smartcane.guardian.databinding.ActivityHazardZonesBinding

class HazardZonesActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityHazardZonesBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHazardZonesBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupToolbar()
        setupMapView()
        setupHazardList()
    }
    
    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }
    
    private fun setupMapView() {
        // TODO: Initialize map with hazard zones overlay
        // Red pins for static hazards, yellow arcs for vehicles
    }
    
    private fun setupHazardList() {
        binding.recyclerViewHazards.layoutManager = LinearLayoutManager(this)
        // TODO: Setup hazards adapter with expandable cards
        
        // Toggle view buttons
        binding.btnMapView.setOnClickListener {
            binding.mapContainer.visibility = android.view.View.VISIBLE
            binding.recyclerViewHazards.visibility = android.view.View.GONE
        }
        
        binding.btnListView.setOnClickListener {
            binding.mapContainer.visibility = android.view.View.GONE
            binding.recyclerViewHazards.visibility = android.view.View.VISIBLE
        }
    }
}
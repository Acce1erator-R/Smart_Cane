package com.smartcane.guardian.ui.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.smartcane.guardian.databinding.ActivityDecisionLogBinding

class DecisionLogActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityDecisionLogBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDecisionLogBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupToolbar()
        setupDecisionLog()
        setupFilters()
    }
    
    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }
    
    private fun setupDecisionLog() {
        binding.recyclerViewDecisions.layoutManager = LinearLayoutManager(this)
        // TODO: Setup decision log adapter with expandable timeline cards
    }
    
    private fun setupFilters() {
        // Filter by decision type
        binding.chipFilterNavigation.setOnClickListener {
            filterDecisions("navigation")
        }
        
        binding.chipFilterHazard.setOnClickListener {
            filterDecisions("hazard")
        }
        
        binding.chipFilterRoute.setOnClickListener {
            filterDecisions("route")
        }
        
        binding.chipFilterAll.setOnClickListener {
            filterDecisions("all")
        }
        
        // Refresh button
        binding.btnRefresh.setOnClickListener {
            refreshDecisionLog()
        }
    }
    
    private fun filterDecisions(type: String) {
        // TODO: Filter decision log by type
    }
    
    private fun refreshDecisionLog() {
        // TODO: Refresh decision log data
    }
}
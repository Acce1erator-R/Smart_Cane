package com.smartcane.guardian.ui.activities

import android.os.Bundle
import android.widget.SeekBar
import androidx.appcompat.app.AppCompatActivity
import com.smartcane.guardian.databinding.ActivityRoutePlaybackBinding

class RoutePlaybackActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityRoutePlaybackBinding
    private var isPlaying = false
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRoutePlaybackBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupToolbar()
        setupMapView()
        setupMediaControls()
    }
    
    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }
    
    private fun setupMapView() {
        // TODO: Initialize map with route data
    }
    
    private fun setupMediaControls() {
        // Play/Pause button
        binding.btnPlayPause.setOnClickListener {
            isPlaying = !isPlaying
            updatePlayPauseButton()
        }
        
        // Timeline scrubber
        binding.seekBarTimeline.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                if (fromUser) {
                    // TODO: Update route playback position
                    binding.tvCurrentTime.text = formatTime(progress)
                }
            }
            
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })
        
        // Speed control
        binding.btnSpeedControl.setOnClickListener {
            // TODO: Cycle through playback speeds (0.5x, 1x, 2x, 4x)
        }
    }
    
    private fun updatePlayPauseButton() {
        // TODO: Update play/pause icon based on state
    }
    
    private fun formatTime(seconds: Int): String {
        val minutes = seconds / 60
        val remainingSeconds = seconds % 60
        return String.format("%02d:%02d", minutes, remainingSeconds)
    }
}
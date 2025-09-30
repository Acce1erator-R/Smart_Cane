package com.smartcane.guardian.ui.activities

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.smartcane.guardian.R
import com.smartcane.guardian.databinding.ActivitySemanticQueryBinding

class SemanticQueryActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivitySemanticQueryBinding
    private var isRecording = false
    
    companion object {
        private const val RECORD_AUDIO_REQUEST_CODE = 1001
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySemanticQueryBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupToolbar()
        setupVoiceInput()
        setupQueryHistory()
    }
    
    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }
    
    private fun setupVoiceInput() {
        // Voice record button
        binding.fabVoiceInput.setOnClickListener {
            if (checkAudioPermission()) {
                toggleVoiceRecording()
            } else {
                requestAudioPermission()
            }
        }
        
        // Send query button
        binding.btnSendQuery.setOnClickListener {
            val query = binding.etQueryInput.text.toString()
            if (query.isNotEmpty()) {
                processQuery(query)
            }
        }
        
        // Quick suggestion chips
        binding.chipNearbyRestaurants.setOnClickListener {
            binding.etQueryInput.setText("附近有什么餐厅？")
        }
        
        binding.chipSafeRoute.setOnClickListener {
            binding.etQueryInput.setText("帮我找一条安全的回家路线")
        }
        
        binding.chipWeatherInfo.setOnClickListener {
            binding.etQueryInput.setText("今天天气怎么样？")
        }
    }
    
    private fun setupQueryHistory() {
        // TODO: Setup query history RecyclerView
    }
    
    private fun toggleVoiceRecording() {
        isRecording = !isRecording
        updateVoiceButton()
        
        if (isRecording) {
            startVoiceRecording()
        } else {
            stopVoiceRecording()
        }
    }
    
    private fun updateVoiceButton() {
        if (isRecording) {
            binding.fabVoiceInput.setImageResource(R.drawable.ic_stop)
            binding.tvVoiceStatus.text = "正在录音..."
            binding.tvVoiceStatus.visibility = android.view.View.VISIBLE
        } else {
            binding.fabVoiceInput.setImageResource(R.drawable.ic_microphone)
            binding.tvVoiceStatus.visibility = android.view.View.GONE
        }
    }
    
    private fun startVoiceRecording() {
        // TODO: Implement voice recording
    }
    
    private fun stopVoiceRecording() {
        // TODO: Stop recording and process speech-to-text
    }
    
    private fun processQuery(query: String) {
        // TODO: Send query to AI backend and display results
        binding.etQueryInput.text?.clear()
    }
    
    private fun checkAudioPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED
    }
    
    private fun requestAudioPermission() {
        ActivityCompat.requestPermissions(
            this,
            arrayOf(Manifest.permission.RECORD_AUDIO),
            RECORD_AUDIO_REQUEST_CODE
        )
    }
    
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == RECORD_AUDIO_REQUEST_CODE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                toggleVoiceRecording()
            }
        }
    }
}
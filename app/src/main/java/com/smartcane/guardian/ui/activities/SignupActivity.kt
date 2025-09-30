package com.smartcane.guardian.ui.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.smartcane.guardian.R
import com.smartcane.guardian.databinding.ActivitySignupBinding

class SignupActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivitySignupBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignupBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupClickListeners()
    }
    
    private fun setupClickListeners() {
        // Back button
        binding.btnBack.setOnClickListener {
            finish()
        }
        
        // Sign up button
        binding.btnSignup.setOnClickListener {
            // Simulate successful registration
            startActivity(Intent(this, MainActivity::class.java))
            finishAffinity()
        }
        
        // Send verification code
        binding.btnSendCode.setOnClickListener {
            // TODO: Implement SMS verification
            binding.btnSendCode.text = getString(R.string.send_code) + " (60s)"
            binding.btnSendCode.isEnabled = false
        }
        
        // Already have account
        binding.btnLogin.setOnClickListener {
            finish() // Go back to login
        }
    }
}
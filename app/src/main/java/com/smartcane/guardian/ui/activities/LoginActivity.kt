package com.smartcane.guardian.ui.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.smartcane.guardian.R
import com.smartcane.guardian.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityLoginBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupClickListeners()
    }
    
    private fun setupClickListeners() {
        // Login button
        binding.btnLogin.setOnClickListener {
            // Simulate login success - navigate to main activity
            startActivity(Intent(this, MainActivity::class.java))
            finishAffinity() // Clear login flow from back stack
        }
        
        // Sign up link
        binding.btnSignup.setOnClickListener {
            startActivity(Intent(this, SignupActivity::class.java))
        }
        
        // WeChat login
        binding.btnWechatLogin.setOnClickListener {
            // TODO: Implement WeChat login
            startActivity(Intent(this, MainActivity::class.java))
            finishAffinity()
        }
        
        // QQ login
        binding.btnQqLogin.setOnClickListener {
            // TODO: Implement QQ login
            startActivity(Intent(this, MainActivity::class.java))
            finishAffinity()
        }
        
        // Send verification code
        binding.btnSendCode.setOnClickListener {
            // TODO: Implement SMS verification
            binding.btnSendCode.text = getString(R.string.send_code) + " (60s)"
            binding.btnSendCode.isEnabled = false
        }
    }
}
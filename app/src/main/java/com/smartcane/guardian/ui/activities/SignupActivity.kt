package com.smartcane.guardian.ui.activities

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.smartcane.guardian.databinding.ActivitySignupBinding

class SignupActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignupBinding
    private var countDownTimer: CountDownTimer? = null
    private var isVerificationSent = false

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

        // Send verification code button
        binding.btnSendVerification.setOnClickListener {
            val phoneNumber = binding.etVerificationCode1.text.toString().trim()
            if (validatePhoneNumber(phoneNumber)) {
                sendVerificationCode(phoneNumber)
            }
        }

        // Resend code link
        binding.btnResendCode.setOnClickListener {
            if (!isVerificationSent) {
                val phoneNumber = binding.etVerificationCode1.text.toString().trim()
                if (validatePhoneNumber(phoneNumber)) {
                    sendVerificationCode(phoneNumber)
                }
            }
        }

        // Continue button
        binding.btnContinue.setOnClickListener {
            if (validateForm()) {
                // Simulate successful registration
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finishAffinity()
            }
        }

        // Login link
        binding.btnLogin.setOnClickListener {
            finish() // Go back to login activity
        }
    }

    private fun validatePhoneNumber(phoneNumber: String): Boolean {
        return if (phoneNumber.length == 11 && phoneNumber.startsWith("1")) {
            true
        } else {
            Toast.makeText(this, "请输入有效的11位手机号码", Toast.LENGTH_SHORT).show()
            false
        }
    }

    private fun sendVerificationCode(phoneNumber: String) {
        // TODO: Implement actual SMS verification service integration

        // Simulate sending verification code
        isVerificationSent = true
        startCountdownTimer()
        Toast.makeText(this, "验证码已发送至 $phoneNumber", Toast.LENGTH_SHORT).show()
    }

    private fun startCountdownTimer() {
        binding.btnSendVerification.isEnabled = false

        countDownTimer = object : CountDownTimer(60000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                val secondsRemaining = millisUntilFinished / 1000
                binding.btnSendVerification.text = "重新发送(${secondsRemaining}s)"
            }

            override fun onFinish() {
                binding.btnSendVerification.text = "发送验证码"
                binding.btnSendVerification.isEnabled = true
                isVerificationSent = false
            }
        }.start()
    }

    private fun validateForm(): Boolean {
        val phoneNumber = binding.phoneNumber1.text.toString().trim()
        val verificationCode = binding.etVerificationCode1.text.toString().trim()

        if (phoneNumber.isEmpty()) {
            Toast.makeText(this, "请输入手机号码", Toast.LENGTH_SHORT).show()
            return false
        }

        if (!validatePhoneNumber(phoneNumber)) {
            return false
        }

        if (verificationCode.isEmpty()) {
            Toast.makeText(this, "请输入验证码", Toast.LENGTH_SHORT).show()
            return false
        }

        if (verificationCode.length != 6) {
            Toast.makeText(this, "验证码必须是6位数字", Toast.LENGTH_SHORT).show()
            return false
        }

        if (!isVerificationSent) {
            Toast.makeText(this, "请先发送验证码", Toast.LENGTH_SHORT).show()
            return false
        }

        // TODO: Validate verification code with backend
        return true
    }

    override fun onDestroy() {
        super.onDestroy()
        countDownTimer?.cancel()
    }
}
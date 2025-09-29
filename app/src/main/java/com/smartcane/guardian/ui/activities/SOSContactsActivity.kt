package com.smartcane.guardian.ui.activities

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.smartcane.guardian.databinding.ActivitySosContactsBinding

class SOSContactsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySosContactsBinding

    companion object {
        private const val CALL_PHONE_REQUEST_CODE = 1001
        private const val SMS_PERMISSION_REQUEST_CODE = 1002
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySosContactsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupContactCards()
        setupEmergencyDataPackage()
        setupEmergencyTriggers()
        setupTestButton()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        binding.fabAddContact.setOnClickListener {
            showAddContactDialog()
        }
    }

    private fun setupContactCards() {
        // Contact 1: 四月八 (Family)
        binding.contact1CallButton.setOnClickListener {
            makeEmergencyCall("13800138001")
        }
        binding.contact1MessageButton.setOnClickListener {
            sendSMS("13800138001", "家庭紧急联系人：四月八")
        }

        // Contact 2: 陈真理医生 (Medical)
        binding.contact2CallButton.setOnClickListener {
            makeEmergencyCall("13900138002")
        }
        binding.contact2MessageButton.setOnClickListener {
            sendSMS("13900138002", "医疗紧急联系人：陈真理医生")
        }

        // Contact 3: 社区负责人 (Community)
        binding.contact3CallButton.setOnClickListener {
            makeEmergencyCall("4001234567")
        }
        binding.contact3MessageButton.setOnClickListener {
            sendSMS("4001234567", "社区紧急联系人")
        }

        // Contact 4: 紧急服务 (Emergency)
        binding.contact4CallButton.setOnClickListener {
            makeEmergencyCall("120")
        }
        binding.contact4MessageButton.setOnClickListener {
            sendSMS("120", "紧急医疗服务")
        }

        // TODO: Implement drag and drop reordering functionality
        // TODO: Load actual contact data from database/preferences
    }

    private fun setupEmergencyDataPackage() {
        // TODO: Implement emergency data package functionality
        // - Audio recording playback
        // - GPS location data
        // - Medical history
        // - Route history
    }

    private fun setupEmergencyTriggers() {
        // TODO: Load and display current trigger settings
        // - Fall detection status
        // - No movement timeout
        // - Manual SOS setting
        // - Audio recording duration
    }

    private fun setupTestButton() {
        binding.btnTestEmergency.setOnClickListener {
            testEmergencySystem()
        }
    }

    private fun makeEmergencyCall(phoneNumber: String) {
        if (checkCallPermission()) {
            val callIntent = Intent(Intent.ACTION_CALL)
            callIntent.data = Uri.parse("tel:$phoneNumber")
            startActivity(callIntent)
        } else {
            requestCallPermission()
        }
    }

    private fun sendSMS(phoneNumber: String, contactName: String) {
        if (checkSmsPermission()) {
            val smsIntent = Intent(Intent.ACTION_SENDTO)
            smsIntent.data = Uri.parse("smsto:$phoneNumber")
            smsIntent.putExtra("sms_body", "紧急求助！我的当前位置是：[GPS坐标] - $contactName - 智能手杖守护者")
            startActivity(smsIntent)
        } else {
            requestSmsPermission()
        }
    }

    private fun testEmergencySystem() {
        // TODO: Implement test emergency system functionality
        // Send test message to all contacts
        val testMessage = "测试消息：智能手杖应急系统测试正常 - [当前时间]"
        // TODO: Send to all configured contacts
    }

    private fun showAddContactDialog() {
        // TODO: Show dialog to add new emergency contact
    }

    private fun checkCallPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.CALL_PHONE
        ) == PackageManager.PERMISSION_GRANTED
    }

    private fun checkSmsPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.SEND_SMS
        ) == PackageManager.PERMISSION_GRANTED
    }

    private fun requestCallPermission() {
        ActivityCompat.requestPermissions(
            this,
            arrayOf(Manifest.permission.CALL_PHONE),
            CALL_PHONE_REQUEST_CODE
        )
    }

    private fun requestSmsPermission() {
        ActivityCompat.requestPermissions(
            this,
            arrayOf(Manifest.permission.SEND_SMS),
            SMS_PERMISSION_REQUEST_CODE
        )
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        when (requestCode) {
            CALL_PHONE_REQUEST_CODE -> {
                if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    // Permission granted, can make calls
                }
            }
            SMS_PERMISSION_REQUEST_CODE -> {
                if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    // Permission granted, can send SMS
                }
            }
        }
    }
}
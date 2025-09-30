package com.smartcane.guardian.ui.activities

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.smartcane.guardian.databinding.ActivitySosContactsBinding

class SOSContactsActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivitySosContactsBinding
    
    companion object {
        private const val CALL_PHONE_REQUEST_CODE = 1001
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySosContactsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupToolbar()
        setupEmergencyButtons()
        setupContactsList()
        setupAddContact()
    }
    
    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }
    
    private fun setupEmergencyButtons() {
        // Emergency call buttons
        binding.btnCallPolice.setOnClickListener {
            makeEmergencyCall("110")
        }
        
        binding.btnCallMedical.setOnClickListener {
            makeEmergencyCall("120")
        }
        
        binding.btnCallFire.setOnClickListener {
            makeEmergencyCall("119")
        }
        
        // Quick contact buttons
        binding.btnCallFamily.setOnClickListener {
            // TODO: Call primary family contact
            makeEmergencyCall("13800138000")
        }
        
        binding.btnSendLocationSms.setOnClickListener {
            sendLocationSMS()
        }
    }
    
    private fun setupContactsList() {
        binding.recyclerViewContacts.layoutManager = LinearLayoutManager(this)
        // TODO: Setup emergency contacts adapter
    }
    
    private fun setupAddContact() {
        binding.fabAddContact.setOnClickListener {
            // TODO: Show add contact dialog
            showAddContactDialog()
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
    
    private fun sendLocationSMS() {
        // TODO: Send current location via SMS to emergency contacts
        val smsIntent = Intent(Intent.ACTION_SENDTO)
        smsIntent.data = Uri.parse("smsto:")
        smsIntent.putExtra("sms_body", "紧急求助！我的当前位置是：[GPS坐标] - 智能手杖守护者")
        startActivity(smsIntent)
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
    
    private fun requestCallPermission() {
        ActivityCompat.requestPermissions(
            this,
            arrayOf(Manifest.permission.CALL_PHONE),
            CALL_PHONE_REQUEST_CODE
        )
    }
    
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == CALL_PHONE_REQUEST_CODE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Permission granted, can make calls
            }
        }
    }
}
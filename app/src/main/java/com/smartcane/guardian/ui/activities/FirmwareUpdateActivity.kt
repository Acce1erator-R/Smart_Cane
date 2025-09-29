package com.smartcane.guardian.ui.activities

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.smartcane.guardian.databinding.ActivityFirmwareUpdateBinding

class FirmwareUpdateActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityFirmwareUpdateBinding
    private var updateProgress = 0
    private val handler = Handler(Looper.getMainLooper())
    private var isUpdating = false
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFirmwareUpdateBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupToolbar()
        setupUpdateInfo()
        setupUpdateControls()
    }
    
    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }
    
    private fun setupUpdateInfo() {
        // Current firmware info
        binding.tvCurrentVersion.text = "v1.2.3"
        binding.tvCurrentDate.text = "2024-01-15"
        
        // Available update info
        binding.tvNewVersion.text = "v1.3.0"
        binding.tvNewDate.text = "2024-02-01"
        binding.tvUpdateSize.text = "12.5 MB"
        
        // Update features list
        binding.tvUpdateFeatures.text = """
            • 改进的障碍物检测算法
            • 增强的语音反馈功能
            • 修复了连接稳定性问题
            • 新增导航精度优化
            • 电池续航性能提升
        """.trimIndent()
    }
    
    private fun setupUpdateControls() {
        binding.btnStartUpdate.setOnClickListener {
            if (!isUpdating) {
                startFirmwareUpdate()
            }
        }
        
        binding.btnCheckUpdates.setOnClickListener {
            checkForUpdates()
        }
        
        binding.btnUpdateLater.setOnClickListener {
            finish()
        }
    }
    
    private fun startFirmwareUpdate() {
        isUpdating = true
        binding.btnStartUpdate.isEnabled = false
        binding.btnUpdateLater.isEnabled = false
        binding.updateProgressContainer.visibility = android.view.View.VISIBLE
        binding.tvUpdateStatus.text = "正在下载更新..."
        
        simulateUpdateProgress()
    }
    
    private fun simulateUpdateProgress() {
        val progressRunnable = object : Runnable {
            override fun run() {
                if (isUpdating && updateProgress < 100) {
                    updateProgress += 1
                    binding.progressUpdate.progress = updateProgress
                    binding.tvUpdateProgress.text = "$updateProgress%"
                    
                    // Update status text based on progress
                    when (updateProgress) {
                        in 1..30 -> binding.tvUpdateStatus.text = "正在下载更新..."
                        in 31..60 -> binding.tvUpdateStatus.text = "正在验证固件..."
                        in 61..90 -> binding.tvUpdateStatus.text = "正在安装更新..."
                        in 91..99 -> binding.tvUpdateStatus.text = "正在完成安装..."
                    }
                    
                    handler.postDelayed(this, 100) // Update every 100ms
                } else if (updateProgress >= 100) {
                    finishUpdate()
                }
            }
        }
        handler.post(progressRunnable)
    }
    
    private fun finishUpdate() {
        isUpdating = false
        binding.tvUpdateStatus.text = "更新完成！"
        binding.tvUpdateProgress.text = "100%"
        
        // Update current version info
        binding.tvCurrentVersion.text = "v1.3.0"
        binding.tvCurrentDate.text = "2024-02-01"
        
        // Hide update available section
        binding.updateAvailableSection.visibility = android.view.View.GONE
        binding.updateCompletedSection.visibility = android.view.View.VISIBLE
        
        binding.btnUpdateLater.text = "完成"
        binding.btnUpdateLater.isEnabled = true
    }
    
    private fun checkForUpdates() {
        // TODO: Check for firmware updates from server
        binding.tvUpdateStatus.text = "正在检查更新..."
        
        handler.postDelayed({
            binding.tvUpdateStatus.text = "已是最新版本"
        }, 2000)
    }
}
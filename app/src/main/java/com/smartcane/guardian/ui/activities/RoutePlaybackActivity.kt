package com.smartcane.guardian.ui.activities

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.SeekBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.smartcane.guardian.databinding.ActivityRoutePlaybackBinding
import java.text.SimpleDateFormat
import java.util.*

class RoutePlaybackActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRoutePlaybackBinding
    private var isPlaying = false
    private var isHeatmapEnabled = true
    private val dateFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
    private var startTime = 9 * 60 // 9:00 in minutes
    private var endTime = 12 * 60  // 12:00 in minutes

    companion object {
        private const val RECORD_AUDIO_REQUEST_CODE = 1001
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRoutePlaybackBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupMapView()
        setupMediaControls()
        setupVoiceQuery()
        setupRouteActivities()
        initTimeDisplay()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun setupMapView() {
        // TODO: Initialize map with route data
        binding.mapContainer.setOnClickListener {
            Toast.makeText(this, "地图视图点击", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupMediaControls() {
        // Play/Pause button
        binding.btnPlayPause1.setOnClickListener {
            isPlaying = !isPlaying
            updatePlayPauseButton()
            if (isPlaying) {
                startPlayback()
            } else {
                pausePlayback()
            }
        }

        // Heatmap switch
        binding.switchHeatmap.setOnCheckedChangeListener { _, isChecked ->
            isHeatmapEnabled = isChecked
            toggleHeatmap(isHeatmapEnabled)
        }

        // Timeline scrubber
        binding.seekBarTimeline.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                if (fromUser) {
                    updateTimeDisplay(progress)
                    updatePercentage(progress)
                    updateMapPosition(progress)
                }
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })
    }

    private fun setupVoiceQuery() {
        // Voice query button
        binding.btnPlayPause.setOnClickListener {
            if (checkAudioPermission()) {
                toggleVoiceRecording()
            } else {
                requestAudioPermission()
            }
        }
    }

    private fun setupRouteActivities() {
        // Route activity items click listeners
        val activities = listOf(
            binding.root.findViewById<android.widget.LinearLayout>(R.id.activity_obstacle),
            binding.root.findViewById<android.widget.LinearLayout>(R.id.activity_crossing),
            binding.root.findViewById<android.widget.LinearLayout>(R.id.activity_destination)
        )

        activities.forEachIndexed { index, activityLayout ->
            activityLayout?.setOnClickListener {
                val activityTypes = listOf("路障检测", "安全过街", "到达目的地")
                val activityTimes = listOf("09:23", "09:45", "11:12")
                seekToActivityTime(activityTimes[index])
            }
        }
    }

    private fun initTimeDisplay() {
        // Set initial time values
        binding.tvStartTime.text = formatMinutesToTime(startTime)
        binding.tvEndTime.text = formatMinutesToTime(endTime)
        updateTimeDisplay(binding.seekBarTimeline.progress)
        updatePercentage(binding.seekBarTimeline.progress)
    }

    private fun updateTimeDisplay(progress: Int) {
        // Calculate current time based on progress (0-100)
        val totalDuration = endTime - startTime
        val currentMinutes = startTime + (totalDuration * progress / 100)
        binding.tvCurrentTime.text = "Current: ${formatMinutesToTime(currentMinutes)}"
    }

    private fun updatePercentage(progress: Int) {
        binding.tvPercentage.text = "$progress% Complete"
    }

    private fun updatePlayPauseButton() {
        val iconRes = if (isPlaying) com.smartcane.guardian.R.drawable.ic_pause
        else com.smartcane.guardian.R.drawable.ic_play
        binding.btnPlayPause1.setImageResource(iconRes)
    }

    private fun startPlayback() {
        // TODO: Implement route playback
        Toast.makeText(this, "开始播放路线", Toast.LENGTH_SHORT).show()
    }

    private fun pausePlayback() {
        // TODO: Pause route playback
        Toast.makeText(this, "暂停播放", Toast.LENGTH_SHORT).show()
    }

    private fun toggleHeatmap(enabled: Boolean) {
        // TODO: Toggle heatmap overlay
        Toast.makeText(this, if (enabled) "热力图已开启" else "热力图已关闭", Toast.LENGTH_SHORT).show()
    }

    private fun updateMapPosition(progress: Int) {
        // TODO: Update map position based on progress
        val totalDuration = endTime - startTime
        val currentMinutes = startTime + (totalDuration * progress / 100)
        Toast.makeText(this, "定位到时间: ${formatMinutesToTime(currentMinutes)}", Toast.LENGTH_SHORT).show()
    }

    private fun toggleVoiceRecording() {
        // TODO: Implement voice recording for semantic query
        Toast.makeText(this, "语音查询功能", Toast.LENGTH_SHORT).show()
    }

    private fun seekToActivityTime(time: String) {
        // Parse time string like "09:23" to minutes
        val parts = time.split(":")
        val minutes = parts[0].toInt() * 60 + parts[1].toInt()

        // Calculate progress percentage
        val totalDuration = endTime - startTime
        val progress = ((minutes - startTime) * 100 / totalDuration).coerceIn(0, 100)

        binding.seekBarTimeline.progress = progress
        updateTimeDisplay(progress)
        updatePercentage(progress)
        updateMapPosition(progress)
    }

    private fun formatMinutesToTime(minutes: Int): String {
        val hours = minutes / 60
        val mins = minutes % 60
        return String.format(Locale.getDefault(), "%02d:%02d", hours, mins)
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
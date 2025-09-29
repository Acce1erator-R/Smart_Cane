package com.smartcane.guardian.ui.activities

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.smartcane.guardian.databinding.ActivityModelTrainingBinding
import java.text.SimpleDateFormat
import java.util.*

class ModelTrainingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityModelTrainingBinding
    private val handler = Handler(Looper.getMainLooper())
    private var isTraining = false
    private var trainingProgress = 0

    // 模拟数据
    private val modelMetrics = mapOf(
        "目标检测" to 65,
        "音频分类" to 80,
        "模式识别" to 45
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityModelTrainingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupViews()
        setupButtons()
        updateTrainingEstimate()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener { finish() }
    }

    private fun setupViews() {
        // 初始化卡片数据
        binding.textView3.text = "94%"
        binding.textView4.text = "1247"
        binding.textView5.text = "+2.3%"

        // 初始化进度条
        binding.apply {
            // 第一个进度条
            progressTraining1.progress = modelMetrics["目标检测"] ?: 0
            // 第二个进度条
            progressTraining2.progress = modelMetrics["音频分类"] ?: 0
            // 第三个进度条
            progressTraining3.progress = modelMetrics["模式识别"] ?: 0
        }
    }

    private fun setupButtons() {
        binding.btnBottomPrimary.setOnClickListener {
            if (!isTraining) {
                startTraining()
            } else {
                stopTraining()
            }
        }

        binding.btnBottomSecondary.setOnClickListener {
            // 模拟导出数据
            binding.tvTrainingStatus.text = "训练数据已导出"
        }

        binding.uploadButton.setOnClickListener {
            // 模拟文件选择
            binding.textView.text = "文件已选择: dataset_v3.zip"
        }
    }

    private fun startTraining() {
        isTraining = true
        binding.btnBottomPrimary.text = "停止训练"
        trainingProgress = 0
        binding.updateProgressContainer.visibility = android.view.View.VISIBLE

        // 模拟训练进度
        simulateTrainingProgress()
    }

    private fun stopTraining() {
        isTraining = false
        binding.btnBottomPrimary.text = "开始人工训练"
        handler.removeCallbacksAndMessages(null)
        binding.tvTrainingStatus.text = "训练已停止"
    }

    private fun simulateTrainingProgress() {
        val progressRunnable = object : Runnable {
            override fun run() {
                if (isTraining && trainingProgress < 100) {
                    trainingProgress += 2
                    binding.progressTraining.progress = trainingProgress
                    binding.tvProgressPercent.text = "$trainingProgress%"

                    // 更新所有指标
                    updateTrainingMetrics()
                    updateTrainingEstimate()

                    handler.postDelayed(this, 200) // 每200ms更新一次
                } else if (trainingProgress >= 100) {
                    stopTraining()
                    binding.tvTrainingStatus.text = "训练完成!"
                }
            }
        }
        handler.post(progressRunnable)
    }

    private fun updateTrainingMetrics() {
        // 模拟训练过程中的指标变化
        val accuracy = (94 + (trainingProgress * 0.1)).toInt()
        val samples = 1247 + trainingProgress * 5
        val improvement = 2.3 + trainingProgress * 0.05

        binding.textView3.text = "$accuracy%"
        binding.textView4.text = samples.toString()
        binding.textView5.text = "+${"%.1f".format(improvement)}%"

        // 更新进度条
        binding.progressTraining1.progress = (modelMetrics["目标检测"] ?: 0) + (trainingProgress / 2)
        binding.progressTraining2.progress = (modelMetrics["音频分类"] ?: 0) + (trainingProgress / 3)
        binding.progressTraining3.progress = (modelMetrics["模式识别"] ?: 0) + (trainingProgress / 4)
    }

    private fun updateTrainingEstimate() {
        // 计算预计完成时间（当前时间 + 剩余进度时间）
        val remainingTime = ((100 - trainingProgress) * 200) / 1000 // 转换为秒
        val calendar = Calendar.getInstance()
        calendar.add(Calendar.SECOND, remainingTime)

        val dateFormat = SimpleDateFormat("yyyy年MM月dd日 HH:mm", Locale.getDefault())
        binding.tvEstimatedTime.text = dateFormat.format(calendar.time)
    }

    override fun onDestroy() {
        handler.removeCallbacksAndMessages(null)
        super.onDestroy()
    }
}
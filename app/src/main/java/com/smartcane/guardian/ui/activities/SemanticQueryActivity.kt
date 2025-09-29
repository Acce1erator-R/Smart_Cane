package com.smartcane.guardian.ui.activities

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.smartcane.guardian.R
import com.smartcane.guardian.databinding.ActivitySemanticQueryBinding

class SemanticQueryActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySemanticQueryBinding

    companion object {
        private const val RECORD_AUDIO_REQUEST_CODE = 1001
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySemanticQueryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupSearchInput()
        setupEventLogs()
        setupTriggers()
        setupBottomButtons()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun setupSearchInput() {
        // 搜索框发送按钮（假设有发送图标或回车键功能）
        binding.searchInput.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == android.view.inputmethod.EditorInfo.IME_ACTION_SEND) {
                val query = binding.searchInput.text.toString()
                if (query.isNotEmpty()) {
                    processQuery(query)
                    return@setOnEditorActionListener true
                }
            }
            false
        }
    }

    private fun setupEventLogs() {
        // 事件日志点击处理（如果需要）
        val eventLogs = listOf(
            binding.root.findViewById<android.widget.LinearLayout>(R.id.event_log_1),
            binding.root.findViewById<android.widget.LinearLayout>(R.id.event_log_2),
            binding.root.findViewById<android.widget.LinearLayout>(R.id.event_log_3),
            binding.root.findViewById<android.widget.LinearLayout>(R.id.event_log_4)
        )

        eventLogs.forEachIndexed { index, logLayout ->
            logLayout?.setOnClickListener {
                val events = listOf(
                    "到达超市入口",
                    "通过十字路口",
                    "前方施工",
                    "到达药店"
                )
                val query = "关于${events[index]}的详细信息"
                binding.searchInput.setText(query)
            }
        }
    }

    private fun setupTriggers() {
        // 场景触发器点击处理
        val triggers = listOf(
            binding.root.findViewById<com.google.android.material.card.MaterialCardView>(R.id.trigger_bus_stop),
            binding.root.findViewById<com.google.android.material.card.MaterialCardView>(R.id.trigger_crosswalk),
            binding.root.findViewById<com.google.android.material.card.MaterialCardView>(R.id.trigger_store),
            binding.root.findViewById<com.google.android.material.card.MaterialCardView>(R.id.trigger_pharmacy)
        )

        val triggerQueries = listOf(
            "附近的公交车站在哪里？",
            "如何安全通过十字路口？",
            "附近有什么商店？",
            "最近的药店在哪里？"
        )

        triggers.forEachIndexed { index, triggerCard ->
            triggerCard?.setOnClickListener {
                binding.searchInput.setText(triggerQueries[index])
                processQuery(triggerQueries[index])
            }
        }
    }

    private fun setupBottomButtons() {
        // 导出数据按钮
        binding.btnExportData.setOnClickListener {
            exportData()
        }

        // 生成报告按钮
        binding.btnGenerateReport.setOnClickListener {
            generateReport()
        }
    }

    private fun processQuery(query: String) {
        // TODO: 发送查询到AI后端并显示结果
        Toast.makeText(this, "搜索: $query", Toast.LENGTH_SHORT).show()

        // 模拟处理结果
        when {
            query.contains("餐厅") || query.contains("吃饭") -> {
                showSearchResult("附近餐厅: 麦当劳(200米), 肯德基(300米), 星巴克(150米)")
            }
            query.contains("路线") || query.contains("回家") -> {
                showSearchResult("安全回家路线: 直行500米后右转, 避开施工区域")
            }
            query.contains("天气") -> {
                showSearchResult("今天天气: 晴, 25°C, 微风, 适宜外出")
            }
            query.contains("公交") || query.contains("车站") -> {
                showSearchResult("附近公交站: 人民路站(150米), 有5路、10路公交车")
            }
            query.contains("十字路口") -> {
                showSearchResult("十字路口注意事项: 请等待绿灯, 注意来往车辆")
            }
            query.contains("商店") -> {
                showSearchResult("附近商店: 便利店(100米), 超市(250米), 药店(300米)")
            }
            query.contains("药店") -> {
                showSearchResult("最近药店: 百姓大药房(300米), 营业时间: 8:00-22:00")
            }
            else -> {
                showSearchResult("已收到您的查询: \"$query\"，正在处理中...")
            }
        }
    }

    private fun showSearchResult(result: String) {
        // TODO: 在界面中显示搜索结果
        Toast.makeText(this, result, Toast.LENGTH_LONG).show()
    }

    private fun exportData() {
        // TODO: 实现数据导出功能
        Toast.makeText(this, "数据导出功能开发中", Toast.LENGTH_SHORT).show()
    }

    private fun generateReport() {
        // TODO: 实现报告生成功能
        Toast.makeText(this, "报告生成功能开发中", Toast.LENGTH_SHORT).show()
    }

    // 以下为原有的语音相关功能（根据需求保留或移除）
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
                // 权限 granted
            }
        }
    }
}
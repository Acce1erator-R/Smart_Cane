package com.smartcane.guardian.ui.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.charts.RadarChart
import com.github.mikephil.charting.data.*
import com.github.mikephil.charting.utils.ColorTemplate
import com.smartcane.guardian.R
import com.smartcane.guardian.databinding.ActivityAnalyticsBinding

class AnalyticsActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityAnalyticsBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAnalyticsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupToolbar()
        setupTimeRangeSelector()
        setupCharts()
        setupReportGeneration()
    }
    
    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }
    
    private fun setupTimeRangeSelector() {
        binding.chipWeekly.setOnClickListener {
            loadDataForTimeRange("weekly")
        }
        
        binding.chipMonthly.setOnClickListener {
            loadDataForTimeRange("monthly")
        }
        
        binding.chipYearly.setOnClickListener {
            loadDataForTimeRange("yearly")
        }
    }
    
    private fun setupCharts() {
        setupLineChart()
        setupBarChart()
        setupPieChart()
        setupRadarChart()
    }
    
    private fun setupLineChart() {
        val entries = listOf(
            Entry(0f, 2f),
            Entry(1f, 4f),
            Entry(2f, 6f),
            Entry(3f, 3f),
            Entry(4f, 7f),
            Entry(5f, 5f),
            Entry(6f, 8f)
        )
        
        val dataSet = LineDataSet(entries, "每日步数 (千步)")
        dataSet.color = getColor(R.color.primary)
        dataSet.setCircleColor(getColor(R.color.primary))
        dataSet.lineWidth = 2f
        dataSet.circleRadius = 4f
        
        val lineData = LineData(dataSet)
        binding.chartSteps.data = lineData
        binding.chartSteps.description.isEnabled = false
        binding.chartSteps.invalidate()
    }
    
    private fun setupBarChart() {
        val entries = listOf(
            BarEntry(0f, 12f),
            BarEntry(1f, 8f),
            BarEntry(2f, 15f),
            BarEntry(3f, 6f),
            BarEntry(4f, 20f),
            BarEntry(5f, 3f),
            BarEntry(6f, 9f)
        )
        
        val dataSet = BarDataSet(entries, "每日警报数量")
        dataSet.colors = ColorTemplate.MATERIAL_COLORS.toList()
        
        val barData = BarData(dataSet)
        binding.chartAlerts.data = barData
        binding.chartAlerts.description.isEnabled = false
        binding.chartAlerts.invalidate()
    }
    
    private fun setupPieChart() {
        val entries = listOf(
            PieEntry(40f, "安全路径"),
            PieEntry(30f, "警告区域"),
            PieEntry(20f, "交通路口"),
            PieEntry(10f, "施工区域")
        )
        
        val dataSet = PieDataSet(entries, "路径类型分布")
        dataSet.colors = listOf(
            getColor(R.color.success),
            getColor(R.color.warning),
            getColor(R.color.primary),
            getColor(R.color.danger)
        )
        
        val pieData = PieData(dataSet)
        binding.chartRouteTypes.data = pieData
        binding.chartRouteTypes.description.isEnabled = false
        binding.chartRouteTypes.invalidate()
    }
    
    private fun setupRadarChart() {
        val entries = listOf(
            RadarEntry(8f),  // 导航准确性
            RadarEntry(7f),  // 障碍检测
            RadarEntry(9f),  // 响应速度
            RadarEntry(6f),  // 电池续航
            RadarEntry(8f),  // 连接稳定性
            RadarEntry(7f)   // 用户满意度
        )
        
        val dataSet = RadarDataSet(entries, "设备性能评分")
        dataSet.color = getColor(R.color.primary)
        dataSet.fillColor = getColor(R.color.primary)
        dataSet.setDrawFilled(true)
        dataSet.fillAlpha = 180
        
        val radarData = RadarData(dataSet)
        binding.chartPerformance.data = radarData
        binding.chartPerformance.description.isEnabled = false
        binding.chartPerformance.invalidate()
    }
    
    private fun setupReportGeneration() {
        binding.btnGenerateWeeklyReport.setOnClickListener {
            generateReport("weekly")
        }
        
        binding.btnGenerateMonthlyReport.setOnClickListener {
            generateReport("monthly")
        }
        
        binding.btnExportData.setOnClickListener {
            exportData()
        }
    }
    
    private fun loadDataForTimeRange(range: String) {
        // TODO: Load analytics data for selected time range
        // Refresh all charts with new data
    }
    
    private fun generateReport(type: String) {
        // TODO: Generate and share analytics report
        val reportText = when (type) {
            "weekly" -> "周报告已生成"
            "monthly" -> "月报告已生成"
            else -> "报告已生成"
        }
        
        // Show success message
        android.widget.Toast.makeText(this, reportText, android.widget.Toast.LENGTH_SHORT).show()
    }
    
    private fun exportData() {
        // TODO: Export analytics data to CSV or PDF
        android.widget.Toast.makeText(this, "数据导出完成", android.widget.Toast.LENGTH_SHORT).show()
    }
}
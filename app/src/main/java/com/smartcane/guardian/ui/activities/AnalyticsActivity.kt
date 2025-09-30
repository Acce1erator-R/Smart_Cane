package com.smartcane.guardian.ui.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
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
        setupDailyStepsBarChart()
        setupAlertsPieChart()
        setupRoutesPieChart()
    }

    /**
     * 配置每日步数柱状图
     */
    private fun setupDailyStepsBarChart() {
        val entries = ArrayList<BarEntry>()
        entries.add(BarEntry(0f, 4000f))
        entries.add(BarEntry(1f, 6000f))
        entries.add(BarEntry(2f, 8000f))
        entries.add(BarEntry(3f, 10000f))
        entries.add(BarEntry(4f, 7000f))
        entries.add(BarEntry(5f, 11000f))
        entries.add(BarEntry(6f, 12456f))

        val dataSet = BarDataSet(entries, "每日步数")
        dataSet.color = getColor(R.color.primary)
        dataSet.setDrawValues(false)

        val barData = BarData(dataSet)
        barData.barWidth = 0.6f

        binding.barChartSteps.data = barData

        val xAxis = binding.barChartSteps.xAxis
        xAxis.position = XAxis.XAxisPosition.BOTTOM
        xAxis.setDrawGridLines(false)
        xAxis.granularity = 1f

        val days = arrayOf("周一", "周二", "周三", "周四", "周五", "周六", "今天")
        xAxis.valueFormatter = IndexAxisValueFormatter(days)
        xAxis.textColor = getColor(R.color.on_surface_variant)
        xAxis.textSize = 10f

        binding.barChartSteps.axisLeft.setDrawLabels(false)
        binding.barChartSteps.axisLeft.setDrawGridLines(false)
        binding.barChartSteps.axisLeft.setDrawAxisLine(false)
        binding.barChartSteps.axisRight.isEnabled = false

        binding.barChartSteps.description.isEnabled = false
        binding.barChartSteps.legend.isEnabled = false

        binding.barChartSteps.invalidate()
    }

    /**
     * 配置警报类型占比饼图
     */
    private fun setupAlertsPieChart() {
        val entries = ArrayList<PieEntry>()
        entries.add(PieEntry(55f, "危险警报"))
        entries.add(PieEntry(45f, "普通警报"))

        val dataSet = PieDataSet(entries, "警报类型")

        val colors = ArrayList<Int>()
        colors.add(getColor(R.color.destructive_dark))
        colors.add(getColor(R.color.primary))
        dataSet.colors = colors

        dataSet.sliceSpace = 2f
        dataSet.setDrawValues(false)

        val pieData = PieData(dataSet)
        binding.pieChartAlerts.data = pieData

        binding.pieChartAlerts.description.isEnabled = false
        binding.pieChartAlerts.legend.isEnabled = false
        binding.pieChartAlerts.holeRadius = 58f
        binding.pieChartAlerts.transparentCircleRadius = 61f
        binding.pieChartAlerts.animateY(1400)

        binding.pieChartAlerts.invalidate()
    }

    /**
     * 配置路径类型分布饼图
     */
    private fun setupRoutesPieChart() {
        val entries = ArrayList<PieEntry>()
        entries.add(PieEntry(68f, "城市路段"))
        entries.add(PieEntry(22f, "崎岖路段"))
        entries.add(PieEntry(10f, "公园小径"))

        val dataSet = PieDataSet(entries, "路径类型")

        val colors = ArrayList<Int>()
        colors.add(getColor(R.color.success))
        colors.add(getColor(R.color.warning))
        colors.add(getColor(R.color.primary))
        dataSet.colors = colors

        dataSet.sliceSpace = 2f
        dataSet.setDrawValues(false)

        val pieData = PieData(dataSet)
        binding.pieChartRoutes.data = pieData

        binding.pieChartRoutes.description.isEnabled = false
        binding.pieChartRoutes.legend.isEnabled = false
        binding.pieChartRoutes.holeRadius = 58f
        binding.pieChartRoutes.transparentCircleRadius = 61f
        binding.pieChartRoutes.animateY(1400)

        binding.pieChartRoutes.invalidate()
    }

    private fun setupReportGeneration() {
        binding.btnGenerateWeeklyReport.setOnClickListener {
            generateReport("weekly")
        }

        binding.btnGenerateMonthlyReport.setOnClickListener {
            generateReport("monthly")
        }
    }

    private fun loadDataForTimeRange(range: String) {
        // TODO: Load analytics data for selected time range
        // Refresh all charts with new data
    }

    private fun generateReport(type: String) {
        val reportText = when (type) {
            "weekly" -> "周报告已生成"
            "monthly" -> "月报告已生成"
            else -> "报告已生成"
        }
        android.widget.Toast.makeText(this, reportText, android.widget.Toast.LENGTH_SHORT).show()
    }
}
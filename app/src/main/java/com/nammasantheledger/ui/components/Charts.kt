package com.nammasantheledger.ui.components

import android.graphics.Color as AndroidColor
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.utils.ColorTemplate
import com.nammasantheledger.data.model.SalesPoint

@Composable
fun SalesBarChart(points: List<SalesPoint>) {
    AndroidView(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp),
        factory = { context ->
            BarChart(context).apply {
                description.isEnabled = false
                legend.isEnabled = false
                setFitBars(true)
                axisRight.isEnabled = false
            }
        },
        update = { chart ->
            val entries = points.mapIndexed { index, point -> BarEntry(index.toFloat(), point.amount) }
            val dataSet = BarDataSet(entries, "Sales").apply {
                colors = listOf(AndroidColor.parseColor("#184D3B"))
                valueTextColor = AndroidColor.BLACK
            }
            chart.data = BarData(dataSet)
            chart.xAxis.valueFormatter = com.github.mikephil.charting.formatter.IndexAxisValueFormatter(points.map { it.label })
            chart.invalidate()
        }
    )
}

@Composable
fun DuesPieChart(outstanding: Float, collected: Float) {
    AndroidView(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp),
        factory = { context ->
            PieChart(context).apply {
                description.isEnabled = false
                isDrawHoleEnabled = true
                setUsePercentValues(false)
            }
        },
        update = { chart ->
            val entries = listOf(
                PieEntry(outstanding, "Outstanding"),
                PieEntry(collected, "Collected")
            )
            val dataSet = PieDataSet(entries, "Reports").apply {
                colors = ColorTemplate.MATERIAL_COLORS.toList()
                valueTextColor = AndroidColor.WHITE
            }
            chart.data = PieData(dataSet)
            chart.invalidate()
        }
    )
}

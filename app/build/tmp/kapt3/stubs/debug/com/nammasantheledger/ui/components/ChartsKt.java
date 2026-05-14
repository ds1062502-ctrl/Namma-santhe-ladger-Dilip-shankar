package com.nammasantheledger.ui.components;

import androidx.compose.runtime.Composable;
import androidx.compose.ui.Modifier;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.utils.ColorTemplate;
import com.nammasantheledger.data.model.SalesPoint;
import android.graphics.Color;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0007\u001a\u0016\u0010\u0005\u001a\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007\u00a8\u0006\t"}, d2 = {"DuesPieChart", "", "outstanding", "", "collected", "SalesBarChart", "points", "", "Lcom/nammasantheledger/data/model/SalesPoint;", "app_debug"})
public final class ChartsKt {
    
    @androidx.compose.runtime.Composable()
    public static final void SalesBarChart(@org.jetbrains.annotations.NotNull()
    java.util.List<com.nammasantheledger.data.model.SalesPoint> points) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void DuesPieChart(float outstanding, float collected) {
    }
}
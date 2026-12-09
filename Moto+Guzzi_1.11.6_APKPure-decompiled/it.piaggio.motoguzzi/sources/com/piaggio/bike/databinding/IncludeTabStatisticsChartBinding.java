package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.github.mikephil.charting.charts.LineChart;
import com.google.android.material.card.MaterialCardView;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class IncludeTabStatisticsChartBinding implements ViewBinding {
    public final ImageView buttonInfo;
    public final LineChart chart;
    public final TextView legend;
    private final MaterialCardView rootView;
    public final TextView subtitle;
    public final TextView title;

    private IncludeTabStatisticsChartBinding(MaterialCardView rootView, ImageView buttonInfo, LineChart chart, TextView legend, TextView subtitle, TextView title) {
        this.rootView = rootView;
        this.buttonInfo = buttonInfo;
        this.chart = chart;
        this.legend = legend;
        this.subtitle = subtitle;
        this.title = title;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static IncludeTabStatisticsChartBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static IncludeTabStatisticsChartBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.include_tab_statistics_chart, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static IncludeTabStatisticsChartBinding bind(View rootView) {
        int i = R.id.buttonInfo;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.chart;
            LineChart lineChart = (LineChart) ViewBindings.findChildViewById(rootView, i);
            if (lineChart != null) {
                i = R.id.legend;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.subtitle;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.title;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            return new IncludeTabStatisticsChartBinding((MaterialCardView) rootView, imageView, lineChart, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

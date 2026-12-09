package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.charts.ScatterChart;
import com.google.android.material.tabs.TabLayout;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentTripDetailBinding implements ViewBinding {
    public final ImageButton graphAxisZoomIcon;
    public final ImageButton graphResetZoomIcon;
    public final Guideline guidelineHorizontal;
    public final TextView legendX;
    public final TextView legendY;
    private final ConstraintLayout rootView;
    public final LinearLayout tripChartValueContainer;
    public final LineChart tripDetailChart;
    public final FrameLayout tripDetailMap;
    public final TextView tripDetailNoGPSTrackingLabel;
    public final ScatterChart tripDetailScatterChart;
    public final TextView tripDetailXLabel;
    public final TextView tripDetailXValue;
    public final TextView tripDetailYLabel;
    public final TextView tripDetailYValue;
    public final RelativeLayout tripNoDataMapAvailablePlaceholder;
    public final TabLayout tripTabLayout;
    public final ProgressBar waitProgressBar;

    private FragmentTripDetailBinding(ConstraintLayout rootView, ImageButton graphAxisZoomIcon, ImageButton graphResetZoomIcon, Guideline guidelineHorizontal, TextView legendX, TextView legendY, LinearLayout tripChartValueContainer, LineChart tripDetailChart, FrameLayout tripDetailMap, TextView tripDetailNoGPSTrackingLabel, ScatterChart tripDetailScatterChart, TextView tripDetailXLabel, TextView tripDetailXValue, TextView tripDetailYLabel, TextView tripDetailYValue, RelativeLayout tripNoDataMapAvailablePlaceholder, TabLayout tripTabLayout, ProgressBar waitProgressBar) {
        this.rootView = rootView;
        this.graphAxisZoomIcon = graphAxisZoomIcon;
        this.graphResetZoomIcon = graphResetZoomIcon;
        this.guidelineHorizontal = guidelineHorizontal;
        this.legendX = legendX;
        this.legendY = legendY;
        this.tripChartValueContainer = tripChartValueContainer;
        this.tripDetailChart = tripDetailChart;
        this.tripDetailMap = tripDetailMap;
        this.tripDetailNoGPSTrackingLabel = tripDetailNoGPSTrackingLabel;
        this.tripDetailScatterChart = tripDetailScatterChart;
        this.tripDetailXLabel = tripDetailXLabel;
        this.tripDetailXValue = tripDetailXValue;
        this.tripDetailYLabel = tripDetailYLabel;
        this.tripDetailYValue = tripDetailYValue;
        this.tripNoDataMapAvailablePlaceholder = tripNoDataMapAvailablePlaceholder;
        this.tripTabLayout = tripTabLayout;
        this.waitProgressBar = waitProgressBar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentTripDetailBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentTripDetailBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_trip_detail, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentTripDetailBinding bind(View rootView) {
        int i = R.id.graphAxisZoomIcon;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, i);
        if (imageButton != null) {
            i = R.id.graphResetZoomIcon;
            ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(rootView, i);
            if (imageButton2 != null) {
                i = R.id.guidelineHorizontal;
                Guideline guideline = (Guideline) ViewBindings.findChildViewById(rootView, i);
                if (guideline != null) {
                    i = R.id.legendX;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.legendY;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            i = R.id.tripChartValueContainer;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                            if (linearLayout != null) {
                                i = R.id.tripDetailChart;
                                LineChart lineChart = (LineChart) ViewBindings.findChildViewById(rootView, i);
                                if (lineChart != null) {
                                    i = R.id.tripDetailMap;
                                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                                    if (frameLayout != null) {
                                        i = R.id.tripDetailNoGPSTrackingLabel;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView3 != null) {
                                            i = R.id.tripDetailScatterChart;
                                            ScatterChart scatterChart = (ScatterChart) ViewBindings.findChildViewById(rootView, i);
                                            if (scatterChart != null) {
                                                i = R.id.tripDetailXLabel;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView4 != null) {
                                                    i = R.id.tripDetailXValue;
                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView5 != null) {
                                                        i = R.id.tripDetailYLabel;
                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView6 != null) {
                                                            i = R.id.tripDetailYValue;
                                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView7 != null) {
                                                                i = R.id.tripNoDataMapAvailablePlaceholder;
                                                                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
                                                                if (relativeLayout != null) {
                                                                    i = R.id.tripTabLayout;
                                                                    TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(rootView, i);
                                                                    if (tabLayout != null) {
                                                                        i = R.id.waitProgressBar;
                                                                        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, i);
                                                                        if (progressBar != null) {
                                                                            return new FragmentTripDetailBinding((ConstraintLayout) rootView, imageButton, imageButton2, guideline, textView, textView2, linearLayout, lineChart, frameLayout, textView3, scatterChart, textView4, textView5, textView6, textView7, relativeLayout, tabLayout, progressBar);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

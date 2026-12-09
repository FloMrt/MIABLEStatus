package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mikhaellopez.circularprogressbar.CircularProgressBar;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ViewVehicleLiveTrackingQuadrantCircularBinding implements ViewBinding {
    public final CircularProgressBar circularProgressInnerBackgroundBar;
    public final CircularProgressBar circularProgressInnerBar;
    public final CircularProgressBar circularProgressInnerWhiteBar;
    public final CircularProgressBar circularProgressOuterBar;
    public final AppCompatTextView quadrantDescription;
    public final AppCompatTextView quadrantValue;
    public final AppCompatTextView quadrantValueUnit;
    private final RelativeLayout rootView;

    private ViewVehicleLiveTrackingQuadrantCircularBinding(RelativeLayout rootView, CircularProgressBar circularProgressInnerBackgroundBar, CircularProgressBar circularProgressInnerBar, CircularProgressBar circularProgressInnerWhiteBar, CircularProgressBar circularProgressOuterBar, AppCompatTextView quadrantDescription, AppCompatTextView quadrantValue, AppCompatTextView quadrantValueUnit) {
        this.rootView = rootView;
        this.circularProgressInnerBackgroundBar = circularProgressInnerBackgroundBar;
        this.circularProgressInnerBar = circularProgressInnerBar;
        this.circularProgressInnerWhiteBar = circularProgressInnerWhiteBar;
        this.circularProgressOuterBar = circularProgressOuterBar;
        this.quadrantDescription = quadrantDescription;
        this.quadrantValue = quadrantValue;
        this.quadrantValueUnit = quadrantValueUnit;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ViewVehicleLiveTrackingQuadrantCircularBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewVehicleLiveTrackingQuadrantCircularBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.view_vehicle_live_tracking_quadrant_circular, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ViewVehicleLiveTrackingQuadrantCircularBinding bind(View rootView) {
        int i = R.id.circularProgressInnerBackgroundBar;
        CircularProgressBar circularProgressBar = (CircularProgressBar) ViewBindings.findChildViewById(rootView, i);
        if (circularProgressBar != null) {
            i = R.id.circularProgressInnerBar;
            CircularProgressBar circularProgressBar2 = (CircularProgressBar) ViewBindings.findChildViewById(rootView, i);
            if (circularProgressBar2 != null) {
                i = R.id.circularProgressInnerWhiteBar;
                CircularProgressBar circularProgressBar3 = (CircularProgressBar) ViewBindings.findChildViewById(rootView, i);
                if (circularProgressBar3 != null) {
                    i = R.id.circularProgressOuterBar;
                    CircularProgressBar circularProgressBar4 = (CircularProgressBar) ViewBindings.findChildViewById(rootView, i);
                    if (circularProgressBar4 != null) {
                        i = R.id.quadrant_description;
                        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                        if (appCompatTextView != null) {
                            i = R.id.quadrant_value;
                            AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                            if (appCompatTextView2 != null) {
                                i = R.id.quadrant_value_unit;
                                AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                                if (appCompatTextView3 != null) {
                                    return new ViewVehicleLiveTrackingQuadrantCircularBinding((RelativeLayout) rootView, circularProgressBar, circularProgressBar2, circularProgressBar3, circularProgressBar4, appCompatTextView, appCompatTextView2, appCompatTextView3);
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

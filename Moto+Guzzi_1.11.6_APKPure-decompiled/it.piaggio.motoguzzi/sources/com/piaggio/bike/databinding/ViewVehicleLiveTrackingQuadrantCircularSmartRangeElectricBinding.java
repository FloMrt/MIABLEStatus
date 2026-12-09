package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mikhaellopez.circularprogressbar.CircularProgressBar;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ViewVehicleLiveTrackingQuadrantCircularSmartRangeElectricBinding implements ViewBinding {
    public final View centerTextDivider;
    public final CircularProgressBar circularProgressInnerBar;
    public final CircularProgressBar circularProgressInnerSecondBar;
    public final CircularProgressBar circularProgressInnerShadowBar;
    public final CircularProgressBar circularProgressOuterBar;
    public final CircularProgressBar circularProgressOuterSecondaryBar;
    public final CircularProgressBar circularProgressOuterShadowBar;
    public final TextView powerLabel;
    public final ConstraintLayout relativeLayout3;
    public final TextView remainingRange;
    public final TextView remainingRangeLabel;
    public final TextView remainingRangeUnit;
    private final ConstraintLayout rootView;
    public final TextView tripDistance;
    public final TextView tripDistanceLabel;
    public final TextView tripDistanceUnit;

    private ViewVehicleLiveTrackingQuadrantCircularSmartRangeElectricBinding(ConstraintLayout rootView, View centerTextDivider, CircularProgressBar circularProgressInnerBar, CircularProgressBar circularProgressInnerSecondBar, CircularProgressBar circularProgressInnerShadowBar, CircularProgressBar circularProgressOuterBar, CircularProgressBar circularProgressOuterSecondaryBar, CircularProgressBar circularProgressOuterShadowBar, TextView powerLabel, ConstraintLayout relativeLayout3, TextView remainingRange, TextView remainingRangeLabel, TextView remainingRangeUnit, TextView tripDistance, TextView tripDistanceLabel, TextView tripDistanceUnit) {
        this.rootView = rootView;
        this.centerTextDivider = centerTextDivider;
        this.circularProgressInnerBar = circularProgressInnerBar;
        this.circularProgressInnerSecondBar = circularProgressInnerSecondBar;
        this.circularProgressInnerShadowBar = circularProgressInnerShadowBar;
        this.circularProgressOuterBar = circularProgressOuterBar;
        this.circularProgressOuterSecondaryBar = circularProgressOuterSecondaryBar;
        this.circularProgressOuterShadowBar = circularProgressOuterShadowBar;
        this.powerLabel = powerLabel;
        this.relativeLayout3 = relativeLayout3;
        this.remainingRange = remainingRange;
        this.remainingRangeLabel = remainingRangeLabel;
        this.remainingRangeUnit = remainingRangeUnit;
        this.tripDistance = tripDistance;
        this.tripDistanceLabel = tripDistanceLabel;
        this.tripDistanceUnit = tripDistanceUnit;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ViewVehicleLiveTrackingQuadrantCircularSmartRangeElectricBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewVehicleLiveTrackingQuadrantCircularSmartRangeElectricBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.view_vehicle_live_tracking_quadrant_circular_smart_range_electric, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ViewVehicleLiveTrackingQuadrantCircularSmartRangeElectricBinding bind(View rootView) {
        int i = R.id.centerTextDivider;
        View viewFindChildViewById = ViewBindings.findChildViewById(rootView, i);
        if (viewFindChildViewById != null) {
            i = R.id.circularProgressInnerBar;
            CircularProgressBar circularProgressBar = (CircularProgressBar) ViewBindings.findChildViewById(rootView, i);
            if (circularProgressBar != null) {
                i = R.id.circularProgressInnerSecondBar;
                CircularProgressBar circularProgressBar2 = (CircularProgressBar) ViewBindings.findChildViewById(rootView, i);
                if (circularProgressBar2 != null) {
                    i = R.id.circularProgressInnerShadowBar;
                    CircularProgressBar circularProgressBar3 = (CircularProgressBar) ViewBindings.findChildViewById(rootView, i);
                    if (circularProgressBar3 != null) {
                        i = R.id.circularProgressOuterBar;
                        CircularProgressBar circularProgressBar4 = (CircularProgressBar) ViewBindings.findChildViewById(rootView, i);
                        if (circularProgressBar4 != null) {
                            i = R.id.circularProgressOuterSecondaryBar;
                            CircularProgressBar circularProgressBar5 = (CircularProgressBar) ViewBindings.findChildViewById(rootView, i);
                            if (circularProgressBar5 != null) {
                                i = R.id.circularProgressOuterShadowBar;
                                CircularProgressBar circularProgressBar6 = (CircularProgressBar) ViewBindings.findChildViewById(rootView, i);
                                if (circularProgressBar6 != null) {
                                    i = R.id.powerLabel;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView != null) {
                                        ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
                                        i = R.id.remainingRange;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView2 != null) {
                                            i = R.id.remainingRangeLabel;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView3 != null) {
                                                i = R.id.remainingRangeUnit;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView4 != null) {
                                                    i = R.id.tripDistance;
                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView5 != null) {
                                                        i = R.id.tripDistanceLabel;
                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView6 != null) {
                                                            i = R.id.tripDistanceUnit;
                                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView7 != null) {
                                                                return new ViewVehicleLiveTrackingQuadrantCircularSmartRangeElectricBinding(constraintLayout, viewFindChildViewById, circularProgressBar, circularProgressBar2, circularProgressBar3, circularProgressBar4, circularProgressBar5, circularProgressBar6, textView, constraintLayout, textView2, textView3, textView4, textView5, textView6, textView7);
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

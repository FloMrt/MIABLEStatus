package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;
import com.triggertrap.seekarc.HalfNeedle;

/* JADX INFO: loaded from: classes4.dex */
public final class ViewVehicleLiveTrackingHalfNeedleQuadrantBinding implements ViewBinding {
    public final TextView quadrantDescription;
    public final HalfNeedle quadrantSeekArc;
    public final TextView quadrantValue;
    public final TextView quadrantValueUnit;
    private final ConstraintLayout rootView;

    private ViewVehicleLiveTrackingHalfNeedleQuadrantBinding(ConstraintLayout rootView, TextView quadrantDescription, HalfNeedle quadrantSeekArc, TextView quadrantValue, TextView quadrantValueUnit) {
        this.rootView = rootView;
        this.quadrantDescription = quadrantDescription;
        this.quadrantSeekArc = quadrantSeekArc;
        this.quadrantValue = quadrantValue;
        this.quadrantValueUnit = quadrantValueUnit;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ViewVehicleLiveTrackingHalfNeedleQuadrantBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewVehicleLiveTrackingHalfNeedleQuadrantBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.view_vehicle_live_tracking_half_needle_quadrant, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ViewVehicleLiveTrackingHalfNeedleQuadrantBinding bind(View rootView) {
        int i = R.id.quadrant_description;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.quadrant_seek_arc;
            HalfNeedle halfNeedle = (HalfNeedle) ViewBindings.findChildViewById(rootView, i);
            if (halfNeedle != null) {
                i = R.id.quadrant_value;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.quadrant_value_unit;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        return new ViewVehicleLiveTrackingHalfNeedleQuadrantBinding((ConstraintLayout) rootView, textView, halfNeedle, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

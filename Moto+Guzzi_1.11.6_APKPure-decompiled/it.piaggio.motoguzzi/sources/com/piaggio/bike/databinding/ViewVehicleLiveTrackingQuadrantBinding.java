package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;
import com.triggertrap.seekarc.SeekArc;

/* JADX INFO: loaded from: classes4.dex */
public final class ViewVehicleLiveTrackingQuadrantBinding implements ViewBinding {
    public final TextView quadrantDescription;
    public final SeekArc quadrantSeekArc;
    public final TextView quadrantValue;
    public final TextView quadrantValueUnit;
    private final RelativeLayout rootView;

    private ViewVehicleLiveTrackingQuadrantBinding(RelativeLayout rootView, TextView quadrantDescription, SeekArc quadrantSeekArc, TextView quadrantValue, TextView quadrantValueUnit) {
        this.rootView = rootView;
        this.quadrantDescription = quadrantDescription;
        this.quadrantSeekArc = quadrantSeekArc;
        this.quadrantValue = quadrantValue;
        this.quadrantValueUnit = quadrantValueUnit;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ViewVehicleLiveTrackingQuadrantBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewVehicleLiveTrackingQuadrantBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.view_vehicle_live_tracking_quadrant, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ViewVehicleLiveTrackingQuadrantBinding bind(View rootView) {
        int i = R.id.quadrant_description;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.quadrant_seek_arc;
            SeekArc seekArc = (SeekArc) ViewBindings.findChildViewById(rootView, i);
            if (seekArc != null) {
                i = R.id.quadrant_value;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.quadrant_value_unit;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        return new ViewVehicleLiveTrackingQuadrantBinding((RelativeLayout) rootView, textView, seekArc, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;
import com.triggertrap.seekarc.GGQuadrant;

/* JADX INFO: loaded from: classes4.dex */
public final class ViewVehicleLiveTrackingGgQuadrantBinding implements ViewBinding {
    public final FrameLayout quadrantContainer;
    public final GGQuadrant quadrantGg;
    public final TextView quadrantValueX;
    public final TextView quadrantValueXSign;
    public final TextView quadrantValueY;
    public final TextView quadrantValueYSign;
    private final RelativeLayout rootView;

    private ViewVehicleLiveTrackingGgQuadrantBinding(RelativeLayout rootView, FrameLayout quadrantContainer, GGQuadrant quadrantGg, TextView quadrantValueX, TextView quadrantValueXSign, TextView quadrantValueY, TextView quadrantValueYSign) {
        this.rootView = rootView;
        this.quadrantContainer = quadrantContainer;
        this.quadrantGg = quadrantGg;
        this.quadrantValueX = quadrantValueX;
        this.quadrantValueXSign = quadrantValueXSign;
        this.quadrantValueY = quadrantValueY;
        this.quadrantValueYSign = quadrantValueYSign;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ViewVehicleLiveTrackingGgQuadrantBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewVehicleLiveTrackingGgQuadrantBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.view_vehicle_live_tracking_gg_quadrant, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ViewVehicleLiveTrackingGgQuadrantBinding bind(View rootView) {
        int i = R.id.quadrant_container;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
        if (frameLayout != null) {
            i = R.id.quadrant_gg;
            GGQuadrant gGQuadrant = (GGQuadrant) ViewBindings.findChildViewById(rootView, i);
            if (gGQuadrant != null) {
                i = R.id.quadrant_value_x;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.quadrant_value_x_sign;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.quadrant_value_y;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.quadrant_value_y_sign;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                return new ViewVehicleLiveTrackingGgQuadrantBinding((RelativeLayout) rootView, frameLayout, gGQuadrant, textView, textView2, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

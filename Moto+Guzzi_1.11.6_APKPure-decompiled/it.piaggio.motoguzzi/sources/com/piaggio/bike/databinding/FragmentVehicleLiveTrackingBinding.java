package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager.widget.ViewPager;
import com.appdoit.utils.view.viewpager.ViewPagerIndicator;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentVehicleLiveTrackingBinding implements ViewBinding {
    public final ImageButton closeButton;
    private final ConstraintLayout rootView;
    public final TextView textView1;
    public final ImageView topBackground;
    public final ViewPager vehicleLiveTrackingInfoPager;
    public final ViewPager vehicleLiveTrackingQuadrantPager;
    public final ViewPagerIndicator vehicleLiveTrackingQuadrantPagerIndicator;

    private FragmentVehicleLiveTrackingBinding(ConstraintLayout rootView, ImageButton closeButton, TextView textView1, ImageView topBackground, ViewPager vehicleLiveTrackingInfoPager, ViewPager vehicleLiveTrackingQuadrantPager, ViewPagerIndicator vehicleLiveTrackingQuadrantPagerIndicator) {
        this.rootView = rootView;
        this.closeButton = closeButton;
        this.textView1 = textView1;
        this.topBackground = topBackground;
        this.vehicleLiveTrackingInfoPager = vehicleLiveTrackingInfoPager;
        this.vehicleLiveTrackingQuadrantPager = vehicleLiveTrackingQuadrantPager;
        this.vehicleLiveTrackingQuadrantPagerIndicator = vehicleLiveTrackingQuadrantPagerIndicator;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentVehicleLiveTrackingBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentVehicleLiveTrackingBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_vehicle_live_tracking, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentVehicleLiveTrackingBinding bind(View rootView) {
        int i = R.id.closeButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, i);
        if (imageButton != null) {
            i = R.id.textView1;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.topBackground;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.vehicle_live_tracking_info_pager;
                    ViewPager viewPager = (ViewPager) ViewBindings.findChildViewById(rootView, i);
                    if (viewPager != null) {
                        i = R.id.vehicle_live_tracking_quadrant_pager;
                        ViewPager viewPager2 = (ViewPager) ViewBindings.findChildViewById(rootView, i);
                        if (viewPager2 != null) {
                            i = R.id.vehicle_live_tracking_quadrant_pager_indicator;
                            ViewPagerIndicator viewPagerIndicator = (ViewPagerIndicator) ViewBindings.findChildViewById(rootView, i);
                            if (viewPagerIndicator != null) {
                                return new FragmentVehicleLiveTrackingBinding((ConstraintLayout) rootView, imageButton, textView, imageView, viewPager, viewPager2, viewPagerIndicator);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;
import com.piaggio.bike.ui.vehicle.livetracking.TrackingInfoGraphicView;
import com.piaggio.bike.ui.vehicle.livetracking.TrackingInfoView;

/* JADX INFO: loaded from: classes4.dex */
public final class ViewVehicleLiveTrackingInfoGridBinding implements ViewBinding {
    public final ViewVehicleLiveTrackingAbsLightBinding absLight;
    public final TrackingInfoView avgConsumption;
    public final TrackingInfoView avgSpeed;
    public final TrackingInfoView battery;
    public final LinearLayout containerAbs;
    public final TrackingInfoView residualRange;
    private final LinearLayout rootView;
    public final ViewVehicleLiveTrackingTractionLightBinding tcLight;
    public final TrackingInfoView tripDistance;
    public final TrackingInfoGraphicView tripEvaluation;

    private ViewVehicleLiveTrackingInfoGridBinding(LinearLayout rootView, ViewVehicleLiveTrackingAbsLightBinding absLight, TrackingInfoView avgConsumption, TrackingInfoView avgSpeed, TrackingInfoView battery, LinearLayout containerAbs, TrackingInfoView residualRange, ViewVehicleLiveTrackingTractionLightBinding tcLight, TrackingInfoView tripDistance, TrackingInfoGraphicView tripEvaluation) {
        this.rootView = rootView;
        this.absLight = absLight;
        this.avgConsumption = avgConsumption;
        this.avgSpeed = avgSpeed;
        this.battery = battery;
        this.containerAbs = containerAbs;
        this.residualRange = residualRange;
        this.tcLight = tcLight;
        this.tripDistance = tripDistance;
        this.tripEvaluation = tripEvaluation;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ViewVehicleLiveTrackingInfoGridBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewVehicleLiveTrackingInfoGridBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.view_vehicle_live_tracking_info_grid, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ViewVehicleLiveTrackingInfoGridBinding bind(View rootView) {
        View viewFindChildViewById;
        int i = R.id.absLight;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(rootView, i);
        if (viewFindChildViewById2 != null) {
            ViewVehicleLiveTrackingAbsLightBinding viewVehicleLiveTrackingAbsLightBindingBind = ViewVehicleLiveTrackingAbsLightBinding.bind(viewFindChildViewById2);
            i = R.id.avgConsumption;
            TrackingInfoView trackingInfoView = (TrackingInfoView) ViewBindings.findChildViewById(rootView, i);
            if (trackingInfoView != null) {
                i = R.id.avgSpeed;
                TrackingInfoView trackingInfoView2 = (TrackingInfoView) ViewBindings.findChildViewById(rootView, i);
                if (trackingInfoView2 != null) {
                    i = R.id.battery;
                    TrackingInfoView trackingInfoView3 = (TrackingInfoView) ViewBindings.findChildViewById(rootView, i);
                    if (trackingInfoView3 != null) {
                        i = R.id.containerAbs;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                        if (linearLayout != null) {
                            i = R.id.residualRange;
                            TrackingInfoView trackingInfoView4 = (TrackingInfoView) ViewBindings.findChildViewById(rootView, i);
                            if (trackingInfoView4 != null && (viewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.tcLight))) != null) {
                                ViewVehicleLiveTrackingTractionLightBinding viewVehicleLiveTrackingTractionLightBindingBind = ViewVehicleLiveTrackingTractionLightBinding.bind(viewFindChildViewById);
                                i = R.id.tripDistance;
                                TrackingInfoView trackingInfoView5 = (TrackingInfoView) ViewBindings.findChildViewById(rootView, i);
                                if (trackingInfoView5 != null) {
                                    i = R.id.tripEvaluation;
                                    TrackingInfoGraphicView trackingInfoGraphicView = (TrackingInfoGraphicView) ViewBindings.findChildViewById(rootView, i);
                                    if (trackingInfoGraphicView != null) {
                                        return new ViewVehicleLiveTrackingInfoGridBinding((LinearLayout) rootView, viewVehicleLiveTrackingAbsLightBindingBind, trackingInfoView, trackingInfoView2, trackingInfoView3, linearLayout, trackingInfoView4, viewVehicleLiveTrackingTractionLightBindingBind, trackingInfoView5, trackingInfoGraphicView);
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

package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.ToggleButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentVehicleFeaturesBinding implements ViewBinding {
    public final ProgressBar progressBar;
    private final ConstraintLayout rootView;
    public final ToggleButton toggleCustomRidingMode;
    public final ToggleButton toggleOffRoadMode;

    private FragmentVehicleFeaturesBinding(ConstraintLayout rootView, ProgressBar progressBar, ToggleButton toggleCustomRidingMode, ToggleButton toggleOffRoadMode) {
        this.rootView = rootView;
        this.progressBar = progressBar;
        this.toggleCustomRidingMode = toggleCustomRidingMode;
        this.toggleOffRoadMode = toggleOffRoadMode;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentVehicleFeaturesBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentVehicleFeaturesBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_vehicle_features, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentVehicleFeaturesBinding bind(View rootView) {
        int i = R.id.progressBar;
        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, i);
        if (progressBar != null) {
            i = R.id.toggleCustomRidingMode;
            ToggleButton toggleButton = (ToggleButton) ViewBindings.findChildViewById(rootView, i);
            if (toggleButton != null) {
                i = R.id.toggleOffRoadMode;
                ToggleButton toggleButton2 = (ToggleButton) ViewBindings.findChildViewById(rootView, i);
                if (toggleButton2 != null) {
                    return new FragmentVehicleFeaturesBinding((ConstraintLayout) rootView, progressBar, toggleButton, toggleButton2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

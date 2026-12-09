package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentTripBinding implements ViewBinding {
    public final Guideline guidelineHorizontal;
    private final ConstraintLayout rootView;
    public final MaterialButton tripDetailButton;
    public final LinearLayout tripItemsContainer;
    public final FrameLayout tripMap;
    public final TextView tripNoDataLabel;
    public final RelativeLayout tripNoDataMapAvailablePlaceholder;
    public final TextView tripNoGPSTrackingLabel;
    public final ProgressBar waitProgressBar;

    private FragmentTripBinding(ConstraintLayout rootView, Guideline guidelineHorizontal, MaterialButton tripDetailButton, LinearLayout tripItemsContainer, FrameLayout tripMap, TextView tripNoDataLabel, RelativeLayout tripNoDataMapAvailablePlaceholder, TextView tripNoGPSTrackingLabel, ProgressBar waitProgressBar) {
        this.rootView = rootView;
        this.guidelineHorizontal = guidelineHorizontal;
        this.tripDetailButton = tripDetailButton;
        this.tripItemsContainer = tripItemsContainer;
        this.tripMap = tripMap;
        this.tripNoDataLabel = tripNoDataLabel;
        this.tripNoDataMapAvailablePlaceholder = tripNoDataMapAvailablePlaceholder;
        this.tripNoGPSTrackingLabel = tripNoGPSTrackingLabel;
        this.waitProgressBar = waitProgressBar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentTripBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentTripBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_trip, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentTripBinding bind(View rootView) {
        int i = R.id.guidelineHorizontal;
        Guideline guideline = (Guideline) ViewBindings.findChildViewById(rootView, i);
        if (guideline != null) {
            i = R.id.tripDetailButton;
            MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
            if (materialButton != null) {
                i = R.id.tripItemsContainer;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout != null) {
                    i = R.id.tripMap;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                    if (frameLayout != null) {
                        i = R.id.tripNoDataLabel;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView != null) {
                            i = R.id.tripNoDataMapAvailablePlaceholder;
                            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
                            if (relativeLayout != null) {
                                i = R.id.tripNoGPSTrackingLabel;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView2 != null) {
                                    i = R.id.waitProgressBar;
                                    ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, i);
                                    if (progressBar != null) {
                                        return new FragmentTripBinding((ConstraintLayout) rootView, guideline, materialButton, linearLayout, frameLayout, textView, relativeLayout, textView2, progressBar);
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

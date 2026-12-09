package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentVehiclePairingDiscoverBinding implements ViewBinding {
    public final NestedScrollView discoverScrollView;
    public final ImageView ivClose;
    public final ImageView ivImage;
    private final ConstraintLayout rootView;
    public final MaterialButton vehiclePairingDiscoverDiscover;
    public final TextView vehiclePairingDiscoverModelValue;
    public final MaterialButton vehiclePairingDiscoverNext;
    public final MaterialButton vehiclePairingDiscoverOpenBluetooth;
    public final TextView vehiclePairingDiscoverTitle;
    public final TextView vehiclePairingDiscoveredTitle;

    private FragmentVehiclePairingDiscoverBinding(ConstraintLayout rootView, NestedScrollView discoverScrollView, ImageView ivClose, ImageView ivImage, MaterialButton vehiclePairingDiscoverDiscover, TextView vehiclePairingDiscoverModelValue, MaterialButton vehiclePairingDiscoverNext, MaterialButton vehiclePairingDiscoverOpenBluetooth, TextView vehiclePairingDiscoverTitle, TextView vehiclePairingDiscoveredTitle) {
        this.rootView = rootView;
        this.discoverScrollView = discoverScrollView;
        this.ivClose = ivClose;
        this.ivImage = ivImage;
        this.vehiclePairingDiscoverDiscover = vehiclePairingDiscoverDiscover;
        this.vehiclePairingDiscoverModelValue = vehiclePairingDiscoverModelValue;
        this.vehiclePairingDiscoverNext = vehiclePairingDiscoverNext;
        this.vehiclePairingDiscoverOpenBluetooth = vehiclePairingDiscoverOpenBluetooth;
        this.vehiclePairingDiscoverTitle = vehiclePairingDiscoverTitle;
        this.vehiclePairingDiscoveredTitle = vehiclePairingDiscoveredTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentVehiclePairingDiscoverBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentVehiclePairingDiscoverBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_vehicle_pairing_discover, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentVehiclePairingDiscoverBinding bind(View rootView) {
        int i = R.id.discoverScrollView;
        NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(rootView, i);
        if (nestedScrollView != null) {
            i = R.id.ivClose;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.ivImage;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView2 != null) {
                    i = R.id.vehicle_pairing_discover_discover;
                    MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                    if (materialButton != null) {
                        i = R.id.vehicle_pairing_discover_model_value;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView != null) {
                            i = R.id.vehicle_pairing_discover_next;
                            MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                            if (materialButton2 != null) {
                                i = R.id.vehicle_pairing_discover_open_bluetooth;
                                MaterialButton materialButton3 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                                if (materialButton3 != null) {
                                    i = R.id.vehicle_pairing_discover_title;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView2 != null) {
                                        i = R.id.vehicle_pairing_discovered_title;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView3 != null) {
                                            return new FragmentVehiclePairingDiscoverBinding((ConstraintLayout) rootView, nestedScrollView, imageView, imageView2, materialButton, textView, materialButton2, materialButton3, textView2, textView3);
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

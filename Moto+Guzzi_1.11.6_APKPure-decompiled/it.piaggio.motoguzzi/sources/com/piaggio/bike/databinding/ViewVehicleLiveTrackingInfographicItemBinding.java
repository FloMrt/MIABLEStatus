package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ViewVehicleLiveTrackingInfographicItemBinding implements ViewBinding {
    public final ImageView infoGrahicValue;
    public final ImageView infoIcon;
    public final TextView infoLabel;
    private final LinearLayout rootView;

    private ViewVehicleLiveTrackingInfographicItemBinding(LinearLayout rootView, ImageView infoGrahicValue, ImageView infoIcon, TextView infoLabel) {
        this.rootView = rootView;
        this.infoGrahicValue = infoGrahicValue;
        this.infoIcon = infoIcon;
        this.infoLabel = infoLabel;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ViewVehicleLiveTrackingInfographicItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewVehicleLiveTrackingInfographicItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.view_vehicle_live_tracking_infographic_item, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ViewVehicleLiveTrackingInfographicItemBinding bind(View rootView) {
        int i = R.id.infoGrahicValue;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.infoIcon;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.infoLabel;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    return new ViewVehicleLiveTrackingInfographicItemBinding((LinearLayout) rootView, imageView, imageView2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

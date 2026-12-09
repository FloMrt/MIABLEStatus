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
public final class ViewVehicleLiveTrackingInfoItemBinding implements ViewBinding {
    public final ImageView infoIcon;
    public final TextView infoLabel;
    public final TextView infoUnitLabel;
    public final TextView infoValue;
    private final LinearLayout rootView;

    private ViewVehicleLiveTrackingInfoItemBinding(LinearLayout rootView, ImageView infoIcon, TextView infoLabel, TextView infoUnitLabel, TextView infoValue) {
        this.rootView = rootView;
        this.infoIcon = infoIcon;
        this.infoLabel = infoLabel;
        this.infoUnitLabel = infoUnitLabel;
        this.infoValue = infoValue;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ViewVehicleLiveTrackingInfoItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewVehicleLiveTrackingInfoItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.view_vehicle_live_tracking_info_item, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ViewVehicleLiveTrackingInfoItemBinding bind(View rootView) {
        int i = R.id.infoIcon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.infoLabel;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.infoUnitLabel;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.infoValue;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        return new ViewVehicleLiveTrackingInfoItemBinding((LinearLayout) rootView, imageView, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

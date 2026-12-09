package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentVehicleListItemBinding implements ViewBinding {
    private final CardView rootView;
    public final ImageView vehicleListItemImage;
    public final TextView vehicleListItemModelLabel;
    public final TextView vehicleListItemNameLabel;

    private FragmentVehicleListItemBinding(CardView rootView, ImageView vehicleListItemImage, TextView vehicleListItemModelLabel, TextView vehicleListItemNameLabel) {
        this.rootView = rootView;
        this.vehicleListItemImage = vehicleListItemImage;
        this.vehicleListItemModelLabel = vehicleListItemModelLabel;
        this.vehicleListItemNameLabel = vehicleListItemNameLabel;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static FragmentVehicleListItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentVehicleListItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_vehicle_list_item, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentVehicleListItemBinding bind(View rootView) {
        int i = R.id.vehicleListItemImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.vehicleListItemModelLabel;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.vehicleListItemNameLabel;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    return new FragmentVehicleListItemBinding((CardView) rootView, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

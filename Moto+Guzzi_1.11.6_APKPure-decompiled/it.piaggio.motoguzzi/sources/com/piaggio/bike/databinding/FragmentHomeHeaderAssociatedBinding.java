package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentHomeHeaderAssociatedBinding implements ViewBinding {
    public final ViewHomeVehicleInfoItemBinding appKilometers;
    public final ViewHomeVehicleInfoItemBinding avgConsumption;
    public final LinearLayout infoContainer;
    public final ImageView logo;
    private final ConstraintLayout rootView;
    public final ImageView vehicleImage;
    public final ViewHomeVehicleInfoItemBinding vehicleKilometers;
    public final TextView vehicleModel;
    public final TextView vehicleName;

    private FragmentHomeHeaderAssociatedBinding(ConstraintLayout rootView, ViewHomeVehicleInfoItemBinding appKilometers, ViewHomeVehicleInfoItemBinding avgConsumption, LinearLayout infoContainer, ImageView logo, ImageView vehicleImage, ViewHomeVehicleInfoItemBinding vehicleKilometers, TextView vehicleModel, TextView vehicleName) {
        this.rootView = rootView;
        this.appKilometers = appKilometers;
        this.avgConsumption = avgConsumption;
        this.infoContainer = infoContainer;
        this.logo = logo;
        this.vehicleImage = vehicleImage;
        this.vehicleKilometers = vehicleKilometers;
        this.vehicleModel = vehicleModel;
        this.vehicleName = vehicleName;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentHomeHeaderAssociatedBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentHomeHeaderAssociatedBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_home_header_associated, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentHomeHeaderAssociatedBinding bind(View rootView) {
        View viewFindChildViewById;
        int i = R.id.appKilometers;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(rootView, i);
        if (viewFindChildViewById2 != null) {
            ViewHomeVehicleInfoItemBinding viewHomeVehicleInfoItemBindingBind = ViewHomeVehicleInfoItemBinding.bind(viewFindChildViewById2);
            i = R.id.avgConsumption;
            View viewFindChildViewById3 = ViewBindings.findChildViewById(rootView, i);
            if (viewFindChildViewById3 != null) {
                ViewHomeVehicleInfoItemBinding viewHomeVehicleInfoItemBindingBind2 = ViewHomeVehicleInfoItemBinding.bind(viewFindChildViewById3);
                i = R.id.infoContainer;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout != null) {
                    i = R.id.logo;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView != null) {
                        i = R.id.vehicleImage;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                        if (imageView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.vehicleKilometers))) != null) {
                            ViewHomeVehicleInfoItemBinding viewHomeVehicleInfoItemBindingBind3 = ViewHomeVehicleInfoItemBinding.bind(viewFindChildViewById);
                            i = R.id.vehicleModel;
                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView != null) {
                                i = R.id.vehicleName;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView2 != null) {
                                    return new FragmentHomeHeaderAssociatedBinding((ConstraintLayout) rootView, viewHomeVehicleInfoItemBindingBind, viewHomeVehicleInfoItemBindingBind2, linearLayout, imageView, imageView2, viewHomeVehicleInfoItemBindingBind3, textView, textView2);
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

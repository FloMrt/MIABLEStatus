package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentVehicleSelectionItemBinding implements ViewBinding {
    private final TextView rootView;
    public final TextView vehicleSelectionTextView;

    private FragmentVehicleSelectionItemBinding(TextView rootView, TextView vehicleSelectionTextView) {
        this.rootView = rootView;
        this.vehicleSelectionTextView = vehicleSelectionTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public TextView getRoot() {
        return this.rootView;
    }

    public static FragmentVehicleSelectionItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentVehicleSelectionItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_vehicle_selection_item, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentVehicleSelectionItemBinding bind(View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) rootView;
        return new FragmentVehicleSelectionItemBinding(textView, textView);
    }
}

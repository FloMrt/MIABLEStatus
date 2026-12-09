package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentVehicleListHeaderItemBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final MaterialButton vehicleListHeaderAddButton;
    public final TextView vehicleListHeaderItemSubtitle;
    public final TextView vehicleListHeaderItemTitle;

    private FragmentVehicleListHeaderItemBinding(LinearLayout rootView, MaterialButton vehicleListHeaderAddButton, TextView vehicleListHeaderItemSubtitle, TextView vehicleListHeaderItemTitle) {
        this.rootView = rootView;
        this.vehicleListHeaderAddButton = vehicleListHeaderAddButton;
        this.vehicleListHeaderItemSubtitle = vehicleListHeaderItemSubtitle;
        this.vehicleListHeaderItemTitle = vehicleListHeaderItemTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentVehicleListHeaderItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentVehicleListHeaderItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_vehicle_list_header_item, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentVehicleListHeaderItemBinding bind(View rootView) {
        int i = R.id.vehicleListHeaderAddButton;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
        if (materialButton != null) {
            i = R.id.vehicleListHeaderItemSubtitle;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.vehicleListHeaderItemTitle;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    return new FragmentVehicleListHeaderItemBinding((LinearLayout) rootView, materialButton, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentVehicleListBinding implements ViewBinding {
    private final RelativeLayout rootView;
    public final ActionBarBinding toolbarLayout;
    public final RecyclerView vehicleListRecyclerView;

    private FragmentVehicleListBinding(RelativeLayout rootView, ActionBarBinding toolbarLayout, RecyclerView vehicleListRecyclerView) {
        this.rootView = rootView;
        this.toolbarLayout = toolbarLayout;
        this.vehicleListRecyclerView = vehicleListRecyclerView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static FragmentVehicleListBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentVehicleListBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_vehicle_list, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentVehicleListBinding bind(View rootView) {
        int i = R.id.toolbar_layout;
        View viewFindChildViewById = ViewBindings.findChildViewById(rootView, i);
        if (viewFindChildViewById != null) {
            ActionBarBinding actionBarBindingBind = ActionBarBinding.bind(viewFindChildViewById);
            int i2 = R.id.vehicleListRecyclerView;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i2);
            if (recyclerView != null) {
                return new FragmentVehicleListBinding((RelativeLayout) rootView, actionBarBindingBind, recyclerView);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentDeviceListBinding implements ViewBinding {
    public final ProgressBar deviceConfigListProgress;
    public final RecyclerView deviceConfigListRV;
    private final ConstraintLayout rootView;
    public final MaterialButton searchDevices;

    private FragmentDeviceListBinding(ConstraintLayout rootView, ProgressBar deviceConfigListProgress, RecyclerView deviceConfigListRV, MaterialButton searchDevices) {
        this.rootView = rootView;
        this.deviceConfigListProgress = deviceConfigListProgress;
        this.deviceConfigListRV = deviceConfigListRV;
        this.searchDevices = searchDevices;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentDeviceListBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentDeviceListBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_device_list, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentDeviceListBinding bind(View rootView) {
        int i = R.id.deviceConfigListProgress;
        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, i);
        if (progressBar != null) {
            i = R.id.deviceConfigListRV;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
            if (recyclerView != null) {
                i = R.id.search_devices;
                MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                if (materialButton != null) {
                    return new FragmentDeviceListBinding((ConstraintLayout) rootView, progressBar, recyclerView, materialButton);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

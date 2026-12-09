package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.tabs.TabLayout;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentCircuitDetailBinding implements ViewBinding {
    public final ViewCircuitDetailHistoryBinding layoutHistory;
    public final ViewCircuitDetailSettingsBinding layoutSettings;
    public final ViewCircuitDetailUploadBinding layoutUpload;
    private final ConstraintLayout rootView;
    public final TabLayout tabLayout;

    private FragmentCircuitDetailBinding(ConstraintLayout rootView, ViewCircuitDetailHistoryBinding layoutHistory, ViewCircuitDetailSettingsBinding layoutSettings, ViewCircuitDetailUploadBinding layoutUpload, TabLayout tabLayout) {
        this.rootView = rootView;
        this.layoutHistory = layoutHistory;
        this.layoutSettings = layoutSettings;
        this.layoutUpload = layoutUpload;
        this.tabLayout = tabLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentCircuitDetailBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentCircuitDetailBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_circuit_detail, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentCircuitDetailBinding bind(View rootView) {
        int i = R.id.layoutHistory;
        View viewFindChildViewById = ViewBindings.findChildViewById(rootView, i);
        if (viewFindChildViewById != null) {
            ViewCircuitDetailHistoryBinding viewCircuitDetailHistoryBindingBind = ViewCircuitDetailHistoryBinding.bind(viewFindChildViewById);
            i = R.id.layoutSettings;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(rootView, i);
            if (viewFindChildViewById2 != null) {
                ViewCircuitDetailSettingsBinding viewCircuitDetailSettingsBindingBind = ViewCircuitDetailSettingsBinding.bind(viewFindChildViewById2);
                i = R.id.layoutUpload;
                View viewFindChildViewById3 = ViewBindings.findChildViewById(rootView, i);
                if (viewFindChildViewById3 != null) {
                    ViewCircuitDetailUploadBinding viewCircuitDetailUploadBindingBind = ViewCircuitDetailUploadBinding.bind(viewFindChildViewById3);
                    i = R.id.tabLayout;
                    TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(rootView, i);
                    if (tabLayout != null) {
                        return new FragmentCircuitDetailBinding((ConstraintLayout) rootView, viewCircuitDetailHistoryBindingBind, viewCircuitDetailSettingsBindingBind, viewCircuitDetailUploadBindingBind, tabLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

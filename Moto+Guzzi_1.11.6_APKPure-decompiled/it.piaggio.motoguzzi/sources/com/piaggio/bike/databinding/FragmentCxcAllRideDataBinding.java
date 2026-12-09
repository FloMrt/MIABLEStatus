package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentCxcAllRideDataBinding implements ViewBinding {
    public final ViewCircuitDetailUploadBinding layoutUpload;
    private final ConstraintLayout rootView;

    private FragmentCxcAllRideDataBinding(ConstraintLayout rootView, ViewCircuitDetailUploadBinding layoutUpload) {
        this.rootView = rootView;
        this.layoutUpload = layoutUpload;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentCxcAllRideDataBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentCxcAllRideDataBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_cxc_all_ride_data, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentCxcAllRideDataBinding bind(View rootView) {
        int i = R.id.layoutUpload;
        View viewFindChildViewById = ViewBindings.findChildViewById(rootView, i);
        if (viewFindChildViewById != null) {
            return new FragmentCxcAllRideDataBinding((ConstraintLayout) rootView, ViewCircuitDetailUploadBinding.bind(viewFindChildViewById));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

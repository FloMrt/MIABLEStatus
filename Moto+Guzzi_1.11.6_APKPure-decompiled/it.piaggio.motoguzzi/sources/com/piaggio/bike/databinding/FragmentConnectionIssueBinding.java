package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentConnectionIssueBinding implements ViewBinding {
    private final LinearLayoutCompat rootView;
    public final TextView tvConnectVehicleFailGuide;

    private FragmentConnectionIssueBinding(LinearLayoutCompat rootView, TextView tvConnectVehicleFailGuide) {
        this.rootView = rootView;
        this.tvConnectVehicleFailGuide = tvConnectVehicleFailGuide;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayoutCompat getRoot() {
        return this.rootView;
    }

    public static FragmentConnectionIssueBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentConnectionIssueBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_connection_issue, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentConnectionIssueBinding bind(View rootView) {
        int i = R.id.tv_connect_vehicle_fail_guide;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            return new FragmentConnectionIssueBinding((LinearLayoutCompat) rootView, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

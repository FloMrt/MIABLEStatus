package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class LayoutSosPendingRequestBinding implements ViewBinding {
    private final View rootView;
    public final RecyclerView rvPendingRequest;

    private LayoutSosPendingRequestBinding(View rootView, RecyclerView rvPendingRequest) {
        this.rootView = rootView;
        this.rvPendingRequest = rvPendingRequest;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static LayoutSosPendingRequestBinding inflate(LayoutInflater inflater, ViewGroup parent) {
        if (parent == null) {
            throw new NullPointerException("parent");
        }
        inflater.inflate(R.layout.layout_sos_pending_request, parent);
        return bind(parent);
    }

    public static LayoutSosPendingRequestBinding bind(View rootView) {
        int i = R.id.rv_pending_request;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
        if (recyclerView != null) {
            return new LayoutSosPendingRequestBinding(rootView, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

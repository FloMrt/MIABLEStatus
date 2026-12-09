package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ViewCircuitDetailHistoryBinding implements ViewBinding {
    public final ImageView ivFilter;
    private final ConstraintLayout rootView;
    public final RecyclerView rvHistory;

    private ViewCircuitDetailHistoryBinding(ConstraintLayout rootView, ImageView ivFilter, RecyclerView rvHistory) {
        this.rootView = rootView;
        this.ivFilter = ivFilter;
        this.rvHistory = rvHistory;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ViewCircuitDetailHistoryBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewCircuitDetailHistoryBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.view_circuit_detail_history, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ViewCircuitDetailHistoryBinding bind(View rootView) {
        int i = R.id.ivFilter;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.rvHistory;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
            if (recyclerView != null) {
                return new ViewCircuitDetailHistoryBinding((ConstraintLayout) rootView, imageView, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

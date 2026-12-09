package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class LayoutSosAcceptedRequestBinding implements ViewBinding {
    private final View rootView;
    public final RecyclerView rvAcceptedRequest;
    public final TextView tvEmptyAcceptedRequest;

    private LayoutSosAcceptedRequestBinding(View rootView, RecyclerView rvAcceptedRequest, TextView tvEmptyAcceptedRequest) {
        this.rootView = rootView;
        this.rvAcceptedRequest = rvAcceptedRequest;
        this.tvEmptyAcceptedRequest = tvEmptyAcceptedRequest;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static LayoutSosAcceptedRequestBinding inflate(LayoutInflater inflater, ViewGroup parent) {
        if (parent == null) {
            throw new NullPointerException("parent");
        }
        inflater.inflate(R.layout.layout_sos_accepted_request, parent);
        return bind(parent);
    }

    public static LayoutSosAcceptedRequestBinding bind(View rootView) {
        int i = R.id.rv_accepted_request;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
        if (recyclerView != null) {
            i = R.id.tv_empty_accepted_request;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                return new LayoutSosAcceptedRequestBinding(rootView, recyclerView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

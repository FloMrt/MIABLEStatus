package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class LayoutSosContactsBinding implements ViewBinding {
    private final View rootView;
    public final RecyclerView rvContacts;

    private LayoutSosContactsBinding(View rootView, RecyclerView rvContacts) {
        this.rootView = rootView;
        this.rvContacts = rvContacts;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static LayoutSosContactsBinding inflate(LayoutInflater inflater, ViewGroup parent) {
        if (parent == null) {
            throw new NullPointerException("parent");
        }
        inflater.inflate(R.layout.layout_sos_contacts, parent);
        return bind(parent);
    }

    public static LayoutSosContactsBinding bind(View rootView) {
        int i = R.id.rv_contacts;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
        if (recyclerView != null) {
            return new LayoutSosContactsBinding(rootView, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

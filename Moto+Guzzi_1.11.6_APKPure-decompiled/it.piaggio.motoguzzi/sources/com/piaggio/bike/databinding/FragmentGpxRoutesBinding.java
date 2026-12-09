package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentGpxRoutesBinding implements ViewBinding {
    public final MaterialButton btnAdd;
    public final TextInputEditText etSearch;
    private final ConstraintLayout rootView;
    public final RecyclerView rvRoutes;
    public final TextView textView1;
    public final TextView textView2;
    public final TextView tvEmpty;
    public final TextView tvListType;

    private FragmentGpxRoutesBinding(ConstraintLayout rootView, MaterialButton btnAdd, TextInputEditText etSearch, RecyclerView rvRoutes, TextView textView1, TextView textView2, TextView tvEmpty, TextView tvListType) {
        this.rootView = rootView;
        this.btnAdd = btnAdd;
        this.etSearch = etSearch;
        this.rvRoutes = rvRoutes;
        this.textView1 = textView1;
        this.textView2 = textView2;
        this.tvEmpty = tvEmpty;
        this.tvListType = tvListType;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentGpxRoutesBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentGpxRoutesBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_gpx_routes, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentGpxRoutesBinding bind(View rootView) {
        int i = R.id.btnAdd;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
        if (materialButton != null) {
            i = R.id.etSearch;
            TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
            if (textInputEditText != null) {
                i = R.id.rvRoutes;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                if (recyclerView != null) {
                    i = R.id.textView1;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.textView2;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            i = R.id.tvEmpty;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView3 != null) {
                                i = R.id.tvListType;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView4 != null) {
                                    return new FragmentGpxRoutesBinding((ConstraintLayout) rootView, materialButton, textInputEditText, recyclerView, textView, textView2, textView3, textView4);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

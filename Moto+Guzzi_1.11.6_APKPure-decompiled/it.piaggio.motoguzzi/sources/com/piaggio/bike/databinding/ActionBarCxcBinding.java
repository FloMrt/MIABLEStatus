package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ActionBarCxcBinding implements ViewBinding {
    public final AppBarLayout appBarLayoutWithLabel;
    public final ConstraintLayout clCircuitName;
    public final ImageView ivEdit;
    private final AppBarLayout rootView;
    public final ImageView toolbarLogo;
    public final TextView toolbarTitle;
    public final MaterialToolbar toolbarWithLabel;
    public final TextView tvName;

    private ActionBarCxcBinding(AppBarLayout rootView, AppBarLayout appBarLayoutWithLabel, ConstraintLayout clCircuitName, ImageView ivEdit, ImageView toolbarLogo, TextView toolbarTitle, MaterialToolbar toolbarWithLabel, TextView tvName) {
        this.rootView = rootView;
        this.appBarLayoutWithLabel = appBarLayoutWithLabel;
        this.clCircuitName = clCircuitName;
        this.ivEdit = ivEdit;
        this.toolbarLogo = toolbarLogo;
        this.toolbarTitle = toolbarTitle;
        this.toolbarWithLabel = toolbarWithLabel;
        this.tvName = tvName;
    }

    @Override // androidx.viewbinding.ViewBinding
    public AppBarLayout getRoot() {
        return this.rootView;
    }

    public static ActionBarCxcBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActionBarCxcBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.action_bar_cxc, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActionBarCxcBinding bind(View rootView) {
        AppBarLayout appBarLayout = (AppBarLayout) rootView;
        int i = R.id.clCircuitName;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
        if (constraintLayout != null) {
            i = R.id.ivEdit;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.toolbarLogo;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView2 != null) {
                    i = R.id.toolbarTitle;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.toolbarWithLabel;
                        MaterialToolbar materialToolbar = (MaterialToolbar) ViewBindings.findChildViewById(rootView, i);
                        if (materialToolbar != null) {
                            i = R.id.tvName;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                return new ActionBarCxcBinding(appBarLayout, appBarLayout, constraintLayout, imageView, imageView2, textView, materialToolbar, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

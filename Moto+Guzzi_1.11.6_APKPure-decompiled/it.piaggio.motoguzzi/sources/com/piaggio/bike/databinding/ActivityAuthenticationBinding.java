package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.appbar.AppBarLayout;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityAuthenticationBinding implements ViewBinding {
    public final AppBarLayout appBarLayout;
    public final FrameLayout mainContainer;
    private final CoordinatorLayout rootView;
    public final ImageView vehicleImage;
    public final ProgressBar waitProgress;

    private ActivityAuthenticationBinding(CoordinatorLayout rootView, AppBarLayout appBarLayout, FrameLayout mainContainer, ImageView vehicleImage, ProgressBar waitProgress) {
        this.rootView = rootView;
        this.appBarLayout = appBarLayout;
        this.mainContainer = mainContainer;
        this.vehicleImage = vehicleImage;
        this.waitProgress = waitProgress;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CoordinatorLayout getRoot() {
        return this.rootView;
    }

    public static ActivityAuthenticationBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityAuthenticationBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_authentication, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityAuthenticationBinding bind(View rootView) {
        int i = R.id.app_bar_layout;
        AppBarLayout appBarLayout = (AppBarLayout) ViewBindings.findChildViewById(rootView, i);
        if (appBarLayout != null) {
            i = R.id.main_container;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
            if (frameLayout != null) {
                i = R.id.vehicleImage;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.waitProgress;
                    ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, i);
                    if (progressBar != null) {
                        return new ActivityAuthenticationBinding((CoordinatorLayout) rootView, appBarLayout, frameLayout, imageView, progressBar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

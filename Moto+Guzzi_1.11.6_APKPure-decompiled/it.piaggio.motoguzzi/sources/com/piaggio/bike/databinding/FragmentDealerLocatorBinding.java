package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatToggleButton;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentDealerLocatorBinding implements ViewBinding {
    public final FrameLayout container;
    public final AppCompatToggleButton dealerAssistanceButton;
    public final LinearLayout dealerFilterContainer;
    public final ImageView dealerInfo;
    public final AppCompatToggleButton dealerStoresButton;
    private final CoordinatorLayout rootView;

    private FragmentDealerLocatorBinding(CoordinatorLayout rootView, FrameLayout container, AppCompatToggleButton dealerAssistanceButton, LinearLayout dealerFilterContainer, ImageView dealerInfo, AppCompatToggleButton dealerStoresButton) {
        this.rootView = rootView;
        this.container = container;
        this.dealerAssistanceButton = dealerAssistanceButton;
        this.dealerFilterContainer = dealerFilterContainer;
        this.dealerInfo = dealerInfo;
        this.dealerStoresButton = dealerStoresButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CoordinatorLayout getRoot() {
        return this.rootView;
    }

    public static FragmentDealerLocatorBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentDealerLocatorBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_dealer_locator, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentDealerLocatorBinding bind(View rootView) {
        int i = R.id.container;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
        if (frameLayout != null) {
            i = R.id.dealerAssistanceButton;
            AppCompatToggleButton appCompatToggleButton = (AppCompatToggleButton) ViewBindings.findChildViewById(rootView, i);
            if (appCompatToggleButton != null) {
                i = R.id.dealerFilterContainer;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout != null) {
                    i = R.id.dealerInfo;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView != null) {
                        i = R.id.dealerStoresButton;
                        AppCompatToggleButton appCompatToggleButton2 = (AppCompatToggleButton) ViewBindings.findChildViewById(rootView, i);
                        if (appCompatToggleButton2 != null) {
                            return new FragmentDealerLocatorBinding((CoordinatorLayout) rootView, frameLayout, appCompatToggleButton, linearLayout, imageView, appCompatToggleButton2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

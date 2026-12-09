package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager.widget.ViewPager;
import com.appdoit.utils.view.viewpager.ViewPagerIndicator;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class LayoutNavigationTutorialBinding implements ViewBinding {
    public final MaterialButton navigationTutorialCloseButton;
    public final MaterialButton navigationTutorialCloseButton2;
    public final MaterialButton navigationTutorialNextButton;
    public final ViewPager navigationTutorialPager;
    public final ViewPagerIndicator navigationTutorialPagerIndicator;
    public final ConstraintLayout rootPagerFrameContainer;
    private final ConstraintLayout rootView;

    private LayoutNavigationTutorialBinding(ConstraintLayout rootView, MaterialButton navigationTutorialCloseButton, MaterialButton navigationTutorialCloseButton2, MaterialButton navigationTutorialNextButton, ViewPager navigationTutorialPager, ViewPagerIndicator navigationTutorialPagerIndicator, ConstraintLayout rootPagerFrameContainer) {
        this.rootView = rootView;
        this.navigationTutorialCloseButton = navigationTutorialCloseButton;
        this.navigationTutorialCloseButton2 = navigationTutorialCloseButton2;
        this.navigationTutorialNextButton = navigationTutorialNextButton;
        this.navigationTutorialPager = navigationTutorialPager;
        this.navigationTutorialPagerIndicator = navigationTutorialPagerIndicator;
        this.rootPagerFrameContainer = rootPagerFrameContainer;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static LayoutNavigationTutorialBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static LayoutNavigationTutorialBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.layout_navigation_tutorial, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static LayoutNavigationTutorialBinding bind(View rootView) {
        int i = R.id.navigationTutorialCloseButton;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
        if (materialButton != null) {
            i = R.id.navigationTutorialCloseButton2;
            MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
            if (materialButton2 != null) {
                i = R.id.navigationTutorialNextButton;
                MaterialButton materialButton3 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                if (materialButton3 != null) {
                    i = R.id.navigationTutorialPager;
                    ViewPager viewPager = (ViewPager) ViewBindings.findChildViewById(rootView, i);
                    if (viewPager != null) {
                        i = R.id.navigationTutorialPagerIndicator;
                        ViewPagerIndicator viewPagerIndicator = (ViewPagerIndicator) ViewBindings.findChildViewById(rootView, i);
                        if (viewPagerIndicator != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
                            return new LayoutNavigationTutorialBinding(constraintLayout, materialButton, materialButton2, materialButton3, viewPager, viewPagerIndicator, constraintLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

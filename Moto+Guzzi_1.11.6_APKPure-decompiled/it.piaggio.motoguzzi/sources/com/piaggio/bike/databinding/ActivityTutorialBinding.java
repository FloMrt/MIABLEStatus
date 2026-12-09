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
public final class ActivityTutorialBinding implements ViewBinding {
    public final ConstraintLayout pagerFrameContainer;
    private final ConstraintLayout rootView;
    public final MaterialButton tutorialNextButton;
    public final ViewPagerIndicator tutorialPagerIndicator;
    public final MaterialButton tutorialSkipButton;
    public final ViewPager tutorialViewPager;

    private ActivityTutorialBinding(ConstraintLayout rootView, ConstraintLayout pagerFrameContainer, MaterialButton tutorialNextButton, ViewPagerIndicator tutorialPagerIndicator, MaterialButton tutorialSkipButton, ViewPager tutorialViewPager) {
        this.rootView = rootView;
        this.pagerFrameContainer = pagerFrameContainer;
        this.tutorialNextButton = tutorialNextButton;
        this.tutorialPagerIndicator = tutorialPagerIndicator;
        this.tutorialSkipButton = tutorialSkipButton;
        this.tutorialViewPager = tutorialViewPager;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityTutorialBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityTutorialBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_tutorial, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityTutorialBinding bind(View rootView) {
        ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
        int i = R.id.tutorialNextButton;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
        if (materialButton != null) {
            i = R.id.tutorialPagerIndicator;
            ViewPagerIndicator viewPagerIndicator = (ViewPagerIndicator) ViewBindings.findChildViewById(rootView, i);
            if (viewPagerIndicator != null) {
                i = R.id.tutorialSkipButton;
                MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                if (materialButton2 != null) {
                    i = R.id.tutorialViewPager;
                    ViewPager viewPager = (ViewPager) ViewBindings.findChildViewById(rootView, i);
                    if (viewPager != null) {
                        return new ActivityTutorialBinding(constraintLayout, constraintLayout, materialButton, viewPagerIndicator, materialButton2, viewPager);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

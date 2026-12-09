package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager.widget.ViewPager;
import com.appdoit.utils.view.viewpager.ViewPagerIndicator;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentVehicleTutorialBinding implements ViewBinding {
    public final ImageButton btnTutorialCloseButton;
    public final MaterialButton btnTutorialNextButton;
    public final MaterialButton btnTutorialPrevButton;
    public final ConstraintLayout rootPagerFrameContainer;
    private final ConstraintLayout rootView;
    public final ViewPagerIndicator vehicleTutorialPagerIndicator;
    public final ViewPager vpTutorial;

    private FragmentVehicleTutorialBinding(ConstraintLayout rootView, ImageButton btnTutorialCloseButton, MaterialButton btnTutorialNextButton, MaterialButton btnTutorialPrevButton, ConstraintLayout rootPagerFrameContainer, ViewPagerIndicator vehicleTutorialPagerIndicator, ViewPager vpTutorial) {
        this.rootView = rootView;
        this.btnTutorialCloseButton = btnTutorialCloseButton;
        this.btnTutorialNextButton = btnTutorialNextButton;
        this.btnTutorialPrevButton = btnTutorialPrevButton;
        this.rootPagerFrameContainer = rootPagerFrameContainer;
        this.vehicleTutorialPagerIndicator = vehicleTutorialPagerIndicator;
        this.vpTutorial = vpTutorial;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentVehicleTutorialBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentVehicleTutorialBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_vehicle_tutorial, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentVehicleTutorialBinding bind(View rootView) {
        int i = R.id.btnTutorialCloseButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, i);
        if (imageButton != null) {
            i = R.id.btnTutorialNextButton;
            MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
            if (materialButton != null) {
                i = R.id.btnTutorialPrevButton;
                MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                if (materialButton2 != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
                    i = R.id.vehicleTutorialPagerIndicator;
                    ViewPagerIndicator viewPagerIndicator = (ViewPagerIndicator) ViewBindings.findChildViewById(rootView, i);
                    if (viewPagerIndicator != null) {
                        i = R.id.vpTutorial;
                        ViewPager viewPager = (ViewPager) ViewBindings.findChildViewById(rootView, i);
                        if (viewPager != null) {
                            return new FragmentVehicleTutorialBinding(constraintLayout, imageButton, materialButton, materialButton2, constraintLayout, viewPagerIndicator, viewPager);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

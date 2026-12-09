package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentStatisticsBinding implements ViewBinding {
    public final AppBarLayout appBarLayout;
    public final FrameLayout headerContainer;
    private final CoordinatorLayout rootView;
    public final TabLayout statisticsTabLayout;
    public final ViewPager2 statisticsViewpager;

    private FragmentStatisticsBinding(CoordinatorLayout rootView, AppBarLayout appBarLayout, FrameLayout headerContainer, TabLayout statisticsTabLayout, ViewPager2 statisticsViewpager) {
        this.rootView = rootView;
        this.appBarLayout = appBarLayout;
        this.headerContainer = headerContainer;
        this.statisticsTabLayout = statisticsTabLayout;
        this.statisticsViewpager = statisticsViewpager;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CoordinatorLayout getRoot() {
        return this.rootView;
    }

    public static FragmentStatisticsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentStatisticsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_statistics, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentStatisticsBinding bind(View rootView) {
        int i = R.id.app_bar_layout;
        AppBarLayout appBarLayout = (AppBarLayout) ViewBindings.findChildViewById(rootView, i);
        if (appBarLayout != null) {
            i = R.id.headerContainer;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
            if (frameLayout != null) {
                i = R.id.statisticsTabLayout;
                TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(rootView, i);
                if (tabLayout != null) {
                    i = R.id.statisticsViewpager;
                    ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(rootView, i);
                    if (viewPager2 != null) {
                        return new FragmentStatisticsBinding((CoordinatorLayout) rootView, appBarLayout, frameLayout, tabLayout, viewPager2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

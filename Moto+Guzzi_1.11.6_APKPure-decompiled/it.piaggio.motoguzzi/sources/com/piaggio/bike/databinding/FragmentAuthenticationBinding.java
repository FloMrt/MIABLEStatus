package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentAuthenticationBinding implements ViewBinding {
    public final TabLayout loginTabLayout;
    public final ViewPager2 loginViewPager;
    private final LinearLayout rootView;

    private FragmentAuthenticationBinding(LinearLayout rootView, TabLayout loginTabLayout, ViewPager2 loginViewPager) {
        this.rootView = rootView;
        this.loginTabLayout = loginTabLayout;
        this.loginViewPager = loginViewPager;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentAuthenticationBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentAuthenticationBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_authentication, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentAuthenticationBinding bind(View rootView) {
        int i = R.id.login_tab_layout;
        TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(rootView, i);
        if (tabLayout != null) {
            i = R.id.login_view_pager;
            ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(rootView, i);
            if (viewPager2 != null) {
                return new FragmentAuthenticationBinding((LinearLayout) rootView, tabLayout, viewPager2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

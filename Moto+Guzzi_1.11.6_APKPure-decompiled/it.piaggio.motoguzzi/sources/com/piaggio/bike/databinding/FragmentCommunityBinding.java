package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.tabs.TabLayout;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentCommunityBinding implements ViewBinding {
    public final ActionBarBinding actionBar;
    public final TabLayout communityTabLayout;
    public final FrameLayout container;
    private final RelativeLayout rootView;

    private FragmentCommunityBinding(RelativeLayout rootView, ActionBarBinding actionBar, TabLayout communityTabLayout, FrameLayout container) {
        this.rootView = rootView;
        this.actionBar = actionBar;
        this.communityTabLayout = communityTabLayout;
        this.container = container;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static FragmentCommunityBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentCommunityBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_community, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentCommunityBinding bind(View rootView) {
        int i = R.id.actionBar;
        View viewFindChildViewById = ViewBindings.findChildViewById(rootView, i);
        if (viewFindChildViewById != null) {
            ActionBarBinding actionBarBindingBind = ActionBarBinding.bind(viewFindChildViewById);
            int i2 = R.id.communityTabLayout;
            TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(rootView, i2);
            if (tabLayout != null) {
                i2 = R.id.container;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i2);
                if (frameLayout != null) {
                    return new FragmentCommunityBinding((RelativeLayout) rootView, actionBarBindingBind, tabLayout, frameLayout);
                }
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

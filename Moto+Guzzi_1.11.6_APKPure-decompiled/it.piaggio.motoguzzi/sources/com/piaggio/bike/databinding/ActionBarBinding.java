package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ActionBarBinding implements ViewBinding {
    public final AppBarLayout appBarLayout;
    private final AppBarLayout rootView;
    public final MaterialToolbar toolbar;

    private ActionBarBinding(AppBarLayout rootView, AppBarLayout appBarLayout, MaterialToolbar toolbar) {
        this.rootView = rootView;
        this.appBarLayout = appBarLayout;
        this.toolbar = toolbar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public AppBarLayout getRoot() {
        return this.rootView;
    }

    public static ActionBarBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActionBarBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.action_bar, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActionBarBinding bind(View rootView) {
        AppBarLayout appBarLayout = (AppBarLayout) rootView;
        int i = R.id.toolbar;
        MaterialToolbar materialToolbar = (MaterialToolbar) ViewBindings.findChildViewById(rootView, i);
        if (materialToolbar != null) {
            return new ActionBarBinding(appBarLayout, appBarLayout, materialToolbar);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ActionBarWithLabelBinding implements ViewBinding {
    public final AppBarLayout appBarLayoutWithLabel;
    private final AppBarLayout rootView;
    public final TextView toolbarTitle;
    public final MaterialToolbar toolbarWithLabel;

    private ActionBarWithLabelBinding(AppBarLayout rootView, AppBarLayout appBarLayoutWithLabel, TextView toolbarTitle, MaterialToolbar toolbarWithLabel) {
        this.rootView = rootView;
        this.appBarLayoutWithLabel = appBarLayoutWithLabel;
        this.toolbarTitle = toolbarTitle;
        this.toolbarWithLabel = toolbarWithLabel;
    }

    @Override // androidx.viewbinding.ViewBinding
    public AppBarLayout getRoot() {
        return this.rootView;
    }

    public static ActionBarWithLabelBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActionBarWithLabelBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.action_bar_with_label, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActionBarWithLabelBinding bind(View rootView) {
        AppBarLayout appBarLayout = (AppBarLayout) rootView;
        int i = R.id.toolbarTitle;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.toolbarWithLabel;
            MaterialToolbar materialToolbar = (MaterialToolbar) ViewBindings.findChildViewById(rootView, i);
            if (materialToolbar != null) {
                return new ActionBarWithLabelBinding(appBarLayout, appBarLayout, textView, materialToolbar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

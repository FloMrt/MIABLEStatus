package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.google.android.material.appbar.MaterialToolbar;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ActionBarNavigatorBinding implements ViewBinding {
    private final MaterialToolbar rootView;
    public final MaterialToolbar toolbar;

    private ActionBarNavigatorBinding(MaterialToolbar rootView, MaterialToolbar toolbar) {
        this.rootView = rootView;
        this.toolbar = toolbar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialToolbar getRoot() {
        return this.rootView;
    }

    public static ActionBarNavigatorBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActionBarNavigatorBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.action_bar_navigator, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActionBarNavigatorBinding bind(View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        MaterialToolbar materialToolbar = (MaterialToolbar) rootView;
        return new ActionBarNavigatorBinding(materialToolbar, materialToolbar);
    }
}

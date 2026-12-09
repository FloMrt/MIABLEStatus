package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityPhotoBinding implements ViewBinding {
    public final FrameLayout mainContainer;
    private final CoordinatorLayout rootView;
    public final ActionBarBinding toolbarLayout;

    private ActivityPhotoBinding(CoordinatorLayout rootView, FrameLayout mainContainer, ActionBarBinding toolbarLayout) {
        this.rootView = rootView;
        this.mainContainer = mainContainer;
        this.toolbarLayout = toolbarLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CoordinatorLayout getRoot() {
        return this.rootView;
    }

    public static ActivityPhotoBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityPhotoBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_photo, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityPhotoBinding bind(View rootView) {
        View viewFindChildViewById;
        int i = R.id.mainContainer;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
        if (frameLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.toolbar_layout))) != null) {
            return new ActivityPhotoBinding((CoordinatorLayout) rootView, frameLayout, ActionBarBinding.bind(viewFindChildViewById));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

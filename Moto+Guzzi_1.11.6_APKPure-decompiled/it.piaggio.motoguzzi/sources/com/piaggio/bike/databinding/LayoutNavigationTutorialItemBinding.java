package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class LayoutNavigationTutorialItemBinding implements ViewBinding {
    public final ImageView introImage;
    public final LinearLayoutCompat introImageContainer;
    public final AppCompatTextView introLabel;
    public final AppCompatTextView introText;
    private final ConstraintLayout rootView;

    private LayoutNavigationTutorialItemBinding(ConstraintLayout rootView, ImageView introImage, LinearLayoutCompat introImageContainer, AppCompatTextView introLabel, AppCompatTextView introText) {
        this.rootView = rootView;
        this.introImage = introImage;
        this.introImageContainer = introImageContainer;
        this.introLabel = introLabel;
        this.introText = introText;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static LayoutNavigationTutorialItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static LayoutNavigationTutorialItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.layout_navigation_tutorial_item, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static LayoutNavigationTutorialItemBinding bind(View rootView) {
        int i = R.id.introImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.introImageContainer;
            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(rootView, i);
            if (linearLayoutCompat != null) {
                i = R.id.introLabel;
                AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                if (appCompatTextView != null) {
                    i = R.id.introText;
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                    if (appCompatTextView2 != null) {
                        return new LayoutNavigationTutorialItemBinding((ConstraintLayout) rootView, imageView, linearLayoutCompat, appCompatTextView, appCompatTextView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

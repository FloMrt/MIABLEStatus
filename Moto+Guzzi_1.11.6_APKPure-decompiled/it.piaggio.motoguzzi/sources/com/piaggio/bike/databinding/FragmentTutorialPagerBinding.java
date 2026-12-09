package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentTutorialPagerBinding implements ViewBinding {
    public final RelativeLayout relativeLayout;
    private final LinearLayout rootView;
    public final TextView tutorialDescriptionItem;
    public final ImageView tutorialImageItem;
    public final TextView tutorialTitleItem;

    private FragmentTutorialPagerBinding(LinearLayout rootView, RelativeLayout relativeLayout, TextView tutorialDescriptionItem, ImageView tutorialImageItem, TextView tutorialTitleItem) {
        this.rootView = rootView;
        this.relativeLayout = relativeLayout;
        this.tutorialDescriptionItem = tutorialDescriptionItem;
        this.tutorialImageItem = tutorialImageItem;
        this.tutorialTitleItem = tutorialTitleItem;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentTutorialPagerBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentTutorialPagerBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_tutorial_pager, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentTutorialPagerBinding bind(View rootView) {
        int i = R.id.relativeLayout;
        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
        if (relativeLayout != null) {
            i = R.id.tutorialDescriptionItem;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tutorialImageItem;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.tutorialTitleItem;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        return new FragmentTutorialPagerBinding((LinearLayout) rootView, relativeLayout, textView, imageView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

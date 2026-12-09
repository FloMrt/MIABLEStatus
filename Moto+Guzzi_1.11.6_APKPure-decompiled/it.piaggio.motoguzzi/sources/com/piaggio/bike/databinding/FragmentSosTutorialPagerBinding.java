package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentSosTutorialPagerBinding implements ViewBinding {
    public final ImageView ivTutorial;
    private final ConstraintLayout rootView;
    public final TextView tvTutorialDescription;
    public final TextView tvTutorialIntro;
    public final TextView tvTutorialNotice;
    public final TextView tvTutorialTitle;

    private FragmentSosTutorialPagerBinding(ConstraintLayout rootView, ImageView ivTutorial, TextView tvTutorialDescription, TextView tvTutorialIntro, TextView tvTutorialNotice, TextView tvTutorialTitle) {
        this.rootView = rootView;
        this.ivTutorial = ivTutorial;
        this.tvTutorialDescription = tvTutorialDescription;
        this.tvTutorialIntro = tvTutorialIntro;
        this.tvTutorialNotice = tvTutorialNotice;
        this.tvTutorialTitle = tvTutorialTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentSosTutorialPagerBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentSosTutorialPagerBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_sos_tutorial_pager, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentSosTutorialPagerBinding bind(View rootView) {
        int i = R.id.ivTutorial;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.tvTutorialDescription;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tvTutorialIntro;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.tvTutorialNotice;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        i = R.id.tvTutorialTitle;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView4 != null) {
                            return new FragmentSosTutorialPagerBinding((ConstraintLayout) rootView, imageView, textView, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

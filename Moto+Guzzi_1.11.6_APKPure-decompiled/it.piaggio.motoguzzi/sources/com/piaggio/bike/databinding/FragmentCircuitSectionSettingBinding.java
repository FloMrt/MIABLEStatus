package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentCircuitSectionSettingBinding implements ViewBinding {
    public final ImageView ivNext;
    public final ImageView ivPrevious;
    public final LinearLayout linearLayout;
    public final LinearLayout llSectionSettings;
    private final ConstraintLayout rootView;
    public final TextView tvSectionName;

    private FragmentCircuitSectionSettingBinding(ConstraintLayout rootView, ImageView ivNext, ImageView ivPrevious, LinearLayout linearLayout, LinearLayout llSectionSettings, TextView tvSectionName) {
        this.rootView = rootView;
        this.ivNext = ivNext;
        this.ivPrevious = ivPrevious;
        this.linearLayout = linearLayout;
        this.llSectionSettings = llSectionSettings;
        this.tvSectionName = tvSectionName;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentCircuitSectionSettingBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentCircuitSectionSettingBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_circuit_section_setting, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentCircuitSectionSettingBinding bind(View rootView) {
        int i = R.id.ivNext;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.ivPrevious;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.linearLayout;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout != null) {
                    i = R.id.llSectionSettings;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                    if (linearLayout2 != null) {
                        i = R.id.tvSectionName;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView != null) {
                            return new FragmentCircuitSectionSettingBinding((ConstraintLayout) rootView, imageView, imageView2, linearLayout, linearLayout2, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

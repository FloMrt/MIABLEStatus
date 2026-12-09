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
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentFeaturePurchaseProcessBinding implements ViewBinding {
    public final MaterialButton btnAction;
    public final TextView btnSubAction;
    public final ImageView ivIcon;
    public final LinearLayout linearLayout;
    private final ConstraintLayout rootView;
    public final TextView tvAdvise;
    public final TextView tvContent;
    public final TextView tvPurchaseSuccessful;

    private FragmentFeaturePurchaseProcessBinding(ConstraintLayout rootView, MaterialButton btnAction, TextView btnSubAction, ImageView ivIcon, LinearLayout linearLayout, TextView tvAdvise, TextView tvContent, TextView tvPurchaseSuccessful) {
        this.rootView = rootView;
        this.btnAction = btnAction;
        this.btnSubAction = btnSubAction;
        this.ivIcon = ivIcon;
        this.linearLayout = linearLayout;
        this.tvAdvise = tvAdvise;
        this.tvContent = tvContent;
        this.tvPurchaseSuccessful = tvPurchaseSuccessful;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentFeaturePurchaseProcessBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentFeaturePurchaseProcessBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_feature_purchase_process, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentFeaturePurchaseProcessBinding bind(View rootView) {
        int i = R.id.btnAction;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
        if (materialButton != null) {
            i = R.id.btnSubAction;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.ivIcon;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.linearLayout;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                    if (linearLayout != null) {
                        i = R.id.tvAdvise;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            i = R.id.tvContent;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView3 != null) {
                                i = R.id.tvPurchaseSuccessful;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView4 != null) {
                                    return new FragmentFeaturePurchaseProcessBinding((ConstraintLayout) rootView, materialButton, textView, imageView, linearLayout, textView2, textView3, textView4);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

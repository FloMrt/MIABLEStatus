package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ItemCircuitBinding implements ViewBinding {
    public final ImageView ivAction;
    public final ImageView ivFlag;
    public final ImageView ivPhoto;
    private final MaterialCardView rootView;
    public final TextView tvAddress;

    private ItemCircuitBinding(MaterialCardView rootView, ImageView ivAction, ImageView ivFlag, ImageView ivPhoto, TextView tvAddress) {
        this.rootView = rootView;
        this.ivAction = ivAction;
        this.ivFlag = ivFlag;
        this.ivPhoto = ivPhoto;
        this.tvAddress = tvAddress;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static ItemCircuitBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemCircuitBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_circuit, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemCircuitBinding bind(View rootView) {
        int i = R.id.ivAction;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.ivFlag;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.ivPhoto;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView3 != null) {
                    i = R.id.tvAddress;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null) {
                        return new ItemCircuitBinding((MaterialCardView) rootView, imageView, imageView2, imageView3, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

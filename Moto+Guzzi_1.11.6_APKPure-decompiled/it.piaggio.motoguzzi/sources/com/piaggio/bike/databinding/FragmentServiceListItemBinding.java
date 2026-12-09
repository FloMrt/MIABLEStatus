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
public final class FragmentServiceListItemBinding implements ViewBinding {
    private final ConstraintLayout rootView;
    public final TextView serviceItemDescription;
    public final TextView serviceItemInfo;
    public final ImageView serviceItemLeftIcon;
    public final ImageView serviceItemRightIcon;
    public final TextView serviceItemTitle;

    private FragmentServiceListItemBinding(ConstraintLayout rootView, TextView serviceItemDescription, TextView serviceItemInfo, ImageView serviceItemLeftIcon, ImageView serviceItemRightIcon, TextView serviceItemTitle) {
        this.rootView = rootView;
        this.serviceItemDescription = serviceItemDescription;
        this.serviceItemInfo = serviceItemInfo;
        this.serviceItemLeftIcon = serviceItemLeftIcon;
        this.serviceItemRightIcon = serviceItemRightIcon;
        this.serviceItemTitle = serviceItemTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentServiceListItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentServiceListItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_service_list_item, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentServiceListItemBinding bind(View rootView) {
        int i = R.id.serviceItemDescription;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.serviceItemInfo;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.serviceItemLeftIcon;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.serviceItemRightIcon;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView2 != null) {
                        i = R.id.serviceItemTitle;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            return new FragmentServiceListItemBinding((ConstraintLayout) rootView, textView, textView2, imageView, imageView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

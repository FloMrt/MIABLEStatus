package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentHomeMenuItemBinding implements ViewBinding {
    public final ImageView imgBadge;
    public final LinearLayout menuItem;
    public final ImageView menuItemChevron;
    public final TextView menuItemLabel;
    private final LinearLayout rootView;

    private FragmentHomeMenuItemBinding(LinearLayout rootView, ImageView imgBadge, LinearLayout menuItem, ImageView menuItemChevron, TextView menuItemLabel) {
        this.rootView = rootView;
        this.imgBadge = imgBadge;
        this.menuItem = menuItem;
        this.menuItemChevron = menuItemChevron;
        this.menuItemLabel = menuItemLabel;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentHomeMenuItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentHomeMenuItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_home_menu_item, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentHomeMenuItemBinding bind(View rootView) {
        int i = R.id.imgBadge;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            LinearLayout linearLayout = (LinearLayout) rootView;
            i = R.id.menuItemChevron;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.menuItemLabel;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    return new FragmentHomeMenuItemBinding(linearLayout, imageView, linearLayout, imageView2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ItemSectionOptionsSettingBinding implements ViewBinding {
    private final ConstraintLayout rootView;
    public final Spinner spOptions;
    public final TextView tvName;

    private ItemSectionOptionsSettingBinding(ConstraintLayout rootView, Spinner spOptions, TextView tvName) {
        this.rootView = rootView;
        this.spOptions = spOptions;
        this.tvName = tvName;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemSectionOptionsSettingBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemSectionOptionsSettingBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_section_options_setting, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemSectionOptionsSettingBinding bind(View rootView) {
        int i = R.id.spOptions;
        Spinner spinner = (Spinner) ViewBindings.findChildViewById(rootView, i);
        if (spinner != null) {
            i = R.id.tvName;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                return new ItemSectionOptionsSettingBinding((ConstraintLayout) rootView, spinner, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentServiceDetailListItemBinding implements ViewBinding {
    public final MaterialCheckBox interventionCheckbox;
    public final TextView interventionNotes;
    private final LinearLayout rootView;

    private FragmentServiceDetailListItemBinding(LinearLayout rootView, MaterialCheckBox interventionCheckbox, TextView interventionNotes) {
        this.rootView = rootView;
        this.interventionCheckbox = interventionCheckbox;
        this.interventionNotes = interventionNotes;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentServiceDetailListItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentServiceDetailListItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_service_detail_list_item, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentServiceDetailListItemBinding bind(View rootView) {
        int i = R.id.interventionCheckbox;
        MaterialCheckBox materialCheckBox = (MaterialCheckBox) ViewBindings.findChildViewById(rootView, i);
        if (materialCheckBox != null) {
            i = R.id.interventionNotes;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                return new FragmentServiceDetailListItemBinding((LinearLayout) rootView, materialCheckBox, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

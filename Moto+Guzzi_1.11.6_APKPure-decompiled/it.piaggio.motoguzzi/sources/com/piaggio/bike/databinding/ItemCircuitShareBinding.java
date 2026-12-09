package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ItemCircuitShareBinding implements ViewBinding {
    public final MaterialCheckBox cbFileName;
    private final ConstraintLayout rootView;
    public final TextView tvName;
    public final TextView tvTime;

    private ItemCircuitShareBinding(ConstraintLayout rootView, MaterialCheckBox cbFileName, TextView tvName, TextView tvTime) {
        this.rootView = rootView;
        this.cbFileName = cbFileName;
        this.tvName = tvName;
        this.tvTime = tvTime;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemCircuitShareBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemCircuitShareBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_circuit_share, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemCircuitShareBinding bind(View rootView) {
        int i = R.id.cbFileName;
        MaterialCheckBox materialCheckBox = (MaterialCheckBox) ViewBindings.findChildViewById(rootView, i);
        if (materialCheckBox != null) {
            i = R.id.tvName;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tvTime;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    return new ItemCircuitShareBinding((ConstraintLayout) rootView, materialCheckBox, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

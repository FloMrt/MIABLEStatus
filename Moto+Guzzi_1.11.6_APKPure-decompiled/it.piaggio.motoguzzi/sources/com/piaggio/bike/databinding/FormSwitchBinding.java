package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FormSwitchBinding implements ViewBinding {
    public final TextView formSwitchError;
    public final TextView formSwitchLabel;
    public final SwitchMaterial formSwitchSwitch;
    private final LinearLayout rootView;

    private FormSwitchBinding(LinearLayout rootView, TextView formSwitchError, TextView formSwitchLabel, SwitchMaterial formSwitchSwitch) {
        this.rootView = rootView;
        this.formSwitchError = formSwitchError;
        this.formSwitchLabel = formSwitchLabel;
        this.formSwitchSwitch = formSwitchSwitch;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FormSwitchBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FormSwitchBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.form_switch, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FormSwitchBinding bind(View rootView) {
        int i = R.id.form_switch_error;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.form_switch_label;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.form_switch_switch;
                SwitchMaterial switchMaterial = (SwitchMaterial) ViewBindings.findChildViewById(rootView, i);
                if (switchMaterial != null) {
                    return new FormSwitchBinding((LinearLayout) rootView, textView, textView2, switchMaterial);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

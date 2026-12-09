package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FormPickerBinding implements ViewBinding {
    public final TextView formPickerError;
    public final TextView formPickerLabel;
    public final TextView formPickerValue;
    private final RelativeLayout rootView;

    private FormPickerBinding(RelativeLayout rootView, TextView formPickerError, TextView formPickerLabel, TextView formPickerValue) {
        this.rootView = rootView;
        this.formPickerError = formPickerError;
        this.formPickerLabel = formPickerLabel;
        this.formPickerValue = formPickerValue;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static FormPickerBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FormPickerBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.form_picker, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FormPickerBinding bind(View rootView) {
        int i = R.id.form_picker_error;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.form_picker_label;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.form_picker_value;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView3 != null) {
                    return new FormPickerBinding((RelativeLayout) rootView, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ViewUserProfileTextFieldBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final TextView textFieldLabel;
    public final TextInputEditText textFieldValue;
    public final TextInputLayout textFieldValueLayout;

    private ViewUserProfileTextFieldBinding(LinearLayout rootView, TextView textFieldLabel, TextInputEditText textFieldValue, TextInputLayout textFieldValueLayout) {
        this.rootView = rootView;
        this.textFieldLabel = textFieldLabel;
        this.textFieldValue = textFieldValue;
        this.textFieldValueLayout = textFieldValueLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ViewUserProfileTextFieldBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewUserProfileTextFieldBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.view_user_profile_text_field, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ViewUserProfileTextFieldBinding bind(View rootView) {
        int i = R.id.text_field_label;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.text_field_value;
            TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
            if (textInputEditText != null) {
                i = R.id.text_field_value_layout;
                TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                if (textInputLayout != null) {
                    return new ViewUserProfileTextFieldBinding((LinearLayout) rootView, textView, textInputEditText, textInputLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

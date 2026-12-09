package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentRecoverPasswordBinding implements ViewBinding {
    public final MaterialButton recoverPasswordConfirmButton;
    public final TextInputEditText recoverPasswordEmailField;
    public final TextInputLayout recoverPasswordEmailFieldLayout;
    private final LinearLayout rootView;

    private FragmentRecoverPasswordBinding(LinearLayout rootView, MaterialButton recoverPasswordConfirmButton, TextInputEditText recoverPasswordEmailField, TextInputLayout recoverPasswordEmailFieldLayout) {
        this.rootView = rootView;
        this.recoverPasswordConfirmButton = recoverPasswordConfirmButton;
        this.recoverPasswordEmailField = recoverPasswordEmailField;
        this.recoverPasswordEmailFieldLayout = recoverPasswordEmailFieldLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentRecoverPasswordBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentRecoverPasswordBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_recover_password, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentRecoverPasswordBinding bind(View rootView) {
        int i = R.id.recover_password_confirm_button;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
        if (materialButton != null) {
            i = R.id.recover_password_email_field;
            TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
            if (textInputEditText != null) {
                i = R.id.recover_password_email_field_layout;
                TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                if (textInputLayout != null) {
                    return new FragmentRecoverPasswordBinding((LinearLayout) rootView, materialButton, textInputEditText, textInputLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

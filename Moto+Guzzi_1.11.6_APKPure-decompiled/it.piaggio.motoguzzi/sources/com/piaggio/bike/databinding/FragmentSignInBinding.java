package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentSignInBinding implements ViewBinding {
    private final NestedScrollView rootView;
    public final TextView signInForgotPasswordLabel;
    public final MaterialButton signInLoginButton;
    public final TextInputEditText signInPasswordField;
    public final TextInputLayout signInPasswordLayoutField;
    public final TextInputEditText signInUsernameField;
    public final TextInputLayout signInUsernameLayoutField;
    public final MaterialButton signInWithFacebookButton;

    private FragmentSignInBinding(NestedScrollView rootView, TextView signInForgotPasswordLabel, MaterialButton signInLoginButton, TextInputEditText signInPasswordField, TextInputLayout signInPasswordLayoutField, TextInputEditText signInUsernameField, TextInputLayout signInUsernameLayoutField, MaterialButton signInWithFacebookButton) {
        this.rootView = rootView;
        this.signInForgotPasswordLabel = signInForgotPasswordLabel;
        this.signInLoginButton = signInLoginButton;
        this.signInPasswordField = signInPasswordField;
        this.signInPasswordLayoutField = signInPasswordLayoutField;
        this.signInUsernameField = signInUsernameField;
        this.signInUsernameLayoutField = signInUsernameLayoutField;
        this.signInWithFacebookButton = signInWithFacebookButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentSignInBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentSignInBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_sign_in, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentSignInBinding bind(View rootView) {
        int i = R.id.sign_in_forgot_password_label;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.sign_in_login_button;
            MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
            if (materialButton != null) {
                i = R.id.sign_in_password_field;
                TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
                if (textInputEditText != null) {
                    i = R.id.sign_in_password_layout_field;
                    TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                    if (textInputLayout != null) {
                        i = R.id.sign_in_username_field;
                        TextInputEditText textInputEditText2 = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
                        if (textInputEditText2 != null) {
                            i = R.id.sign_in_username_layout_field;
                            TextInputLayout textInputLayout2 = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                            if (textInputLayout2 != null) {
                                i = R.id.sign_in_with_facebook_button;
                                MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                                if (materialButton2 != null) {
                                    return new FragmentSignInBinding((NestedScrollView) rootView, textView, materialButton, textInputEditText, textInputLayout, textInputEditText2, textInputLayout2, materialButton2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

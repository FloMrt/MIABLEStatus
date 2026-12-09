package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class DialogLinkAccountBinding implements ViewBinding {
    public final TextView dialogMessage;
    public final MaterialButton dialogNegativeButton;
    public final MaterialButton dialogPositiveButton;
    public final AppCompatTextView dialogTitle;
    public final TextInputEditText editTextPassword;
    private final CardView rootView;
    public final TextInputLayout textInputPassword;

    private DialogLinkAccountBinding(CardView rootView, TextView dialogMessage, MaterialButton dialogNegativeButton, MaterialButton dialogPositiveButton, AppCompatTextView dialogTitle, TextInputEditText editTextPassword, TextInputLayout textInputPassword) {
        this.rootView = rootView;
        this.dialogMessage = dialogMessage;
        this.dialogNegativeButton = dialogNegativeButton;
        this.dialogPositiveButton = dialogPositiveButton;
        this.dialogTitle = dialogTitle;
        this.editTextPassword = editTextPassword;
        this.textInputPassword = textInputPassword;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static DialogLinkAccountBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogLinkAccountBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_link_account, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogLinkAccountBinding bind(View rootView) {
        int i = R.id.dialogMessage;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.dialogNegativeButton;
            MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
            if (materialButton != null) {
                i = R.id.dialogPositiveButton;
                MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                if (materialButton2 != null) {
                    i = R.id.dialogTitle;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                    if (appCompatTextView != null) {
                        i = R.id.edit_text_password;
                        TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
                        if (textInputEditText != null) {
                            i = R.id.text_input_password;
                            TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                            if (textInputLayout != null) {
                                return new DialogLinkAccountBinding((CardView) rootView, textView, materialButton, materialButton2, appCompatTextView, textInputEditText, textInputLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class DialogEditTextBinding implements ViewBinding {
    public final AppCompatEditText dialogEditText;
    public final MaterialButton dialogNegativeButton;
    public final MaterialButton dialogPositiveButton;
    public final AppCompatTextView dialogTitle;
    private final CardView rootView;

    private DialogEditTextBinding(CardView rootView, AppCompatEditText dialogEditText, MaterialButton dialogNegativeButton, MaterialButton dialogPositiveButton, AppCompatTextView dialogTitle) {
        this.rootView = rootView;
        this.dialogEditText = dialogEditText;
        this.dialogNegativeButton = dialogNegativeButton;
        this.dialogPositiveButton = dialogPositiveButton;
        this.dialogTitle = dialogTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static DialogEditTextBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogEditTextBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_edit_text, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogEditTextBinding bind(View rootView) {
        int i = R.id.dialog_edit_text;
        AppCompatEditText appCompatEditText = (AppCompatEditText) ViewBindings.findChildViewById(rootView, i);
        if (appCompatEditText != null) {
            i = R.id.dialogNegativeButton;
            MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
            if (materialButton != null) {
                i = R.id.dialogPositiveButton;
                MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                if (materialButton2 != null) {
                    i = R.id.dialogTitle;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                    if (appCompatTextView != null) {
                        return new DialogEditTextBinding((CardView) rootView, appCompatEditText, materialButton, materialButton2, appCompatTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

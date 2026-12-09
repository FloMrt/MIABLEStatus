package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class DialogVerticalButtonBinding implements ViewBinding {
    public final TextView dialogMessage;
    public final MaterialButton dialogNegativeButton;
    public final MaterialButton dialogPositiveButton;
    public final TextView dialogTitle;
    private final CardView rootView;

    private DialogVerticalButtonBinding(CardView rootView, TextView dialogMessage, MaterialButton dialogNegativeButton, MaterialButton dialogPositiveButton, TextView dialogTitle) {
        this.rootView = rootView;
        this.dialogMessage = dialogMessage;
        this.dialogNegativeButton = dialogNegativeButton;
        this.dialogPositiveButton = dialogPositiveButton;
        this.dialogTitle = dialogTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static DialogVerticalButtonBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogVerticalButtonBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_vertical_button, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogVerticalButtonBinding bind(View rootView) {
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
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        return new DialogVerticalButtonBinding((CardView) rootView, textView, materialButton, materialButton2, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

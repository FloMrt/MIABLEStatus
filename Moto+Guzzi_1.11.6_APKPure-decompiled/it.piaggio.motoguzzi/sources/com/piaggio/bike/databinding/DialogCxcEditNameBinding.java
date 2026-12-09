package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.textfield.TextInputEditText;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class DialogCxcEditNameBinding implements ViewBinding {
    public final TextInputEditText etName;
    private final LinearLayout rootView;
    public final TextView tvCancel;
    public final TextView tvConfirm;
    public final TextView tvCounter;
    public final TextView tvErrorMsg;

    private DialogCxcEditNameBinding(LinearLayout rootView, TextInputEditText etName, TextView tvCancel, TextView tvConfirm, TextView tvCounter, TextView tvErrorMsg) {
        this.rootView = rootView;
        this.etName = etName;
        this.tvCancel = tvCancel;
        this.tvConfirm = tvConfirm;
        this.tvCounter = tvCounter;
        this.tvErrorMsg = tvErrorMsg;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DialogCxcEditNameBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogCxcEditNameBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_cxc_edit_name, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogCxcEditNameBinding bind(View rootView) {
        int i = R.id.etName;
        TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
        if (textInputEditText != null) {
            i = R.id.tvCancel;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tvConfirm;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.tvCounter;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        i = R.id.tvErrorMsg;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView4 != null) {
                            return new DialogCxcEditNameBinding((LinearLayout) rootView, textInputEditText, textView, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

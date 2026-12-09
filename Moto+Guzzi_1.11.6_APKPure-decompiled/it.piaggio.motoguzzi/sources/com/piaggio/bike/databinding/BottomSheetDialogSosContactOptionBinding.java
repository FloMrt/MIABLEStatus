package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class BottomSheetDialogSosContactOptionBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final TextView tvCancel;
    public final TextView tvDeleteContact;
    public final TextView tvRemoveAsPrimary;
    public final TextView tvSetAsPrimary;

    private BottomSheetDialogSosContactOptionBinding(LinearLayout rootView, TextView tvCancel, TextView tvDeleteContact, TextView tvRemoveAsPrimary, TextView tvSetAsPrimary) {
        this.rootView = rootView;
        this.tvCancel = tvCancel;
        this.tvDeleteContact = tvDeleteContact;
        this.tvRemoveAsPrimary = tvRemoveAsPrimary;
        this.tvSetAsPrimary = tvSetAsPrimary;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static BottomSheetDialogSosContactOptionBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static BottomSheetDialogSosContactOptionBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.bottom_sheet_dialog_sos_contact_option, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static BottomSheetDialogSosContactOptionBinding bind(View rootView) {
        int i = R.id.tvCancel;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.tvDeleteContact;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.tvRemoveAsPrimary;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView3 != null) {
                    i = R.id.tvSetAsPrimary;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView4 != null) {
                        return new BottomSheetDialogSosContactOptionBinding((LinearLayout) rootView, textView, textView2, textView3, textView4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

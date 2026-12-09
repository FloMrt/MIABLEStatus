package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentSosSetAsPrimaryContactBinding implements ViewBinding {
    public final MaterialButton btnSave;
    public final TextInputEditText etPhoneNumber;
    public final ImageView imvStatus;
    public final TextInputLayout layoutPhoneNumber;
    private final LinearLayout rootView;
    public final TextView tvEmail;
    public final TextView tvName;
    public final ViewRs440SosContactMessageBinding viewRs440Message;

    private FragmentSosSetAsPrimaryContactBinding(LinearLayout rootView, MaterialButton btnSave, TextInputEditText etPhoneNumber, ImageView imvStatus, TextInputLayout layoutPhoneNumber, TextView tvEmail, TextView tvName, ViewRs440SosContactMessageBinding viewRs440Message) {
        this.rootView = rootView;
        this.btnSave = btnSave;
        this.etPhoneNumber = etPhoneNumber;
        this.imvStatus = imvStatus;
        this.layoutPhoneNumber = layoutPhoneNumber;
        this.tvEmail = tvEmail;
        this.tvName = tvName;
        this.viewRs440Message = viewRs440Message;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentSosSetAsPrimaryContactBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentSosSetAsPrimaryContactBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_sos_set_as_primary_contact, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentSosSetAsPrimaryContactBinding bind(View rootView) {
        View viewFindChildViewById;
        int i = R.id.btn_save;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
        if (materialButton != null) {
            i = R.id.et_phone_number;
            TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
            if (textInputEditText != null) {
                i = R.id.imv_status;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.layout_phone_number;
                    TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                    if (textInputLayout != null) {
                        i = R.id.tv_email;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView != null) {
                            i = R.id.tv_name;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.viewRs440Message))) != null) {
                                return new FragmentSosSetAsPrimaryContactBinding((LinearLayout) rootView, materialButton, textInputEditText, imageView, textInputLayout, textView, textView2, ViewRs440SosContactMessageBinding.bind(viewFindChildViewById));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

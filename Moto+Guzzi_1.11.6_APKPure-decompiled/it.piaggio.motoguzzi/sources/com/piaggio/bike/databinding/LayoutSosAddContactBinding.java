package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class LayoutSosAddContactBinding implements ViewBinding {
    public final MaterialButton btnSendRequest;
    public final TextView cbDescription;
    public final CheckBox cbSetAsPrimary;
    public final TextInputEditText etEmail;
    public final TextInputEditText etFullName;
    public final TextInputEditText etPhoneNumber;
    public final TextInputEditText etRelationship;
    public final ImageButton imbAddContact;
    public final TextInputLayout layoutEmail;
    public final TextInputLayout layoutFullName;
    public final LinearLayout layoutHeader;
    public final TextInputLayout layoutPhoneNumber;
    public final TextInputLayout layoutRelationship;
    public final LinearLayout llSetPrimary;
    private final View rootView;
    public final TextView tvMessage;

    private LayoutSosAddContactBinding(View rootView, MaterialButton btnSendRequest, TextView cbDescription, CheckBox cbSetAsPrimary, TextInputEditText etEmail, TextInputEditText etFullName, TextInputEditText etPhoneNumber, TextInputEditText etRelationship, ImageButton imbAddContact, TextInputLayout layoutEmail, TextInputLayout layoutFullName, LinearLayout layoutHeader, TextInputLayout layoutPhoneNumber, TextInputLayout layoutRelationship, LinearLayout llSetPrimary, TextView tvMessage) {
        this.rootView = rootView;
        this.btnSendRequest = btnSendRequest;
        this.cbDescription = cbDescription;
        this.cbSetAsPrimary = cbSetAsPrimary;
        this.etEmail = etEmail;
        this.etFullName = etFullName;
        this.etPhoneNumber = etPhoneNumber;
        this.etRelationship = etRelationship;
        this.imbAddContact = imbAddContact;
        this.layoutEmail = layoutEmail;
        this.layoutFullName = layoutFullName;
        this.layoutHeader = layoutHeader;
        this.layoutPhoneNumber = layoutPhoneNumber;
        this.layoutRelationship = layoutRelationship;
        this.llSetPrimary = llSetPrimary;
        this.tvMessage = tvMessage;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static LayoutSosAddContactBinding inflate(LayoutInflater inflater, ViewGroup parent) {
        if (parent == null) {
            throw new NullPointerException("parent");
        }
        inflater.inflate(R.layout.layout_sos_add_contact, parent);
        return bind(parent);
    }

    public static LayoutSosAddContactBinding bind(View rootView) {
        int i = R.id.btn_send_request;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
        if (materialButton != null) {
            i = R.id.cbDescription;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.cbSetAsPrimary;
                CheckBox checkBox = (CheckBox) ViewBindings.findChildViewById(rootView, i);
                if (checkBox != null) {
                    i = R.id.et_email;
                    TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
                    if (textInputEditText != null) {
                        i = R.id.et_full_name;
                        TextInputEditText textInputEditText2 = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
                        if (textInputEditText2 != null) {
                            i = R.id.et_phone_number;
                            TextInputEditText textInputEditText3 = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
                            if (textInputEditText3 != null) {
                                i = R.id.et_relationship;
                                TextInputEditText textInputEditText4 = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
                                if (textInputEditText4 != null) {
                                    i = R.id.imb_add_contact;
                                    ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, i);
                                    if (imageButton != null) {
                                        i = R.id.layout_email;
                                        TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                                        if (textInputLayout != null) {
                                            i = R.id.layout_full_name;
                                            TextInputLayout textInputLayout2 = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                                            if (textInputLayout2 != null) {
                                                i = R.id.layout_header;
                                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                if (linearLayout != null) {
                                                    i = R.id.layout_phone_number;
                                                    TextInputLayout textInputLayout3 = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                                                    if (textInputLayout3 != null) {
                                                        i = R.id.layout_relationship;
                                                        TextInputLayout textInputLayout4 = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                                                        if (textInputLayout4 != null) {
                                                            i = R.id.llSetPrimary;
                                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                            if (linearLayout2 != null) {
                                                                i = R.id.tv_message;
                                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView2 != null) {
                                                                    return new LayoutSosAddContactBinding(rootView, materialButton, textView, checkBox, textInputEditText, textInputEditText2, textInputEditText3, textInputEditText4, imageButton, textInputLayout, textInputLayout2, linearLayout, textInputLayout3, textInputLayout4, linearLayout2, textView2);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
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

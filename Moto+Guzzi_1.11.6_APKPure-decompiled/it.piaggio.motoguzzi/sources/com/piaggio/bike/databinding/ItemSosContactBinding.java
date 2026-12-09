package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ItemSosContactBinding implements ViewBinding {
    public final ImageButton imbOption;
    public final ImageView imvStatus;
    private final LinearLayout rootView;
    public final TextView tvDivider;
    public final TextView tvEmail;
    public final TextView tvName;
    public final TextView tvPhoneNumber;
    public final TextView tvPrimaryContact;

    private ItemSosContactBinding(LinearLayout rootView, ImageButton imbOption, ImageView imvStatus, TextView tvDivider, TextView tvEmail, TextView tvName, TextView tvPhoneNumber, TextView tvPrimaryContact) {
        this.rootView = rootView;
        this.imbOption = imbOption;
        this.imvStatus = imvStatus;
        this.tvDivider = tvDivider;
        this.tvEmail = tvEmail;
        this.tvName = tvName;
        this.tvPhoneNumber = tvPhoneNumber;
        this.tvPrimaryContact = tvPrimaryContact;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ItemSosContactBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemSosContactBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_sos_contact, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemSosContactBinding bind(View rootView) {
        int i = R.id.imb_option;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, i);
        if (imageButton != null) {
            i = R.id.imv_status;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.tv_divider;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tv_email;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.tv_name;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.tv_phone_number;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                i = R.id.tv_primary_contact;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView5 != null) {
                                    return new ItemSosContactBinding((LinearLayout) rootView, imageButton, imageView, textView, textView2, textView3, textView4, textView5);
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

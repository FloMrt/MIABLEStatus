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
public final class ItemSosRequestBinding implements ViewBinding {
    public final ImageButton imbAccept;
    public final ImageButton imbDelete;
    public final ImageButton imbDeny;
    public final ImageView imvStatus;
    public final LinearLayout layoutButtons;
    public final LinearLayout layoutPhoneNumber;
    private final LinearLayout rootView;
    public final TextView tvDescription;
    public final TextView tvDivider;
    public final TextView tvEmail;
    public final TextView tvName;
    public final TextView tvPhoneNumber;
    public final TextView tvRelationship;

    private ItemSosRequestBinding(LinearLayout rootView, ImageButton imbAccept, ImageButton imbDelete, ImageButton imbDeny, ImageView imvStatus, LinearLayout layoutButtons, LinearLayout layoutPhoneNumber, TextView tvDescription, TextView tvDivider, TextView tvEmail, TextView tvName, TextView tvPhoneNumber, TextView tvRelationship) {
        this.rootView = rootView;
        this.imbAccept = imbAccept;
        this.imbDelete = imbDelete;
        this.imbDeny = imbDeny;
        this.imvStatus = imvStatus;
        this.layoutButtons = layoutButtons;
        this.layoutPhoneNumber = layoutPhoneNumber;
        this.tvDescription = tvDescription;
        this.tvDivider = tvDivider;
        this.tvEmail = tvEmail;
        this.tvName = tvName;
        this.tvPhoneNumber = tvPhoneNumber;
        this.tvRelationship = tvRelationship;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ItemSosRequestBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemSosRequestBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_sos_request, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemSosRequestBinding bind(View rootView) {
        int i = R.id.imb_accept;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, i);
        if (imageButton != null) {
            i = R.id.imb_delete;
            ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(rootView, i);
            if (imageButton2 != null) {
                i = R.id.imb_deny;
                ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(rootView, i);
                if (imageButton3 != null) {
                    i = R.id.imv_status;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView != null) {
                        i = R.id.layout_buttons;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                        if (linearLayout != null) {
                            i = R.id.layout_phone_number;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                            if (linearLayout2 != null) {
                                i = R.id.tv_description;
                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView != null) {
                                    i = R.id.tv_divider;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView2 != null) {
                                        i = R.id.tv_email;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView3 != null) {
                                            i = R.id.tv_name;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView4 != null) {
                                                i = R.id.tv_phone_number;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView5 != null) {
                                                    i = R.id.tv_relationship;
                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView6 != null) {
                                                        return new ItemSosRequestBinding((LinearLayout) rootView, imageButton, imageButton2, imageButton3, imageView, linearLayout, linearLayout2, textView, textView2, textView3, textView4, textView5, textView6);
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

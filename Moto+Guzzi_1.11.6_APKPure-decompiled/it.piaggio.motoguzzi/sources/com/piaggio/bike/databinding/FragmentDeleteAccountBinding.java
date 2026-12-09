package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentDeleteAccountBinding implements ViewBinding {
    public final LinearLayout btnDeleteAccount;
    public final TextInputLayout deleteAccountProfileFieldLayout;
    public final TextInputEditText edtProfileName;
    public final ImageView imvBackDeleteAccount;
    public final ConstraintLayout relTop;
    private final RelativeLayout rootView;
    public final ActionBarBinding toolbarLayout;
    public final TextView tvDeleteAccount;
    public final TextView tvDeleteAccountDescription;
    public final TextView tvDeleteAccountTitle;
    public final TextView tvReenterProfile;

    private FragmentDeleteAccountBinding(RelativeLayout rootView, LinearLayout btnDeleteAccount, TextInputLayout deleteAccountProfileFieldLayout, TextInputEditText edtProfileName, ImageView imvBackDeleteAccount, ConstraintLayout relTop, ActionBarBinding toolbarLayout, TextView tvDeleteAccount, TextView tvDeleteAccountDescription, TextView tvDeleteAccountTitle, TextView tvReenterProfile) {
        this.rootView = rootView;
        this.btnDeleteAccount = btnDeleteAccount;
        this.deleteAccountProfileFieldLayout = deleteAccountProfileFieldLayout;
        this.edtProfileName = edtProfileName;
        this.imvBackDeleteAccount = imvBackDeleteAccount;
        this.relTop = relTop;
        this.toolbarLayout = toolbarLayout;
        this.tvDeleteAccount = tvDeleteAccount;
        this.tvDeleteAccountDescription = tvDeleteAccountDescription;
        this.tvDeleteAccountTitle = tvDeleteAccountTitle;
        this.tvReenterProfile = tvReenterProfile;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static FragmentDeleteAccountBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentDeleteAccountBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_delete_account, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentDeleteAccountBinding bind(View rootView) {
        View viewFindChildViewById;
        int i = R.id.btnDeleteAccount;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.delete_account_profile_field_layout;
            TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
            if (textInputLayout != null) {
                i = R.id.edt_profile_name;
                TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
                if (textInputEditText != null) {
                    i = R.id.imv_back_delete_account;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView != null) {
                        i = R.id.rel_top;
                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                        if (constraintLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.toolbar_layout))) != null) {
                            ActionBarBinding actionBarBindingBind = ActionBarBinding.bind(viewFindChildViewById);
                            i = R.id.tvDeleteAccount;
                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView != null) {
                                i = R.id.tv_delete_account_description;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView2 != null) {
                                    i = R.id.tv_delete_account_title;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView3 != null) {
                                        i = R.id.tv_reenter_profile;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView4 != null) {
                                            return new FragmentDeleteAccountBinding((RelativeLayout) rootView, linearLayout, textInputLayout, textInputEditText, imageView, constraintLayout, actionBarBindingBind, textView, textView2, textView3, textView4);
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

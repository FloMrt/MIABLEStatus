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
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityPostNotificationPermissionExplainBinding implements ViewBinding {
    public final MaterialButton btnAccept;
    public final MaterialButton btnDeny;
    public final ImageView imvIcon;
    private final LinearLayout rootView;
    public final ActionBarBinding toolbarLayout;
    public final TextView tvMessage;
    public final TextView tvTitle;

    private ActivityPostNotificationPermissionExplainBinding(LinearLayout rootView, MaterialButton btnAccept, MaterialButton btnDeny, ImageView imvIcon, ActionBarBinding toolbarLayout, TextView tvMessage, TextView tvTitle) {
        this.rootView = rootView;
        this.btnAccept = btnAccept;
        this.btnDeny = btnDeny;
        this.imvIcon = imvIcon;
        this.toolbarLayout = toolbarLayout;
        this.tvMessage = tvMessage;
        this.tvTitle = tvTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ActivityPostNotificationPermissionExplainBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityPostNotificationPermissionExplainBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_post_notification_permission_explain, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityPostNotificationPermissionExplainBinding bind(View rootView) {
        View viewFindChildViewById;
        int i = R.id.btn_accept;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
        if (materialButton != null) {
            i = R.id.btn_deny;
            MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
            if (materialButton2 != null) {
                i = R.id.imv_icon;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null && (viewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.toolbar_layout))) != null) {
                    ActionBarBinding actionBarBindingBind = ActionBarBinding.bind(viewFindChildViewById);
                    i = R.id.tv_message;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.tv_title;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            return new ActivityPostNotificationPermissionExplainBinding((LinearLayout) rootView, materialButton, materialButton2, imageView, actionBarBindingBind, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

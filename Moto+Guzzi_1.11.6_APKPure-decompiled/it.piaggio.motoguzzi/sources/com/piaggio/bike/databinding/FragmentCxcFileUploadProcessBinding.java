package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentCxcFileUploadProcessBinding implements ViewBinding {
    public final TextView btnCancel;
    public final ImageView ivIcon;
    private final ConstraintLayout rootView;
    public final TextView tvContent;
    public final TextView tvSubContent;

    private FragmentCxcFileUploadProcessBinding(ConstraintLayout rootView, TextView btnCancel, ImageView ivIcon, TextView tvContent, TextView tvSubContent) {
        this.rootView = rootView;
        this.btnCancel = btnCancel;
        this.ivIcon = ivIcon;
        this.tvContent = tvContent;
        this.tvSubContent = tvSubContent;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentCxcFileUploadProcessBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentCxcFileUploadProcessBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_cxc_file_upload_process, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentCxcFileUploadProcessBinding bind(View rootView) {
        int i = R.id.btnCancel;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.ivIcon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.tvContent;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.tvSubContent;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        return new FragmentCxcFileUploadProcessBinding((ConstraintLayout) rootView, textView, imageView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

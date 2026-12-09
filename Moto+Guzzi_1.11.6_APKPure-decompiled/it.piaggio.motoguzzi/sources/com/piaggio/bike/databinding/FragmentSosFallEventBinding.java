package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentSosFallEventBinding implements ViewBinding {
    public final MaterialButton btnClose;
    public final ConstraintLayout clHeader;
    public final ImageView ivLoader;
    public final LinearLayout layoutTime;
    public final FrameLayout layoutTimeProgress;
    public final LinearLayout llEC;
    public final ProgressBar progressBar;
    private final RelativeLayout rootView;
    public final RecyclerView rvContacts;
    public final TextView tvCancel;
    public final TextView tvEC;
    public final TextView tvErrorCode;
    public final TextView tvNotify;
    public final TextView tvTimeRemaining;
    public final TextView tvTitle;
    public final TextView tvUnit;

    private FragmentSosFallEventBinding(RelativeLayout rootView, MaterialButton btnClose, ConstraintLayout clHeader, ImageView ivLoader, LinearLayout layoutTime, FrameLayout layoutTimeProgress, LinearLayout llEC, ProgressBar progressBar, RecyclerView rvContacts, TextView tvCancel, TextView tvEC, TextView tvErrorCode, TextView tvNotify, TextView tvTimeRemaining, TextView tvTitle, TextView tvUnit) {
        this.rootView = rootView;
        this.btnClose = btnClose;
        this.clHeader = clHeader;
        this.ivLoader = ivLoader;
        this.layoutTime = layoutTime;
        this.layoutTimeProgress = layoutTimeProgress;
        this.llEC = llEC;
        this.progressBar = progressBar;
        this.rvContacts = rvContacts;
        this.tvCancel = tvCancel;
        this.tvEC = tvEC;
        this.tvErrorCode = tvErrorCode;
        this.tvNotify = tvNotify;
        this.tvTimeRemaining = tvTimeRemaining;
        this.tvTitle = tvTitle;
        this.tvUnit = tvUnit;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static FragmentSosFallEventBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentSosFallEventBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_sos_fall_event, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentSosFallEventBinding bind(View rootView) {
        int i = R.id.btnClose;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
        if (materialButton != null) {
            i = R.id.clHeader;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
            if (constraintLayout != null) {
                i = R.id.ivLoader;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.layout_time;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                    if (linearLayout != null) {
                        i = R.id.layout_time_progress;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                        if (frameLayout != null) {
                            i = R.id.llEC;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                            if (linearLayout2 != null) {
                                i = R.id.progress_bar;
                                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, i);
                                if (progressBar != null) {
                                    i = R.id.rv_contacts;
                                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                    if (recyclerView != null) {
                                        i = R.id.tvCancel;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView != null) {
                                            i = R.id.tvEC;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView2 != null) {
                                                i = R.id.tvErrorCode;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView3 != null) {
                                                    i = R.id.tv_notify;
                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView4 != null) {
                                                        i = R.id.tv_time_remaining;
                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView5 != null) {
                                                            i = R.id.tv_title;
                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView6 != null) {
                                                                i = R.id.tv_unit;
                                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView7 != null) {
                                                                    return new FragmentSosFallEventBinding((RelativeLayout) rootView, materialButton, constraintLayout, imageView, linearLayout, frameLayout, linearLayout2, progressBar, recyclerView, textView, textView2, textView3, textView4, textView5, textView6, textView7);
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

package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityCornerByCornerBinding implements ViewBinding {
    public final FragmentContainerView container;
    public final FrameLayout googleMapContainer;
    public final ImageView ivTrophy;
    public final ImageView ivUpload;
    public final LinearLayout llBestLapTime;
    public final LinearLayout llUpload;
    private final ConstraintLayout rootView;
    public final FrameLayout tabInfoContainer;
    public final ActionBarCxcBinding toolbarLayout;
    public final TextView tvBestTime;
    public final TextView tvBestTimeTitle;
    public final TextView tvTime;
    public final TextView tvUploadDes;
    public final TextView tvUploadTitle;

    private ActivityCornerByCornerBinding(ConstraintLayout rootView, FragmentContainerView container, FrameLayout googleMapContainer, ImageView ivTrophy, ImageView ivUpload, LinearLayout llBestLapTime, LinearLayout llUpload, FrameLayout tabInfoContainer, ActionBarCxcBinding toolbarLayout, TextView tvBestTime, TextView tvBestTimeTitle, TextView tvTime, TextView tvUploadDes, TextView tvUploadTitle) {
        this.rootView = rootView;
        this.container = container;
        this.googleMapContainer = googleMapContainer;
        this.ivTrophy = ivTrophy;
        this.ivUpload = ivUpload;
        this.llBestLapTime = llBestLapTime;
        this.llUpload = llUpload;
        this.tabInfoContainer = tabInfoContainer;
        this.toolbarLayout = toolbarLayout;
        this.tvBestTime = tvBestTime;
        this.tvBestTimeTitle = tvBestTimeTitle;
        this.tvTime = tvTime;
        this.tvUploadDes = tvUploadDes;
        this.tvUploadTitle = tvUploadTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityCornerByCornerBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityCornerByCornerBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_corner_by_corner, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityCornerByCornerBinding bind(View rootView) {
        View viewFindChildViewById;
        int i = R.id.container;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) ViewBindings.findChildViewById(rootView, i);
        if (fragmentContainerView != null) {
            i = R.id.googleMapContainer;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
            if (frameLayout != null) {
                i = R.id.ivTrophy;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.ivUpload;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView2 != null) {
                        i = R.id.llBestLapTime;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                        if (linearLayout != null) {
                            i = R.id.llUpload;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                            if (linearLayout2 != null) {
                                i = R.id.tabInfoContainer;
                                FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                                if (frameLayout2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.toolbar_layout))) != null) {
                                    ActionBarCxcBinding actionBarCxcBindingBind = ActionBarCxcBinding.bind(viewFindChildViewById);
                                    i = R.id.tvBestTime;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView != null) {
                                        i = R.id.tvBestTimeTitle;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView2 != null) {
                                            i = R.id.tvTime;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView3 != null) {
                                                i = R.id.tvUploadDes;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView4 != null) {
                                                    i = R.id.tvUploadTitle;
                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView5 != null) {
                                                        return new ActivityCornerByCornerBinding((ConstraintLayout) rootView, fragmentContainerView, frameLayout, imageView, imageView2, linearLayout, linearLayout2, frameLayout2, actionBarCxcBindingBind, textView, textView2, textView3, textView4, textView5);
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

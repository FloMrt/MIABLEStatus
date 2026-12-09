package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentNavigatorMapListDownloadBinding implements ViewBinding {
    public final ConstraintLayout activityMain;
    public final ImageView mapDownloadBackButton;
    public final TextView mapDownloadBackLabel;
    public final LinearLayout mapDownloadContainer;
    public final RecyclerView mapDownloadRecyclerView;
    private final ConstraintLayout rootView;

    private FragmentNavigatorMapListDownloadBinding(ConstraintLayout rootView, ConstraintLayout activityMain, ImageView mapDownloadBackButton, TextView mapDownloadBackLabel, LinearLayout mapDownloadContainer, RecyclerView mapDownloadRecyclerView) {
        this.rootView = rootView;
        this.activityMain = activityMain;
        this.mapDownloadBackButton = mapDownloadBackButton;
        this.mapDownloadBackLabel = mapDownloadBackLabel;
        this.mapDownloadContainer = mapDownloadContainer;
        this.mapDownloadRecyclerView = mapDownloadRecyclerView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentNavigatorMapListDownloadBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentNavigatorMapListDownloadBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_navigator_map_list_download, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentNavigatorMapListDownloadBinding bind(View rootView) {
        ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
        int i = R.id.mapDownloadBackButton;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.mapDownloadBackLabel;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.mapDownloadContainer;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout != null) {
                    i = R.id.mapDownloadRecyclerView;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                    if (recyclerView != null) {
                        return new FragmentNavigatorMapListDownloadBinding(constraintLayout, constraintLayout, imageView, textView, linearLayout, recyclerView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

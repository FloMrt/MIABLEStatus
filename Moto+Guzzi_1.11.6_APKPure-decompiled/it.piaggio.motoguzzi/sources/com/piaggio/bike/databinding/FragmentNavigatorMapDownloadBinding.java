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
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentNavigatorMapDownloadBinding implements ViewBinding {
    public final ConstraintLayout activityMain;
    public final LinearLayout mapDownloadContainer;
    public final MaterialButton mapDownloadedDownloadMaps;
    public final TextView mapDownloadedLabel;
    public final TextView mapDownloadedNoMapsDownloaded;
    public final RecyclerView mapDownloadedRecyclerView;
    public final ImageView mapDownloadedUpdateButton;
    private final ConstraintLayout rootView;

    private FragmentNavigatorMapDownloadBinding(ConstraintLayout rootView, ConstraintLayout activityMain, LinearLayout mapDownloadContainer, MaterialButton mapDownloadedDownloadMaps, TextView mapDownloadedLabel, TextView mapDownloadedNoMapsDownloaded, RecyclerView mapDownloadedRecyclerView, ImageView mapDownloadedUpdateButton) {
        this.rootView = rootView;
        this.activityMain = activityMain;
        this.mapDownloadContainer = mapDownloadContainer;
        this.mapDownloadedDownloadMaps = mapDownloadedDownloadMaps;
        this.mapDownloadedLabel = mapDownloadedLabel;
        this.mapDownloadedNoMapsDownloaded = mapDownloadedNoMapsDownloaded;
        this.mapDownloadedRecyclerView = mapDownloadedRecyclerView;
        this.mapDownloadedUpdateButton = mapDownloadedUpdateButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentNavigatorMapDownloadBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentNavigatorMapDownloadBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_navigator_map_download, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentNavigatorMapDownloadBinding bind(View rootView) {
        ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
        int i = R.id.mapDownloadContainer;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.mapDownloadedDownloadMaps;
            MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
            if (materialButton != null) {
                i = R.id.mapDownloadedLabel;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.mapDownloadedNoMapsDownloaded;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.mapDownloadedRecyclerView;
                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                        if (recyclerView != null) {
                            i = R.id.mapDownloadedUpdateButton;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                            if (imageView != null) {
                                return new FragmentNavigatorMapDownloadBinding(constraintLayout, constraintLayout, linearLayout, materialButton, textView, textView2, recyclerView, imageView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

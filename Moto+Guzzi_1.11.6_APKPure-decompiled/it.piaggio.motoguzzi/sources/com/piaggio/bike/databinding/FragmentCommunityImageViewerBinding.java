package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentCommunityImageViewerBinding implements ViewBinding {
    public final ImageView imageViewerImage;
    public final MaterialButton imageViewerSave;
    public final MaterialButton imageViewerSaveToGallery;
    private final ConstraintLayout rootView;

    private FragmentCommunityImageViewerBinding(ConstraintLayout rootView, ImageView imageViewerImage, MaterialButton imageViewerSave, MaterialButton imageViewerSaveToGallery) {
        this.rootView = rootView;
        this.imageViewerImage = imageViewerImage;
        this.imageViewerSave = imageViewerSave;
        this.imageViewerSaveToGallery = imageViewerSaveToGallery;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentCommunityImageViewerBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentCommunityImageViewerBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_community_image_viewer, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentCommunityImageViewerBinding bind(View rootView) {
        int i = R.id.imageViewerImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.imageViewerSave;
            MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
            if (materialButton != null) {
                i = R.id.imageViewerSaveToGallery;
                MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                if (materialButton2 != null) {
                    return new FragmentCommunityImageViewerBinding((ConstraintLayout) rootView, imageView, materialButton, materialButton2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

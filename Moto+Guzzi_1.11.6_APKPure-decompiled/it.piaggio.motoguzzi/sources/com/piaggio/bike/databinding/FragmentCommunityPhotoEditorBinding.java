package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;
import ja.burhanrashid52.photoeditor.PhotoEditorView;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentCommunityPhotoEditorBinding implements ViewBinding {
    public final MaterialButton btFrames;
    public final MaterialButton btStickers;
    public final LinearLayout linearLayout;
    public final PhotoEditorView photoEditorView;
    public final RecyclerView recyclerView;
    private final ConstraintLayout rootView;

    private FragmentCommunityPhotoEditorBinding(ConstraintLayout rootView, MaterialButton btFrames, MaterialButton btStickers, LinearLayout linearLayout, PhotoEditorView photoEditorView, RecyclerView recyclerView) {
        this.rootView = rootView;
        this.btFrames = btFrames;
        this.btStickers = btStickers;
        this.linearLayout = linearLayout;
        this.photoEditorView = photoEditorView;
        this.recyclerView = recyclerView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentCommunityPhotoEditorBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentCommunityPhotoEditorBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_community_photo_editor, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentCommunityPhotoEditorBinding bind(View rootView) {
        int i = R.id.btFrames;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
        if (materialButton != null) {
            i = R.id.btStickers;
            MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
            if (materialButton2 != null) {
                i = R.id.linearLayout;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout != null) {
                    i = R.id.photoEditorView;
                    PhotoEditorView photoEditorView = (PhotoEditorView) ViewBindings.findChildViewById(rootView, i);
                    if (photoEditorView != null) {
                        i = R.id.recyclerView;
                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                        if (recyclerView != null) {
                            return new FragmentCommunityPhotoEditorBinding((ConstraintLayout) rootView, materialButton, materialButton2, linearLayout, photoEditorView, recyclerView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

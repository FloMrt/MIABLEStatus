package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentCommunityMyFeedBinding implements ViewBinding {
    public final FrameLayout emptyView;
    public final RecyclerView myFeedRecyclerView;
    public final MaterialButton myFeedTakePictureButton;
    private final ConstraintLayout rootView;

    private FragmentCommunityMyFeedBinding(ConstraintLayout rootView, FrameLayout emptyView, RecyclerView myFeedRecyclerView, MaterialButton myFeedTakePictureButton) {
        this.rootView = rootView;
        this.emptyView = emptyView;
        this.myFeedRecyclerView = myFeedRecyclerView;
        this.myFeedTakePictureButton = myFeedTakePictureButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentCommunityMyFeedBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentCommunityMyFeedBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_community_my_feed, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentCommunityMyFeedBinding bind(View rootView) {
        int i = R.id.emptyView;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
        if (frameLayout != null) {
            i = R.id.myFeedRecyclerView;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
            if (recyclerView != null) {
                i = R.id.myFeedTakePictureButton;
                MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                if (materialButton != null) {
                    return new FragmentCommunityMyFeedBinding((ConstraintLayout) rootView, frameLayout, recyclerView, materialButton);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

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
public final class FragmentEmptyStateBinding implements ViewBinding {
    public final MaterialButton emptyStateAction;
    public final TextView emptyStateDescription;
    public final ImageView emptyStateImage;
    public final TextView emptyStateTitle;
    private final LinearLayout rootView;
    public final ActionBarBinding toolbarLayout;

    private FragmentEmptyStateBinding(LinearLayout rootView, MaterialButton emptyStateAction, TextView emptyStateDescription, ImageView emptyStateImage, TextView emptyStateTitle, ActionBarBinding toolbarLayout) {
        this.rootView = rootView;
        this.emptyStateAction = emptyStateAction;
        this.emptyStateDescription = emptyStateDescription;
        this.emptyStateImage = emptyStateImage;
        this.emptyStateTitle = emptyStateTitle;
        this.toolbarLayout = toolbarLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentEmptyStateBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentEmptyStateBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_empty_state, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentEmptyStateBinding bind(View rootView) {
        View viewFindChildViewById;
        int i = R.id.emptyStateAction;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
        if (materialButton != null) {
            i = R.id.emptyStateDescription;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.emptyStateImage;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.emptyStateTitle;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.toolbar_layout))) != null) {
                        return new FragmentEmptyStateBinding((LinearLayout) rootView, materialButton, textView, imageView, textView2, ActionBarBinding.bind(viewFindChildViewById));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

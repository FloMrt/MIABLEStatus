package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ViewCommunityPhotoItemBinding implements ViewBinding {
    public final ImageButton feedAction;
    public final TextView feedDate;
    public final ImageView feedPhoto;
    private final CardView rootView;

    private ViewCommunityPhotoItemBinding(CardView rootView, ImageButton feedAction, TextView feedDate, ImageView feedPhoto) {
        this.rootView = rootView;
        this.feedAction = feedAction;
        this.feedDate = feedDate;
        this.feedPhoto = feedPhoto;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static ViewCommunityPhotoItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewCommunityPhotoItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.view_community_photo_item, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ViewCommunityPhotoItemBinding bind(View rootView) {
        int i = R.id.feedAction;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, i);
        if (imageButton != null) {
            i = R.id.feedDate;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.feedPhoto;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    return new ViewCommunityPhotoItemBinding((CardView) rootView, imageButton, textView, imageView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

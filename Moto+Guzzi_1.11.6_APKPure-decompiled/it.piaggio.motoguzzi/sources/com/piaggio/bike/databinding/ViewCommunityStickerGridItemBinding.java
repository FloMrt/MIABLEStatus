package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ViewCommunityStickerGridItemBinding implements ViewBinding {
    private final ImageView rootView;
    public final ImageView stickerImage;

    private ViewCommunityStickerGridItemBinding(ImageView rootView, ImageView stickerImage) {
        this.rootView = rootView;
        this.stickerImage = stickerImage;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ImageView getRoot() {
        return this.rootView;
    }

    public static ViewCommunityStickerGridItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewCommunityStickerGridItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.view_community_sticker_grid_item, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ViewCommunityStickerGridItemBinding bind(View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        ImageView imageView = (ImageView) rootView;
        return new ViewCommunityStickerGridItemBinding(imageView, imageView);
    }
}

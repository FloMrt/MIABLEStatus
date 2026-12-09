package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentVehicleTutorialItemBinding implements ViewBinding {
    public final ImageView imvTutorialItem;
    public final RelativeLayout rel0;
    private final LinearLayout rootView;
    public final TextView tvTutorialDescriptionItem;
    public final TextView tvTutorialTitleItem;

    private FragmentVehicleTutorialItemBinding(LinearLayout rootView, ImageView imvTutorialItem, RelativeLayout rel0, TextView tvTutorialDescriptionItem, TextView tvTutorialTitleItem) {
        this.rootView = rootView;
        this.imvTutorialItem = imvTutorialItem;
        this.rel0 = rel0;
        this.tvTutorialDescriptionItem = tvTutorialDescriptionItem;
        this.tvTutorialTitleItem = tvTutorialTitleItem;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentVehicleTutorialItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentVehicleTutorialItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_vehicle_tutorial_item, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentVehicleTutorialItemBinding bind(View rootView) {
        int i = R.id.imvTutorialItem;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.rel0;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
            if (relativeLayout != null) {
                i = R.id.tvTutorialDescriptionItem;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tvTutorialTitleItem;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        return new FragmentVehicleTutorialItemBinding((LinearLayout) rootView, imageView, relativeLayout, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

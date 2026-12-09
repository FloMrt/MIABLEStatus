package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentHomeWidgetSosBinding implements ViewBinding {
    public final MaterialCardView cardView;
    public final LinearLayout llTitle;
    private final MaterialCardView rootView;
    public final ImageView sosBackground;
    public final TextView tvPendingRequest;
    public final AppCompatTextView widgetSOSSubTitle;
    public final AppCompatTextView widgetSOSTitle;

    private FragmentHomeWidgetSosBinding(MaterialCardView rootView, MaterialCardView cardView, LinearLayout llTitle, ImageView sosBackground, TextView tvPendingRequest, AppCompatTextView widgetSOSSubTitle, AppCompatTextView widgetSOSTitle) {
        this.rootView = rootView;
        this.cardView = cardView;
        this.llTitle = llTitle;
        this.sosBackground = sosBackground;
        this.tvPendingRequest = tvPendingRequest;
        this.widgetSOSSubTitle = widgetSOSSubTitle;
        this.widgetSOSTitle = widgetSOSTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static FragmentHomeWidgetSosBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentHomeWidgetSosBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_home_widget_sos, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentHomeWidgetSosBinding bind(View rootView) {
        MaterialCardView materialCardView = (MaterialCardView) rootView;
        int i = R.id.llTitle;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.sos_background;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.tv_pending_request;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.widgetSOSSubTitle;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                    if (appCompatTextView != null) {
                        i = R.id.widgetSOSTitle;
                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                        if (appCompatTextView2 != null) {
                            return new FragmentHomeWidgetSosBinding(materialCardView, materialCardView, linearLayout, imageView, textView, appCompatTextView, appCompatTextView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

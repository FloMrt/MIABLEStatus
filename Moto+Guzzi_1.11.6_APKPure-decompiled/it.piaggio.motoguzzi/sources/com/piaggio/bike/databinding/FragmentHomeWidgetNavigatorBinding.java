package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentHomeWidgetNavigatorBinding implements ViewBinding {
    public final ImageView imageView;
    public final MaterialCardView itemNavigator;
    private final MaterialCardView rootView;
    public final TextView tvExpirationDays;
    public final TextView widgetPoiSubtitle;
    public final TextView widgetPoiTitle;

    private FragmentHomeWidgetNavigatorBinding(MaterialCardView rootView, ImageView imageView, MaterialCardView itemNavigator, TextView tvExpirationDays, TextView widgetPoiSubtitle, TextView widgetPoiTitle) {
        this.rootView = rootView;
        this.imageView = imageView;
        this.itemNavigator = itemNavigator;
        this.tvExpirationDays = tvExpirationDays;
        this.widgetPoiSubtitle = widgetPoiSubtitle;
        this.widgetPoiTitle = widgetPoiTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static FragmentHomeWidgetNavigatorBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentHomeWidgetNavigatorBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_home_widget_navigator, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentHomeWidgetNavigatorBinding bind(View rootView) {
        int i = R.id.imageView;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            MaterialCardView materialCardView = (MaterialCardView) rootView;
            i = R.id.tvExpirationDays;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.widgetPoiSubtitle;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.widgetPoiTitle;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        return new FragmentHomeWidgetNavigatorBinding(materialCardView, imageView, materialCardView, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

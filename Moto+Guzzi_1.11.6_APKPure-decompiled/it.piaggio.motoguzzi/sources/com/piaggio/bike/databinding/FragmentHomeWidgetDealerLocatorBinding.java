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
public final class FragmentHomeWidgetDealerLocatorBinding implements ViewBinding {
    public final MaterialCardView cardView;
    public final ImageView imageView;
    private final MaterialCardView rootView;
    public final TextView widgetPoiSubtitle;
    public final TextView widgetPoiTitle;

    private FragmentHomeWidgetDealerLocatorBinding(MaterialCardView rootView, MaterialCardView cardView, ImageView imageView, TextView widgetPoiSubtitle, TextView widgetPoiTitle) {
        this.rootView = rootView;
        this.cardView = cardView;
        this.imageView = imageView;
        this.widgetPoiSubtitle = widgetPoiSubtitle;
        this.widgetPoiTitle = widgetPoiTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static FragmentHomeWidgetDealerLocatorBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentHomeWidgetDealerLocatorBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_home_widget_dealer_locator, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentHomeWidgetDealerLocatorBinding bind(View rootView) {
        MaterialCardView materialCardView = (MaterialCardView) rootView;
        int i = R.id.imageView;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.widgetPoiSubtitle;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.widgetPoiTitle;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    return new FragmentHomeWidgetDealerLocatorBinding(materialCardView, materialCardView, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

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
public final class FragmentHomeWidgetLink3Binding implements ViewBinding {
    private final MaterialCardView rootView;
    public final ImageView widgetLink3ImageBackground;
    public final TextView widgetLink3Subtitle;
    public final TextView widgetLink3Title;

    private FragmentHomeWidgetLink3Binding(MaterialCardView rootView, ImageView widgetLink3ImageBackground, TextView widgetLink3Subtitle, TextView widgetLink3Title) {
        this.rootView = rootView;
        this.widgetLink3ImageBackground = widgetLink3ImageBackground;
        this.widgetLink3Subtitle = widgetLink3Subtitle;
        this.widgetLink3Title = widgetLink3Title;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static FragmentHomeWidgetLink3Binding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentHomeWidgetLink3Binding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_home_widget_link_3, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentHomeWidgetLink3Binding bind(View rootView) {
        int i = R.id.widgetLink3ImageBackground;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.widgetLink3Subtitle;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.widgetLink3Title;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    return new FragmentHomeWidgetLink3Binding((MaterialCardView) rootView, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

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
public final class FragmentHomeWidgetLink1Binding implements ViewBinding {
    private final MaterialCardView rootView;
    public final ImageView widgetLink1ImageBackground;
    public final TextView widgetLink1Subtitle;
    public final TextView widgetLink1Title;

    private FragmentHomeWidgetLink1Binding(MaterialCardView rootView, ImageView widgetLink1ImageBackground, TextView widgetLink1Subtitle, TextView widgetLink1Title) {
        this.rootView = rootView;
        this.widgetLink1ImageBackground = widgetLink1ImageBackground;
        this.widgetLink1Subtitle = widgetLink1Subtitle;
        this.widgetLink1Title = widgetLink1Title;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static FragmentHomeWidgetLink1Binding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentHomeWidgetLink1Binding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_home_widget_link_1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentHomeWidgetLink1Binding bind(View rootView) {
        int i = R.id.widgetLink1ImageBackground;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.widgetLink1Subtitle;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.widgetLink1Title;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    return new FragmentHomeWidgetLink1Binding((MaterialCardView) rootView, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

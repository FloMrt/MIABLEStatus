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
public final class FragmentHomeWidgetLink2Binding implements ViewBinding {
    public final MaterialCardView cardView;
    private final MaterialCardView rootView;
    public final ImageView widgetLink2Image;
    public final ImageView widgetLink2ImageBackground;
    public final TextView widgetLink2Subtitle;
    public final TextView widgetLink2Title;

    private FragmentHomeWidgetLink2Binding(MaterialCardView rootView, MaterialCardView cardView, ImageView widgetLink2Image, ImageView widgetLink2ImageBackground, TextView widgetLink2Subtitle, TextView widgetLink2Title) {
        this.rootView = rootView;
        this.cardView = cardView;
        this.widgetLink2Image = widgetLink2Image;
        this.widgetLink2ImageBackground = widgetLink2ImageBackground;
        this.widgetLink2Subtitle = widgetLink2Subtitle;
        this.widgetLink2Title = widgetLink2Title;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static FragmentHomeWidgetLink2Binding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentHomeWidgetLink2Binding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_home_widget_link_2, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentHomeWidgetLink2Binding bind(View rootView) {
        MaterialCardView materialCardView = (MaterialCardView) rootView;
        int i = R.id.widgetLink2Image;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.widgetLink2ImageBackground;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.widgetLink2Subtitle;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.widgetLink2Title;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        return new FragmentHomeWidgetLink2Binding(materialCardView, materialCardView, imageView, imageView2, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

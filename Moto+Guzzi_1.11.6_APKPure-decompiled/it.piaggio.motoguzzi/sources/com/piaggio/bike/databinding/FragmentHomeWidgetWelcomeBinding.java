package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentHomeWidgetWelcomeBinding implements ViewBinding {
    public final LinearLayout container;
    private final MaterialCardView rootView;
    public final TextView widgetWelcomeAction;
    public final TextView widgetWelcomeHeader;
    public final TextView widgetWelcomeSubtitle;
    public final TextView widgetWelcomeTitle;

    private FragmentHomeWidgetWelcomeBinding(MaterialCardView rootView, LinearLayout container, TextView widgetWelcomeAction, TextView widgetWelcomeHeader, TextView widgetWelcomeSubtitle, TextView widgetWelcomeTitle) {
        this.rootView = rootView;
        this.container = container;
        this.widgetWelcomeAction = widgetWelcomeAction;
        this.widgetWelcomeHeader = widgetWelcomeHeader;
        this.widgetWelcomeSubtitle = widgetWelcomeSubtitle;
        this.widgetWelcomeTitle = widgetWelcomeTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static FragmentHomeWidgetWelcomeBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentHomeWidgetWelcomeBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_home_widget_welcome, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentHomeWidgetWelcomeBinding bind(View rootView) {
        int i = R.id.container;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.widgetWelcomeAction;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.widgetWelcomeHeader;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.widgetWelcomeSubtitle;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        i = R.id.widgetWelcomeTitle;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView4 != null) {
                            return new FragmentHomeWidgetWelcomeBinding((MaterialCardView) rootView, linearLayout, textView, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

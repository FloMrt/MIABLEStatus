package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentHomeWidgetConnectBinding implements ViewBinding {
    public final LinearLayout container;
    private final MaterialCardView rootView;
    public final TextView widgetPairingAction;
    public final TextView widgetPairingAction2;
    public final ImageView widgetPairingCollapse;
    public final TextView widgetPairingHeader;
    public final ImageView widgetPairingIcon;
    public final TextView widgetPairingSubtitle;
    public final TextView widgetPairingTitle;

    private FragmentHomeWidgetConnectBinding(MaterialCardView rootView, LinearLayout container, TextView widgetPairingAction, TextView widgetPairingAction2, ImageView widgetPairingCollapse, TextView widgetPairingHeader, ImageView widgetPairingIcon, TextView widgetPairingSubtitle, TextView widgetPairingTitle) {
        this.rootView = rootView;
        this.container = container;
        this.widgetPairingAction = widgetPairingAction;
        this.widgetPairingAction2 = widgetPairingAction2;
        this.widgetPairingCollapse = widgetPairingCollapse;
        this.widgetPairingHeader = widgetPairingHeader;
        this.widgetPairingIcon = widgetPairingIcon;
        this.widgetPairingSubtitle = widgetPairingSubtitle;
        this.widgetPairingTitle = widgetPairingTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static FragmentHomeWidgetConnectBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentHomeWidgetConnectBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_home_widget_connect, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentHomeWidgetConnectBinding bind(View rootView) {
        int i = R.id.container;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.widgetPairingAction;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.widgetPairingAction2;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.widgetPairingCollapse;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView != null) {
                        i = R.id.widgetPairingHeader;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.widgetPairingIcon;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                            if (imageView2 != null) {
                                i = R.id.widgetPairingSubtitle;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView4 != null) {
                                    i = R.id.widgetPairingTitle;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView5 != null) {
                                        return new FragmentHomeWidgetConnectBinding((MaterialCardView) rootView, linearLayout, textView, textView2, imageView, textView3, imageView2, textView4, textView5);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

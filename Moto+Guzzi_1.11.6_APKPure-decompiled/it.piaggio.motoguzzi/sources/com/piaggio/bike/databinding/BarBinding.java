package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class BarBinding implements ViewBinding {
    public final TextView barButton1;
    public final TextView barButton2;
    public final TextView barButton3;
    public final TextView barButton4;
    private final View rootView;

    private BarBinding(View rootView, TextView barButton1, TextView barButton2, TextView barButton3, TextView barButton4) {
        this.rootView = rootView;
        this.barButton1 = barButton1;
        this.barButton2 = barButton2;
        this.barButton3 = barButton3;
        this.barButton4 = barButton4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static BarBinding inflate(LayoutInflater inflater, ViewGroup parent) {
        if (parent == null) {
            throw new NullPointerException("parent");
        }
        inflater.inflate(R.layout.bar, parent);
        return bind(parent);
    }

    public static BarBinding bind(View rootView) {
        int i = R.id.bar_button_1;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.bar_button_2;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.bar_button_3;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView3 != null) {
                    i = R.id.bar_button_4;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView4 != null) {
                        return new BarBinding(rootView, textView, textView2, textView3, textView4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

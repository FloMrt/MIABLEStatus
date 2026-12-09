package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class BottomSheetHomeBinding implements ViewBinding {
    public final TextView firstButton;
    public final LinearLayout navigatorBottomSheet;
    private final LinearLayout rootView;
    public final TextView secondButton;
    public final TextView thirdButton;

    private BottomSheetHomeBinding(LinearLayout rootView, TextView firstButton, LinearLayout navigatorBottomSheet, TextView secondButton, TextView thirdButton) {
        this.rootView = rootView;
        this.firstButton = firstButton;
        this.navigatorBottomSheet = navigatorBottomSheet;
        this.secondButton = secondButton;
        this.thirdButton = thirdButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static BottomSheetHomeBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static BottomSheetHomeBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.bottom_sheet_home, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static BottomSheetHomeBinding bind(View rootView) {
        int i = R.id.firstButton;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            LinearLayout linearLayout = (LinearLayout) rootView;
            i = R.id.secondButton;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.thirdButton;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView3 != null) {
                    return new BottomSheetHomeBinding(linearLayout, textView, linearLayout, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

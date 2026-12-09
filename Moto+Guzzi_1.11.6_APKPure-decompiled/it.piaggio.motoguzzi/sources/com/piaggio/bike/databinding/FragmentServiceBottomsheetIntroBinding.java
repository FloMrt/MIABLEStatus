package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentServiceBottomsheetIntroBinding implements ViewBinding {
    private final NestedScrollView rootView;
    public final TextView serviceBottomSheetIntroGoToVehicles;
    public final MaterialButton serviceBottomSheetIntroOkButton;

    private FragmentServiceBottomsheetIntroBinding(NestedScrollView rootView, TextView serviceBottomSheetIntroGoToVehicles, MaterialButton serviceBottomSheetIntroOkButton) {
        this.rootView = rootView;
        this.serviceBottomSheetIntroGoToVehicles = serviceBottomSheetIntroGoToVehicles;
        this.serviceBottomSheetIntroOkButton = serviceBottomSheetIntroOkButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentServiceBottomsheetIntroBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentServiceBottomsheetIntroBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_service_bottomsheet_intro, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentServiceBottomsheetIntroBinding bind(View rootView) {
        int i = R.id.serviceBottomSheetIntroGoToVehicles;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.serviceBottomSheetIntroOkButton;
            MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
            if (materialButton != null) {
                return new FragmentServiceBottomsheetIntroBinding((NestedScrollView) rootView, textView, materialButton);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

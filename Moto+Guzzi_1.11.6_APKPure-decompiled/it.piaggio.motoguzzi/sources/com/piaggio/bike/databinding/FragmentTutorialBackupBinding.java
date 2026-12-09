package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentTutorialBackupBinding implements ViewBinding {
    public final MaterialButton btnOk;
    public final ImageView imvLogo;
    public final TextView layoutAll;
    public final TextView layoutGarage;
    public final TextView layoutHistoryTrips;
    private final NestedScrollView rootView;
    public final TextView tvDataExport;
    public final TextView tvDescription;
    public final TextView tvTitle;

    private FragmentTutorialBackupBinding(NestedScrollView rootView, MaterialButton btnOk, ImageView imvLogo, TextView layoutAll, TextView layoutGarage, TextView layoutHistoryTrips, TextView tvDataExport, TextView tvDescription, TextView tvTitle) {
        this.rootView = rootView;
        this.btnOk = btnOk;
        this.imvLogo = imvLogo;
        this.layoutAll = layoutAll;
        this.layoutGarage = layoutGarage;
        this.layoutHistoryTrips = layoutHistoryTrips;
        this.tvDataExport = tvDataExport;
        this.tvDescription = tvDescription;
        this.tvTitle = tvTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentTutorialBackupBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentTutorialBackupBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_tutorial_backup, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentTutorialBackupBinding bind(View rootView) {
        int i = R.id.btn_ok;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
        if (materialButton != null) {
            i = R.id.imv_logo;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.layout_all;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.layout_garage;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.layout_history_trips;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.tv_data_export;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                i = R.id.tv_description;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView5 != null) {
                                    i = R.id.tv_title;
                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView6 != null) {
                                        return new FragmentTutorialBackupBinding((NestedScrollView) rootView, materialButton, imageView, textView, textView2, textView3, textView4, textView5, textView6);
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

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
public final class BottomSheetDialogTutorialBackupBinding implements ViewBinding {
    public final MaterialButton btnOk;
    public final TextView layoutAll;
    public final TextView layoutGarage;
    public final TextView layoutHistoryTrips;
    private final NestedScrollView rootView;
    public final TextView tvDataExport;
    public final TextView tvDescription;
    public final MaterialButton tvGotoSettings;
    public final TextView tvTitle;

    private BottomSheetDialogTutorialBackupBinding(NestedScrollView rootView, MaterialButton btnOk, TextView layoutAll, TextView layoutGarage, TextView layoutHistoryTrips, TextView tvDataExport, TextView tvDescription, MaterialButton tvGotoSettings, TextView tvTitle) {
        this.rootView = rootView;
        this.btnOk = btnOk;
        this.layoutAll = layoutAll;
        this.layoutGarage = layoutGarage;
        this.layoutHistoryTrips = layoutHistoryTrips;
        this.tvDataExport = tvDataExport;
        this.tvDescription = tvDescription;
        this.tvGotoSettings = tvGotoSettings;
        this.tvTitle = tvTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static BottomSheetDialogTutorialBackupBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static BottomSheetDialogTutorialBackupBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.bottom_sheet_dialog_tutorial_backup, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static BottomSheetDialogTutorialBackupBinding bind(View rootView) {
        int i = R.id.btn_ok;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
        if (materialButton != null) {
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
                                i = R.id.tvGotoSettings;
                                MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                                if (materialButton2 != null) {
                                    i = R.id.tv_title;
                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView6 != null) {
                                        return new BottomSheetDialogTutorialBackupBinding((NestedScrollView) rootView, materialButton, textView, textView2, textView3, textView4, textView5, materialButton2, textView6);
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

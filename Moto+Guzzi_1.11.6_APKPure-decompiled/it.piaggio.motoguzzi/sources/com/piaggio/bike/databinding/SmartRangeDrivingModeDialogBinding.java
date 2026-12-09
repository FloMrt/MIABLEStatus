package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class SmartRangeDrivingModeDialogBinding implements ViewBinding {
    public final AppCompatTextView drivingModeEcoDesc;
    public final AppCompatTextView drivingModeEcoLabel;
    public final AppCompatTextView drivingModeNormalDesc;
    public final AppCompatTextView drivingModeNormalLabel;
    public final AppCompatTextView drivingModeSportDesc;
    public final AppCompatTextView drivingModeSportLabel;
    public final MaterialButton drivingModesInfoCloseBtn;
    public final MaterialButton drivingModesInfoLearnMoreBtn;
    public final AppCompatTextView drivingModesInfoTitle;
    public final LinearLayoutCompat infoContainer;
    private final LinearLayoutCompat rootView;

    private SmartRangeDrivingModeDialogBinding(LinearLayoutCompat rootView, AppCompatTextView drivingModeEcoDesc, AppCompatTextView drivingModeEcoLabel, AppCompatTextView drivingModeNormalDesc, AppCompatTextView drivingModeNormalLabel, AppCompatTextView drivingModeSportDesc, AppCompatTextView drivingModeSportLabel, MaterialButton drivingModesInfoCloseBtn, MaterialButton drivingModesInfoLearnMoreBtn, AppCompatTextView drivingModesInfoTitle, LinearLayoutCompat infoContainer) {
        this.rootView = rootView;
        this.drivingModeEcoDesc = drivingModeEcoDesc;
        this.drivingModeEcoLabel = drivingModeEcoLabel;
        this.drivingModeNormalDesc = drivingModeNormalDesc;
        this.drivingModeNormalLabel = drivingModeNormalLabel;
        this.drivingModeSportDesc = drivingModeSportDesc;
        this.drivingModeSportLabel = drivingModeSportLabel;
        this.drivingModesInfoCloseBtn = drivingModesInfoCloseBtn;
        this.drivingModesInfoLearnMoreBtn = drivingModesInfoLearnMoreBtn;
        this.drivingModesInfoTitle = drivingModesInfoTitle;
        this.infoContainer = infoContainer;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayoutCompat getRoot() {
        return this.rootView;
    }

    public static SmartRangeDrivingModeDialogBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static SmartRangeDrivingModeDialogBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.smart_range_driving_mode_dialog, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static SmartRangeDrivingModeDialogBinding bind(View rootView) {
        int i = R.id.drivingModeEcoDesc;
        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
        if (appCompatTextView != null) {
            i = R.id.drivingModeEcoLabel;
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
            if (appCompatTextView2 != null) {
                i = R.id.drivingModeNormalDesc;
                AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                if (appCompatTextView3 != null) {
                    i = R.id.drivingModeNormalLabel;
                    AppCompatTextView appCompatTextView4 = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                    if (appCompatTextView4 != null) {
                        i = R.id.drivingModeSportDesc;
                        AppCompatTextView appCompatTextView5 = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                        if (appCompatTextView5 != null) {
                            i = R.id.drivingModeSportLabel;
                            AppCompatTextView appCompatTextView6 = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                            if (appCompatTextView6 != null) {
                                i = R.id.drivingModesInfoCloseBtn;
                                MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                                if (materialButton != null) {
                                    i = R.id.drivingModesInfoLearnMoreBtn;
                                    MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                                    if (materialButton2 != null) {
                                        i = R.id.drivingModesInfoTitle;
                                        AppCompatTextView appCompatTextView7 = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                                        if (appCompatTextView7 != null) {
                                            i = R.id.infoContainer;
                                            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(rootView, i);
                                            if (linearLayoutCompat != null) {
                                                return new SmartRangeDrivingModeDialogBinding((LinearLayoutCompat) rootView, appCompatTextView, appCompatTextView2, appCompatTextView3, appCompatTextView4, appCompatTextView5, appCompatTextView6, materialButton, materialButton2, appCompatTextView7, linearLayoutCompat);
                                            }
                                        }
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

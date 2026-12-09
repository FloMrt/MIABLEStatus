package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentServiceDetailBinding implements ViewBinding {
    private final ConstraintLayout rootView;
    public final LinearLayout serviceDetailAdjustmentContainer;
    public final TextView serviceDetailAdjustmentHeader;
    public final LinearLayout serviceDetailCleaningContainer;
    public final TextView serviceDetailCleaningHeader;
    public final MaterialButton serviceDetailContinueButton;
    public final LinearLayoutCompat serviceDetailGarageBox;
    public final TextView serviceDetailGarageValue;
    public final LinearLayout serviceDetailInspectionContainer;
    public final TextView serviceDetailInspectionHeader;
    public final LinearLayout serviceDetailLubricationContainer;
    public final TextView serviceDetailLubricationHeader;
    public final LinearLayout serviceDetailReplaceContainer;
    public final TextView serviceDetailReplaceHeader;
    public final TextView serviceDetailTitle;

    private FragmentServiceDetailBinding(ConstraintLayout rootView, LinearLayout serviceDetailAdjustmentContainer, TextView serviceDetailAdjustmentHeader, LinearLayout serviceDetailCleaningContainer, TextView serviceDetailCleaningHeader, MaterialButton serviceDetailContinueButton, LinearLayoutCompat serviceDetailGarageBox, TextView serviceDetailGarageValue, LinearLayout serviceDetailInspectionContainer, TextView serviceDetailInspectionHeader, LinearLayout serviceDetailLubricationContainer, TextView serviceDetailLubricationHeader, LinearLayout serviceDetailReplaceContainer, TextView serviceDetailReplaceHeader, TextView serviceDetailTitle) {
        this.rootView = rootView;
        this.serviceDetailAdjustmentContainer = serviceDetailAdjustmentContainer;
        this.serviceDetailAdjustmentHeader = serviceDetailAdjustmentHeader;
        this.serviceDetailCleaningContainer = serviceDetailCleaningContainer;
        this.serviceDetailCleaningHeader = serviceDetailCleaningHeader;
        this.serviceDetailContinueButton = serviceDetailContinueButton;
        this.serviceDetailGarageBox = serviceDetailGarageBox;
        this.serviceDetailGarageValue = serviceDetailGarageValue;
        this.serviceDetailInspectionContainer = serviceDetailInspectionContainer;
        this.serviceDetailInspectionHeader = serviceDetailInspectionHeader;
        this.serviceDetailLubricationContainer = serviceDetailLubricationContainer;
        this.serviceDetailLubricationHeader = serviceDetailLubricationHeader;
        this.serviceDetailReplaceContainer = serviceDetailReplaceContainer;
        this.serviceDetailReplaceHeader = serviceDetailReplaceHeader;
        this.serviceDetailTitle = serviceDetailTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentServiceDetailBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentServiceDetailBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_service_detail, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentServiceDetailBinding bind(View rootView) {
        int i = R.id.serviceDetailAdjustmentContainer;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.serviceDetailAdjustmentHeader;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.serviceDetailCleaningContainer;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout2 != null) {
                    i = R.id.serviceDetailCleaningHeader;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.serviceDetailContinueButton;
                        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                        if (materialButton != null) {
                            i = R.id.serviceDetailGarageBox;
                            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(rootView, i);
                            if (linearLayoutCompat != null) {
                                i = R.id.serviceDetailGarageValue;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView3 != null) {
                                    i = R.id.serviceDetailInspectionContainer;
                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                    if (linearLayout3 != null) {
                                        i = R.id.serviceDetailInspectionHeader;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView4 != null) {
                                            i = R.id.serviceDetailLubricationContainer;
                                            LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                            if (linearLayout4 != null) {
                                                i = R.id.serviceDetailLubricationHeader;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView5 != null) {
                                                    i = R.id.serviceDetailReplaceContainer;
                                                    LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                    if (linearLayout5 != null) {
                                                        i = R.id.serviceDetailReplaceHeader;
                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView6 != null) {
                                                            i = R.id.serviceDetailTitle;
                                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView7 != null) {
                                                                return new FragmentServiceDetailBinding((ConstraintLayout) rootView, linearLayout, textView, linearLayout2, textView2, materialButton, linearLayoutCompat, textView3, linearLayout3, textView4, linearLayout4, textView5, linearLayout5, textView6, textView7);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

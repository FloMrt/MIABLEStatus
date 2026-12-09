package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentNavigatorLicenseDetailBinding implements ViewBinding {
    public final MaterialButton btnExtendSubscription;
    public final CardView cvExpireDays;
    private final ScrollView rootView;
    public final TextView tvCurrentCycle;
    public final TextView tvDisclaimer;
    public final TextView tvExpirationDays;
    public final TextView tvPlanDetail;
    public final TextView tvTitle;
    public final TextView tvWarningExpired;

    private FragmentNavigatorLicenseDetailBinding(ScrollView rootView, MaterialButton btnExtendSubscription, CardView cvExpireDays, TextView tvCurrentCycle, TextView tvDisclaimer, TextView tvExpirationDays, TextView tvPlanDetail, TextView tvTitle, TextView tvWarningExpired) {
        this.rootView = rootView;
        this.btnExtendSubscription = btnExtendSubscription;
        this.cvExpireDays = cvExpireDays;
        this.tvCurrentCycle = tvCurrentCycle;
        this.tvDisclaimer = tvDisclaimer;
        this.tvExpirationDays = tvExpirationDays;
        this.tvPlanDetail = tvPlanDetail;
        this.tvTitle = tvTitle;
        this.tvWarningExpired = tvWarningExpired;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentNavigatorLicenseDetailBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentNavigatorLicenseDetailBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_navigator_license_detail, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentNavigatorLicenseDetailBinding bind(View rootView) {
        int i = R.id.btnExtendSubscription;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
        if (materialButton != null) {
            i = R.id.cvExpireDays;
            CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, i);
            if (cardView != null) {
                i = R.id.tvCurrentCycle;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tv_disclaimer;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.tvExpirationDays;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.tv_plan_detail;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                i = R.id.tv_title;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView5 != null) {
                                    i = R.id.tv_warning_expired;
                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView6 != null) {
                                        return new FragmentNavigatorLicenseDetailBinding((ScrollView) rootView, materialButton, cardView, textView, textView2, textView3, textView4, textView5, textView6);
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

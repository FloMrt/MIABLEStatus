package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentFeaturePurchaseDetailBinding implements ViewBinding {
    public final MaterialButton btnAction;
    public final MaterialCardView cardView;
    private final ScrollView rootView;
    public final TextView textView1;
    public final TextView textView2;
    public final TextView tvAdvise;
    public final TextView tvDescription;
    public final TextView tvFeature;
    public final TextView tvFeaturePurchaseStatus;
    public final TextView tvInstructionsLink;
    public final TextView tvPrice;
    public final TextView tvPurchasedDate;

    private FragmentFeaturePurchaseDetailBinding(ScrollView rootView, MaterialButton btnAction, MaterialCardView cardView, TextView textView1, TextView textView2, TextView tvAdvise, TextView tvDescription, TextView tvFeature, TextView tvFeaturePurchaseStatus, TextView tvInstructionsLink, TextView tvPrice, TextView tvPurchasedDate) {
        this.rootView = rootView;
        this.btnAction = btnAction;
        this.cardView = cardView;
        this.textView1 = textView1;
        this.textView2 = textView2;
        this.tvAdvise = tvAdvise;
        this.tvDescription = tvDescription;
        this.tvFeature = tvFeature;
        this.tvFeaturePurchaseStatus = tvFeaturePurchaseStatus;
        this.tvInstructionsLink = tvInstructionsLink;
        this.tvPrice = tvPrice;
        this.tvPurchasedDate = tvPurchasedDate;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentFeaturePurchaseDetailBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentFeaturePurchaseDetailBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_feature_purchase_detail, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentFeaturePurchaseDetailBinding bind(View rootView) {
        int i = R.id.btnAction;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
        if (materialButton != null) {
            i = R.id.cardView;
            MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(rootView, i);
            if (materialCardView != null) {
                i = R.id.textView1;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.textView2;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.tvAdvise;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.tvDescription;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                i = R.id.tvFeature;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView5 != null) {
                                    i = R.id.tvFeaturePurchaseStatus;
                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView6 != null) {
                                        i = R.id.tvInstructionsLink;
                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView7 != null) {
                                            i = R.id.tvPrice;
                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView8 != null) {
                                                i = R.id.tvPurchasedDate;
                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView9 != null) {
                                                    return new FragmentFeaturePurchaseDetailBinding((ScrollView) rootView, materialButton, materialCardView, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9);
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

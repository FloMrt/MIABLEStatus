package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentNavigatorPurchaseBinding implements ViewBinding {
    public final TextView btnCancel;
    public final TextView btnDone;
    public final TextView btnPayment;
    public final CardView cvContent;
    public final FrameLayout imgCheck;
    public final LinearLayout lnBottomPurchase;
    public final LinearLayout lnHeaderPurchase;
    public final LinearLayout lnHeaderPurchaseCompleted;
    private final ScrollView rootView;
    public final TextView textViewCurrentCycle;
    public final TextView tvExpirationTime;
    public final TextView tvExpirationTimeTitle;
    public final TextView tvMessage;
    public final TextView tvPlanDetail;
    public final TextView tvPlanDuration;
    public final TextView tvPrice;
    public final TextView tvProcessingTransaction;
    public final TextView tvPurchaseDetailTitle;
    public final TextView tvSubsName;
    public final TextView tvTitle;
    public final TextView tvTitleSubscription;

    private FragmentNavigatorPurchaseBinding(ScrollView rootView, TextView btnCancel, TextView btnDone, TextView btnPayment, CardView cvContent, FrameLayout imgCheck, LinearLayout lnBottomPurchase, LinearLayout lnHeaderPurchase, LinearLayout lnHeaderPurchaseCompleted, TextView textViewCurrentCycle, TextView tvExpirationTime, TextView tvExpirationTimeTitle, TextView tvMessage, TextView tvPlanDetail, TextView tvPlanDuration, TextView tvPrice, TextView tvProcessingTransaction, TextView tvPurchaseDetailTitle, TextView tvSubsName, TextView tvTitle, TextView tvTitleSubscription) {
        this.rootView = rootView;
        this.btnCancel = btnCancel;
        this.btnDone = btnDone;
        this.btnPayment = btnPayment;
        this.cvContent = cvContent;
        this.imgCheck = imgCheck;
        this.lnBottomPurchase = lnBottomPurchase;
        this.lnHeaderPurchase = lnHeaderPurchase;
        this.lnHeaderPurchaseCompleted = lnHeaderPurchaseCompleted;
        this.textViewCurrentCycle = textViewCurrentCycle;
        this.tvExpirationTime = tvExpirationTime;
        this.tvExpirationTimeTitle = tvExpirationTimeTitle;
        this.tvMessage = tvMessage;
        this.tvPlanDetail = tvPlanDetail;
        this.tvPlanDuration = tvPlanDuration;
        this.tvPrice = tvPrice;
        this.tvProcessingTransaction = tvProcessingTransaction;
        this.tvPurchaseDetailTitle = tvPurchaseDetailTitle;
        this.tvSubsName = tvSubsName;
        this.tvTitle = tvTitle;
        this.tvTitleSubscription = tvTitleSubscription;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentNavigatorPurchaseBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentNavigatorPurchaseBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_navigator_purchase, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentNavigatorPurchaseBinding bind(View rootView) {
        int i = R.id.btnCancel;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.btnDone;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.btnPayment;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView3 != null) {
                    i = R.id.cvContent;
                    CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, i);
                    if (cardView != null) {
                        i = R.id.imgCheck;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                        if (frameLayout != null) {
                            i = R.id.lnBottomPurchase;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                            if (linearLayout != null) {
                                i = R.id.lnHeaderPurchase;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                if (linearLayout2 != null) {
                                    i = R.id.lnHeaderPurchaseCompleted;
                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                    if (linearLayout3 != null) {
                                        i = R.id.textViewCurrentCycle;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView4 != null) {
                                            i = R.id.tv_expiration_time;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView5 != null) {
                                                i = R.id.tv_expiration_time_title;
                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView6 != null) {
                                                    i = R.id.tvMessage;
                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView7 != null) {
                                                        i = R.id.tv_plan_detail;
                                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView8 != null) {
                                                            i = R.id.tv_plan_duration;
                                                            TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView9 != null) {
                                                                i = R.id.tvPrice;
                                                                TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView10 != null) {
                                                                    i = R.id.tv_processing_transaction;
                                                                    TextView textView11 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textView11 != null) {
                                                                        i = R.id.tv_purchase_detail_title;
                                                                        TextView textView12 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (textView12 != null) {
                                                                            i = R.id.tvSubsName;
                                                                            TextView textView13 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                            if (textView13 != null) {
                                                                                i = R.id.tvTitle;
                                                                                TextView textView14 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                if (textView14 != null) {
                                                                                    i = R.id.tv_title_subscription;
                                                                                    TextView textView15 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (textView15 != null) {
                                                                                        return new FragmentNavigatorPurchaseBinding((ScrollView) rootView, textView, textView2, textView3, cardView, frameLayout, linearLayout, linearLayout2, linearLayout3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15);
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
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

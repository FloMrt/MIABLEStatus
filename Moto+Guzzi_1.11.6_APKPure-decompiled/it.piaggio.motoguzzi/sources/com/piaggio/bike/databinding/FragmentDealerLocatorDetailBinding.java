package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentDealerLocatorDetailBinding implements ViewBinding {
    public final CardView bottomSheetDetail;
    public final FrameLayout container;
    public final TextView dealerDetailAddress;
    public final MaterialButton dealerDetailCallButton;
    public final MaterialButton dealerDetailDirectionsButton;
    public final TextView dealerDetailEmail;
    public final TextView dealerDetailPhone;
    public final TextView dealerDetailSetAsFavourite;
    public final TextView dealerDetailTitle;
    private final ConstraintLayout rootView;

    private FragmentDealerLocatorDetailBinding(ConstraintLayout rootView, CardView bottomSheetDetail, FrameLayout container, TextView dealerDetailAddress, MaterialButton dealerDetailCallButton, MaterialButton dealerDetailDirectionsButton, TextView dealerDetailEmail, TextView dealerDetailPhone, TextView dealerDetailSetAsFavourite, TextView dealerDetailTitle) {
        this.rootView = rootView;
        this.bottomSheetDetail = bottomSheetDetail;
        this.container = container;
        this.dealerDetailAddress = dealerDetailAddress;
        this.dealerDetailCallButton = dealerDetailCallButton;
        this.dealerDetailDirectionsButton = dealerDetailDirectionsButton;
        this.dealerDetailEmail = dealerDetailEmail;
        this.dealerDetailPhone = dealerDetailPhone;
        this.dealerDetailSetAsFavourite = dealerDetailSetAsFavourite;
        this.dealerDetailTitle = dealerDetailTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentDealerLocatorDetailBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentDealerLocatorDetailBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_dealer_locator_detail, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentDealerLocatorDetailBinding bind(View rootView) {
        int i = R.id.bottom_sheet_detail;
        CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, i);
        if (cardView != null) {
            i = R.id.container;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
            if (frameLayout != null) {
                i = R.id.dealerDetailAddress;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.dealerDetailCallButton;
                    MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                    if (materialButton != null) {
                        i = R.id.dealerDetailDirectionsButton;
                        MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                        if (materialButton2 != null) {
                            i = R.id.dealerDetailEmail;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                i = R.id.dealerDetailPhone;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView3 != null) {
                                    i = R.id.dealerDetailSetAsFavourite;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView4 != null) {
                                        i = R.id.dealerDetailTitle;
                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView5 != null) {
                                            return new FragmentDealerLocatorDetailBinding((ConstraintLayout) rootView, cardView, frameLayout, textView, materialButton, materialButton2, textView2, textView3, textView4, textView5);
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

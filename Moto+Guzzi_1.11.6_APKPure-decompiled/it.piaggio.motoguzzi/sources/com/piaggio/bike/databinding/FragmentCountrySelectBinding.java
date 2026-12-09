package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentCountrySelectBinding implements ViewBinding {
    public final ConstraintLayout firstScreen;
    private final ViewFlipper rootView;
    public final RelativeLayout secondScreen;
    public final MaterialButton selectCountryButton;
    public final LinearLayout selectCountryButtonContainer;
    public final MaterialButton selectCountryOkButton;
    public final RecyclerView selectCountryRecyclerView;
    public final TextView selectCountrySubtitle;
    public final FormSwitchBinding selectCountryTermsConditionsSwitch;
    public final ActionBarBinding toolbarLayout;
    public final ViewFlipper viewFlipper;

    private FragmentCountrySelectBinding(ViewFlipper rootView, ConstraintLayout firstScreen, RelativeLayout secondScreen, MaterialButton selectCountryButton, LinearLayout selectCountryButtonContainer, MaterialButton selectCountryOkButton, RecyclerView selectCountryRecyclerView, TextView selectCountrySubtitle, FormSwitchBinding selectCountryTermsConditionsSwitch, ActionBarBinding toolbarLayout, ViewFlipper viewFlipper) {
        this.rootView = rootView;
        this.firstScreen = firstScreen;
        this.secondScreen = secondScreen;
        this.selectCountryButton = selectCountryButton;
        this.selectCountryButtonContainer = selectCountryButtonContainer;
        this.selectCountryOkButton = selectCountryOkButton;
        this.selectCountryRecyclerView = selectCountryRecyclerView;
        this.selectCountrySubtitle = selectCountrySubtitle;
        this.selectCountryTermsConditionsSwitch = selectCountryTermsConditionsSwitch;
        this.toolbarLayout = toolbarLayout;
        this.viewFlipper = viewFlipper;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ViewFlipper getRoot() {
        return this.rootView;
    }

    public static FragmentCountrySelectBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentCountrySelectBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_country_select, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentCountrySelectBinding bind(View rootView) {
        View viewFindChildViewById;
        int i = R.id.firstScreen;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
        if (constraintLayout != null) {
            i = R.id.secondScreen;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
            if (relativeLayout != null) {
                i = R.id.selectCountryButton;
                MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                if (materialButton != null) {
                    i = R.id.selectCountryButtonContainer;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                    if (linearLayout != null) {
                        i = R.id.selectCountryOkButton;
                        MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                        if (materialButton2 != null) {
                            i = R.id.selectCountryRecyclerView;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                            if (recyclerView != null) {
                                i = R.id.selectCountrySubtitle;
                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.selectCountryTermsConditionsSwitch))) != null) {
                                    FormSwitchBinding formSwitchBindingBind = FormSwitchBinding.bind(viewFindChildViewById);
                                    i = R.id.toolbar_layout;
                                    View viewFindChildViewById2 = ViewBindings.findChildViewById(rootView, i);
                                    if (viewFindChildViewById2 != null) {
                                        ViewFlipper viewFlipper = (ViewFlipper) rootView;
                                        return new FragmentCountrySelectBinding(viewFlipper, constraintLayout, relativeLayout, materialButton, linearLayout, materialButton2, recyclerView, textView, formSwitchBindingBind, ActionBarBinding.bind(viewFindChildViewById2), viewFlipper);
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

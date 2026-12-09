package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentServiceBinding implements ViewBinding {
    private final NestedScrollView rootView;
    public final View serviceBoxSeparator;
    public final TextView serviceInterventionsCount;
    public final TextView serviceNextService;
    public final LinearLayout serviceNextServiceBox;
    public final TextView serviceServicesAddFavouriteGarage;
    public final LinearLayout serviceServicesContainer;
    public final FragmentServiceListItemBinding serviceServicesFavouriteGarage;
    public final TextView serviceTitle;
    public final TextView serviceVehicleName;

    private FragmentServiceBinding(NestedScrollView rootView, View serviceBoxSeparator, TextView serviceInterventionsCount, TextView serviceNextService, LinearLayout serviceNextServiceBox, TextView serviceServicesAddFavouriteGarage, LinearLayout serviceServicesContainer, FragmentServiceListItemBinding serviceServicesFavouriteGarage, TextView serviceTitle, TextView serviceVehicleName) {
        this.rootView = rootView;
        this.serviceBoxSeparator = serviceBoxSeparator;
        this.serviceInterventionsCount = serviceInterventionsCount;
        this.serviceNextService = serviceNextService;
        this.serviceNextServiceBox = serviceNextServiceBox;
        this.serviceServicesAddFavouriteGarage = serviceServicesAddFavouriteGarage;
        this.serviceServicesContainer = serviceServicesContainer;
        this.serviceServicesFavouriteGarage = serviceServicesFavouriteGarage;
        this.serviceTitle = serviceTitle;
        this.serviceVehicleName = serviceVehicleName;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentServiceBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentServiceBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_service, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentServiceBinding bind(View rootView) {
        View viewFindChildViewById;
        int i = R.id.serviceBoxSeparator;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(rootView, i);
        if (viewFindChildViewById2 != null) {
            i = R.id.serviceInterventionsCount;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.serviceNextService;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.serviceNextServiceBox;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                    if (linearLayout != null) {
                        i = R.id.serviceServicesAddFavouriteGarage;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.serviceServicesContainer;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                            if (linearLayout2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.serviceServicesFavouriteGarage))) != null) {
                                FragmentServiceListItemBinding fragmentServiceListItemBindingBind = FragmentServiceListItemBinding.bind(viewFindChildViewById);
                                i = R.id.serviceTitle;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView4 != null) {
                                    i = R.id.serviceVehicleName;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView5 != null) {
                                        return new FragmentServiceBinding((NestedScrollView) rootView, viewFindChildViewById2, textView, textView2, linearLayout, textView3, linearLayout2, fragmentServiceListItemBindingBind, textView4, textView5);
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

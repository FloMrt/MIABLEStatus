package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.here.sdk.mapview.MapView;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentSosSentEventBinding implements ViewBinding {
    public final MaterialButton btnSafe;
    public final ImageView imageView;
    public final ImageButton imbBack;
    public final LinearLayout llInformation;
    public final LinearLayout llLocationInfo;
    public final ConstraintLayout llNoLocation;
    public final MapView mapView;
    private final LinearLayout rootView;
    public final RecyclerView rvContacts;
    public final ActionBarBinding toolbarLayout;
    public final TextView tvAddress;
    public final TextView tvLatLong;
    public final View vLocationDivider;

    private FragmentSosSentEventBinding(LinearLayout rootView, MaterialButton btnSafe, ImageView imageView, ImageButton imbBack, LinearLayout llInformation, LinearLayout llLocationInfo, ConstraintLayout llNoLocation, MapView mapView, RecyclerView rvContacts, ActionBarBinding toolbarLayout, TextView tvAddress, TextView tvLatLong, View vLocationDivider) {
        this.rootView = rootView;
        this.btnSafe = btnSafe;
        this.imageView = imageView;
        this.imbBack = imbBack;
        this.llInformation = llInformation;
        this.llLocationInfo = llLocationInfo;
        this.llNoLocation = llNoLocation;
        this.mapView = mapView;
        this.rvContacts = rvContacts;
        this.toolbarLayout = toolbarLayout;
        this.tvAddress = tvAddress;
        this.tvLatLong = tvLatLong;
        this.vLocationDivider = vLocationDivider;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentSosSentEventBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentSosSentEventBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_sos_sent_event, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentSosSentEventBinding bind(View rootView) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.btn_safe;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
        if (materialButton != null) {
            i = R.id.imageView;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.imb_back;
                ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, i);
                if (imageButton != null) {
                    i = R.id.llInformation;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                    if (linearLayout != null) {
                        i = R.id.llLocationInfo;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                        if (linearLayout2 != null) {
                            i = R.id.llNoLocation;
                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                            if (constraintLayout != null) {
                                i = R.id.mapView;
                                MapView mapView = (MapView) ViewBindings.findChildViewById(rootView, i);
                                if (mapView != null) {
                                    i = R.id.rv_contacts;
                                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                    if (recyclerView != null && (viewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.toolbar_layout))) != null) {
                                        ActionBarBinding actionBarBindingBind = ActionBarBinding.bind(viewFindChildViewById);
                                        i = R.id.tvAddress;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView != null) {
                                            i = R.id.tvLatLong;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView2 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.vLocationDivider))) != null) {
                                                return new FragmentSosSentEventBinding((LinearLayout) rootView, materialButton, imageView, imageButton, linearLayout, linearLayout2, constraintLayout, mapView, recyclerView, actionBarBindingBind, textView, textView2, viewFindChildViewById2);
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

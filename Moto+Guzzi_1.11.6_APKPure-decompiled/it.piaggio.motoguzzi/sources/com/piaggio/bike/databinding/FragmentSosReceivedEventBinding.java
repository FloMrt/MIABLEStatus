package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.here.sdk.mapview.MapView;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentSosReceivedEventBinding implements ViewBinding {
    public final MaterialButton btnGo;
    public final MaterialButton btnOpenNavigator;
    public final FrameLayout googleMapContainer;
    public final ImageView imageView;
    public final ImageButton imbBack;
    public final ImageButton imbClose;
    public final ImageView ivSignal;
    public final LinearLayout layoutArrival;
    public final RelativeLayout layoutDetailInfo;
    public final LinearLayout layoutDistance;
    public final LinearLayout layoutOverview;
    public final LinearLayout llLocationInfo;
    public final ConstraintLayout llNoLocation;
    public final MapView mapView;
    private final LinearLayout rootView;
    public final ActionBarBinding toolbarLayout;
    public final TextView tvAddress;
    public final TextView tvAddress1;
    public final TextView tvArrivalTitle;
    public final TextView tvArrivalValue;
    public final TextView tvCallSender;
    public final TextView tvDistanceTitle;
    public final TextView tvDistanceValue;
    public final TextView tvDivider;
    public final TextView tvEmail;
    public final TextView tvFallSignalTime;
    public final TextView tvLatLong;
    public final TextView tvName;
    public final TextView tvPhoneNumber;
    public final TextView tvRelationship;
    public final TextView tvSignalTitle;
    public final TextView tvTitle;
    public final View vLocationDivider;

    private FragmentSosReceivedEventBinding(LinearLayout rootView, MaterialButton btnGo, MaterialButton btnOpenNavigator, FrameLayout googleMapContainer, ImageView imageView, ImageButton imbBack, ImageButton imbClose, ImageView ivSignal, LinearLayout layoutArrival, RelativeLayout layoutDetailInfo, LinearLayout layoutDistance, LinearLayout layoutOverview, LinearLayout llLocationInfo, ConstraintLayout llNoLocation, MapView mapView, ActionBarBinding toolbarLayout, TextView tvAddress, TextView tvAddress1, TextView tvArrivalTitle, TextView tvArrivalValue, TextView tvCallSender, TextView tvDistanceTitle, TextView tvDistanceValue, TextView tvDivider, TextView tvEmail, TextView tvFallSignalTime, TextView tvLatLong, TextView tvName, TextView tvPhoneNumber, TextView tvRelationship, TextView tvSignalTitle, TextView tvTitle, View vLocationDivider) {
        this.rootView = rootView;
        this.btnGo = btnGo;
        this.btnOpenNavigator = btnOpenNavigator;
        this.googleMapContainer = googleMapContainer;
        this.imageView = imageView;
        this.imbBack = imbBack;
        this.imbClose = imbClose;
        this.ivSignal = ivSignal;
        this.layoutArrival = layoutArrival;
        this.layoutDetailInfo = layoutDetailInfo;
        this.layoutDistance = layoutDistance;
        this.layoutOverview = layoutOverview;
        this.llLocationInfo = llLocationInfo;
        this.llNoLocation = llNoLocation;
        this.mapView = mapView;
        this.toolbarLayout = toolbarLayout;
        this.tvAddress = tvAddress;
        this.tvAddress1 = tvAddress1;
        this.tvArrivalTitle = tvArrivalTitle;
        this.tvArrivalValue = tvArrivalValue;
        this.tvCallSender = tvCallSender;
        this.tvDistanceTitle = tvDistanceTitle;
        this.tvDistanceValue = tvDistanceValue;
        this.tvDivider = tvDivider;
        this.tvEmail = tvEmail;
        this.tvFallSignalTime = tvFallSignalTime;
        this.tvLatLong = tvLatLong;
        this.tvName = tvName;
        this.tvPhoneNumber = tvPhoneNumber;
        this.tvRelationship = tvRelationship;
        this.tvSignalTitle = tvSignalTitle;
        this.tvTitle = tvTitle;
        this.vLocationDivider = vLocationDivider;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentSosReceivedEventBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentSosReceivedEventBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_sos_received_event, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentSosReceivedEventBinding bind(View rootView) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.btn_go;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
        if (materialButton != null) {
            i = R.id.btn_open_navigator;
            MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
            if (materialButton2 != null) {
                i = R.id.googleMapContainer;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                if (frameLayout != null) {
                    i = R.id.imageView;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView != null) {
                        i = R.id.imb_back;
                        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, i);
                        if (imageButton != null) {
                            i = R.id.imb_close;
                            ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(rootView, i);
                            if (imageButton2 != null) {
                                i = R.id.ivSignal;
                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                if (imageView2 != null) {
                                    i = R.id.layout_arrival;
                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                    if (linearLayout != null) {
                                        i = R.id.layout_detail_info;
                                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
                                        if (relativeLayout != null) {
                                            i = R.id.layout_distance;
                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                            if (linearLayout2 != null) {
                                                i = R.id.layout_overview;
                                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                if (linearLayout3 != null) {
                                                    i = R.id.llLocationInfo;
                                                    LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                    if (linearLayout4 != null) {
                                                        i = R.id.llNoLocation;
                                                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                        if (constraintLayout != null) {
                                                            i = R.id.mapView;
                                                            MapView mapView = (MapView) ViewBindings.findChildViewById(rootView, i);
                                                            if (mapView != null && (viewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.toolbar_layout))) != null) {
                                                                ActionBarBinding actionBarBindingBind = ActionBarBinding.bind(viewFindChildViewById);
                                                                i = R.id.tvAddress;
                                                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView != null) {
                                                                    i = R.id.tv_address;
                                                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textView2 != null) {
                                                                        i = R.id.tv_arrival_title;
                                                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (textView3 != null) {
                                                                            i = R.id.tv_arrival_value;
                                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                            if (textView4 != null) {
                                                                                i = R.id.tvCallSender;
                                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                if (textView5 != null) {
                                                                                    i = R.id.tv_distance_title;
                                                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (textView6 != null) {
                                                                                        i = R.id.tv_distance_value;
                                                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                        if (textView7 != null) {
                                                                                            i = R.id.tv_divider;
                                                                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                            if (textView8 != null) {
                                                                                                i = R.id.tv_email;
                                                                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                if (textView9 != null) {
                                                                                                    i = R.id.tv_fall_signal_time;
                                                                                                    TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                    if (textView10 != null) {
                                                                                                        i = R.id.tvLatLong;
                                                                                                        TextView textView11 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                        if (textView11 != null) {
                                                                                                            i = R.id.tv_name;
                                                                                                            TextView textView12 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                            if (textView12 != null) {
                                                                                                                i = R.id.tv_phone_number;
                                                                                                                TextView textView13 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                if (textView13 != null) {
                                                                                                                    i = R.id.tv_relationship;
                                                                                                                    TextView textView14 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                    if (textView14 != null) {
                                                                                                                        i = R.id.tvSignalTitle;
                                                                                                                        TextView textView15 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                        if (textView15 != null) {
                                                                                                                            i = R.id.tvTitle;
                                                                                                                            TextView textView16 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                            if (textView16 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.vLocationDivider))) != null) {
                                                                                                                                return new FragmentSosReceivedEventBinding((LinearLayout) rootView, materialButton, materialButton2, frameLayout, imageView, imageButton, imageButton2, imageView2, linearLayout, relativeLayout, linearLayout2, linearLayout3, linearLayout4, constraintLayout, mapView, actionBarBindingBind, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15, textView16, viewFindChildViewById2);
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

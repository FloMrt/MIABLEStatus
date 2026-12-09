package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentVehicleDetailBinding implements ViewBinding {
    private final NestedScrollView rootView;
    public final View vehicleDetailBoxSeparator;
    public final MaterialButton vehicleDetailDeleteButton;
    public final ViewUserProfileTextFieldBinding vehicleDetailFieldEngine;
    public final ViewUserProfileTextFieldBinding vehicleDetailFieldLastServiceCheckDate;
    public final ViewUserProfileTextFieldBinding vehicleDetailFieldModel;
    public final ViewUserProfileTextFieldBinding vehicleDetailFieldName;
    public final ViewUserProfileTextFieldBinding vehicleDetailFieldTotalMileage;
    public final ViewUserProfileTextFieldBinding vehicleDetailFieldVin;
    public final ViewUserProfileTextFieldBinding vehicleDetailFieldYear;
    public final TextView vehicleDetailGoToService;
    public final TextView vehicleDetailKmToNextService;
    public final TextView vehicleDetailKmToNextServiceLabel;
    public final ImageView vehicleDetailPhoto;
    public final ImageView vehicleDetailPhotoPlaceholder;
    public final MaterialButton vehicleDetailPhotoUpdateButton;
    public final MaterialButton vehicleDetailSaveButton;
    public final LinearLayout vehicleDetailServiceBoxLayout;
    public final TextView vehicleDetailVehicleModelName;

    private FragmentVehicleDetailBinding(NestedScrollView rootView, View vehicleDetailBoxSeparator, MaterialButton vehicleDetailDeleteButton, ViewUserProfileTextFieldBinding vehicleDetailFieldEngine, ViewUserProfileTextFieldBinding vehicleDetailFieldLastServiceCheckDate, ViewUserProfileTextFieldBinding vehicleDetailFieldModel, ViewUserProfileTextFieldBinding vehicleDetailFieldName, ViewUserProfileTextFieldBinding vehicleDetailFieldTotalMileage, ViewUserProfileTextFieldBinding vehicleDetailFieldVin, ViewUserProfileTextFieldBinding vehicleDetailFieldYear, TextView vehicleDetailGoToService, TextView vehicleDetailKmToNextService, TextView vehicleDetailKmToNextServiceLabel, ImageView vehicleDetailPhoto, ImageView vehicleDetailPhotoPlaceholder, MaterialButton vehicleDetailPhotoUpdateButton, MaterialButton vehicleDetailSaveButton, LinearLayout vehicleDetailServiceBoxLayout, TextView vehicleDetailVehicleModelName) {
        this.rootView = rootView;
        this.vehicleDetailBoxSeparator = vehicleDetailBoxSeparator;
        this.vehicleDetailDeleteButton = vehicleDetailDeleteButton;
        this.vehicleDetailFieldEngine = vehicleDetailFieldEngine;
        this.vehicleDetailFieldLastServiceCheckDate = vehicleDetailFieldLastServiceCheckDate;
        this.vehicleDetailFieldModel = vehicleDetailFieldModel;
        this.vehicleDetailFieldName = vehicleDetailFieldName;
        this.vehicleDetailFieldTotalMileage = vehicleDetailFieldTotalMileage;
        this.vehicleDetailFieldVin = vehicleDetailFieldVin;
        this.vehicleDetailFieldYear = vehicleDetailFieldYear;
        this.vehicleDetailGoToService = vehicleDetailGoToService;
        this.vehicleDetailKmToNextService = vehicleDetailKmToNextService;
        this.vehicleDetailKmToNextServiceLabel = vehicleDetailKmToNextServiceLabel;
        this.vehicleDetailPhoto = vehicleDetailPhoto;
        this.vehicleDetailPhotoPlaceholder = vehicleDetailPhotoPlaceholder;
        this.vehicleDetailPhotoUpdateButton = vehicleDetailPhotoUpdateButton;
        this.vehicleDetailSaveButton = vehicleDetailSaveButton;
        this.vehicleDetailServiceBoxLayout = vehicleDetailServiceBoxLayout;
        this.vehicleDetailVehicleModelName = vehicleDetailVehicleModelName;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentVehicleDetailBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentVehicleDetailBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_vehicle_detail, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentVehicleDetailBinding bind(View rootView) {
        View viewFindChildViewById;
        int i = R.id.vehicleDetailBoxSeparator;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(rootView, i);
        if (viewFindChildViewById2 != null) {
            i = R.id.vehicle_detail_delete_button;
            MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
            if (materialButton != null && (viewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.vehicle_detail_field_engine))) != null) {
                ViewUserProfileTextFieldBinding viewUserProfileTextFieldBindingBind = ViewUserProfileTextFieldBinding.bind(viewFindChildViewById);
                i = R.id.vehicle_detail_field_last_service_check_date;
                View viewFindChildViewById3 = ViewBindings.findChildViewById(rootView, i);
                if (viewFindChildViewById3 != null) {
                    ViewUserProfileTextFieldBinding viewUserProfileTextFieldBindingBind2 = ViewUserProfileTextFieldBinding.bind(viewFindChildViewById3);
                    i = R.id.vehicle_detail_field_model;
                    View viewFindChildViewById4 = ViewBindings.findChildViewById(rootView, i);
                    if (viewFindChildViewById4 != null) {
                        ViewUserProfileTextFieldBinding viewUserProfileTextFieldBindingBind3 = ViewUserProfileTextFieldBinding.bind(viewFindChildViewById4);
                        i = R.id.vehicle_detail_field_name;
                        View viewFindChildViewById5 = ViewBindings.findChildViewById(rootView, i);
                        if (viewFindChildViewById5 != null) {
                            ViewUserProfileTextFieldBinding viewUserProfileTextFieldBindingBind4 = ViewUserProfileTextFieldBinding.bind(viewFindChildViewById5);
                            i = R.id.vehicle_detail_field_total_mileage;
                            View viewFindChildViewById6 = ViewBindings.findChildViewById(rootView, i);
                            if (viewFindChildViewById6 != null) {
                                ViewUserProfileTextFieldBinding viewUserProfileTextFieldBindingBind5 = ViewUserProfileTextFieldBinding.bind(viewFindChildViewById6);
                                i = R.id.vehicle_detail_field_vin;
                                View viewFindChildViewById7 = ViewBindings.findChildViewById(rootView, i);
                                if (viewFindChildViewById7 != null) {
                                    ViewUserProfileTextFieldBinding viewUserProfileTextFieldBindingBind6 = ViewUserProfileTextFieldBinding.bind(viewFindChildViewById7);
                                    i = R.id.vehicle_detail_field_year;
                                    View viewFindChildViewById8 = ViewBindings.findChildViewById(rootView, i);
                                    if (viewFindChildViewById8 != null) {
                                        ViewUserProfileTextFieldBinding viewUserProfileTextFieldBindingBind7 = ViewUserProfileTextFieldBinding.bind(viewFindChildViewById8);
                                        i = R.id.vehicleDetailGoToService;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView != null) {
                                            i = R.id.vehicleDetailKmToNextService;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView2 != null) {
                                                i = R.id.vehicleDetailKmToNextServiceLabel;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView3 != null) {
                                                    i = R.id.vehicle_detail_photo;
                                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                    if (imageView != null) {
                                                        i = R.id.vehicle_detail_photo_placeholder;
                                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                        if (imageView2 != null) {
                                                            i = R.id.vehicle_detail_photo_update_button;
                                                            MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                                                            if (materialButton2 != null) {
                                                                i = R.id.vehicle_detail_save_button;
                                                                MaterialButton materialButton3 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                                                                if (materialButton3 != null) {
                                                                    i = R.id.vehicleDetailServiceBoxLayout;
                                                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                                    if (linearLayout != null) {
                                                                        i = R.id.vehicle_detail_vehicle_model_name;
                                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (textView4 != null) {
                                                                            return new FragmentVehicleDetailBinding((NestedScrollView) rootView, viewFindChildViewById2, materialButton, viewUserProfileTextFieldBindingBind, viewUserProfileTextFieldBindingBind2, viewUserProfileTextFieldBindingBind3, viewUserProfileTextFieldBindingBind4, viewUserProfileTextFieldBindingBind5, viewUserProfileTextFieldBindingBind6, viewUserProfileTextFieldBindingBind7, textView, textView2, textView3, imageView, imageView2, materialButton2, materialButton3, linearLayout, textView4);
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

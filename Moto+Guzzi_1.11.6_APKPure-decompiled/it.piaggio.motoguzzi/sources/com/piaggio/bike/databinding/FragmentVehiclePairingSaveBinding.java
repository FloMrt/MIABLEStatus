package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentVehiclePairingSaveBinding implements ViewBinding {
    private final CoordinatorLayout rootView;
    public final MaterialButton vehiclePairingSaveButtonSave;
    public final TextInputEditText vehiclePairingSaveEngineSizeField;
    public final TextInputLayout vehiclePairingSaveEngineSizeFieldLayout;
    public final TextView vehiclePairingSaveFormHeader;
    public final TextInputEditText vehiclePairingSaveLastServiceCheckField;
    public final TextInputLayout vehiclePairingSaveLastServiceCheckFieldLayout;
    public final TextView vehiclePairingSaveModelLabel;
    public final TextView vehiclePairingSaveModelValue;
    public final FormSwitchBinding vehiclePairingSaveNavigatorTermsSwitch;
    public final ImageView vehiclePairingSaveVehicleAddPhotoIcon;
    public final TextView vehiclePairingSaveVehicleAddPhotoLabel;
    public final ImageView vehiclePairingSaveVehicleImage;
    public final RelativeLayout vehiclePairingSaveVehicleImageHeader;
    public final TextInputEditText vehiclePairingSaveVehicleNameField;
    public final TextInputLayout vehiclePairingSaveVehicleNameFieldLayout;
    public final TextInputEditText vehiclePairingSaveVinField;
    public final TextInputLayout vehiclePairingSaveVinFieldLayout;

    private FragmentVehiclePairingSaveBinding(CoordinatorLayout rootView, MaterialButton vehiclePairingSaveButtonSave, TextInputEditText vehiclePairingSaveEngineSizeField, TextInputLayout vehiclePairingSaveEngineSizeFieldLayout, TextView vehiclePairingSaveFormHeader, TextInputEditText vehiclePairingSaveLastServiceCheckField, TextInputLayout vehiclePairingSaveLastServiceCheckFieldLayout, TextView vehiclePairingSaveModelLabel, TextView vehiclePairingSaveModelValue, FormSwitchBinding vehiclePairingSaveNavigatorTermsSwitch, ImageView vehiclePairingSaveVehicleAddPhotoIcon, TextView vehiclePairingSaveVehicleAddPhotoLabel, ImageView vehiclePairingSaveVehicleImage, RelativeLayout vehiclePairingSaveVehicleImageHeader, TextInputEditText vehiclePairingSaveVehicleNameField, TextInputLayout vehiclePairingSaveVehicleNameFieldLayout, TextInputEditText vehiclePairingSaveVinField, TextInputLayout vehiclePairingSaveVinFieldLayout) {
        this.rootView = rootView;
        this.vehiclePairingSaveButtonSave = vehiclePairingSaveButtonSave;
        this.vehiclePairingSaveEngineSizeField = vehiclePairingSaveEngineSizeField;
        this.vehiclePairingSaveEngineSizeFieldLayout = vehiclePairingSaveEngineSizeFieldLayout;
        this.vehiclePairingSaveFormHeader = vehiclePairingSaveFormHeader;
        this.vehiclePairingSaveLastServiceCheckField = vehiclePairingSaveLastServiceCheckField;
        this.vehiclePairingSaveLastServiceCheckFieldLayout = vehiclePairingSaveLastServiceCheckFieldLayout;
        this.vehiclePairingSaveModelLabel = vehiclePairingSaveModelLabel;
        this.vehiclePairingSaveModelValue = vehiclePairingSaveModelValue;
        this.vehiclePairingSaveNavigatorTermsSwitch = vehiclePairingSaveNavigatorTermsSwitch;
        this.vehiclePairingSaveVehicleAddPhotoIcon = vehiclePairingSaveVehicleAddPhotoIcon;
        this.vehiclePairingSaveVehicleAddPhotoLabel = vehiclePairingSaveVehicleAddPhotoLabel;
        this.vehiclePairingSaveVehicleImage = vehiclePairingSaveVehicleImage;
        this.vehiclePairingSaveVehicleImageHeader = vehiclePairingSaveVehicleImageHeader;
        this.vehiclePairingSaveVehicleNameField = vehiclePairingSaveVehicleNameField;
        this.vehiclePairingSaveVehicleNameFieldLayout = vehiclePairingSaveVehicleNameFieldLayout;
        this.vehiclePairingSaveVinField = vehiclePairingSaveVinField;
        this.vehiclePairingSaveVinFieldLayout = vehiclePairingSaveVinFieldLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CoordinatorLayout getRoot() {
        return this.rootView;
    }

    public static FragmentVehiclePairingSaveBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentVehiclePairingSaveBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_vehicle_pairing_save, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentVehiclePairingSaveBinding bind(View rootView) {
        View viewFindChildViewById;
        int i = R.id.vehicle_pairing_save_button_save;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
        if (materialButton != null) {
            i = R.id.vehicle_pairing_save_engine_size_field;
            TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
            if (textInputEditText != null) {
                i = R.id.vehicle_pairing_save_engine_size_field_layout;
                TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                if (textInputLayout != null) {
                    i = R.id.vehicle_pairing_save_form_header;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.vehicle_pairing_save_last_service_check_field;
                        TextInputEditText textInputEditText2 = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
                        if (textInputEditText2 != null) {
                            i = R.id.vehicle_pairing_save_last_service_check_field_layout;
                            TextInputLayout textInputLayout2 = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                            if (textInputLayout2 != null) {
                                i = R.id.vehicle_pairing_save_model_label;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView2 != null) {
                                    i = R.id.vehicle_pairing_save_model_value;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView3 != null && (viewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.vehicle_pairing_save_navigator_terms_switch))) != null) {
                                        FormSwitchBinding formSwitchBindingBind = FormSwitchBinding.bind(viewFindChildViewById);
                                        i = R.id.vehicle_pairing_save_vehicle_add_photo_icon;
                                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                        if (imageView != null) {
                                            i = R.id.vehicle_pairing_save_vehicle_add_photo_label;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView4 != null) {
                                                i = R.id.vehicle_pairing_save_vehicle_image;
                                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                if (imageView2 != null) {
                                                    i = R.id.vehicle_pairing_save_vehicle_image_header;
                                                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
                                                    if (relativeLayout != null) {
                                                        i = R.id.vehicle_pairing_save_vehicle_name_field;
                                                        TextInputEditText textInputEditText3 = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
                                                        if (textInputEditText3 != null) {
                                                            i = R.id.vehicle_pairing_save_vehicle_name_field_layout;
                                                            TextInputLayout textInputLayout3 = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                                                            if (textInputLayout3 != null) {
                                                                i = R.id.vehicle_pairing_save_vin_field;
                                                                TextInputEditText textInputEditText4 = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
                                                                if (textInputEditText4 != null) {
                                                                    i = R.id.vehicle_pairing_save_vin_field_layout;
                                                                    TextInputLayout textInputLayout4 = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textInputLayout4 != null) {
                                                                        return new FragmentVehiclePairingSaveBinding((CoordinatorLayout) rootView, materialButton, textInputEditText, textInputLayout, textView, textInputEditText2, textInputLayout2, textView2, textView3, formSwitchBindingBind, imageView, textView4, imageView2, relativeLayout, textInputEditText3, textInputLayout3, textInputEditText4, textInputLayout4);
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

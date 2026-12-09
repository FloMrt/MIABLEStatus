package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentVehicleAddNameBinding implements ViewBinding {
    private final ConstraintLayout rootView;
    public final MaterialButton vehiclePairingAddNameButtonSave;
    public final TextInputEditText vehiclePairingAddNameNameField;
    public final TextInputLayout vehiclePairingAddNameNameLayout;
    public final TextView vehiclePairingAddNameTitle;

    private FragmentVehicleAddNameBinding(ConstraintLayout rootView, MaterialButton vehiclePairingAddNameButtonSave, TextInputEditText vehiclePairingAddNameNameField, TextInputLayout vehiclePairingAddNameNameLayout, TextView vehiclePairingAddNameTitle) {
        this.rootView = rootView;
        this.vehiclePairingAddNameButtonSave = vehiclePairingAddNameButtonSave;
        this.vehiclePairingAddNameNameField = vehiclePairingAddNameNameField;
        this.vehiclePairingAddNameNameLayout = vehiclePairingAddNameNameLayout;
        this.vehiclePairingAddNameTitle = vehiclePairingAddNameTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentVehicleAddNameBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentVehicleAddNameBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_vehicle_add_name, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentVehicleAddNameBinding bind(View rootView) {
        int i = R.id.vehicle_pairing_add_name_button_save;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
        if (materialButton != null) {
            i = R.id.vehicle_pairing_add_name_name_field;
            TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
            if (textInputEditText != null) {
                i = R.id.vehicle_pairing_add_name_name_layout;
                TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                if (textInputLayout != null) {
                    i = R.id.vehicle_pairing_add_name_title;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null) {
                        return new FragmentVehicleAddNameBinding((ConstraintLayout) rootView, materialButton, textInputEditText, textInputLayout, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

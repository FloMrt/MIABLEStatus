package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentReminderDetailBinding implements ViewBinding {
    public final TextInputEditText reminderDetailDatetimeField;
    public final TextInputLayout reminderDetailDatetimeFieldLayout;
    public final FormSwitchBinding reminderDetailDoneSwitch;
    public final TextInputEditText reminderDetailNameField;
    public final TextInputLayout reminderDetailNameFieldLayout;
    public final TextInputEditText reminderDetailNotesField;
    public final TextInputLayout reminderDetailNotesFieldLayout;
    public final MaterialButton reminderDetailSaveButton;
    public final NestedScrollView reminderDetailScrollView;
    public final RecyclerView reminderDetailTypeRecyclerView;
    public final TextInputEditText reminderDetailVehicleField;
    public final TextInputLayout reminderDetailVehicleFieldLayout;
    private final RelativeLayout rootView;
    public final TextView vehicleDetailVehicleName;

    private FragmentReminderDetailBinding(RelativeLayout rootView, TextInputEditText reminderDetailDatetimeField, TextInputLayout reminderDetailDatetimeFieldLayout, FormSwitchBinding reminderDetailDoneSwitch, TextInputEditText reminderDetailNameField, TextInputLayout reminderDetailNameFieldLayout, TextInputEditText reminderDetailNotesField, TextInputLayout reminderDetailNotesFieldLayout, MaterialButton reminderDetailSaveButton, NestedScrollView reminderDetailScrollView, RecyclerView reminderDetailTypeRecyclerView, TextInputEditText reminderDetailVehicleField, TextInputLayout reminderDetailVehicleFieldLayout, TextView vehicleDetailVehicleName) {
        this.rootView = rootView;
        this.reminderDetailDatetimeField = reminderDetailDatetimeField;
        this.reminderDetailDatetimeFieldLayout = reminderDetailDatetimeFieldLayout;
        this.reminderDetailDoneSwitch = reminderDetailDoneSwitch;
        this.reminderDetailNameField = reminderDetailNameField;
        this.reminderDetailNameFieldLayout = reminderDetailNameFieldLayout;
        this.reminderDetailNotesField = reminderDetailNotesField;
        this.reminderDetailNotesFieldLayout = reminderDetailNotesFieldLayout;
        this.reminderDetailSaveButton = reminderDetailSaveButton;
        this.reminderDetailScrollView = reminderDetailScrollView;
        this.reminderDetailTypeRecyclerView = reminderDetailTypeRecyclerView;
        this.reminderDetailVehicleField = reminderDetailVehicleField;
        this.reminderDetailVehicleFieldLayout = reminderDetailVehicleFieldLayout;
        this.vehicleDetailVehicleName = vehicleDetailVehicleName;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static FragmentReminderDetailBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentReminderDetailBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_reminder_detail, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentReminderDetailBinding bind(View rootView) {
        View viewFindChildViewById;
        int i = R.id.reminderDetailDatetimeField;
        TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
        if (textInputEditText != null) {
            i = R.id.reminderDetailDatetimeFieldLayout;
            TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
            if (textInputLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.reminderDetailDoneSwitch))) != null) {
                FormSwitchBinding formSwitchBindingBind = FormSwitchBinding.bind(viewFindChildViewById);
                i = R.id.reminderDetailNameField;
                TextInputEditText textInputEditText2 = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
                if (textInputEditText2 != null) {
                    i = R.id.reminderDetailNameFieldLayout;
                    TextInputLayout textInputLayout2 = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                    if (textInputLayout2 != null) {
                        i = R.id.reminderDetailNotesField;
                        TextInputEditText textInputEditText3 = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
                        if (textInputEditText3 != null) {
                            i = R.id.reminderDetailNotesFieldLayout;
                            TextInputLayout textInputLayout3 = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                            if (textInputLayout3 != null) {
                                i = R.id.reminderDetailSaveButton;
                                MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                                if (materialButton != null) {
                                    i = R.id.reminderDetailScrollView;
                                    NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(rootView, i);
                                    if (nestedScrollView != null) {
                                        i = R.id.reminderDetailTypeRecyclerView;
                                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                        if (recyclerView != null) {
                                            i = R.id.reminderDetailVehicleField;
                                            TextInputEditText textInputEditText4 = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
                                            if (textInputEditText4 != null) {
                                                i = R.id.reminderDetailVehicleFieldLayout;
                                                TextInputLayout textInputLayout4 = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                                                if (textInputLayout4 != null) {
                                                    i = R.id.vehicle_detail_vehicle_name;
                                                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView != null) {
                                                        return new FragmentReminderDetailBinding((RelativeLayout) rootView, textInputEditText, textInputLayout, formSwitchBindingBind, textInputEditText2, textInputLayout2, textInputEditText3, textInputLayout3, materialButton, nestedScrollView, recyclerView, textInputEditText4, textInputLayout4, textView);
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

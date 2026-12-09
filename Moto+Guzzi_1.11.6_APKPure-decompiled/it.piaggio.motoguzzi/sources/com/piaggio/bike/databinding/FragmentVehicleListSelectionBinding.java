package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentVehicleListSelectionBinding implements ViewBinding {
    public final RecyclerView recyclerView;
    private final ConstraintLayout rootView;
    public final MaterialButton vehiclePairingSaveButtonSave;
    public final TextView vehiclePairingSaveTitle;
    public final TextView vehiclePairingVehicleNotInList;

    private FragmentVehicleListSelectionBinding(ConstraintLayout rootView, RecyclerView recyclerView, MaterialButton vehiclePairingSaveButtonSave, TextView vehiclePairingSaveTitle, TextView vehiclePairingVehicleNotInList) {
        this.rootView = rootView;
        this.recyclerView = recyclerView;
        this.vehiclePairingSaveButtonSave = vehiclePairingSaveButtonSave;
        this.vehiclePairingSaveTitle = vehiclePairingSaveTitle;
        this.vehiclePairingVehicleNotInList = vehiclePairingVehicleNotInList;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentVehicleListSelectionBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentVehicleListSelectionBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_vehicle_list_selection, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentVehicleListSelectionBinding bind(View rootView) {
        int i = R.id.recyclerView;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
        if (recyclerView != null) {
            i = R.id.vehicle_pairing_save_button_save;
            MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
            if (materialButton != null) {
                i = R.id.vehicle_pairing_save_title;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.vehicle_pairing_vehicle_not_in_list;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        return new FragmentVehicleListSelectionBinding((ConstraintLayout) rootView, recyclerView, materialButton, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

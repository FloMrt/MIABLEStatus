package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentVehiclePairingSelectionBinding implements ViewBinding {
    public final ImageButton imbClose;
    public final RecyclerView recyclerView;
    private final ConstraintLayout rootView;
    public final MaterialButton vehiclePairingSaveButtonSave;
    public final TextView vehiclePairingSaveTitle;
    public final ImageView vehiclePairingSelectionHeader;

    private FragmentVehiclePairingSelectionBinding(ConstraintLayout rootView, ImageButton imbClose, RecyclerView recyclerView, MaterialButton vehiclePairingSaveButtonSave, TextView vehiclePairingSaveTitle, ImageView vehiclePairingSelectionHeader) {
        this.rootView = rootView;
        this.imbClose = imbClose;
        this.recyclerView = recyclerView;
        this.vehiclePairingSaveButtonSave = vehiclePairingSaveButtonSave;
        this.vehiclePairingSaveTitle = vehiclePairingSaveTitle;
        this.vehiclePairingSelectionHeader = vehiclePairingSelectionHeader;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentVehiclePairingSelectionBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentVehiclePairingSelectionBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_vehicle_pairing_selection, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentVehiclePairingSelectionBinding bind(View rootView) {
        int i = R.id.imb_close;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, i);
        if (imageButton != null) {
            i = R.id.recyclerView;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
            if (recyclerView != null) {
                i = R.id.vehicle_pairing_save_button_save;
                MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                if (materialButton != null) {
                    i = R.id.vehicle_pairing_save_title;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.vehicle_pairing_selection_header;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                        if (imageView != null) {
                            return new FragmentVehiclePairingSelectionBinding((ConstraintLayout) rootView, imageButton, recyclerView, materialButton, textView, imageView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

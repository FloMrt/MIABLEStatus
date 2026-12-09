package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentServiceDetailBottomsheetSaveBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final TextInputEditText serviceDetailSaveBottomSheetDateField;
    public final TextInputLayout serviceDetailSaveBottomSheetDateFieldLayout;
    public final TextInputEditText serviceDetailSaveBottomSheetKmField;
    public final TextInputLayout serviceDetailSaveBottomSheetKmFieldLayout;
    public final MaterialButton serviceDetailSaveBottomSheetSaveButton;
    public final TextInputEditText serviceDetailSaveBottomSheetServiceField;
    public final TextInputLayout serviceDetailSaveBottomSheetServiceFieldLayout;

    private FragmentServiceDetailBottomsheetSaveBinding(LinearLayout rootView, TextInputEditText serviceDetailSaveBottomSheetDateField, TextInputLayout serviceDetailSaveBottomSheetDateFieldLayout, TextInputEditText serviceDetailSaveBottomSheetKmField, TextInputLayout serviceDetailSaveBottomSheetKmFieldLayout, MaterialButton serviceDetailSaveBottomSheetSaveButton, TextInputEditText serviceDetailSaveBottomSheetServiceField, TextInputLayout serviceDetailSaveBottomSheetServiceFieldLayout) {
        this.rootView = rootView;
        this.serviceDetailSaveBottomSheetDateField = serviceDetailSaveBottomSheetDateField;
        this.serviceDetailSaveBottomSheetDateFieldLayout = serviceDetailSaveBottomSheetDateFieldLayout;
        this.serviceDetailSaveBottomSheetKmField = serviceDetailSaveBottomSheetKmField;
        this.serviceDetailSaveBottomSheetKmFieldLayout = serviceDetailSaveBottomSheetKmFieldLayout;
        this.serviceDetailSaveBottomSheetSaveButton = serviceDetailSaveBottomSheetSaveButton;
        this.serviceDetailSaveBottomSheetServiceField = serviceDetailSaveBottomSheetServiceField;
        this.serviceDetailSaveBottomSheetServiceFieldLayout = serviceDetailSaveBottomSheetServiceFieldLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentServiceDetailBottomsheetSaveBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentServiceDetailBottomsheetSaveBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_service_detail_bottomsheet_save, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentServiceDetailBottomsheetSaveBinding bind(View rootView) {
        int i = R.id.serviceDetailSaveBottomSheetDateField;
        TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
        if (textInputEditText != null) {
            i = R.id.serviceDetailSaveBottomSheetDateFieldLayout;
            TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
            if (textInputLayout != null) {
                i = R.id.serviceDetailSaveBottomSheetKmField;
                TextInputEditText textInputEditText2 = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
                if (textInputEditText2 != null) {
                    i = R.id.serviceDetailSaveBottomSheetKmFieldLayout;
                    TextInputLayout textInputLayout2 = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                    if (textInputLayout2 != null) {
                        i = R.id.serviceDetailSaveBottomSheetSaveButton;
                        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                        if (materialButton != null) {
                            i = R.id.serviceDetailSaveBottomSheetServiceField;
                            TextInputEditText textInputEditText3 = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
                            if (textInputEditText3 != null) {
                                i = R.id.serviceDetailSaveBottomSheetServiceFieldLayout;
                                TextInputLayout textInputLayout3 = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                                if (textInputLayout3 != null) {
                                    return new FragmentServiceDetailBottomsheetSaveBinding((LinearLayout) rootView, textInputEditText, textInputLayout, textInputEditText2, textInputLayout2, materialButton, textInputEditText3, textInputLayout3);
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

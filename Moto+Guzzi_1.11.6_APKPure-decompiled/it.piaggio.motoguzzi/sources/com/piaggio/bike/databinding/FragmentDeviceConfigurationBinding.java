package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentDeviceConfigurationBinding implements ViewBinding {
    public final RadioGroup deviceConfigRadioGroup;
    public final TextView deviceConfigTitle;
    public final TextView deviceConfigType;
    public final MaterialButton deviceConfigUnpairButton;
    public final RadioButton option1;
    public final RadioButton option2;
    public final RadioButton option3;
    public final RadioButton option4;
    private final ConstraintLayout rootView;

    private FragmentDeviceConfigurationBinding(ConstraintLayout rootView, RadioGroup deviceConfigRadioGroup, TextView deviceConfigTitle, TextView deviceConfigType, MaterialButton deviceConfigUnpairButton, RadioButton option1, RadioButton option2, RadioButton option3, RadioButton option4) {
        this.rootView = rootView;
        this.deviceConfigRadioGroup = deviceConfigRadioGroup;
        this.deviceConfigTitle = deviceConfigTitle;
        this.deviceConfigType = deviceConfigType;
        this.deviceConfigUnpairButton = deviceConfigUnpairButton;
        this.option1 = option1;
        this.option2 = option2;
        this.option3 = option3;
        this.option4 = option4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentDeviceConfigurationBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentDeviceConfigurationBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_device_configuration, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentDeviceConfigurationBinding bind(View rootView) {
        int i = R.id.deviceConfigRadioGroup;
        RadioGroup radioGroup = (RadioGroup) ViewBindings.findChildViewById(rootView, i);
        if (radioGroup != null) {
            i = R.id.deviceConfigTitle;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.deviceConfigType;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.deviceConfigUnpairButton;
                    MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                    if (materialButton != null) {
                        i = R.id.option1;
                        RadioButton radioButton = (RadioButton) ViewBindings.findChildViewById(rootView, i);
                        if (radioButton != null) {
                            i = R.id.option2;
                            RadioButton radioButton2 = (RadioButton) ViewBindings.findChildViewById(rootView, i);
                            if (radioButton2 != null) {
                                i = R.id.option3;
                                RadioButton radioButton3 = (RadioButton) ViewBindings.findChildViewById(rootView, i);
                                if (radioButton3 != null) {
                                    i = R.id.option4;
                                    RadioButton radioButton4 = (RadioButton) ViewBindings.findChildViewById(rootView, i);
                                    if (radioButton4 != null) {
                                        return new FragmentDeviceConfigurationBinding((ConstraintLayout) rootView, radioGroup, textView, textView2, materialButton, radioButton, radioButton2, radioButton3, radioButton4);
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

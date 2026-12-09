package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentSignUpBinding implements ViewBinding {
    private final NestedScrollView rootView;
    public final TextInputEditText signUpCountryField;
    public final TextInputLayout signUpCountryFieldLayout;
    public final TextInputEditText signUpEmailConfirmField;
    public final TextInputLayout signUpEmailConfirmFieldLayout;
    public final TextInputEditText signUpEmailField;
    public final TextInputLayout signUpEmailFieldLayout;
    public final TextInputEditText signUpNameField;
    public final TextInputLayout signUpNameFieldLayout;
    public final MaterialButton signUpNextButton;
    public final TextInputEditText signUpPasswordField;
    public final TextInputLayout signUpPasswordFieldLayout;
    public final FormSwitchBinding signUpPersonalDataSwitch;
    public final TextInputEditText signUpPhoneField;
    public final TextInputLayout signUpPhoneFieldLayout;
    public final FormSwitchBinding signUpPrivacyPolicySwitch;
    public final FormSwitchBinding signUpProfilingSwitch;
    public final TextInputEditText signUpSurnameField;
    public final TextInputLayout signUpSurnameFieldLayout;
    public final FormSwitchBinding signUpTermsConditionsSwitch;
    public final TextView signUpWithDataDescription;
    public final MaterialButton signUpWithFacebookButton;
    public final TextInputEditText signUpZipcodeField;
    public final TextInputLayout signUpZipcodeFieldLayout;

    private FragmentSignUpBinding(NestedScrollView rootView, TextInputEditText signUpCountryField, TextInputLayout signUpCountryFieldLayout, TextInputEditText signUpEmailConfirmField, TextInputLayout signUpEmailConfirmFieldLayout, TextInputEditText signUpEmailField, TextInputLayout signUpEmailFieldLayout, TextInputEditText signUpNameField, TextInputLayout signUpNameFieldLayout, MaterialButton signUpNextButton, TextInputEditText signUpPasswordField, TextInputLayout signUpPasswordFieldLayout, FormSwitchBinding signUpPersonalDataSwitch, TextInputEditText signUpPhoneField, TextInputLayout signUpPhoneFieldLayout, FormSwitchBinding signUpPrivacyPolicySwitch, FormSwitchBinding signUpProfilingSwitch, TextInputEditText signUpSurnameField, TextInputLayout signUpSurnameFieldLayout, FormSwitchBinding signUpTermsConditionsSwitch, TextView signUpWithDataDescription, MaterialButton signUpWithFacebookButton, TextInputEditText signUpZipcodeField, TextInputLayout signUpZipcodeFieldLayout) {
        this.rootView = rootView;
        this.signUpCountryField = signUpCountryField;
        this.signUpCountryFieldLayout = signUpCountryFieldLayout;
        this.signUpEmailConfirmField = signUpEmailConfirmField;
        this.signUpEmailConfirmFieldLayout = signUpEmailConfirmFieldLayout;
        this.signUpEmailField = signUpEmailField;
        this.signUpEmailFieldLayout = signUpEmailFieldLayout;
        this.signUpNameField = signUpNameField;
        this.signUpNameFieldLayout = signUpNameFieldLayout;
        this.signUpNextButton = signUpNextButton;
        this.signUpPasswordField = signUpPasswordField;
        this.signUpPasswordFieldLayout = signUpPasswordFieldLayout;
        this.signUpPersonalDataSwitch = signUpPersonalDataSwitch;
        this.signUpPhoneField = signUpPhoneField;
        this.signUpPhoneFieldLayout = signUpPhoneFieldLayout;
        this.signUpPrivacyPolicySwitch = signUpPrivacyPolicySwitch;
        this.signUpProfilingSwitch = signUpProfilingSwitch;
        this.signUpSurnameField = signUpSurnameField;
        this.signUpSurnameFieldLayout = signUpSurnameFieldLayout;
        this.signUpTermsConditionsSwitch = signUpTermsConditionsSwitch;
        this.signUpWithDataDescription = signUpWithDataDescription;
        this.signUpWithFacebookButton = signUpWithFacebookButton;
        this.signUpZipcodeField = signUpZipcodeField;
        this.signUpZipcodeFieldLayout = signUpZipcodeFieldLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentSignUpBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentSignUpBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_sign_up, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentSignUpBinding bind(View rootView) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        int i = R.id.sign_up_country_field;
        TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
        if (textInputEditText != null) {
            i = R.id.sign_up_country_field_layout;
            TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
            if (textInputLayout != null) {
                i = R.id.sign_up_email_confirm_field;
                TextInputEditText textInputEditText2 = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
                if (textInputEditText2 != null) {
                    i = R.id.sign_up_email_confirm_field_layout;
                    TextInputLayout textInputLayout2 = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                    if (textInputLayout2 != null) {
                        i = R.id.sign_up_email_field;
                        TextInputEditText textInputEditText3 = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
                        if (textInputEditText3 != null) {
                            i = R.id.sign_up_email_field_layout;
                            TextInputLayout textInputLayout3 = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                            if (textInputLayout3 != null) {
                                i = R.id.sign_up_name_field;
                                TextInputEditText textInputEditText4 = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
                                if (textInputEditText4 != null) {
                                    i = R.id.sign_up_name_field_layout;
                                    TextInputLayout textInputLayout4 = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                                    if (textInputLayout4 != null) {
                                        i = R.id.sign_up_next_button;
                                        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                                        if (materialButton != null) {
                                            i = R.id.sign_up_password_field;
                                            TextInputEditText textInputEditText5 = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
                                            if (textInputEditText5 != null) {
                                                i = R.id.sign_up_password_field_layout;
                                                TextInputLayout textInputLayout5 = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                                                if (textInputLayout5 != null && (viewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.sign_up_personal_data_switch))) != null) {
                                                    FormSwitchBinding formSwitchBindingBind = FormSwitchBinding.bind(viewFindChildViewById);
                                                    i = R.id.sign_up_phone_field;
                                                    TextInputEditText textInputEditText6 = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
                                                    if (textInputEditText6 != null) {
                                                        i = R.id.sign_up_phone_field_layout;
                                                        TextInputLayout textInputLayout6 = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                                                        if (textInputLayout6 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.sign_up_privacy_policy_switch))) != null) {
                                                            FormSwitchBinding formSwitchBindingBind2 = FormSwitchBinding.bind(viewFindChildViewById2);
                                                            i = R.id.sign_up_profiling_switch;
                                                            View viewFindChildViewById4 = ViewBindings.findChildViewById(rootView, i);
                                                            if (viewFindChildViewById4 != null) {
                                                                FormSwitchBinding formSwitchBindingBind3 = FormSwitchBinding.bind(viewFindChildViewById4);
                                                                i = R.id.sign_up_surname_field;
                                                                TextInputEditText textInputEditText7 = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
                                                                if (textInputEditText7 != null) {
                                                                    i = R.id.sign_up_surname_field_layout;
                                                                    TextInputLayout textInputLayout7 = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textInputLayout7 != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(rootView, (i = R.id.sign_up_terms_conditions_switch))) != null) {
                                                                        FormSwitchBinding formSwitchBindingBind4 = FormSwitchBinding.bind(viewFindChildViewById3);
                                                                        i = R.id.sign_up_with_data_description;
                                                                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (textView != null) {
                                                                            i = R.id.sign_up_with_facebook_button;
                                                                            MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                                                                            if (materialButton2 != null) {
                                                                                i = R.id.sign_up_zipcode_field;
                                                                                TextInputEditText textInputEditText8 = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
                                                                                if (textInputEditText8 != null) {
                                                                                    i = R.id.sign_up_zipcode_field_layout;
                                                                                    TextInputLayout textInputLayout8 = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (textInputLayout8 != null) {
                                                                                        return new FragmentSignUpBinding((NestedScrollView) rootView, textInputEditText, textInputLayout, textInputEditText2, textInputLayout2, textInputEditText3, textInputLayout3, textInputEditText4, textInputLayout4, materialButton, textInputEditText5, textInputLayout5, formSwitchBindingBind, textInputEditText6, textInputLayout6, formSwitchBindingBind2, formSwitchBindingBind3, textInputEditText7, textInputLayout7, formSwitchBindingBind4, textView, materialButton2, textInputEditText8, textInputLayout8);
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

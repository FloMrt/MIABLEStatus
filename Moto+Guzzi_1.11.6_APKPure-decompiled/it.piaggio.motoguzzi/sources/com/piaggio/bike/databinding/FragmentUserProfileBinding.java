package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentUserProfileBinding implements ViewBinding {
    public final ImageButton btnBack;
    public final ViewUserProfileTextFieldBinding fieldBirthday;
    public final ViewUserProfileTextFieldBinding fieldCountry;
    public final ViewUserProfileTextFieldBinding fieldDrivingLicense;
    public final ViewUserProfileTextFieldBinding fieldMail;
    public final FormSwitchBinding fieldMarketingAgreement;
    public final ViewUserProfileTextFieldBinding fieldName;
    public final ViewUserProfileTextFieldBinding fieldNickname;
    public final ViewUserProfileTextFieldBinding fieldPhone;
    public final ViewUserProfileTextFieldBinding fieldSurname;
    public final ViewUserProfileTextFieldBinding fieldZipcode;
    public final ImageView imvProfileTrash;
    private final NestedScrollView rootView;
    public final TextView userProfileAddPhotoLabel;
    public final RelativeLayout userProfileHeader;
    public final TextView userProfileManagePreferences;
    public final ImageView userProfilePhoto;
    public final ImageView userProfilePhotoBackground;
    public final MaterialButton userProfilePhotoUpdateButton;
    public final MaterialButton userProfileSaveButton;
    public final TextView username;

    private FragmentUserProfileBinding(NestedScrollView rootView, ImageButton btnBack, ViewUserProfileTextFieldBinding fieldBirthday, ViewUserProfileTextFieldBinding fieldCountry, ViewUserProfileTextFieldBinding fieldDrivingLicense, ViewUserProfileTextFieldBinding fieldMail, FormSwitchBinding fieldMarketingAgreement, ViewUserProfileTextFieldBinding fieldName, ViewUserProfileTextFieldBinding fieldNickname, ViewUserProfileTextFieldBinding fieldPhone, ViewUserProfileTextFieldBinding fieldSurname, ViewUserProfileTextFieldBinding fieldZipcode, ImageView imvProfileTrash, TextView userProfileAddPhotoLabel, RelativeLayout userProfileHeader, TextView userProfileManagePreferences, ImageView userProfilePhoto, ImageView userProfilePhotoBackground, MaterialButton userProfilePhotoUpdateButton, MaterialButton userProfileSaveButton, TextView username) {
        this.rootView = rootView;
        this.btnBack = btnBack;
        this.fieldBirthday = fieldBirthday;
        this.fieldCountry = fieldCountry;
        this.fieldDrivingLicense = fieldDrivingLicense;
        this.fieldMail = fieldMail;
        this.fieldMarketingAgreement = fieldMarketingAgreement;
        this.fieldName = fieldName;
        this.fieldNickname = fieldNickname;
        this.fieldPhone = fieldPhone;
        this.fieldSurname = fieldSurname;
        this.fieldZipcode = fieldZipcode;
        this.imvProfileTrash = imvProfileTrash;
        this.userProfileAddPhotoLabel = userProfileAddPhotoLabel;
        this.userProfileHeader = userProfileHeader;
        this.userProfileManagePreferences = userProfileManagePreferences;
        this.userProfilePhoto = userProfilePhoto;
        this.userProfilePhotoBackground = userProfilePhotoBackground;
        this.userProfilePhotoUpdateButton = userProfilePhotoUpdateButton;
        this.userProfileSaveButton = userProfileSaveButton;
        this.username = username;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentUserProfileBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentUserProfileBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_user_profile, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentUserProfileBinding bind(View rootView) {
        View viewFindChildViewById;
        int i = R.id.btnBack;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, i);
        if (imageButton != null && (viewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.field_birthday))) != null) {
            ViewUserProfileTextFieldBinding viewUserProfileTextFieldBindingBind = ViewUserProfileTextFieldBinding.bind(viewFindChildViewById);
            i = R.id.field_country;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(rootView, i);
            if (viewFindChildViewById2 != null) {
                ViewUserProfileTextFieldBinding viewUserProfileTextFieldBindingBind2 = ViewUserProfileTextFieldBinding.bind(viewFindChildViewById2);
                i = R.id.field_driving_license;
                View viewFindChildViewById3 = ViewBindings.findChildViewById(rootView, i);
                if (viewFindChildViewById3 != null) {
                    ViewUserProfileTextFieldBinding viewUserProfileTextFieldBindingBind3 = ViewUserProfileTextFieldBinding.bind(viewFindChildViewById3);
                    i = R.id.field_mail;
                    View viewFindChildViewById4 = ViewBindings.findChildViewById(rootView, i);
                    if (viewFindChildViewById4 != null) {
                        ViewUserProfileTextFieldBinding viewUserProfileTextFieldBindingBind4 = ViewUserProfileTextFieldBinding.bind(viewFindChildViewById4);
                        i = R.id.field_marketing_agreement;
                        View viewFindChildViewById5 = ViewBindings.findChildViewById(rootView, i);
                        if (viewFindChildViewById5 != null) {
                            FormSwitchBinding formSwitchBindingBind = FormSwitchBinding.bind(viewFindChildViewById5);
                            i = R.id.field_name;
                            View viewFindChildViewById6 = ViewBindings.findChildViewById(rootView, i);
                            if (viewFindChildViewById6 != null) {
                                ViewUserProfileTextFieldBinding viewUserProfileTextFieldBindingBind5 = ViewUserProfileTextFieldBinding.bind(viewFindChildViewById6);
                                i = R.id.field_nickname;
                                View viewFindChildViewById7 = ViewBindings.findChildViewById(rootView, i);
                                if (viewFindChildViewById7 != null) {
                                    ViewUserProfileTextFieldBinding viewUserProfileTextFieldBindingBind6 = ViewUserProfileTextFieldBinding.bind(viewFindChildViewById7);
                                    i = R.id.field_phone;
                                    View viewFindChildViewById8 = ViewBindings.findChildViewById(rootView, i);
                                    if (viewFindChildViewById8 != null) {
                                        ViewUserProfileTextFieldBinding viewUserProfileTextFieldBindingBind7 = ViewUserProfileTextFieldBinding.bind(viewFindChildViewById8);
                                        i = R.id.field_surname;
                                        View viewFindChildViewById9 = ViewBindings.findChildViewById(rootView, i);
                                        if (viewFindChildViewById9 != null) {
                                            ViewUserProfileTextFieldBinding viewUserProfileTextFieldBindingBind8 = ViewUserProfileTextFieldBinding.bind(viewFindChildViewById9);
                                            i = R.id.field_zipcode;
                                            View viewFindChildViewById10 = ViewBindings.findChildViewById(rootView, i);
                                            if (viewFindChildViewById10 != null) {
                                                ViewUserProfileTextFieldBinding viewUserProfileTextFieldBindingBind9 = ViewUserProfileTextFieldBinding.bind(viewFindChildViewById10);
                                                i = R.id.imv_profile_trash;
                                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                if (imageView != null) {
                                                    i = R.id.user_profile_add_photo_label;
                                                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView != null) {
                                                        i = R.id.user_profile_header;
                                                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
                                                        if (relativeLayout != null) {
                                                            i = R.id.user_profile_manage_preferences;
                                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView2 != null) {
                                                                i = R.id.user_profile_photo;
                                                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                                if (imageView2 != null) {
                                                                    i = R.id.user_profile_photo_background;
                                                                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (imageView3 != null) {
                                                                        i = R.id.user_profile_photo_update_button;
                                                                        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                                                                        if (materialButton != null) {
                                                                            i = R.id.user_profile_save_button;
                                                                            MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                                                                            if (materialButton2 != null) {
                                                                                i = R.id.username;
                                                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                if (textView3 != null) {
                                                                                    return new FragmentUserProfileBinding((NestedScrollView) rootView, imageButton, viewUserProfileTextFieldBindingBind, viewUserProfileTextFieldBindingBind2, viewUserProfileTextFieldBindingBind3, viewUserProfileTextFieldBindingBind4, formSwitchBindingBind, viewUserProfileTextFieldBindingBind5, viewUserProfileTextFieldBindingBind6, viewUserProfileTextFieldBindingBind7, viewUserProfileTextFieldBindingBind8, viewUserProfileTextFieldBindingBind9, imageView, textView, relativeLayout, textView2, imageView2, imageView3, materialButton, materialButton2, textView3);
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

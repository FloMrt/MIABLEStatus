package com.piaggio.bike.ui.authentication.fragment;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CompoundButton;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.appdoit.utils.form.FormValidator;
import com.appdoit.utils.form.RegexKt;
import com.appdoit.utils.form.ValidationRuleCompare;
import com.appdoit.utils.form.ValidationRuleGroup;
import com.appdoit.utils.form.ValidationRuleNotEmpty;
import com.appdoit.utils.form.ValidationRuleRegex;
import com.appdoit.utils.view.UtilsKt;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.gigya.android.sdk.account.models.Phone;
import com.gigya.android.sdk.account.models.Profile;
import com.gigya.android.sdk.interruption.IPendingRegistrationResolver;
import com.gigya.android.sdk.interruption.link.ILinkAccountsResolver;
import com.gigya.android.sdk.network.GigyaError;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.authentication.AuthenticationManager;
import com.piaggio.bike.data.authentication.GigyaManager;
import com.piaggio.bike.data.entities.Country;
import com.piaggio.bike.databinding.FragmentSignUpBinding;
import com.piaggio.bike.ui.commons.WebViewActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: SignUpFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u001d\u001e\u001fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u001a\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0010H\u0016J\b\u0010\u001a\u001a\u00020\u0010H\u0002J\b\u0010\u001b\u001a\u00020\u0010H\u0002J\b\u0010\u001c\u001a\u00020\u0010H\u0002R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/piaggio/bike/ui/authentication/fragment/SignUpFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentSignUpBinding;", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "formValidator", "Lcom/appdoit/utils/form/FormValidator;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/piaggio/bike/ui/authentication/fragment/SignUpFragment$Delegate;", "mCountryCode", "mGigyaUser", "Lcom/piaggio/bike/data/authentication/GigyaManager$GigyaUser;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "onAttach", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "onDetach", "doSignUp", "doSocialLogin", "showCountrySelectionDialog", "Delegate", "Companion", "MyTextWatcher", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SignUpFragment extends BaseViewBindingFragment<FragmentSignUpBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_GIGYA_USER = "gigyaUser";
    private final String TAG;
    private final FormValidator formValidator;
    private Delegate listener;
    private String mCountryCode;
    private GigyaManager.GigyaUser mGigyaUser;

    /* JADX INFO: compiled from: SignUpFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/authentication/fragment/SignUpFragment$Delegate;", "", "onSignUpSuccess", "", "onSignUpError", "onValidationError", "onPendingRegistration", "onPendingVerification", "onSocialLoginSuccess", "onSocialLoginError", "onSocialLoginCancel", "onSocialRegistrationFinalizeSuccess", "onSocialRegistrationFinalizeError", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        void onPendingRegistration();

        void onPendingVerification();

        void onSignUpError();

        void onSignUpSuccess();

        void onSocialLoginCancel();

        void onSocialLoginError();

        void onSocialLoginSuccess();

        void onSocialRegistrationFinalizeError();

        void onSocialRegistrationFinalizeSuccess();

        void onValidationError();
    }

    @JvmStatic
    public static final SignUpFragment newInstance() {
        return INSTANCE.newInstance();
    }

    @JvmStatic
    public static final SignUpFragment newInstance(Profile profile) {
        return INSTANCE.newInstance(profile);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.authentication.fragment.SignUpFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: SignUpFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentSignUpBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentSignUpBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentSignUpBinding;", 0);
        }

        public final FragmentSignUpBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentSignUpBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentSignUpBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public static final /* synthetic */ FragmentSignUpBinding access$getViewBinding(SignUpFragment signUpFragment) {
        return signUpFragment.getViewBinding();
    }

    public SignUpFragment() {
        super(AnonymousClass1.INSTANCE);
        this.TAG = "SignUpFragment";
        this.formValidator = new FormValidator();
        this.mCountryCode = "";
    }

    /* JADX INFO: compiled from: SignUpFragment.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\b\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/piaggio/bike/ui/authentication/fragment/SignUpFragment$Companion;", "", "<init>", "()V", "KEY_GIGYA_USER", "", "getGigyaUser", "Lcom/piaggio/bike/data/authentication/GigyaManager$GigyaUser;", "arguments", "Landroid/os/Bundle;", "newInstance", "Lcom/piaggio/bike/ui/authentication/fragment/SignUpFragment;", "profile", "Lcom/gigya/android/sdk/account/models/Profile;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final GigyaManager.GigyaUser getGigyaUser(Bundle arguments) {
            GigyaManager.GigyaUser gigyaUser = arguments != null ? (GigyaManager.GigyaUser) arguments.getParcelable(SignUpFragment.KEY_GIGYA_USER) : null;
            if (gigyaUser instanceof GigyaManager.GigyaUser) {
                return gigyaUser;
            }
            return null;
        }

        @JvmStatic
        public final SignUpFragment newInstance() {
            return new SignUpFragment();
        }

        @JvmStatic
        public final SignUpFragment newInstance(Profile profile) {
            Phone phone;
            String number;
            Intrinsics.checkNotNullParameter(profile, "profile");
            SignUpFragment signUpFragment = new SignUpFragment();
            Bundle bundle = new Bundle();
            GigyaManager.GigyaUser gigyaUser = new GigyaManager.GigyaUser();
            String firstName = profile.getFirstName();
            String str = "";
            if (firstName == null) {
                firstName = "";
            }
            gigyaUser.setFirstname(firstName);
            String lastName = profile.getLastName();
            if (lastName == null) {
                lastName = "";
            }
            gigyaUser.setLastname(lastName);
            String email = profile.getEmail();
            if (email == null) {
                email = "";
            }
            gigyaUser.setEmail(email);
            String nickname = profile.getNickname();
            if (nickname == null) {
                nickname = "";
            }
            gigyaUser.setNickName(nickname);
            gigyaUser.setBirthDay(GigyaManager.INSTANCE.getBirthDate(profile.getBirthDay(), profile.getBirthMonth(), profile.getBirthYear()));
            String country = profile.getCountry();
            if (country == null) {
                country = "";
            }
            gigyaUser.setCountryCode(country);
            String zip = profile.getZip();
            if (zip == null) {
                zip = "";
            }
            gigyaUser.setZipCode(zip);
            List<Phone> phones = profile.getPhones();
            if (phones != null && (phone = (Phone) CollectionsKt.firstOrNull((List) phones)) != null && (number = phone.getNumber()) != null) {
                str = number;
            }
            gigyaUser.setPhoneNumber(str);
            bundle.putParcelable(SignUpFragment.KEY_GIGYA_USER, gigyaUser);
            signUpFragment.setArguments(bundle);
            return signUpFragment;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mGigyaUser = INSTANCE.getGigyaUser(getArguments());
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String str;
        boolean z;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        MaterialButton signUpNextButton = getViewBinding().signUpNextButton;
        Intrinsics.checkNotNullExpressionValue(signUpNextButton, "signUpNextButton");
        spacingWithNavigationBar(signUpNextButton, true);
        GigyaManager.GigyaUser gigyaUser = this.mGigyaUser;
        if (gigyaUser != null) {
            z = false;
            getViewBinding().signUpNameField.setText(gigyaUser.getFirstname(), TextView.BufferType.EDITABLE);
            getViewBinding().signUpSurnameField.setText(gigyaUser.getLastname(), TextView.BufferType.EDITABLE);
            getViewBinding().signUpEmailField.setText(gigyaUser.getEmail(), TextView.BufferType.EDITABLE);
            getViewBinding().signUpEmailConfirmField.setText(gigyaUser.getEmail(), TextView.BufferType.EDITABLE);
            getViewBinding().signUpPasswordFieldLayout.setVisibility(8);
            if (gigyaUser.getEmail().length() > 0) {
                TextInputEditText signUpEmailField = getViewBinding().signUpEmailField;
                Intrinsics.checkNotNullExpressionValue(signUpEmailField, "signUpEmailField");
                UtilsKt.lockEdit(signUpEmailField);
                getViewBinding().signUpEmailConfirmFieldLayout.setVisibility(8);
            }
            FormValidator formValidator = this.formValidator;
            TextInputEditText signUpNameField = getViewBinding().signUpNameField;
            Intrinsics.checkNotNullExpressionValue(signUpNameField, "signUpNameField");
            str = "signUpNameField";
            TextInputLayout signUpNameFieldLayout = getViewBinding().signUpNameFieldLayout;
            Intrinsics.checkNotNullExpressionValue(signUpNameFieldLayout, "signUpNameFieldLayout");
            String string = getString(R.string.error_form_not_empty_field);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            formValidator.addObjectWithRule(signUpNameField, new ValidationRuleGroup(new ValidationRuleNotEmpty(createOnValidationFn(signUpNameFieldLayout, string))));
            TextInputEditText signUpSurnameField = getViewBinding().signUpSurnameField;
            Intrinsics.checkNotNullExpressionValue(signUpSurnameField, "signUpSurnameField");
            TextInputLayout signUpSurnameFieldLayout = getViewBinding().signUpSurnameFieldLayout;
            Intrinsics.checkNotNullExpressionValue(signUpSurnameFieldLayout, "signUpSurnameFieldLayout");
            String string2 = getString(R.string.error_form_not_empty_field);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            formValidator.addObjectWithRule(signUpSurnameField, new ValidationRuleGroup(new ValidationRuleNotEmpty(createOnValidationFn(signUpSurnameFieldLayout, string2))));
            TextInputEditText signUpEmailField2 = getViewBinding().signUpEmailField;
            Intrinsics.checkNotNullExpressionValue(signUpEmailField2, "signUpEmailField");
            TextInputLayout signUpEmailFieldLayout = getViewBinding().signUpEmailFieldLayout;
            Intrinsics.checkNotNullExpressionValue(signUpEmailFieldLayout, "signUpEmailFieldLayout");
            String string3 = getString(R.string.error_form_invalid_mail_address);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            formValidator.addObjectWithRule(signUpEmailField2, new ValidationRuleGroup(new ValidationRuleRegex(RegexKt.REGEX_EMAIL, createOnValidationFn(signUpEmailFieldLayout, string3))));
            TextInputEditText signUpEmailConfirmField = getViewBinding().signUpEmailConfirmField;
            Intrinsics.checkNotNullExpressionValue(signUpEmailConfirmField, "signUpEmailConfirmField");
            Function0 function0 = new Function0() { // from class: com.piaggio.bike.ui.authentication.fragment.SignUpFragment$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SignUpFragment.onViewCreated$lambda$1$0(this.f$0);
                }
            };
            Function2 function2 = new Function2() { // from class: com.piaggio.bike.ui.authentication.fragment.SignUpFragment$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Boolean.valueOf(SignUpFragment.onViewCreated$lambda$1$1((String) obj, (String) obj2));
                }
            };
            TextInputLayout signUpEmailConfirmFieldLayout = getViewBinding().signUpEmailConfirmFieldLayout;
            Intrinsics.checkNotNullExpressionValue(signUpEmailConfirmFieldLayout, "signUpEmailConfirmFieldLayout");
            String string4 = getString(R.string.error_form_invalid_confirm_mail_address);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            formValidator.addObjectWithRule(signUpEmailConfirmField, new ValidationRuleGroup(new ValidationRuleCompare(function0, function2, createOnValidationFn(signUpEmailConfirmFieldLayout, string4))));
            TextInputEditText signUpCountryField = getViewBinding().signUpCountryField;
            Intrinsics.checkNotNullExpressionValue(signUpCountryField, "signUpCountryField");
            TextInputLayout signUpCountryFieldLayout = getViewBinding().signUpCountryFieldLayout;
            Intrinsics.checkNotNullExpressionValue(signUpCountryFieldLayout, "signUpCountryFieldLayout");
            String string5 = getString(R.string.error_form_not_empty_field);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            formValidator.addObjectWithRule(signUpCountryField, new ValidationRuleGroup(new ValidationRuleNotEmpty(createOnValidationFn(signUpCountryFieldLayout, string5))));
            str3 = "signUpCountryField";
            str2 = "signUpPasswordField";
        } else {
            str = "signUpNameField";
            z = false;
            FormValidator formValidator2 = this.formValidator;
            TextInputEditText textInputEditText = getViewBinding().signUpNameField;
            Intrinsics.checkNotNullExpressionValue(textInputEditText, str);
            TextInputLayout signUpNameFieldLayout2 = getViewBinding().signUpNameFieldLayout;
            Intrinsics.checkNotNullExpressionValue(signUpNameFieldLayout2, "signUpNameFieldLayout");
            String string6 = getString(R.string.error_form_not_empty_field);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            formValidator2.addObjectWithRule(textInputEditText, new ValidationRuleGroup(new ValidationRuleNotEmpty(createOnValidationFn(signUpNameFieldLayout2, string6))));
            TextInputEditText signUpSurnameField2 = getViewBinding().signUpSurnameField;
            Intrinsics.checkNotNullExpressionValue(signUpSurnameField2, "signUpSurnameField");
            TextInputLayout signUpSurnameFieldLayout2 = getViewBinding().signUpSurnameFieldLayout;
            Intrinsics.checkNotNullExpressionValue(signUpSurnameFieldLayout2, "signUpSurnameFieldLayout");
            String string7 = getString(R.string.error_form_not_empty_field);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            formValidator2.addObjectWithRule(signUpSurnameField2, new ValidationRuleGroup(new ValidationRuleNotEmpty(createOnValidationFn(signUpSurnameFieldLayout2, string7))));
            TextInputEditText signUpEmailField3 = getViewBinding().signUpEmailField;
            Intrinsics.checkNotNullExpressionValue(signUpEmailField3, "signUpEmailField");
            TextInputLayout signUpEmailFieldLayout2 = getViewBinding().signUpEmailFieldLayout;
            Intrinsics.checkNotNullExpressionValue(signUpEmailFieldLayout2, "signUpEmailFieldLayout");
            String string8 = getString(R.string.error_form_invalid_mail_address);
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            formValidator2.addObjectWithRule(signUpEmailField3, new ValidationRuleGroup(new ValidationRuleRegex(RegexKt.REGEX_EMAIL, createOnValidationFn(signUpEmailFieldLayout2, string8))));
            TextInputEditText signUpEmailConfirmField2 = getViewBinding().signUpEmailConfirmField;
            Intrinsics.checkNotNullExpressionValue(signUpEmailConfirmField2, "signUpEmailConfirmField");
            Function0 function1 = new Function0() { // from class: com.piaggio.bike.ui.authentication.fragment.SignUpFragment$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SignUpFragment.onViewCreated$lambda$2$0(this.f$0);
                }
            };
            Function2 function3 = new Function2() { // from class: com.piaggio.bike.ui.authentication.fragment.SignUpFragment$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Boolean.valueOf(SignUpFragment.onViewCreated$lambda$2$1((String) obj, (String) obj2));
                }
            };
            TextInputLayout signUpEmailConfirmFieldLayout2 = getViewBinding().signUpEmailConfirmFieldLayout;
            Intrinsics.checkNotNullExpressionValue(signUpEmailConfirmFieldLayout2, "signUpEmailConfirmFieldLayout");
            String string9 = getString(R.string.error_form_invalid_confirm_mail_address);
            Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
            formValidator2.addObjectWithRule(signUpEmailConfirmField2, new ValidationRuleGroup(new ValidationRuleCompare(function1, function3, createOnValidationFn(signUpEmailConfirmFieldLayout2, string9))));
            TextInputEditText textInputEditText2 = getViewBinding().signUpPasswordField;
            str2 = "signUpPasswordField";
            Intrinsics.checkNotNullExpressionValue(textInputEditText2, str2);
            TextInputLayout signUpPasswordFieldLayout = getViewBinding().signUpPasswordFieldLayout;
            Intrinsics.checkNotNullExpressionValue(signUpPasswordFieldLayout, "signUpPasswordFieldLayout");
            String string10 = getString(R.string.error_form_invalid_password);
            Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
            formValidator2.addObjectWithRule(textInputEditText2, new ValidationRuleGroup(new ValidationRuleRegex(RegexKt.REGEX_PASSWORD, createOnValidationFn(signUpPasswordFieldLayout, string10))));
            TextInputEditText textInputEditText3 = getViewBinding().signUpCountryField;
            str3 = "signUpCountryField";
            Intrinsics.checkNotNullExpressionValue(textInputEditText3, str3);
            TextInputLayout signUpCountryFieldLayout2 = getViewBinding().signUpCountryFieldLayout;
            Intrinsics.checkNotNullExpressionValue(signUpCountryFieldLayout2, "signUpCountryFieldLayout");
            String string11 = getString(R.string.error_form_not_empty_field);
            Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
            formValidator2.addObjectWithRule(textInputEditText3, new ValidationRuleGroup(new ValidationRuleNotEmpty(createOnValidationFn(signUpCountryFieldLayout2, string11))));
        }
        getViewBinding().signUpNextButton.setEnabled(z);
        getViewBinding().signUpNextButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.authentication.fragment.SignUpFragment$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SignUpFragment.onViewCreated$lambda$3(this.f$0, view2);
            }
        });
        getViewBinding().signUpPrivacyPolicySwitch.formSwitchLabel.setText(getText(R.string.sign_up_privacy_policy));
        getViewBinding().signUpPrivacyPolicySwitch.formSwitchSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.piaggio.bike.ui.authentication.fragment.SignUpFragment$$ExternalSyntheticLambda11
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                SignUpFragment.onViewCreated$lambda$4(this.f$0, compoundButton, z2);
            }
        });
        getViewBinding().signUpPrivacyPolicySwitch.formSwitchLabel.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.authentication.fragment.SignUpFragment$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SignUpFragment.onViewCreated$lambda$5(this.f$0, view2);
            }
        });
        getViewBinding().signUpTermsConditionsSwitch.formSwitchLabel.setText(getText(R.string.sign_up_terms_conditions));
        getViewBinding().signUpTermsConditionsSwitch.formSwitchSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.piaggio.bike.ui.authentication.fragment.SignUpFragment$$ExternalSyntheticLambda1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                SignUpFragment.onViewCreated$lambda$6(this.f$0, compoundButton, z2);
            }
        });
        getViewBinding().signUpTermsConditionsSwitch.formSwitchLabel.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.authentication.fragment.SignUpFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SignUpFragment.onViewCreated$lambda$7(this.f$0, view2);
            }
        });
        getViewBinding().signUpPersonalDataSwitch.formSwitchLabel.setText(getText(R.string.sign_up_personal_data));
        getViewBinding().signUpProfilingSwitch.formSwitchLabel.setText(getText(R.string.sign_up_profiling));
        TextInputEditText textInputEditText4 = getViewBinding().signUpCountryField;
        Intrinsics.checkNotNullExpressionValue(textInputEditText4, str3);
        UtilsKt.lockEdit(textInputEditText4);
        getViewBinding().signUpCountryField.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.authentication.fragment.SignUpFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.showCountrySelectionDialog();
            }
        });
        TextInputEditText textInputEditText5 = getViewBinding().signUpNameField;
        TextInputEditText textInputEditText6 = getViewBinding().signUpNameField;
        Intrinsics.checkNotNullExpressionValue(textInputEditText6, str);
        textInputEditText5.addTextChangedListener(new MyTextWatcher(this, textInputEditText6));
        TextInputEditText textInputEditText7 = getViewBinding().signUpSurnameField;
        TextInputEditText signUpSurnameField3 = getViewBinding().signUpSurnameField;
        Intrinsics.checkNotNullExpressionValue(signUpSurnameField3, "signUpSurnameField");
        textInputEditText7.addTextChangedListener(new MyTextWatcher(this, signUpSurnameField3));
        TextInputEditText textInputEditText8 = getViewBinding().signUpEmailField;
        TextInputEditText signUpEmailField4 = getViewBinding().signUpEmailField;
        Intrinsics.checkNotNullExpressionValue(signUpEmailField4, "signUpEmailField");
        textInputEditText8.addTextChangedListener(new MyTextWatcher(this, signUpEmailField4));
        TextInputEditText textInputEditText9 = getViewBinding().signUpEmailConfirmField;
        TextInputEditText signUpEmailConfirmField3 = getViewBinding().signUpEmailConfirmField;
        Intrinsics.checkNotNullExpressionValue(signUpEmailConfirmField3, "signUpEmailConfirmField");
        textInputEditText9.addTextChangedListener(new MyTextWatcher(this, signUpEmailConfirmField3));
        TextInputEditText textInputEditText10 = getViewBinding().signUpCountryField;
        TextInputEditText textInputEditText11 = getViewBinding().signUpCountryField;
        Intrinsics.checkNotNullExpressionValue(textInputEditText11, str3);
        textInputEditText10.addTextChangedListener(new MyTextWatcher(this, textInputEditText11));
        TextInputEditText textInputEditText12 = getViewBinding().signUpPasswordField;
        TextInputEditText textInputEditText13 = getViewBinding().signUpPasswordField;
        Intrinsics.checkNotNullExpressionValue(textInputEditText13, str2);
        textInputEditText12.addTextChangedListener(new MyTextWatcher(this, textInputEditText13));
        getViewBinding().signUpWithFacebookButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.authentication.fragment.SignUpFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.doSocialLogin();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onViewCreated$lambda$1$0(SignUpFragment signUpFragment) {
        return String.valueOf(signUpFragment.getViewBinding().signUpEmailField.getText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$1$1(String value, String valueToCompare) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(valueToCompare, "valueToCompare");
        return Intrinsics.areEqual(value, valueToCompare);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onViewCreated$lambda$2$0(SignUpFragment signUpFragment) {
        return String.valueOf(signUpFragment.getViewBinding().signUpEmailField.getText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$2$1(String value, String valueToCompare) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(valueToCompare, "valueToCompare");
        return Intrinsics.areEqual(value, valueToCompare);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3(SignUpFragment signUpFragment, View view) {
        if (FormValidator.validateAll$default(signUpFragment.formValidator, null, 1, null)) {
            if (signUpFragment.mGigyaUser != null) {
                signUpFragment.doSocialLogin();
            } else {
                signUpFragment.doSignUp();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$4(SignUpFragment signUpFragment, CompoundButton buttonView, boolean z) {
        Intrinsics.checkNotNullParameter(buttonView, "buttonView");
        signUpFragment.getViewBinding().signUpNextButton.setEnabled(signUpFragment.getViewBinding().signUpTermsConditionsSwitch.formSwitchSwitch.isChecked() && signUpFragment.getViewBinding().signUpPrivacyPolicySwitch.formSwitchSwitch.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$5(SignUpFragment signUpFragment, View view) {
        String privacyUrl;
        Country country = DataManager.INSTANCE.getCountry();
        if (country == null || (privacyUrl = country.getPrivacyUrl()) == null) {
            return;
        }
        WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
        Context contextRequireContext = signUpFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        companion.start(contextRequireContext, privacyUrl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$6(SignUpFragment signUpFragment, CompoundButton buttonView, boolean z) {
        Intrinsics.checkNotNullParameter(buttonView, "buttonView");
        signUpFragment.getViewBinding().signUpNextButton.setEnabled(signUpFragment.getViewBinding().signUpTermsConditionsSwitch.formSwitchSwitch.isChecked() && signUpFragment.getViewBinding().signUpPrivacyPolicySwitch.formSwitchSwitch.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$7(SignUpFragment signUpFragment, View view) {
        String legalUrl;
        Country country = DataManager.INSTANCE.getCountry();
        if (country == null || (legalUrl = country.getLegalUrl()) == null) {
            return;
        }
        WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
        Context contextRequireContext = signUpFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        companion.start(contextRequireContext, legalUrl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof Delegate) {
            this.listener = (Delegate) context;
            return;
        }
        throw new RuntimeException(context + " must implement " + Delegate.class.getName());
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        this.listener = null;
        super.onDetach();
    }

    private final void doSignUp() {
        showWaitDialog();
        GigyaManager.GigyaUser gigyaUser = new GigyaManager.GigyaUser();
        gigyaUser.setFirstname(String.valueOf(getViewBinding().signUpNameField.getText()));
        gigyaUser.setLastname(String.valueOf(getViewBinding().signUpSurnameField.getText()));
        gigyaUser.setEmail(String.valueOf(getViewBinding().signUpEmailField.getText()));
        gigyaUser.setPassword(String.valueOf(getViewBinding().signUpPasswordField.getText()));
        gigyaUser.setCountryCode(this.mCountryCode);
        gigyaUser.setZipCode(String.valueOf(getViewBinding().signUpZipcodeField.getText()));
        gigyaUser.setPhoneNumber(String.valueOf(getViewBinding().signUpPhoneField.getText()));
        gigyaUser.setPrivacyPolicyChecked(getViewBinding().signUpPrivacyPolicySwitch.formSwitchSwitch.isChecked());
        gigyaUser.setMarketingConsentsChecked(getViewBinding().signUpPersonalDataSwitch.formSwitchSwitch.isChecked());
        gigyaUser.setProfilingConsentsChecked(getViewBinding().signUpProfilingSwitch.formSwitchSwitch.isChecked());
        AuthenticationManager.INSTANCE.register(gigyaUser, new GigyaManager.OnSignUpResult() { // from class: com.piaggio.bike.ui.authentication.fragment.SignUpFragment.doSignUp.1
            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSignUpResult
            public void onSuccess(GigyaManager.PiaggioGigyaAccount response) {
                Log.d(SignUpFragment.this.TAG, "[DEBUG]: register onSuccess");
                BaseFragment.dismissWaitDialog$default(SignUpFragment.this, 0L, 1, null);
                Delegate delegate = SignUpFragment.this.listener;
                if (delegate != null) {
                    delegate.onSignUpSuccess();
                }
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSignUpResult
            public void onPendingVerification() {
                BaseFragment.dismissWaitDialog$default(SignUpFragment.this, 0L, 1, null);
                Log.d(SignUpFragment.this.TAG, "[DEBUG]: register onPendingVerification");
                Delegate delegate = SignUpFragment.this.listener;
                if (delegate != null) {
                    delegate.onPendingVerification();
                }
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSignUpResult
            public void onPendingRegistration() {
                BaseFragment.dismissWaitDialog$default(SignUpFragment.this, 0L, 1, null);
                Log.d(SignUpFragment.this.TAG, "[DEBUG]: register onPendingRegistration");
                Delegate delegate = SignUpFragment.this.listener;
                if (delegate != null) {
                    delegate.onPendingRegistration();
                }
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSignUpResult
            public void onValidationError() {
                BaseFragment.dismissWaitDialog$default(SignUpFragment.this, 0L, 1, null);
                Log.d(SignUpFragment.this.TAG, "[DEBUG]: register onEmailAlreadyExists");
                Delegate delegate = SignUpFragment.this.listener;
                if (delegate != null) {
                    delegate.onValidationError();
                }
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSignUpResult
            public void onError() {
                BaseFragment.dismissWaitDialog$default(SignUpFragment.this, 0L, 1, null);
                Log.d(SignUpFragment.this.TAG, "[DEBUG]: register onError");
                Delegate delegate = SignUpFragment.this.listener;
                if (delegate != null) {
                    delegate.onSignUpError();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doSocialLogin() {
        showWaitDialog();
        AuthenticationManager.INSTANCE.socialLogin(new GigyaManager.OnSocialLoginResult() { // from class: com.piaggio.bike.ui.authentication.fragment.SignUpFragment.doSocialLogin.1
            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSocialLoginResult
            public void onConflictingAccounts(String existingLoginID, ILinkAccountsResolver resolver) {
                Intrinsics.checkNotNullParameter(resolver, "resolver");
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSocialLoginResult
            public void onSuccess(GigyaManager.PiaggioGigyaAccount response) {
                BaseFragment.dismissWaitDialog$default(SignUpFragment.this, 0L, 1, null);
                Delegate delegate = SignUpFragment.this.listener;
                if (delegate != null) {
                    delegate.onSocialLoginSuccess();
                }
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSocialLoginResult
            public void onPendingRegistration(IPendingRegistrationResolver resolver, Profile profile) {
                Intrinsics.checkNotNullParameter(resolver, "resolver");
                Intrinsics.checkNotNullParameter(profile, "profile");
                Log.d(SignUpFragment.this.TAG, "onPendingRegistration");
                GigyaManager.GigyaUser gigyaUser = SignUpFragment.this.mGigyaUser;
                if (gigyaUser != null) {
                    SignUpFragment signUpFragment = SignUpFragment.this;
                    gigyaUser.setFirstname(String.valueOf(SignUpFragment.access$getViewBinding(signUpFragment).signUpNameField.getText()));
                    gigyaUser.setLastname(String.valueOf(SignUpFragment.access$getViewBinding(signUpFragment).signUpSurnameField.getText()));
                    gigyaUser.setEmail(String.valueOf(SignUpFragment.access$getViewBinding(signUpFragment).signUpEmailField.getText()));
                    gigyaUser.setCountryCode(signUpFragment.mCountryCode);
                    gigyaUser.setZipCode(String.valueOf(SignUpFragment.access$getViewBinding(signUpFragment).signUpZipcodeField.getText()));
                    gigyaUser.setPhoneNumber(String.valueOf(SignUpFragment.access$getViewBinding(signUpFragment).signUpPhoneField.getText()));
                    gigyaUser.setPrivacyPolicyChecked(SignUpFragment.access$getViewBinding(signUpFragment).signUpPrivacyPolicySwitch.formSwitchSwitch.isChecked());
                    gigyaUser.setMarketingConsentsChecked(SignUpFragment.access$getViewBinding(signUpFragment).signUpPersonalDataSwitch.formSwitchSwitch.isChecked());
                    gigyaUser.setProfilingConsentsChecked(SignUpFragment.access$getViewBinding(signUpFragment).signUpProfilingSwitch.formSwitchSwitch.isChecked());
                    AuthenticationManager.INSTANCE.finalizeFacebookRegistration(gigyaUser, resolver);
                }
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSocialLoginResult
            public void onPendingVerification() {
                Log.d(SignUpFragment.this.TAG, "onPendingVerification");
                BaseFragment.dismissWaitDialog$default(SignUpFragment.this, 0L, 1, null);
                Delegate delegate = SignUpFragment.this.listener;
                if (delegate != null) {
                    delegate.onPendingVerification();
                }
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSocialLoginResult
            public void onError(GigyaError response) {
                Log.d(SignUpFragment.this.TAG, "onError");
                BaseFragment.dismissWaitDialog$default(SignUpFragment.this, 0L, 1, null);
                Delegate delegate = SignUpFragment.this.listener;
                if (delegate != null) {
                    delegate.onSocialLoginError();
                }
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSocialLoginResult
            public void onCancel() {
                Log.d(SignUpFragment.this.TAG, "onCancel");
                BaseFragment.dismissWaitDialog$default(SignUpFragment.this, 0L, 1, null);
                Delegate delegate = SignUpFragment.this.listener;
                if (delegate != null) {
                    delegate.onSocialLoginCancel();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCountrySelectionDialog() {
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(requireContext());
        materialAlertDialogBuilder.setTitle((CharSequence) getString(R.string.sign_up_select_country_dialog_title));
        final ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.view_dialog_list_item);
        arrayAdapter.addAll(DataManager.INSTANCE.getCountryListFromDevice());
        materialAlertDialogBuilder.setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.authentication.fragment.SignUpFragment$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        materialAlertDialogBuilder.setAdapter((ListAdapter) arrayAdapter, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.authentication.fragment.SignUpFragment$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SignUpFragment.showCountrySelectionDialog$lambda$1(arrayAdapter, this, dialogInterface, i);
            }
        });
        materialAlertDialogBuilder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCountrySelectionDialog$lambda$1(ArrayAdapter arrayAdapter, SignUpFragment signUpFragment, DialogInterface dialogInterface, int i) {
        Country country = (Country) arrayAdapter.getItem(i);
        if (country != null) {
            signUpFragment.mCountryCode = country.getCode();
            signUpFragment.getViewBinding().signUpCountryField.setText(country.getName(), TextView.BufferType.EDITABLE);
        }
    }

    /* JADX INFO: compiled from: SignUpFragment.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016J*\u0010\u0010\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/piaggio/bike/ui/authentication/fragment/SignUpFragment$MyTextWatcher;", "Landroid/text/TextWatcher;", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "<init>", "(Lcom/piaggio/bike/ui/authentication/fragment/SignUpFragment;Landroid/view/View;)V", "getView", "()Landroid/view/View;", "beforeTextChanged", "", "s", "", "start", "", "count", "after", "onTextChanged", "before", "afterTextChanged", "editable", "Landroid/text/Editable;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class MyTextWatcher implements TextWatcher {
        final /* synthetic */ SignUpFragment this$0;
        private final View view;

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        public MyTextWatcher(SignUpFragment signUpFragment, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = signUpFragment;
            this.view = view;
        }

        public final View getView() {
            return this.view;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            Intrinsics.checkNotNullParameter(editable, "editable");
            int id = this.view.getId();
            if (id == R.id.sign_up_name_field) {
                FormValidator formValidator = this.this$0.formValidator;
                TextInputEditText signUpNameField = SignUpFragment.access$getViewBinding(this.this$0).signUpNameField;
                Intrinsics.checkNotNullExpressionValue(signUpNameField, "signUpNameField");
                formValidator.validate(signUpNameField);
                return;
            }
            if (id == R.id.sign_up_surname_field) {
                FormValidator formValidator2 = this.this$0.formValidator;
                TextInputEditText signUpSurnameField = SignUpFragment.access$getViewBinding(this.this$0).signUpSurnameField;
                Intrinsics.checkNotNullExpressionValue(signUpSurnameField, "signUpSurnameField");
                formValidator2.validate(signUpSurnameField);
                return;
            }
            if (id == R.id.sign_up_country_field) {
                FormValidator formValidator3 = this.this$0.formValidator;
                TextInputEditText signUpCountryField = SignUpFragment.access$getViewBinding(this.this$0).signUpCountryField;
                Intrinsics.checkNotNullExpressionValue(signUpCountryField, "signUpCountryField");
                formValidator3.validate(signUpCountryField);
                return;
            }
            if (id == R.id.sign_up_password_field) {
                FormValidator formValidator4 = this.this$0.formValidator;
                TextInputEditText signUpPasswordField = SignUpFragment.access$getViewBinding(this.this$0).signUpPasswordField;
                Intrinsics.checkNotNullExpressionValue(signUpPasswordField, "signUpPasswordField");
                formValidator4.validate(signUpPasswordField);
                return;
            }
            if (id == R.id.sign_up_email_field || id == R.id.sign_up_email_confirm_field) {
                FormValidator formValidator5 = this.this$0.formValidator;
                TextInputEditText signUpEmailField = SignUpFragment.access$getViewBinding(this.this$0).signUpEmailField;
                Intrinsics.checkNotNullExpressionValue(signUpEmailField, "signUpEmailField");
                formValidator5.validate(signUpEmailField);
                FormValidator formValidator6 = this.this$0.formValidator;
                TextInputEditText signUpEmailConfirmField = SignUpFragment.access$getViewBinding(this.this$0).signUpEmailConfirmField;
                Intrinsics.checkNotNullExpressionValue(signUpEmailConfirmField, "signUpEmailConfirmField");
                formValidator6.validate(signUpEmailConfirmField);
            }
        }
    }
}

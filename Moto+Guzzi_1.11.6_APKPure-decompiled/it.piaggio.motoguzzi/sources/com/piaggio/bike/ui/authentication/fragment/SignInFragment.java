package com.piaggio.bike.ui.authentication.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.method.PasswordTransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import com.appdoit.utils.form.FormValidator;
import com.appdoit.utils.form.RegexKt;
import com.appdoit.utils.form.ValidationRuleGroup;
import com.appdoit.utils.form.ValidationRuleNotEmpty;
import com.appdoit.utils.form.ValidationRuleRegex;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.gigya.android.sdk.GigyaDefinitions;
import com.gigya.android.sdk.account.models.Profile;
import com.gigya.android.sdk.interruption.IPendingRegistrationResolver;
import com.gigya.android.sdk.interruption.link.ILinkAccountsResolver;
import com.gigya.android.sdk.network.GigyaError;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.authentication.AuthenticationManager;
import com.piaggio.bike.data.authentication.GigyaManager;
import com.piaggio.bike.data.hds.HDSManager;
import com.piaggio.bike.data.remote.entity.exception.HDSException;
import com.piaggio.bike.data.sos.SosManager;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.databinding.DialogLinkAccountBinding;
import com.piaggio.bike.databinding.FragmentSignInBinding;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: SignInFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0016H\u0016J\u0018\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002J\b\u0010 \u001a\u00020\u0016H\u0002J\u001a\u0010!\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010\u001e2\u0006\u0010#\u001a\u00020$H\u0002J\"\u0010%\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010\u001e2\u0006\u0010#\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002J\u0010\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020\u0016H\u0016J\"\u0010*\u001a\u00020\u00162\u0006\u0010+\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\u001e2\b\u0010-\u001a\u0004\u0018\u00010\u001eH\u0002J\b\u0010.\u001a\u00020\u0016H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u00060"}, d2 = {"Lcom/piaggio/bike/ui/authentication/fragment/SignInFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentSignInBinding;", "<init>", "()V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/piaggio/bike/ui/authentication/fragment/SignInFragment$Delegate;", "formValidator", "Lcom/appdoit/utils/form/FormValidator;", "sosManager", "Lcom/piaggio/bike/data/sos/SosManager;", "getSosManager", "()Lcom/piaggio/bike/data/sos/SosManager;", "setSosManager", "(Lcom/piaggio/bike/data/sos/SosManager;)V", "hdsManager", "Lcom/piaggio/bike/data/hds/HDSManager;", "getHdsManager", "()Lcom/piaggio/bike/data/hds/HDSManager;", "setHdsManager", "(Lcom/piaggio/bike/data/hds/HDSManager;)V", "onViewCreated", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "doLogin", GigyaDefinitions.AccountProfileExtraFields.USERNAME, "", GigyaDefinitions.AccountIncludes.PASSWORD, "doSocialLogin", "showLinkAccountDialog", "existingLoginID", "resolver", "Lcom/gigya/android/sdk/interruption/link/ILinkAccountsResolver;", "doLinkSocialAccount", "onAttach", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "onDetach", "setOneSignalUserInfo", "userId", "email", "fullName", "createContact", "Delegate", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class SignInFragment extends Hilt_SignInFragment<FragmentSignInBinding> {
    private final FormValidator formValidator;

    @Inject
    public HDSManager hdsManager;
    private Delegate listener;

    @Inject
    public SosManager sosManager;

    /* JADX INFO: compiled from: SignInFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/authentication/fragment/SignInFragment$Delegate;", "", "onLoginSuccess", "", "onLoginError", "onLoginPendingVerification", "onSocialPendingRegistration", "profile", "Lcom/gigya/android/sdk/account/models/Profile;", "onSocialOperationCanceled", "onClickForgotPassword", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        void onClickForgotPassword();

        void onLoginError();

        void onLoginPendingVerification();

        void onLoginSuccess();

        void onSocialOperationCanceled();

        void onSocialPendingRegistration(Profile profile);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setOneSignalUserInfo(String userId, String email, String fullName) {
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.authentication.fragment.SignInFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: SignInFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentSignInBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentSignInBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentSignInBinding;", 0);
        }

        public final FragmentSignInBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentSignInBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentSignInBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public SignInFragment() {
        super(AnonymousClass1.INSTANCE);
        this.formValidator = new FormValidator();
    }

    public final SosManager getSosManager() {
        SosManager sosManager = this.sosManager;
        if (sosManager != null) {
            return sosManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sosManager");
        return null;
    }

    public final void setSosManager(SosManager sosManager) {
        Intrinsics.checkNotNullParameter(sosManager, "<set-?>");
        this.sosManager = sosManager;
    }

    public final HDSManager getHdsManager() {
        HDSManager hDSManager = this.hdsManager;
        if (hDSManager != null) {
            return hDSManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hdsManager");
        return null;
    }

    public final void setHdsManager(HDSManager hDSManager) {
        Intrinsics.checkNotNullParameter(hDSManager, "<set-?>");
        this.hdsManager = hDSManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FormValidator formValidator = this.formValidator;
        TextInputEditText signInUsernameField = ((FragmentSignInBinding) getViewBinding()).signInUsernameField;
        Intrinsics.checkNotNullExpressionValue(signInUsernameField, "signInUsernameField");
        TextInputLayout signInUsernameLayoutField = ((FragmentSignInBinding) getViewBinding()).signInUsernameLayoutField;
        Intrinsics.checkNotNullExpressionValue(signInUsernameLayoutField, "signInUsernameLayoutField");
        String string = getString(R.string.error_form_not_empty_field);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        TextInputLayout signInUsernameLayoutField2 = ((FragmentSignInBinding) getViewBinding()).signInUsernameLayoutField;
        Intrinsics.checkNotNullExpressionValue(signInUsernameLayoutField2, "signInUsernameLayoutField");
        String string2 = getString(R.string.error_form_invalid_mail_address);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        formValidator.addObjectWithRule(signInUsernameField, new ValidationRuleGroup(new ValidationRuleNotEmpty(createOnValidationFn(signInUsernameLayoutField, string)), new ValidationRuleRegex(RegexKt.REGEX_EMAIL, createOnValidationFn(signInUsernameLayoutField2, string2))));
        TextInputEditText signInPasswordField = ((FragmentSignInBinding) getViewBinding()).signInPasswordField;
        Intrinsics.checkNotNullExpressionValue(signInPasswordField, "signInPasswordField");
        TextInputLayout signInPasswordLayoutField = ((FragmentSignInBinding) getViewBinding()).signInPasswordLayoutField;
        Intrinsics.checkNotNullExpressionValue(signInPasswordLayoutField, "signInPasswordLayoutField");
        String string3 = getString(R.string.error_form_not_empty_field);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        formValidator.addObjectWithRule(signInPasswordField, new ValidationRuleGroup(new ValidationRuleNotEmpty(createOnValidationFn(signInPasswordLayoutField, string3))));
        ((FragmentSignInBinding) getViewBinding()).signInLoginButton.setEnabled(true);
        ((FragmentSignInBinding) getViewBinding()).signInLoginButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.authentication.fragment.SignInFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SignInFragment.onViewCreated$lambda$1(this.f$0, view2);
            }
        });
        ((FragmentSignInBinding) getViewBinding()).signInWithFacebookButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.authentication.fragment.SignInFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.doSocialLogin();
            }
        });
        ((FragmentSignInBinding) getViewBinding()).signInForgotPasswordLabel.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.authentication.fragment.SignInFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SignInFragment.onViewCreated$lambda$3(this.f$0, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onViewCreated$lambda$1(SignInFragment signInFragment, View view) {
        signInFragment.doLogin(String.valueOf(((FragmentSignInBinding) signInFragment.getViewBinding()).signInUsernameField.getText()), String.valueOf(((FragmentSignInBinding) signInFragment.getViewBinding()).signInPasswordField.getText()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3(SignInFragment signInFragment, View view) {
        Delegate delegate = signInFragment.listener;
        if (delegate != null) {
            delegate.onClickForgotPassword();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        if (String.valueOf(((FragmentSignInBinding) getViewBinding()).signInPasswordField.getText()).length() > 0) {
            ((FragmentSignInBinding) getViewBinding()).signInPasswordField.setTransformationMethod(new PasswordTransformationMethod());
        }
        super.onPause();
    }

    private final void doLogin(String username, String password) {
        showWaitDialog();
        AuthenticationManager.INSTANCE.login(username, password, new GigyaManager.OnLoginResult() { // from class: com.piaggio.bike.ui.authentication.fragment.SignInFragment.doLogin.1
            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnLoginResult
            public void onSuccess(GigyaManager.PiaggioGigyaAccount response) {
                BaseFragment.dismissWaitDialog$default(SignInFragment.this, 0L, 1, null);
                User currentUser = DataManager.INSTANCE.getCurrentUser();
                if (currentUser != null) {
                    SignInFragment signInFragment = SignInFragment.this;
                    String id = currentUser.getId();
                    String email = currentUser.getEmail();
                    if (email == null) {
                        email = "";
                    }
                    signInFragment.setOneSignalUserInfo(id, email, currentUser.getName());
                }
                SignInFragment.this.createContact();
                Delegate delegate = SignInFragment.this.listener;
                if (delegate != null) {
                    delegate.onLoginSuccess();
                }
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnLoginResult
            public void onError(GigyaError response) {
                BaseFragment.dismissWaitDialog$default(SignInFragment.this, 0L, 1, null);
                Delegate delegate = SignInFragment.this.listener;
                if (delegate != null) {
                    delegate.onLoginError();
                }
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnLoginResult
            public void onPendingVerification() {
                BaseFragment.dismissWaitDialog$default(SignInFragment.this, 0L, 1, null);
                Delegate delegate = SignInFragment.this.listener;
                if (delegate != null) {
                    delegate.onLoginPendingVerification();
                }
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnLoginResult
            public void onPendingRegistration() {
                BaseFragment.dismissWaitDialog$default(SignInFragment.this, 0L, 1, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doSocialLogin() {
        showWaitDialog();
        AuthenticationManager.INSTANCE.socialLogin(new GigyaManager.OnSocialLoginResult() { // from class: com.piaggio.bike.ui.authentication.fragment.SignInFragment.doSocialLogin.1
            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSocialLoginResult
            public void onSuccess(GigyaManager.PiaggioGigyaAccount response) {
                BaseFragment.dismissWaitDialog$default(SignInFragment.this, 0L, 1, null);
                User currentUser = DataManager.INSTANCE.getCurrentUser();
                if (currentUser != null) {
                    SignInFragment signInFragment = SignInFragment.this;
                    String id = currentUser.getId();
                    String email = currentUser.getEmail();
                    if (email == null) {
                        email = "";
                    }
                    signInFragment.setOneSignalUserInfo(id, email, currentUser.getName());
                }
                SignInFragment.this.createContact();
                Delegate delegate = SignInFragment.this.listener;
                if (delegate != null) {
                    delegate.onLoginSuccess();
                }
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSocialLoginResult
            public void onPendingRegistration(IPendingRegistrationResolver resolver, Profile profile) {
                Intrinsics.checkNotNullParameter(resolver, "resolver");
                Intrinsics.checkNotNullParameter(profile, "profile");
                BaseFragment.dismissWaitDialog$default(SignInFragment.this, 0L, 1, null);
                Delegate delegate = SignInFragment.this.listener;
                if (delegate != null) {
                    delegate.onSocialPendingRegistration(profile);
                }
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSocialLoginResult
            public void onError(GigyaError response) {
                BaseFragment.dismissWaitDialog$default(SignInFragment.this, 0L, 1, null);
                Delegate delegate = SignInFragment.this.listener;
                if (delegate != null) {
                    delegate.onLoginError();
                }
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSocialLoginResult
            public void onPendingVerification() {
                BaseFragment.dismissWaitDialog$default(SignInFragment.this, 0L, 1, null);
                Delegate delegate = SignInFragment.this.listener;
                if (delegate != null) {
                    delegate.onLoginPendingVerification();
                }
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSocialLoginResult
            public void onConflictingAccounts(String existingLoginID, ILinkAccountsResolver resolver) {
                Intrinsics.checkNotNullParameter(resolver, "resolver");
                BaseFragment.dismissWaitDialog$default(SignInFragment.this, 0L, 1, null);
                SignInFragment.this.showLinkAccountDialog(existingLoginID, resolver);
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSocialLoginResult
            public void onCancel() {
                BaseFragment.dismissWaitDialog$default(SignInFragment.this, 0L, 1, null);
                Delegate delegate = SignInFragment.this.listener;
                if (delegate != null) {
                    delegate.onSocialOperationCanceled();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLinkAccountDialog(final String existingLoginID, final ILinkAccountsResolver resolver) {
        final DialogLinkAccountBinding dialogLinkAccountBindingInflate = DialogLinkAccountBinding.inflate(LayoutInflater.from(getContext()));
        Intrinsics.checkNotNullExpressionValue(dialogLinkAccountBindingInflate, "inflate(...)");
        final AlertDialog alertDialogCreate = new MaterialAlertDialogBuilder(requireContext(), R.style.AppTheme_AlertDialog_95Percent).setView((View) dialogLinkAccountBindingInflate.getRoot()).setCancelable(false).create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        dialogLinkAccountBindingInflate.dialogTitle.setText(getString(R.string.link_account_alert_title, existingLoginID));
        dialogLinkAccountBindingInflate.dialogNegativeButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.authentication.fragment.SignInFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                alertDialogCreate.dismiss();
            }
        });
        dialogLinkAccountBindingInflate.dialogPositiveButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.authentication.fragment.SignInFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SignInFragment.showLinkAccountDialog$lambda$2$0(dialogLinkAccountBindingInflate, this, existingLoginID, resolver, alertDialogCreate, view);
            }
        });
        alertDialogCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLinkAccountDialog$lambda$2$0(DialogLinkAccountBinding dialogLinkAccountBinding, SignInFragment signInFragment, String str, ILinkAccountsResolver iLinkAccountsResolver, AlertDialog alertDialog, View view) {
        TextInputEditText editTextPassword = dialogLinkAccountBinding.editTextPassword;
        Intrinsics.checkNotNullExpressionValue(editTextPassword, "editTextPassword");
        ViewExtensionKt.hideKeyboard$default(editTextPassword, false, 1, null);
        signInFragment.doLinkSocialAccount(str, iLinkAccountsResolver, String.valueOf(dialogLinkAccountBinding.editTextPassword.getText()));
        alertDialog.dismiss();
    }

    private final void doLinkSocialAccount(String existingLoginID, ILinkAccountsResolver resolver, String password) {
        showWaitDialog();
        AuthenticationManager.INSTANCE.linkSocialAccount(existingLoginID, password, resolver, new GigyaManager.OnLinkSocialAccountResult() { // from class: com.piaggio.bike.ui.authentication.fragment.SignInFragment.doLinkSocialAccount.1
            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnLinkSocialAccountResult
            public void onError(GigyaError response) {
                BaseFragment.dismissWaitDialog$default(SignInFragment.this, 0L, 1, null);
                Delegate delegate = SignInFragment.this.listener;
                if (delegate != null) {
                    delegate.onLoginError();
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.ui.authentication.fragment.Hilt_SignInFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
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
        super.onDetach();
        this.listener = null;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.authentication.fragment.SignInFragment$createContact$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SignInFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.authentication.fragment.SignInFragment$createContact$1", f = "SignInFragment.kt", i = {}, l = {306}, m = "invokeSuspend", n = {}, nl = {310}, s = {}, v = 2)
    static final class C04601 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C04601(Continuation<? super C04601> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SignInFragment.this.new C04601(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04601) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FlowKt.m2928catch(SignInFragment.this.getHdsManager().createContact(), new C00811(null)).collect(new FlowCollector() { // from class: com.piaggio.bike.ui.authentication.fragment.SignInFragment.createContact.1.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        if (z) {
                            Timber.INSTANCE.d("API40 create contact success", new Object[0]);
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.piaggio.bike.ui.authentication.fragment.SignInFragment$createContact$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: SignInFragment.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "throwable", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.piaggio.bike.ui.authentication.fragment.SignInFragment$createContact$1$1", f = "SignInFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class C00811 extends SuspendLambda implements Function3<FlowCollector<? super Boolean>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;

            C00811(Continuation<? super C00811> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super Boolean> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                C00811 c00811 = new C00811(continuation);
                c00811.L$0 = th;
                return c00811.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Throwable th = (Throwable) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (th instanceof HDSException) {
                    Timber.INSTANCE.e("API40 create contact failed with " + ((HDSException) th).getCode() + " : " + th.getMessage(), new Object[0]);
                } else {
                    Timber.INSTANCE.e("API40 create contact failed with error: " + th.getMessage(), new Object[0]);
                }
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createContact() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new C04601(null), 3, null);
    }
}

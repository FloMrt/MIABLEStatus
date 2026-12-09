package com.piaggio.bike.ui.authentication.activity;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.ImageView;
import androidx.core.text.HtmlCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import com.appdoit.utils.UtilsKt;
import com.gigya.android.sdk.account.models.Profile;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseActivity;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.databinding.ActivityAuthenticationBinding;
import com.piaggio.bike.ui.authentication.fragment.AuthenticationFragment;
import com.piaggio.bike.ui.authentication.fragment.SignInFragment;
import com.piaggio.bike.ui.authentication.fragment.SignUpFragment;
import com.piaggio.bike.ui.commons.DialogSettings;
import com.piaggio.bike.ui.settings.backup.tutorial.TutorialBackupActivity;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: AuthenticationActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001 B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014J\b\u0010\u000b\u001a\u00020\bH\u0016J\b\u0010\f\u001a\u00020\bH\u0014J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\bH\u0016J\b\u0010\u0016\u001a\u00020\bH\u0016J\b\u0010\u0017\u001a\u00020\bH\u0016J\b\u0010\u0018\u001a\u00020\bH\u0016J\b\u0010\u0019\u001a\u00020\bH\u0016J\b\u0010\u001a\u001a\u00020\bH\u0016J\b\u0010\u001b\u001a\u00020\bH\u0016J\b\u0010\u001c\u001a\u00020\bH\u0016J\b\u0010\u001d\u001a\u00020\bH\u0016J\b\u0010\u001e\u001a\u00020\bH\u0016J\b\u0010\u001f\u001a\u00020\bH\u0002¨\u0006!"}, d2 = {"Lcom/piaggio/bike/ui/authentication/activity/AuthenticationActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivityAuthenticationBinding;", "Lcom/piaggio/bike/ui/authentication/fragment/SignInFragment$Delegate;", "Lcom/piaggio/bike/ui/authentication/fragment/SignUpFragment$Delegate;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "bindView", "onPause", "onLoginSuccess", "onLoginError", "onLoginPendingVerification", "onSocialOperationCanceled", "onClickForgotPassword", "onSocialPendingRegistration", "profile", "Lcom/gigya/android/sdk/account/models/Profile;", "onSignUpSuccess", "onSignUpError", "onValidationError", "onPendingVerification", "onPendingRegistration", "onSocialLoginSuccess", "onSocialLoginError", "onSocialLoginCancel", "onSocialRegistrationFinalizeSuccess", "onSocialRegistrationFinalizeError", "navigateToRestoreScreen", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class AuthenticationActivity extends Hilt_AuthenticationActivity<ActivityAuthenticationBinding> implements SignInFragment.Delegate, SignUpFragment.Delegate {
    public static final String ACTION_SIGN_IN = "sign_in";
    public static final String ACTION_SIGN_UP = "sign_up";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Override // com.piaggio.bike.ui.authentication.fragment.SignUpFragment.Delegate
    public void onPendingRegistration() {
    }

    @Override // com.piaggio.bike.ui.authentication.fragment.SignUpFragment.Delegate
    public void onSocialLoginCancel() {
    }

    @Override // com.piaggio.bike.ui.authentication.fragment.SignInFragment.Delegate
    public void onSocialOperationCanceled() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ ActivityAuthenticationBinding access$getViewBinding(AuthenticationActivity authenticationActivity) {
        return (ActivityAuthenticationBinding) authenticationActivity.getViewBinding();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.authentication.activity.AuthenticationActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: AuthenticationActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityAuthenticationBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivityAuthenticationBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivityAuthenticationBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivityAuthenticationBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivityAuthenticationBinding.inflate(p0);
        }
    }

    public AuthenticationActivity() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: AuthenticationActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/ui/authentication/activity/AuthenticationActivity$Companion;", "", "<init>", "()V", "ACTION_SIGN_IN", "", "ACTION_SIGN_UP", "start", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "action", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void start(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) AuthenticationActivity.class));
        }

        public final void start(Context context, String action) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(action, "action");
            Intent intent = new Intent(context, (Class<?>) AuthenticationActivity.class);
            intent.setAction(action);
            context.startActivity(intent);
        }
    }

    @Override // com.piaggio.bike.ui.authentication.activity.Hilt_AuthenticationActivity, com.piaggio.bike.base.BaseViewBindingActivity, com.piaggio.bike.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        overridePendingTransition(R.anim.slide_in_from_bottom, android.R.anim.fade_out);
        super.onCreate(savedInstanceState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void bindView() {
        super.bindView();
        ImageView vehicleImage = ((ActivityAuthenticationBinding) getViewBinding()).vehicleImage;
        Intrinsics.checkNotNullExpressionValue(vehicleImage, "vehicleImage");
        BaseActivity.spacingWithStatusBar$default(this, vehicleImage, false, 2, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C04581(null), 3, null);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.authentication.activity.AuthenticationActivity$bindView$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthenticationActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.authentication.activity.AuthenticationActivity$bindView$1", f = "AuthenticationActivity.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, nl = {HtmlCompat.FROM_HTML_MODE_COMPACT}, s = {}, v = 2)
    static final class C04581 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C04581(Continuation<? super C04581> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AuthenticationActivity.this.new C04581(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04581) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AuthenticationFragment.Companion.Mode mode;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String action = AuthenticationActivity.this.getIntent().getAction();
            if (action != null && action.hashCode() == 2088263773 && action.equals("sign_up")) {
                mode = AuthenticationFragment.Companion.Mode.SIGN_UP;
            } else {
                mode = AuthenticationFragment.Companion.Mode.SIGN_IN;
            }
            if (!AuthenticationActivity.this.isDestroyed()) {
                ActivityExtensionKt.replaceFragment$default(AuthenticationActivity.this, R.id.main_container, AuthenticationFragment.INSTANCE.create(mode), null, 0, 0, 0, 0, false, 252, null);
                AuthenticationActivity.access$getViewBinding(AuthenticationActivity.this).waitProgress.setVisibility(8);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.piaggio.bike.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (isFinishing()) {
            overridePendingTransition(0, R.anim.slide_out_to_bottom);
        }
    }

    @Override // com.piaggio.bike.ui.authentication.fragment.SignInFragment.Delegate
    public void onLoginSuccess() {
        Timber.INSTANCE.d("on login success", new Object[0]);
        navigateToRestoreScreen();
        finish();
    }

    @Override // com.piaggio.bike.ui.authentication.fragment.SignInFragment.Delegate
    public void onLoginError() {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.WARNING);
        String string = getString(R.string.dialog_title_warning);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.error_sign_in_invalid_credentials);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        String string3 = getString(R.string.common_ok);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        showCustomDialog(dialogSettings);
    }

    @Override // com.piaggio.bike.ui.authentication.fragment.SignInFragment.Delegate
    public void onLoginPendingVerification() {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.WARNING);
        String string = getString(R.string.dialog_title_warning);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.error_sign_in_pending_verification);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        String string3 = getString(R.string.common_ok);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        showCustomDialog(dialogSettings);
    }

    @Override // com.piaggio.bike.ui.authentication.fragment.SignInFragment.Delegate
    public void onClickForgotPassword() {
        startActivity(new Intent(this, (Class<?>) RecoverPasswordActivity.class));
    }

    @Override // com.piaggio.bike.ui.authentication.fragment.SignInFragment.Delegate
    public void onSocialPendingRegistration(Profile profile) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        ActivityExtensionKt.replaceFragment$default(this, R.id.main_container, SignUpFragment.INSTANCE.newInstance(profile), null, 0, 0, 0, 0, false, 252, null);
    }

    @Override // com.piaggio.bike.ui.authentication.fragment.SignUpFragment.Delegate
    public void onSignUpSuccess() {
        new MaterialAlertDialogBuilder(this).setMessage(R.string.sign_up_success_message).setCancelable(false).setPositiveButton(R.string.common_ok, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.authentication.activity.AuthenticationActivity$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.finish();
            }
        }).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.piaggio.bike.ui.authentication.activity.AuthenticationActivity$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f$0.finish();
            }
        }).show();
    }

    @Override // com.piaggio.bike.ui.authentication.fragment.SignUpFragment.Delegate
    public void onSignUpError() {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.WARNING);
        String string = getString(R.string.dialog_title_warning);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.sign_up_error_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        String string3 = getString(R.string.common_ok);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        showCustomDialog(dialogSettings);
    }

    @Override // com.piaggio.bike.ui.authentication.fragment.SignUpFragment.Delegate
    public void onValidationError() {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.WARNING);
        String string = getString(R.string.dialog_title_warning);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.sign_up_error_email_already_exists);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        String string3 = getString(R.string.common_ok);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        showCustomDialog(dialogSettings);
    }

    @Override // com.piaggio.bike.ui.authentication.fragment.SignUpFragment.Delegate
    public void onPendingVerification() {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.WARNING);
        String string = getString(R.string.dialog_title_warning);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.error_sign_in_pending_verification);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        String string3 = getString(R.string.common_ok);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        dialogSettings.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.authentication.activity.AuthenticationActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AuthenticationActivity.onPendingVerification$lambda$0$0(this.f$0);
            }
        });
        showCustomDialog(dialogSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onPendingVerification$lambda$0$0(AuthenticationActivity authenticationActivity) {
        authenticationActivity.finish();
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.ui.authentication.fragment.SignUpFragment.Delegate
    public void onSocialLoginSuccess() {
        finish();
    }

    @Override // com.piaggio.bike.ui.authentication.fragment.SignUpFragment.Delegate
    public void onSocialLoginError() {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.WARNING);
        String string = getString(R.string.dialog_title_warning);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.error_sign_in_invalid_credentials);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        String string3 = getString(R.string.common_ok);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        showCustomDialog(dialogSettings);
    }

    @Override // com.piaggio.bike.ui.authentication.fragment.SignUpFragment.Delegate
    public void onSocialRegistrationFinalizeSuccess() {
        finish();
    }

    @Override // com.piaggio.bike.ui.authentication.fragment.SignUpFragment.Delegate
    public void onSocialRegistrationFinalizeError() {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.WARNING);
        String string = getString(R.string.dialog_title_warning);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.sign_up_finalize_registration_error_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        String string3 = getString(R.string.common_ok);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        showCustomDialog(dialogSettings);
    }

    private final void navigateToRestoreScreen() {
        if (PersistentPreferences.INSTANCE.getRestoreTutorialScreenShown()) {
            return;
        }
        AuthenticationActivity authenticationActivity = this;
        if (UtilsKt.isFreshInstall(authenticationActivity)) {
            TutorialBackupActivity.INSTANCE.start(authenticationActivity);
        }
    }
}

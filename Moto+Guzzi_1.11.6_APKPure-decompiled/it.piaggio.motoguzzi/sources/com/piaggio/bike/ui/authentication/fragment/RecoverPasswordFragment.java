package com.piaggio.bike.ui.authentication.fragment;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.appdoit.utils.form.FormValidator;
import com.appdoit.utils.form.RegexKt;
import com.appdoit.utils.form.ValidationRuleGroup;
import com.appdoit.utils.form.ValidationRuleNotEmpty;
import com.appdoit.utils.form.ValidationRuleRegex;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.data.authentication.AuthenticationManager;
import com.piaggio.bike.data.authentication.GigyaManager;
import com.piaggio.bike.databinding.FragmentRecoverPasswordBinding;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecoverPasswordFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0012\u0013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/piaggio/bike/ui/authentication/fragment/RecoverPasswordFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentRecoverPasswordBinding;", "<init>", "()V", "formValidator", "Lcom/appdoit/utils/form/FormValidator;", "getFormValidator", "()Lcom/appdoit/utils/form/FormValidator;", "onViewCreated", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "actionRecoverPassword", "email", "", "Companion", "MyTextWatcher", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RecoverPasswordFragment extends BaseViewBindingFragment<FragmentRecoverPasswordBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final FormValidator formValidator;

    @JvmStatic
    public static final RecoverPasswordFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.authentication.fragment.RecoverPasswordFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: RecoverPasswordFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentRecoverPasswordBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentRecoverPasswordBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentRecoverPasswordBinding;", 0);
        }

        public final FragmentRecoverPasswordBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentRecoverPasswordBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentRecoverPasswordBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public static final /* synthetic */ FragmentRecoverPasswordBinding access$getViewBinding(RecoverPasswordFragment recoverPasswordFragment) {
        return recoverPasswordFragment.getViewBinding();
    }

    public RecoverPasswordFragment() {
        super(AnonymousClass1.INSTANCE);
        this.formValidator = new FormValidator();
    }

    /* JADX INFO: compiled from: RecoverPasswordFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/authentication/fragment/RecoverPasswordFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/authentication/fragment/RecoverPasswordFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final RecoverPasswordFragment newInstance() {
            return new RecoverPasswordFragment();
        }
    }

    public final FormValidator getFormValidator() {
        return this.formValidator;
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FormValidator formValidator = this.formValidator;
        TextInputEditText recoverPasswordEmailField = getViewBinding().recoverPasswordEmailField;
        Intrinsics.checkNotNullExpressionValue(recoverPasswordEmailField, "recoverPasswordEmailField");
        TextInputLayout recoverPasswordEmailFieldLayout = getViewBinding().recoverPasswordEmailFieldLayout;
        Intrinsics.checkNotNullExpressionValue(recoverPasswordEmailFieldLayout, "recoverPasswordEmailFieldLayout");
        String string = getString(R.string.error_form_not_empty_field);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        TextInputLayout recoverPasswordEmailFieldLayout2 = getViewBinding().recoverPasswordEmailFieldLayout;
        Intrinsics.checkNotNullExpressionValue(recoverPasswordEmailFieldLayout2, "recoverPasswordEmailFieldLayout");
        String string2 = getString(R.string.error_form_invalid_mail_address);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        formValidator.addObjectWithRule(recoverPasswordEmailField, new ValidationRuleGroup(new ValidationRuleNotEmpty(createOnValidationFn(recoverPasswordEmailFieldLayout, string)), new ValidationRuleRegex(RegexKt.REGEX_EMAIL, createOnValidationFn(recoverPasswordEmailFieldLayout2, string2))));
        getViewBinding().recoverPasswordConfirmButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.authentication.fragment.RecoverPasswordFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RecoverPasswordFragment.onViewCreated$lambda$1(this.f$0, view2);
            }
        });
        TextInputEditText textInputEditText = getViewBinding().recoverPasswordEmailField;
        TextInputEditText recoverPasswordEmailField2 = getViewBinding().recoverPasswordEmailField;
        Intrinsics.checkNotNullExpressionValue(recoverPasswordEmailField2, "recoverPasswordEmailField");
        textInputEditText.addTextChangedListener(new MyTextWatcher(this, recoverPasswordEmailField2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(RecoverPasswordFragment recoverPasswordFragment, View view) {
        if (FormValidator.validateAll$default(recoverPasswordFragment.formValidator, null, 1, null)) {
            recoverPasswordFragment.actionRecoverPassword(String.valueOf(recoverPasswordFragment.getViewBinding().recoverPasswordEmailField.getText()));
        }
    }

    private final void actionRecoverPassword(String email) {
        showWaitDialog();
        AuthenticationManager.INSTANCE.recoverPassword(email, new C04591());
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.authentication.fragment.RecoverPasswordFragment$actionRecoverPassword$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RecoverPasswordFragment.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/piaggio/bike/ui/authentication/fragment/RecoverPasswordFragment$actionRecoverPassword$1", "Lcom/piaggio/bike/data/authentication/GigyaManager$OnResetPasswordResult;", "onSuccess", "", "onError", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class C04591 implements GigyaManager.OnResetPasswordResult {
        /* JADX INFO: Access modifiers changed from: private */
        public static final void onError$lambda$1$0(DialogInterface dialogInterface, int i) {
        }

        C04591() {
        }

        @Override // com.piaggio.bike.data.authentication.GigyaManager.OnResetPasswordResult
        public void onSuccess() {
            BaseFragment.dismissWaitDialog$default(RecoverPasswordFragment.this, 0L, 1, null);
            Context context = RecoverPasswordFragment.this.getContext();
            if (context != null) {
                final RecoverPasswordFragment recoverPasswordFragment = RecoverPasswordFragment.this;
                new MaterialAlertDialogBuilder(context).setMessage(R.string.recover_password_success_message).setCancelable(false).setPositiveButton(R.string.common_ok, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.authentication.fragment.RecoverPasswordFragment$actionRecoverPassword$1$$ExternalSyntheticLambda1
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        RecoverPasswordFragment.C04591.onSuccess$lambda$0$0(recoverPasswordFragment, dialogInterface, i);
                    }
                }).show();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onSuccess$lambda$0$0(RecoverPasswordFragment recoverPasswordFragment, DialogInterface dialogInterface, int i) {
            FragmentActivity activity = recoverPasswordFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }

        @Override // com.piaggio.bike.data.authentication.GigyaManager.OnResetPasswordResult
        public void onError() {
            BaseFragment.dismissWaitDialog$default(RecoverPasswordFragment.this, 0L, 1, null);
            Context context = RecoverPasswordFragment.this.getContext();
            if (context != null) {
                new MaterialAlertDialogBuilder(context).setMessage(R.string.recover_password_error_message).setCancelable(false).setPositiveButton(R.string.common_ok, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.authentication.fragment.RecoverPasswordFragment$actionRecoverPassword$1$$ExternalSyntheticLambda0
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        RecoverPasswordFragment.C04591.onError$lambda$1$0(dialogInterface, i);
                    }
                }).show();
            }
        }
    }

    /* JADX INFO: compiled from: RecoverPasswordFragment.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016J*\u0010\u0010\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/piaggio/bike/ui/authentication/fragment/RecoverPasswordFragment$MyTextWatcher;", "Landroid/text/TextWatcher;", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "<init>", "(Lcom/piaggio/bike/ui/authentication/fragment/RecoverPasswordFragment;Landroid/view/View;)V", "getView", "()Landroid/view/View;", "beforeTextChanged", "", "s", "", "start", "", "count", "after", "onTextChanged", "before", "afterTextChanged", "editable", "Landroid/text/Editable;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class MyTextWatcher implements TextWatcher {
        final /* synthetic */ RecoverPasswordFragment this$0;
        private final View view;

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        public MyTextWatcher(RecoverPasswordFragment recoverPasswordFragment, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = recoverPasswordFragment;
            this.view = view;
        }

        public final View getView() {
            return this.view;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            Intrinsics.checkNotNullParameter(editable, "editable");
            if (this.view.getId() == R.id.recover_password_email_field) {
                FormValidator formValidator = this.this$0.getFormValidator();
                TextInputEditText recoverPasswordEmailField = RecoverPasswordFragment.access$getViewBinding(this.this$0).recoverPasswordEmailField;
                Intrinsics.checkNotNullExpressionValue(recoverPasswordEmailField, "recoverPasswordEmailField");
                formValidator.validate(recoverPasswordEmailField);
            }
        }
    }
}

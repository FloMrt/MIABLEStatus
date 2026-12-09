package com.piaggio.bike.ui.user;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.appdoit.utils.form.FormValidator;
import com.appdoit.utils.form.ValidationRuleNotEmpty;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.gigya.android.sdk.GigyaDefinitions;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.remote.entity.response.DeleteAccountResponse;
import com.piaggio.bike.data.sos.SosManager;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.databinding.FragmentDeleteAccountBinding;
import com.piaggio.bike.databinding.FragmentEmptyStateBinding;
import com.piaggio.bike.ui.authentication.activity.AuthenticationActivity;
import com.piaggio.bike.ui.commons.DialogSettings;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.CharsKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import timber.log.Timber;

/* JADX INFO: compiled from: DeleteAccountFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J$\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010&\u001a\u00020\u001dH\u0002J\u001a\u0010'\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010)\u001a\u00020\u001dH\u0016J\b\u0010*\u001a\u00020\u001dH\u0002J\b\u0010+\u001a\u00020\u001dH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006-"}, d2 = {"Lcom/piaggio/bike/ui/user/DeleteAccountFragment;", "Lcom/piaggio/bike/base/BaseFragment;", "<init>", "()V", "binding", "Lcom/piaggio/bike/databinding/FragmentDeleteAccountBinding;", "emptyBinding", "Lcom/piaggio/bike/databinding/FragmentEmptyStateBinding;", "userViewModel", "Lcom/piaggio/bike/ui/user/UserViewModel;", "getUserViewModel", "()Lcom/piaggio/bike/ui/user/UserViewModel;", "userViewModel$delegate", "Lkotlin/Lazy;", "appStatus", "Lcom/piaggio/bike/data/DataManager$AppStatus;", "formValidator", "Lcom/appdoit/utils/form/FormValidator;", GigyaDefinitions.AccountProfileExtraFields.USERNAME, "", "email", "userId", "sosManager", "Lcom/piaggio/bike/data/sos/SosManager;", "getSosManager", "()Lcom/piaggio/bike/data/sos/SosManager;", "setSosManager", "(Lcom/piaggio/bike/data/sos/SosManager;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "setupLayout", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "onDestroyView", "deleteAccount", "showDialogNameNotMatch", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class DeleteAccountFragment extends Hilt_DeleteAccountFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int HOME_ID = 101;
    private static final String STATUS = "user deleted successfully";
    private DataManager.AppStatus appStatus;
    private FragmentDeleteAccountBinding binding;
    private String email;
    private FragmentEmptyStateBinding emptyBinding;
    private final FormValidator formValidator;

    @Inject
    public SosManager sosManager;
    private String userId;

    /* JADX INFO: renamed from: userViewModel$delegate, reason: from kotlin metadata */
    private final Lazy userViewModel;
    private String username;

    /* JADX INFO: compiled from: DeleteAccountFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DataManager.AppStatus.values().length];
            try {
                iArr[DataManager.AppStatus.GUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static final DeleteAccountFragment newInstance() {
        return INSTANCE.newInstance();
    }

    public DeleteAccountFragment() {
        final DeleteAccountFragment deleteAccountFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.user.DeleteAccountFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return deleteAccountFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.user.DeleteAccountFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) function0.invoke();
            }
        });
        final Function0 function1 = null;
        this.userViewModel = FragmentViewModelLazyKt.createViewModelLazy(deleteAccountFragment, Reflection.getOrCreateKotlinClass(UserViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.user.DeleteAccountFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.user.DeleteAccountFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function2 = function1;
                if (function2 != null && (creationExtras = (CreationExtras) function2.invoke()) != null) {
                    return creationExtras;
                }
                ViewModelStoreOwner viewModelStoreOwnerM178viewModels$lambda1 = FragmentViewModelLazyKt.m178viewModels$lambda1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM178viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM178viewModels$lambda1 : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.user.DeleteAccountFragment$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory;
                ViewModelStoreOwner viewModelStoreOwnerM178viewModels$lambda1 = FragmentViewModelLazyKt.m178viewModels$lambda1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM178viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM178viewModels$lambda1 : null;
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? deleteAccountFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
        this.formValidator = new FormValidator();
        this.username = "";
        this.email = "";
        this.userId = "";
    }

    private final UserViewModel getUserViewModel() {
        return (UserViewModel) this.userViewModel.getValue();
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

    /* JADX INFO: compiled from: DeleteAccountFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/user/DeleteAccountFragment$Companion;", "", "<init>", "()V", "HOME_ID", "", "STATUS", "", "newInstance", "Lcom/piaggio/bike/ui/user/DeleteAccountFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final DeleteAccountFragment newInstance() {
            return new DeleteAccountFragment();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FlowLiveDataConversions.asLiveData$default(getUserViewModel().getDeleteAccountResult(), (CoroutineContext) null, 0L, 3, (Object) null).observe(this, new Observer() { // from class: com.piaggio.bike.ui.user.DeleteAccountFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeleteAccountFragment.onCreate$lambda$0(this.f$0, (DeleteAccountResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(DeleteAccountFragment deleteAccountFragment, DeleteAccountResult deleteAccountResult) {
        if (deleteAccountResult == null) {
            return;
        }
        if (deleteAccountResult.getLoading()) {
            deleteAccountFragment.showWaitDialog();
        } else {
            BaseFragment.dismissWaitDialog$default(deleteAccountFragment, 0L, 1, null);
        }
        DeleteAccountView success = deleteAccountResult.getSuccess();
        DeleteAccountResponse deleteAccountResponse = success != null ? success.getDeleteAccountResponse() : null;
        String error = deleteAccountResult.getError();
        if (deleteAccountResponse != null) {
            Timber.INSTANCE.d(deleteAccountResponse.toString(), new Object[0]);
            if (Intrinsics.areEqual(deleteAccountResponse.getStatus(), STATUS)) {
                FlowKt.launchIn(FlowKt.onEach(FlowKt.onCompletion(FlowKt.onStart(FlowKt.flowOn(FlowKt.flow(new DeleteAccountFragment$onCreate$1$1(deleteAccountFragment, null)), Dispatchers.getIO()), new DeleteAccountFragment$onCreate$1$2(deleteAccountFragment, null)), new DeleteAccountFragment$onCreate$1$3(deleteAccountFragment, null)), new DeleteAccountFragment$onCreate$1$4(deleteAccountFragment, null)), LifecycleOwnerKt.getLifecycleScope(deleteAccountFragment));
            } else {
                DialogSettings dialogSettings = new DialogSettings();
                dialogSettings.setType(DialogSettings.Type.ERROR);
                String string = deleteAccountFragment.getString(R.string.delete_account_fail_alert_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                dialogSettings.setTitle(string);
                String string2 = deleteAccountFragment.getString(R.string.delete_account_fail_alert_message);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                dialogSettings.setMessage(string2);
                String string3 = deleteAccountFragment.getString(R.string.common_ok);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                dialogSettings.setPositiveButtonLabel(string3);
                deleteAccountFragment.showCustomDialog(dialogSettings);
            }
        }
        if (error != null) {
            Timber.INSTANCE.d(error.toString(), new Object[0]);
            DialogSettings dialogSettings2 = new DialogSettings();
            dialogSettings2.setType(DialogSettings.Type.ERROR);
            String string4 = deleteAccountFragment.getString(R.string.delete_account_fail_alert_title);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            dialogSettings2.setTitle(string4);
            String string5 = deleteAccountFragment.getString(R.string.delete_account_fail_alert_message);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            dialogSettings2.setMessage(string5);
            String string6 = deleteAccountFragment.getString(R.string.common_ok);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            dialogSettings2.setPositiveButtonLabel(string6);
            deleteAccountFragment.showCustomDialog(dialogSettings2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DataManager.AppStatus appStatus = DataManager.INSTANCE.getAppStatus();
        this.appStatus = appStatus;
        if (appStatus == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appStatus");
            appStatus = null;
        }
        if (WhenMappings.$EnumSwitchMapping$0[appStatus.ordinal()] == 1) {
            FragmentEmptyStateBinding fragmentEmptyStateBindingInflate = FragmentEmptyStateBinding.inflate(getLayoutInflater(), container, false);
            fragmentEmptyStateBindingInflate.emptyStateTitle.setText(getString(R.string.empty_state_profile_guest_title));
            fragmentEmptyStateBindingInflate.emptyStateDescription.setText(getString(R.string.empty_state_profile_guest_description));
            fragmentEmptyStateBindingInflate.emptyStateAction.setText(getString(R.string.empty_state_profile_guest_action_button));
            fragmentEmptyStateBindingInflate.emptyStateAction.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.user.DeleteAccountFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DeleteAccountFragment.onCreateView$lambda$0$0(this.f$0, view);
                }
            });
            AppBarLayout root = fragmentEmptyStateBindingInflate.toolbarLayout.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            BaseFragment.spacingWithStatusBar$default(this, root, false, 0, 6, null);
            this.emptyBinding = fragmentEmptyStateBindingInflate;
            Intrinsics.checkNotNull(fragmentEmptyStateBindingInflate);
            LinearLayout root2 = fragmentEmptyStateBindingInflate.getRoot();
            Intrinsics.checkNotNull(root2);
            return root2;
        }
        FragmentDeleteAccountBinding fragmentDeleteAccountBindingInflate = FragmentDeleteAccountBinding.inflate(inflater, container, false);
        this.binding = fragmentDeleteAccountBindingInflate;
        Intrinsics.checkNotNull(fragmentDeleteAccountBindingInflate);
        AppBarLayout root3 = fragmentDeleteAccountBindingInflate.toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
        BaseFragment.spacingWithStatusBar$default(this, root3, false, 0, 6, null);
        setupLayout();
        FragmentDeleteAccountBinding fragmentDeleteAccountBinding = this.binding;
        Intrinsics.checkNotNull(fragmentDeleteAccountBinding);
        RelativeLayout root4 = fragmentDeleteAccountBinding.getRoot();
        Intrinsics.checkNotNull(root4);
        return root4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$0(DeleteAccountFragment deleteAccountFragment, View view) {
        AuthenticationActivity.Companion companion = AuthenticationActivity.INSTANCE;
        Context contextRequireContext = deleteAccountFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        companion.start(contextRequireContext);
    }

    private final void setupLayout() {
        final FragmentDeleteAccountBinding fragmentDeleteAccountBinding = this.binding;
        if (fragmentDeleteAccountBinding != null) {
            fragmentDeleteAccountBinding.imvBackDeleteAccount.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.user.DeleteAccountFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DeleteAccountFragment.setupLayout$lambda$0$0(this.f$0, view);
                }
            });
            fragmentDeleteAccountBinding.btnDeleteAccount.setEnabled(false);
            fragmentDeleteAccountBinding.btnDeleteAccount.setBackground(getResources().getDrawable(R.drawable.bg_btn_delete_account_disable));
            fragmentDeleteAccountBinding.tvDeleteAccount.setTextColor(getResources().getColor(R.color.gray_2));
            fragmentDeleteAccountBinding.btnDeleteAccount.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.user.DeleteAccountFragment$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DeleteAccountFragment.setupLayout$lambda$0$1(fragmentDeleteAccountBinding, this, view);
                }
            });
            User currentUser = DataManager.INSTANCE.getCurrentUser();
            if (currentUser != null) {
                this.username = currentUser.getName();
                this.email = currentUser.getEmail();
                this.userId = currentUser.getId();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupLayout$lambda$0$0(DeleteAccountFragment deleteAccountFragment, View view) {
        deleteAccountFragment.getParentFragmentManager().popBackStack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupLayout$lambda$0$1(FragmentDeleteAccountBinding fragmentDeleteAccountBinding, DeleteAccountFragment deleteAccountFragment, View view) {
        String lowerCase;
        String string;
        Editable text = fragmentDeleteAccountBinding.edtProfileName.getText();
        String lowerCase2 = null;
        if (text == null || (string = text.toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        String str = deleteAccountFragment.username;
        if (str != null) {
            lowerCase2 = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        }
        if (Intrinsics.areEqual(lowerCase, lowerCase2)) {
            deleteAccountFragment.deleteAccount();
        } else {
            deleteAccountFragment.showDialogNameNotMatch();
        }
    }

    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        final FragmentDeleteAccountBinding fragmentDeleteAccountBinding = this.binding;
        if (fragmentDeleteAccountBinding != null) {
            FormValidator formValidator = this.formValidator;
            TextInputEditText edtProfileName = fragmentDeleteAccountBinding.edtProfileName;
            Intrinsics.checkNotNullExpressionValue(edtProfileName, "edtProfileName");
            TextInputLayout deleteAccountProfileFieldLayout = fragmentDeleteAccountBinding.deleteAccountProfileFieldLayout;
            Intrinsics.checkNotNullExpressionValue(deleteAccountProfileFieldLayout, "deleteAccountProfileFieldLayout");
            String string = getString(R.string.error_form_not_empty_field);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            formValidator.addObjectWithRule(edtProfileName, new ValidationRuleNotEmpty(createOnValidationFn(deleteAccountProfileFieldLayout, string)));
            TextInputEditText edtProfileName2 = fragmentDeleteAccountBinding.edtProfileName;
            Intrinsics.checkNotNullExpressionValue(edtProfileName2, "edtProfileName");
            edtProfileName2.addTextChangedListener(new TextWatcher() { // from class: com.piaggio.bike.ui.user.DeleteAccountFragment$onViewCreated$lambda$0$$inlined$doAfterTextChanged$1
                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence text, int start, int before, int count) {
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s) {
                    String lowerCase;
                    String string2;
                    FormValidator formValidator2 = this.this$0.formValidator;
                    TextInputEditText edtProfileName3 = fragmentDeleteAccountBinding.edtProfileName;
                    Intrinsics.checkNotNullExpressionValue(edtProfileName3, "edtProfileName");
                    formValidator2.validate(edtProfileName3);
                    Editable text = fragmentDeleteAccountBinding.edtProfileName.getText();
                    String lowerCase2 = null;
                    if (text == null || (string2 = text.toString()) == null) {
                        lowerCase = null;
                    } else {
                        lowerCase = string2.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    }
                    String str = this.this$0.username;
                    if (str != null) {
                        lowerCase2 = str.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    }
                    if (Intrinsics.areEqual(lowerCase, lowerCase2)) {
                        fragmentDeleteAccountBinding.btnDeleteAccount.setBackground(this.this$0.getResources().getDrawable(R.drawable.bg_btn_delete_account_enable));
                        fragmentDeleteAccountBinding.tvDeleteAccount.setTextColor(this.this$0.getResources().getColor(R.color.white));
                        fragmentDeleteAccountBinding.btnDeleteAccount.setEnabled(true);
                        return;
                    }
                    fragmentDeleteAccountBinding.btnDeleteAccount.setBackground(this.this$0.getResources().getDrawable(R.drawable.bg_btn_delete_account_disable));
                    fragmentDeleteAccountBinding.tvDeleteAccount.setTextColor(this.this$0.getResources().getColor(R.color.gray_2));
                    if (Intrinsics.areEqual(String.valueOf(fragmentDeleteAccountBinding.edtProfileName.getText()), "")) {
                        fragmentDeleteAccountBinding.btnDeleteAccount.setEnabled(false);
                        fragmentDeleteAccountBinding.btnDeleteAccount.setBackground(this.this$0.getResources().getDrawable(R.drawable.bg_btn_delete_account_disable));
                        fragmentDeleteAccountBinding.tvDeleteAccount.setTextColor(this.this$0.getResources().getColor(R.color.gray_2));
                    } else {
                        fragmentDeleteAccountBinding.btnDeleteAccount.setEnabled(true);
                        fragmentDeleteAccountBinding.btnDeleteAccount.setBackground(this.this$0.getResources().getDrawable(R.drawable.bg_btn_delete_account_enable));
                        fragmentDeleteAccountBinding.tvDeleteAccount.setTextColor(this.this$0.getResources().getColor(R.color.white));
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.binding = null;
        this.emptyBinding = null;
        super.onDestroyView();
    }

    private final void deleteAccount() {
        String strValueOf;
        String string = requireContext().getString(R.string.brand);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        final String lowerCase = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() > 0) {
            StringBuilder sb = new StringBuilder();
            char cCharAt = lowerCase.charAt(0);
            if (Character.isLowerCase(cCharAt)) {
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                strValueOf = CharsKt.titlecase(cCharAt, locale);
            } else {
                strValueOf = String.valueOf(cCharAt);
            }
            sb.append((Object) strValueOf);
            String strSubstring = lowerCase.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            lowerCase = sb.toString();
        }
        DialogSettings dialogSettings = new DialogSettings();
        String string2 = getString(R.string.delete_account_confirm_alert_title);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setTitle(string2);
        String string3 = getString(R.string.delete_account_confirm_alert_message);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setMessage(string3);
        String string4 = getString(R.string.confirm_delete);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string4);
        dialogSettings.setNegativeButtonLabel(getString(R.string.cancel_delete));
        dialogSettings.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.user.DeleteAccountFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeleteAccountFragment.deleteAccount$lambda$1$0(this.f$0, lowerCase);
            }
        });
        showCustomDialog(dialogSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteAccount$lambda$1$0(DeleteAccountFragment deleteAccountFragment, String str) {
        deleteAccountFragment.getUserViewModel().deleteUser(str, String.valueOf(deleteAccountFragment.email), String.valueOf(deleteAccountFragment.userId));
        return Unit.INSTANCE;
    }

    private final void showDialogNameNotMatch() {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.ERROR);
        String string = getString(R.string.delete_account_fail_alert_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.delete_account_name_not_match);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        String string3 = getString(R.string.delete_account_fail_alert_confirm_button);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        showCustomDialog(dialogSettings);
    }
}

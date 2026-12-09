package com.piaggio.bike.ui.sos.fallevent;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.FlowExtKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;
import androidx.work.WorkRequest;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.common.api.ResolvableApiException;
import com.here.posclient.PositionEstimate;
import com.onesignal.location.internal.common.LocationConstants;
import com.piaggio.bike.PiaggioApplication;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.base.IndicatorState;
import com.piaggio.bike.data.sos.SosObserverManager;
import com.piaggio.bike.data.worker.SOSFallReportWorker;
import com.piaggio.bike.databinding.FragmentSosFallEventBinding;
import com.piaggio.bike.ui.commons.DialogSettings;
import com.piaggio.bike.ui.sos.SosEventActivity;
import com.piaggio.bike.ui.sos.contact.adapter.SosContactAdapter;
import com.piaggio.bike.ui.sos.exception.CannotGetLocationException;
import com.piaggio.bike.ui.sos.exception.EmptyContactsException;
import com.piaggio.bike.ui.sos.exception.MissingLocationPermissionException;
import com.piaggio.bike.ui.sos.exception.VehicleDisconnectException;
import com.piaggio.bike.ui.sos.model.SosConnection;
import com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import com.piaggio.bike.utils.extension.ContextExtensionKt;
import com.piaggio.bike.utils.itemdecoration.InsetDividerDecoration;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: SosFallEventFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u001a\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010\"\u001a\u00020\u001cH\u0016J\b\u0010#\u001a\u00020\u001cH\u0016J\b\u0010$\u001a\u00020\u001cH\u0016J\b\u0010%\u001a\u00020\u001cH\u0016J\u0010\u0010&\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020(H\u0015J\u0010\u0010)\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020+H\u0002J\u0016\u0010,\u001a\u00020\u001c2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00130.H\u0002J\b\u0010/\u001a\u00020\u001cH\u0002J\u0014\u00100\u001a\u00020\u001c2\n\b\u0002\u00101\u001a\u0004\u0018\u000102H\u0002J\b\u00103\u001a\u00020\u001cH\u0002J\b\u00104\u001a\u00020\u001cH\u0002J\b\u00105\u001a\u00020\u001cH\u0002R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0002\b\u0003\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0014\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0017 \u0018*\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00160\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0019\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u001a0\u001a0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentSosFallEventBinding;", "<init>", "()V", "sosObserverManager", "Lcom/piaggio/bike/data/sos/SosObserverManager;", "getSosObserverManager", "()Lcom/piaggio/bike/data/sos/SosObserverManager;", "setSosObserverManager", "(Lcom/piaggio/bike/data/sos/SosObserverManager;)V", "viewModel", "Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel;", "getViewModel", "()Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "sosContactAdapter", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/piaggio/bike/ui/sos/model/SosConnection;", "requestPermissionsLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "", "kotlin.jvm.PlatformType", "enableSettingLocationLauncher", "Landroidx/activity/result/IntentSenderRequest;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onFragmentCreated", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "bindView", "onBackPressedFragment", "onDestroyView", "bindState", "onErrorState", "error", "Lcom/piaggio/bike/base/IndicatorState$Error;", "showRemainingTime", "remainingTime", "", "showContacts", "contacts", "", "showCancelAlertConfirmDialog", "navigateToSendAlertScreen", "destination", "Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel$UiDestination$SentEvent;", "setStatusBarBlack", "clearStatusBarFlag", "triggerSOSFallWorker", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class SosFallEventFragment extends Hilt_SosFallEventFragment<FragmentSosFallEventBinding> {
    private static final String ARG_SOS_ERROR = "ARG_SOS_ERROR";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ActivityResultLauncher<IntentSenderRequest> enableSettingLocationLauncher;
    private final ActivityResultLauncher<String[]> requestPermissionsLauncher;
    private ListAdapter<SosConnection, ?> sosContactAdapter;

    @Inject
    public SosObserverManager sosObserverManager;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: compiled from: SosFallEventFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WorkInfo.State.values().length];
            try {
                iArr[WorkInfo.State.ENQUEUED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkInfo.State.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WorkInfo.State.SUCCEEDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WorkInfo.State.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WorkInfo.State.BLOCKED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[WorkInfo.State.CANCELLED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static final SosFallEventFragment newInstance() {
        return INSTANCE.newInstance();
    }

    @JvmStatic
    public static final SosFallEventFragment newInstance(Throwable th) {
        return INSTANCE.newInstance(th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentSosFallEventBinding access$getViewBinding(SosFallEventFragment sosFallEventFragment) {
        return (FragmentSosFallEventBinding) sosFallEventFragment.getViewBinding();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: SosFallEventFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentSosFallEventBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentSosFallEventBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentSosFallEventBinding;", 0);
        }

        public final FragmentSosFallEventBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentSosFallEventBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentSosFallEventBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public SosFallEventFragment() {
        super(AnonymousClass1.INSTANCE);
        final SosFallEventFragment sosFallEventFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return sosFallEventFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(sosFallEventFragment, Reflection.getOrCreateKotlinClass(SosFallEventViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$special$$inlined$viewModels$default$5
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
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? sosFallEventFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
        ActivityResultLauncher<String[]> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), new ActivityResultCallback() { // from class: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$$ExternalSyntheticLambda1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                SosFallEventFragment.requestPermissionsLauncher$lambda$0(this.f$0, (Map) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.requestPermissionsLauncher = activityResultLauncherRegisterForActivityResult;
        ActivityResultLauncher<IntentSenderRequest> activityResultLauncherRegisterForActivityResult2 = registerForActivityResult(new ActivityResultContracts.StartIntentSenderForResult(), new ActivityResultCallback() { // from class: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$$ExternalSyntheticLambda2
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                SosFallEventFragment.enableSettingLocationLauncher$lambda$0(this.f$0, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult2, "registerForActivityResult(...)");
        this.enableSettingLocationLauncher = activityResultLauncherRegisterForActivityResult2;
    }

    public final SosObserverManager getSosObserverManager() {
        SosObserverManager sosObserverManager = this.sosObserverManager;
        if (sosObserverManager != null) {
            return sosObserverManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sosObserverManager");
        return null;
    }

    public final void setSosObserverManager(SosObserverManager sosObserverManager) {
        Intrinsics.checkNotNullParameter(sosObserverManager, "<set-?>");
        this.sosObserverManager = sosObserverManager;
    }

    private final SosFallEventViewModel getViewModel() {
        return (SosFallEventViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPermissionsLauncher$lambda$0(final SosFallEventFragment sosFallEventFragment, Map permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Set setEntrySet = permissions.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            if (!((Boolean) ((Map.Entry) obj).getValue()).booleanValue()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            sosFallEventFragment.getViewModel().action(SosFallEventViewModel.UiAction.SendAlert.INSTANCE);
        } else {
            sosFallEventFragment.showErrorDialog(R.string.sos_send_alert_error_cannot_get_location, new Function0() { // from class: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SosFallEventFragment.requestPermissionsLauncher$lambda$0$1(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestPermissionsLauncher$lambda$0$1(SosFallEventFragment sosFallEventFragment) {
        sosFallEventFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enableSettingLocationLauncher$lambda$0(final SosFallEventFragment sosFallEventFragment, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getResultCode() == -1) {
            sosFallEventFragment.getViewModel().action(SosFallEventViewModel.UiAction.SendAlert.INSTANCE);
        } else {
            sosFallEventFragment.showErrorDialog(R.string.sos_send_alert_error_cannot_get_location, new Function0() { // from class: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SosFallEventFragment.enableSettingLocationLauncher$lambda$0$0(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit enableSettingLocationLauncher$lambda$0$0(SosFallEventFragment sosFallEventFragment) {
        sosFallEventFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: SosFallEventFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventFragment$Companion;", "", "<init>", "()V", SosFallEventFragment.ARG_SOS_ERROR, "", "newInstance", "Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventFragment;", "throwable", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final SosFallEventFragment newInstance() {
            return new SosFallEventFragment();
        }

        @JvmStatic
        public final SosFallEventFragment newInstance(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            SosFallEventFragment sosFallEventFragment = new SosFallEventFragment();
            sosFallEventFragment.setArguments(BundleKt.bundleOf(TuplesKt.to(SosFallEventFragment.ARG_SOS_ERROR, throwable)));
            return sosFallEventFragment;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setShouldOverrideOnBackPressed(true);
        setStatusBarBlack();
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void onFragmentCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onFragmentCreated(view, savedInstanceState);
        bindIndicatorEvent(getViewModel());
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(ARG_SOS_ERROR) : null;
        Throwable th = serializable instanceof Throwable ? (Throwable) serializable : null;
        if (th != null) {
            onErrorState(new IndicatorState.Error(th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        SosFallEventFragment sosFallEventFragment = this;
        ConstraintLayout clHeader = ((FragmentSosFallEventBinding) getViewBinding()).clHeader;
        Intrinsics.checkNotNullExpressionValue(clHeader, "clHeader");
        BaseFragment.spacingWithStatusBar$default(sosFallEventFragment, clHeader, false, 0, 6, null);
        LinearLayout llEC = ((FragmentSosFallEventBinding) getViewBinding()).llEC;
        Intrinsics.checkNotNullExpressionValue(llEC, "llEC");
        BaseFragment.spacingWithNavigationBar$default(sosFallEventFragment, llEC, false, 2, null);
        RecyclerView recyclerView = ((FragmentSosFallEventBinding) getViewBinding()).rvContacts;
        SosContactAdapter sosContactAdapter = new SosContactAdapter(false, null, 2, 0 == true ? 1 : 0);
        this.sosContactAdapter = sosContactAdapter;
        recyclerView.setAdapter(sosContactAdapter);
        recyclerView.addItemDecoration(new InsetDividerDecoration(recyclerView.getContext().getResources().getDimensionPixelSize(com.appdoit.utils.R.dimen.dimen1dp), Color.parseColor("#EEEEEE"), 0, 0, 0, 28, null));
        ((FragmentSosFallEventBinding) getViewBinding()).layoutTimeProgress.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.showCancelAlertConfirmDialog();
            }
        });
        ((FragmentSosFallEventBinding) getViewBinding()).btnClose.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SosFallEventFragment.bindView$lambda$2(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$2(SosFallEventFragment sosFallEventFragment, View view) {
        WorkManager.getInstance(sosFallEventFragment.requireContext()).cancelUniqueWork(SOSFallReportWorker.WORKER_NAME);
        sosFallEventFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
    }

    @Override // com.piaggio.bike.base.BaseFragment
    public void onBackPressedFragment() {
        showCancelAlertConfirmDialog();
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        WorkManager.getInstance(requireContext()).cancelUniqueWork(SOSFallReportWorker.WORKER_NAME);
        setShouldOverrideOnBackPressed(false);
        super.onDestroyView();
        clearStatusBarFlag();
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindState() {
        final StateFlow<SosFallEventViewModel.UiState> uiState = getViewModel().getUiState();
        SosFallEventFragment sosFallEventFragment = this;
        FlowKt.launchIn(FlowKt.onEach(new Flow<Integer>() { // from class: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$$inlined$mapNotNull$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Integer> flowCollector, Continuation continuation) {
                Object objCollect = uiState.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$$inlined$mapNotNull$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$$inlined$mapNotNull$1$2", f = "SosFallEventFragment.kt", i = {0, 0, 0, 0, 0, 0}, l = {52}, m = "emit", n = {"value", "$completion", "value", "$this$mapNotNull_u24lambda_u246", "transformed", "$i$a$-unsafeTransform-FlowKt__TransformKt$mapNotNull$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        Integer numBoxInt = Boxing.boxInt(((SosFallEventViewModel.UiState) obj).getRemainingTime());
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(numBoxInt);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(numBoxInt, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = anonymousClass1.I$0;
                        Object obj3 = anonymousClass1.L$2;
                        Object obj4 = anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }
        }, new AnonymousClass2(this)), LifecycleOwnerKt.getLifecycleScope(sosFallEventFragment));
        final StateFlow<SosFallEventViewModel.UiState> uiState2 = getViewModel().getUiState();
        FlowKt.launchIn(FlowKt.onEach(new Flow<List<? extends SosConnection>>() { // from class: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$$inlined$mapNotNull$2
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super List<? extends SosConnection>> flowCollector, Continuation continuation) {
                Object objCollect = uiState2.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$$inlined$mapNotNull$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$$inlined$mapNotNull$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$$inlined$mapNotNull$2$2", f = "SosFallEventFragment.kt", i = {0, 0, 0, 0, 0, 0}, l = {52}, m = "emit", n = {"value", "$completion", "value", "$this$mapNotNull_u24lambda_u246", "transformed", "$i$a$-unsafeTransform-FlowKt__TransformKt$mapNotNull$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        List<SosConnection> contacts = ((SosFallEventViewModel.UiState) obj).getContacts();
                        if (contacts != null) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(contacts);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(contacts, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = anonymousClass1.I$0;
                        Object obj3 = anonymousClass1.L$2;
                        Object obj4 = anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }
        }, new AnonymousClass4(this)), LifecycleOwnerKt.getLifecycleScope(sosFallEventFragment));
        final StateFlow<SosFallEventViewModel.UiState> uiState3 = getViewModel().getUiState();
        FlowKt.launchIn(FlowKt.onEach(new Flow<SosFallEventViewModel.UiState>() { // from class: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$$inlined$filter$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super SosFallEventViewModel.UiState> flowCollector, Continuation continuation) {
                Object objCollect = uiState3.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$$inlined$filter$1$2", f = "SosFallEventFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        if (((SosFallEventViewModel.UiState) obj).getTriggerSOSFallWorker()) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = anonymousClass1.I$0;
                        Object obj3 = anonymousClass1.L$2;
                        Object obj4 = anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }
        }, new AnonymousClass6(null)), LifecycleOwnerKt.getLifecycleScope(sosFallEventFragment));
        final SharedFlow<SosFallEventViewModel.UiDestination> uiDestination = getViewModel().getUiDestination();
        Flow<Object> flow = new Flow<Object>() { // from class: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$$inlined$filterIsInstance$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = uiDestination.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$$inlined$filterIsInstance$1$2", f = "SosFallEventFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        if (obj instanceof SosFallEventViewModel.UiDestination.SentEvent) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = anonymousClass1.I$0;
                        Object obj3 = anonymousClass1.L$2;
                        Object obj4 = anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }
        };
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        FlowKt.launchIn(FlowKt.onEach(FlowExtKt.flowWithLifecycle(flow, lifecycle, Lifecycle.State.STARTED), new AnonymousClass7(this)), LifecycleOwnerKt.getLifecycleScope(sosFallEventFragment));
        final SharedFlow<SosFallEventViewModel.UiDestination> uiDestination2 = getViewModel().getUiDestination();
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$$inlined$filterIsInstance$2
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = uiDestination2.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$$inlined$filterIsInstance$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$$inlined$filterIsInstance$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$$inlined$filterIsInstance$2$2", f = "SosFallEventFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        if (obj instanceof SosFallEventViewModel.UiDestination.Back) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = anonymousClass1.I$0;
                        Object obj3 = anonymousClass1.L$2;
                        Object obj4 = anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }
        }, new AnonymousClass8(null)), LifecycleOwnerKt.getLifecycleScope(sosFallEventFragment));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$2, reason: invalid class name */
    /* JADX INFO: compiled from: SosFallEventFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function2<Integer, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass2(Object obj) {
            super(2, obj, SosFallEventFragment.class, "showRemainingTime", "showRemainingTime(I)V", 4);
        }

        public final Object invoke(int i, Continuation<? super Unit> continuation) {
            return SosFallEventFragment.bindState$showRemainingTime((SosFallEventFragment) this.receiver, i, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Unit> continuation) {
            return invoke(num.intValue(), continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$showRemainingTime(SosFallEventFragment sosFallEventFragment, int i, Continuation continuation) {
        sosFallEventFragment.showRemainingTime(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$4, reason: invalid class name */
    /* JADX INFO: compiled from: SosFallEventFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass4 extends AdaptedFunctionReference implements Function2<List<? extends SosConnection>, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass4(Object obj) {
            super(2, obj, SosFallEventFragment.class, "showContacts", "showContacts(Ljava/util/List;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(List<? extends SosConnection> list, Continuation<? super Unit> continuation) {
            return invoke2((List<SosConnection>) list, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(List<SosConnection> list, Continuation<? super Unit> continuation) {
            return SosFallEventFragment.bindState$showContacts((SosFallEventFragment) this.receiver, list, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$showContacts(SosFallEventFragment sosFallEventFragment, List list, Continuation continuation) {
        sosFallEventFragment.showContacts(list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$6, reason: invalid class name */
    /* JADX INFO: compiled from: SosFallEventFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel$UiState;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$6", f = "SosFallEventFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass6 extends SuspendLambda implements Function2<SosFallEventViewModel.UiState, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass6(Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SosFallEventFragment.this.new AnonymousClass6(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SosFallEventViewModel.UiState uiState, Continuation<? super Unit> continuation) {
            return ((AnonymousClass6) create(uiState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BaseFragment.dismissWaitDialog$default(SosFallEventFragment.this, 0L, 1, null);
            SosFallEventFragment.access$getViewBinding(SosFallEventFragment.this).tvTitle.setText(SosFallEventFragment.this.getString(R.string.sos_send_alert_pending));
            SosFallEventFragment.access$getViewBinding(SosFallEventFragment.this).tvNotify.setText(SosFallEventFragment.this.getString(R.string.sos_send_alert_pending_content));
            SosFallEventFragment.access$getViewBinding(SosFallEventFragment.this).layoutTime.setVisibility(4);
            SosFallEventFragment.access$getViewBinding(SosFallEventFragment.this).tvCancel.setVisibility(4);
            SosFallEventFragment.access$getViewBinding(SosFallEventFragment.this).progressBar.setVisibility(4);
            SosFallEventFragment.access$getViewBinding(SosFallEventFragment.this).btnClose.setVisibility(0);
            SosFallEventFragment.access$getViewBinding(SosFallEventFragment.this).layoutTimeProgress.setEnabled(false);
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(SosFallEventFragment.this.requireContext(), R.anim.rotate);
            animationLoadAnimation.setInterpolator(new LinearInterpolator());
            animationLoadAnimation.setRepeatCount(-1);
            animationLoadAnimation.setDuration(1400L);
            SosFallEventFragment.access$getViewBinding(SosFallEventFragment.this).ivLoader.startAnimation(animationLoadAnimation);
            SosFallEventFragment.this.triggerSOSFallWorker();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$7, reason: invalid class name */
    /* JADX INFO: compiled from: SosFallEventFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass7 extends AdaptedFunctionReference implements Function2<SosFallEventViewModel.UiDestination.SentEvent, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass7(Object obj) {
            super(2, obj, SosFallEventFragment.class, "navigateToSendAlertScreen", "navigateToSendAlertScreen(Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel$UiDestination$SentEvent;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SosFallEventViewModel.UiDestination.SentEvent sentEvent, Continuation<? super Unit> continuation) {
            return SosFallEventFragment.bindState$navigateToSendAlertScreen((SosFallEventFragment) this.receiver, sentEvent, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$navigateToSendAlertScreen(SosFallEventFragment sosFallEventFragment, SosFallEventViewModel.UiDestination.SentEvent sentEvent, Continuation continuation) {
        sosFallEventFragment.navigateToSendAlertScreen(sentEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$8, reason: invalid class name */
    /* JADX INFO: compiled from: SosFallEventFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel$UiDestination$Back;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$bindState$8", f = "SosFallEventFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass8 extends SuspendLambda implements Function2<SosFallEventViewModel.UiDestination.Back, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass8(Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SosFallEventFragment.this.new AnonymousClass8(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SosFallEventViewModel.UiDestination.Back back, Continuation<? super Unit> continuation) {
            return ((AnonymousClass8) create(back, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SosFallEventFragment.this.requireActivity().getOnBackPressedDispatcher().onBackPressed();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    protected void onErrorState(IndicatorState.Error error) {
        List<SosConnection> currentList;
        String recipientPhone;
        Intrinsics.checkNotNullParameter(error, "error");
        final SosConnection sosConnection = null;
        Object obj = null;
        sosConnection = null;
        BaseFragment.dismissWaitDialog$default(this, 0L, 1, null);
        if (error.getThrowable() instanceof MissingLocationPermissionException) {
            this.requestPermissionsLauncher.launch(new String[]{LocationConstants.ANDROID_COARSE_LOCATION_PERMISSION_STRING, LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING});
            return;
        }
        if ((error.getThrowable() instanceof ResolvableApiException) && ((ResolvableApiException) error.getThrowable()).getStatusCode() == 6) {
            PendingIntent resolution = ((ResolvableApiException) error.getThrowable()).getResolution();
            Intrinsics.checkNotNullExpressionValue(resolution, "getResolution(...)");
            this.enableSettingLocationLauncher.launch(new IntentSenderRequest.Builder(resolution).setFlags(0, 0).setFillInIntent(null).build());
            return;
        }
        if (error.getThrowable() instanceof CannotGetLocationException) {
            showErrorDialog(R.string.sos_send_alert_error_cannot_get_location, new Function0() { // from class: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SosFallEventFragment.onErrorState$lambda$0(this.f$0);
                }
            });
            return;
        }
        if (error.getThrowable() instanceof EmptyContactsException) {
            ((FragmentSosFallEventBinding) getViewBinding()).ivLoader.clearAnimation();
            ((FragmentSosFallEventBinding) getViewBinding()).ivLoader.setVisibility(8);
            ((FragmentSosFallEventBinding) getViewBinding()).layoutTime.setVisibility(4);
            ((FragmentSosFallEventBinding) getViewBinding()).tvCancel.setVisibility(4);
            ((FragmentSosFallEventBinding) getViewBinding()).progressBar.setVisibility(4);
            ((FragmentSosFallEventBinding) getViewBinding()).btnClose.setVisibility(0);
            ((FragmentSosFallEventBinding) getViewBinding()).layoutTimeProgress.setEnabled(false);
            ((FragmentSosFallEventBinding) getViewBinding()).tvTitle.setText(getString(R.string.sos_send_alert_fail));
            ((FragmentSosFallEventBinding) getViewBinding()).tvNotify.setText(getString(R.string.sos_send_alert_fail_content));
            ((FragmentSosFallEventBinding) getViewBinding()).btnClose.setText(getString(R.string.close));
            ((FragmentSosFallEventBinding) getViewBinding()).tvEC.setText(getString(R.string.sos_send_alert_report_failed_to_send));
            ((FragmentSosFallEventBinding) getViewBinding()).tvErrorCode.setVisibility(0);
            ((FragmentSosFallEventBinding) getViewBinding()).tvErrorCode.setText("Error Code: " + System.lineSeparator() + " " + ((EmptyContactsException) error.getThrowable()).getErrorCode());
            return;
        }
        if (error.getThrowable() instanceof VehicleDisconnectException) {
            ListAdapter<SosConnection, ?> listAdapter = this.sosContactAdapter;
            if (listAdapter != null && (currentList = listAdapter.getCurrentList()) != null) {
                for (Object obj2 : currentList) {
                    SosConnection sosConnection2 = (SosConnection) obj2;
                    if (Intrinsics.areEqual((Object) sosConnection2.getPrimaryContact(), (Object) true) && (recipientPhone = sosConnection2.getRecipientPhone()) != null && recipientPhone.length() != 0) {
                        obj = obj2;
                        break;
                    }
                }
                sosConnection = (SosConnection) obj;
            }
            DialogSettings dialogSettings = new DialogSettings();
            dialogSettings.setType(DialogSettings.Type.ERROR);
            String string = getString(R.string.sos_fall_alert_title_no_bluetooth_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            dialogSettings.setTitle(string);
            String string2 = getString(R.string.sos_fall_alert_title_no_bluetooth_message);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            dialogSettings.setMessage(string2);
            dialogSettings.setNegativeButtonLabel(getString(R.string.common_ok));
            String string3 = getString(R.string.common_call);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            dialogSettings.setPositiveButtonLabel(string3);
            dialogSettings.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SosFallEventFragment.onErrorState$lambda$2$0(sosConnection);
                }
            });
            dialogSettings.setShowIcon(true);
            dialogSettings.setTitleColor(Integer.valueOf(ContextCompat.getColor(requireContext(), android.R.color.black)));
            dialogSettings.setMessageColor(Integer.valueOf(ContextCompat.getColor(requireContext(), android.R.color.black)));
            showCustomDialog(dialogSettings);
            return;
        }
        super.onErrorState(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onErrorState$lambda$0(SosFallEventFragment sosFallEventFragment) {
        sosFallEventFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onErrorState$lambda$2$0(SosConnection sosConnection) {
        String recipientPhone;
        Intent intent = new Intent("android.intent.action.CALL");
        if (sosConnection == null || (recipientPhone = sosConnection.getRecipientPhone()) == null) {
            recipientPhone = "";
        }
        intent.setData(Uri.parse("tel:" + recipientPhone));
        intent.setFlags(PositionEstimate.Value.GNSS_QUALITY);
        PiaggioApplication.INSTANCE.getInstance().startActivity(intent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showRemainingTime(int remainingTime) {
        ((FragmentSosFallEventBinding) getViewBinding()).tvTimeRemaining.setText(String.valueOf(remainingTime));
        ((FragmentSosFallEventBinding) getViewBinding()).progressBar.setProgress(MathKt.roundToInt((remainingTime / 30) * 100));
    }

    private final void showContacts(List<SosConnection> contacts) {
        ListAdapter<SosConnection, ?> listAdapter = this.sosContactAdapter;
        if (listAdapter != null) {
            listAdapter.submitList(contacts);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCancelAlertConfirmDialog() {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.INFO);
        String string = getString(R.string.sos_send_alert_confirm_cancel_alert_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.sos_send_alert_confirm_cancel_alert_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        dialogSettings.setShowIcon(false);
        Context context = getContext();
        dialogSettings.setTitleColor(context != null ? Integer.valueOf(context.getColor(android.R.color.black)) : null);
        Context context2 = getContext();
        dialogSettings.setMessageColor(context2 != null ? Integer.valueOf(context2.getColor(android.R.color.black)) : null);
        dialogSettings.setBoldPositiveButton(true);
        dialogSettings.setNegativeButtonLabel(getString(R.string.no));
        String string3 = getString(R.string.yes);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        dialogSettings.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SosFallEventFragment.showCancelAlertConfirmDialog$lambda$0$0(this.f$0);
            }
        });
        showCustomDialog(dialogSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showCancelAlertConfirmDialog$lambda$0$0(SosFallEventFragment sosFallEventFragment) {
        sosFallEventFragment.getViewModel().action(SosFallEventViewModel.UiAction.CancelTimer.INSTANCE);
        return Unit.INSTANCE;
    }

    static /* synthetic */ void navigateToSendAlertScreen$default(SosFallEventFragment sosFallEventFragment, SosFallEventViewModel.UiDestination.SentEvent sentEvent, int i, Object obj) {
        if ((i & 1) != 0) {
            sentEvent = null;
        }
        sosFallEventFragment.navigateToSendAlertScreen(sentEvent);
    }

    private final void navigateToSendAlertScreen(SosFallEventViewModel.UiDestination.SentEvent destination) {
        BaseFragment.dismissWaitDialog$default(this, 0L, 1, null);
        getSosObserverManager().clearSosSendingEventNotification();
        SosSentEventFragment sosSentEventFragmentNewInstance = SosSentEventFragment.INSTANCE.newInstance();
        FragmentActivity activity = getActivity();
        SosEventActivity sosEventActivity = activity instanceof SosEventActivity ? (SosEventActivity) activity : null;
        if (sosEventActivity != null) {
            ActivityExtensionKt.replaceFragment$default(sosEventActivity, R.id.sos_mainContainer, sosSentEventFragmentNewInstance, null, 0, 0, 0, 0, false, 252, null);
        }
    }

    private final void setStatusBarBlack() {
        Window window;
        FragmentActivity activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(ContextCompat.getColor(window.getContext(), android.R.color.black));
    }

    private final void clearStatusBarFlag() {
        Window window;
        FragmentActivity activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        window.addFlags(Integer.MIN_VALUE);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        window.setStatusBarColor(ContextExtensionKt.getColorFromAttr$default(contextRequireContext, androidx.appcompat.R.attr.colorPrimaryDark, null, false, 6, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit triggerSOSFallWorker$lambda$0(SosFallEventFragment sosFallEventFragment, WorkInfo workInfo) {
        switch (WhenMappings.$EnumSwitchMapping$0[workInfo.getState().ordinal()]) {
            case 1:
            case 2:
                break;
            case 3:
                navigateToSendAlertScreen$default(sosFallEventFragment, null, 1, null);
                break;
            case 4:
            case 5:
                ((FragmentSosFallEventBinding) sosFallEventFragment.getViewBinding()).ivLoader.clearAnimation();
                ((FragmentSosFallEventBinding) sosFallEventFragment.getViewBinding()).ivLoader.setVisibility(8);
                ((FragmentSosFallEventBinding) sosFallEventFragment.getViewBinding()).tvTitle.setText(sosFallEventFragment.getString(R.string.sos_send_alert_fail));
                ((FragmentSosFallEventBinding) sosFallEventFragment.getViewBinding()).tvNotify.setText(sosFallEventFragment.getString(R.string.sos_send_alert_fail_content));
                ((FragmentSosFallEventBinding) sosFallEventFragment.getViewBinding()).btnClose.setText(sosFallEventFragment.getString(R.string.close));
                ((FragmentSosFallEventBinding) sosFallEventFragment.getViewBinding()).tvEC.setText(sosFallEventFragment.getString(R.string.sos_send_alert_report_failed_to_send));
                ((FragmentSosFallEventBinding) sosFallEventFragment.getViewBinding()).tvErrorCode.setVisibility(0);
                ((FragmentSosFallEventBinding) sosFallEventFragment.getViewBinding()).tvErrorCode.setText("Error Code: " + System.lineSeparator() + " " + workInfo.getOutputData().getInt(SOSFallReportWorker.WORKER_OUTPUT, -1));
                break;
            case 6:
                ((FragmentSosFallEventBinding) sosFallEventFragment.getViewBinding()).ivLoader.clearAnimation();
                ((FragmentSosFallEventBinding) sosFallEventFragment.getViewBinding()).ivLoader.setVisibility(8);
                ((FragmentSosFallEventBinding) sosFallEventFragment.getViewBinding()).tvTitle.setText(sosFallEventFragment.getString(R.string.sos_send_alert_fail));
                ((FragmentSosFallEventBinding) sosFallEventFragment.getViewBinding()).tvNotify.setText(sosFallEventFragment.getString(R.string.sos_send_alert_fail_content));
                ((FragmentSosFallEventBinding) sosFallEventFragment.getViewBinding()).btnClose.setText(sosFallEventFragment.getString(R.string.close));
                ((FragmentSosFallEventBinding) sosFallEventFragment.getViewBinding()).tvEC.setText(sosFallEventFragment.getString(R.string.sos_send_alert_report_failed_to_send));
                ((FragmentSosFallEventBinding) sosFallEventFragment.getViewBinding()).tvErrorCode.setVisibility(0);
                ((FragmentSosFallEventBinding) sosFallEventFragment.getViewBinding()).tvErrorCode.setText("Error Code: " + System.lineSeparator() + " " + workInfo.getOutputData().getInt(SOSFallReportWorker.WORKER_OUTPUT, -1));
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void triggerSOSFallWorker() {
        OneTimeWorkRequest oneTimeWorkRequestBuild = new OneTimeWorkRequest.Builder(SOSFallReportWorker.class).setInitialDelay(30000L, TimeUnit.MILLISECONDS).setBackoffCriteria(BackoffPolicy.LINEAR, WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS).setConstraints(new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()).build();
        WorkManager.getInstance(requireContext()).getWorkInfoByIdLiveData(oneTimeWorkRequestBuild.getId()).observe(getViewLifecycleOwner(), new SosFallEventFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SosFallEventFragment.triggerSOSFallWorker$lambda$0(this.f$0, (WorkInfo) obj);
            }
        }));
        WorkManager.getInstance(requireContext()).enqueueUniqueWork(SOSFallReportWorker.WORKER_NAME, ExistingWorkPolicy.REPLACE, oneTimeWorkRequestBuild);
    }
}

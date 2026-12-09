package com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentKt;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.FlowExtKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.internal.ServerProtocol;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.tabs.TabLayout;
import com.piaggio.bike.R;
import com.piaggio.bike.connection.pmp4.PMP4Utils;
import com.piaggio.bike.core.adapter.AdapterBuilderKt;
import com.piaggio.bike.core.adapter.RowView;
import com.piaggio.bike.core.adapter.TemplateAdapter;
import com.piaggio.bike.core.extension.ViewExt__ViewExtKt;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.model.Circuit;
import com.piaggio.bike.data.model.CircuitDetail;
import com.piaggio.bike.data.model.CornerByCornerSetting;
import com.piaggio.bike.data.model.LapTime;
import com.piaggio.bike.data.model.TelemetryFile;
import com.piaggio.bike.databinding.FragmentCircuitDetailBinding;
import com.piaggio.bike.databinding.ItemCircuitHistoryBinding;
import com.piaggio.bike.databinding.ItemCircuitSettingBinding;
import com.piaggio.bike.databinding.ItemCircuitShareBinding;
import com.piaggio.bike.databinding.ViewCircuitDetailHistoryBinding;
import com.piaggio.bike.databinding.ViewCircuitDetailSettingsBinding;
import com.piaggio.bike.databinding.ViewCircuitDetailUploadBinding;
import com.piaggio.bike.ui.commons.DialogSettings;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerContract;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerViewModel;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.file_upload.CXCFileUploadFragment;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment;
import com.piaggio.bike.utils.SwipeDeleteHelper;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import dagger.hilt.android.AndroidEntryPoint;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import timber.log.Timber;

/* JADX INFO: compiled from: CircuitDetailFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020+H\u0016J\b\u0010-\u001a\u00020+H\u0002J\b\u0010.\u001a\u00020+H\u0016J\b\u0010/\u001a\u00020+H\u0002J\b\u00100\u001a\u00020+H\u0002J\b\u00101\u001a\u00020+H\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001aX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001aX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u001aX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010#\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\n\u001a\u0004\b%\u0010&R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentCircuitDetailBinding;", "<init>", "()V", "circuit", "Lcom/piaggio/bike/data/model/Circuit;", "getCircuit", "()Lcom/piaggio/bike/data/model/Circuit;", "circuit$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailViewModel;", "getViewModel", "()Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailViewModel;", "viewModel$delegate", "activityViewModel", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerViewModel;", "getActivityViewModel", "()Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerViewModel;", "activityViewModel$delegate", "tabSelectedListener", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", "tabSelected", "", "settingsAdapter", "Lcom/piaggio/bike/core/adapter/TemplateAdapter;", "Lcom/piaggio/bike/data/model/CornerByCornerSetting;", "Lcom/piaggio/bike/databinding/ItemCircuitSettingBinding;", "lapTimesAdapter", "Lcom/piaggio/bike/data/model/LapTime;", "Lcom/piaggio/bike/databinding/ItemCircuitHistoryBinding;", "telemetryFilesAdapter", "Lcom/piaggio/bike/data/model/TelemetryFile;", "Lcom/piaggio/bike/databinding/ItemCircuitShareBinding;", "lapTimeItemSwipeDeleteCallback", "Lcom/piaggio/bike/utils/SwipeDeleteHelper;", "getLapTimeItemSwipeDeleteCallback", "()Lcom/piaggio/bike/utils/SwipeDeleteHelper;", "lapTimeItemSwipeDeleteCallback$delegate", "dateFormatter", "Ljava/text/SimpleDateFormat;", "bindView", "", "bindState", "bindAction", "onDestroyView", "handleTabSettings", "handleTabHistory", "handleTabUpload", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class CircuitDetailFragment extends Hilt_CircuitDetailFragment<FragmentCircuitDetailBinding> {
    private static final String ARG_CIRCUIT = "arg_circuit";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: activityViewModel$delegate, reason: from kotlin metadata */
    private final Lazy activityViewModel;

    /* JADX INFO: renamed from: circuit$delegate, reason: from kotlin metadata */
    private final Lazy circuit;
    private final SimpleDateFormat dateFormatter;

    /* JADX INFO: renamed from: lapTimeItemSwipeDeleteCallback$delegate, reason: from kotlin metadata */
    private final Lazy lapTimeItemSwipeDeleteCallback;
    private TemplateAdapter<LapTime, ItemCircuitHistoryBinding> lapTimesAdapter;
    private TemplateAdapter<CornerByCornerSetting, ItemCircuitSettingBinding> settingsAdapter;
    private int tabSelected;
    private TabLayout.OnTabSelectedListener tabSelectedListener;
    private TemplateAdapter<TelemetryFile, ItemCircuitShareBinding> telemetryFilesAdapter;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    @JvmStatic
    public static final CircuitDetailFragment newInstance(Circuit circuit) {
        return INSTANCE.newInstance(circuit);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentCircuitDetailBinding access$getViewBinding(CircuitDetailFragment circuitDetailFragment) {
        return (FragmentCircuitDetailBinding) circuitDetailFragment.getViewBinding();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: CircuitDetailFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentCircuitDetailBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentCircuitDetailBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentCircuitDetailBinding;", 0);
        }

        public final FragmentCircuitDetailBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentCircuitDetailBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentCircuitDetailBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public CircuitDetailFragment() {
        super(AnonymousClass1.INSTANCE);
        this.circuit = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CircuitDetailFragment.circuit_delegate$lambda$0(this.f$0);
            }
        });
        final CircuitDetailFragment circuitDetailFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return circuitDetailFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(circuitDetailFragment, Reflection.getOrCreateKotlinClass(CircuitDetailViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$special$$inlined$viewModels$default$5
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
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? circuitDetailFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
        this.activityViewModel = FragmentViewModelLazyKt.createViewModelLazy(circuitDetailFragment, Reflection.getOrCreateKotlinClass(CornerByCornerViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return circuitDetailFragment.requireActivity().getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function2 = function1;
                return (function2 == null || (creationExtras = (CreationExtras) function2.invoke()) == null) ? circuitDetailFragment.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return circuitDetailFragment.requireActivity().getDefaultViewModelProviderFactory();
            }
        });
        this.lapTimeItemSwipeDeleteCallback = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CircuitDetailFragment.lapTimeItemSwipeDeleteCallback_delegate$lambda$0(this.f$0);
            }
        });
        this.dateFormatter = new SimpleDateFormat("MMMM dd, yyyy 'at' hh:mm a", Locale.getDefault());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Circuit getCircuit() {
        return (Circuit) this.circuit.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Circuit circuit_delegate$lambda$0(CircuitDetailFragment circuitDetailFragment) {
        Parcelable parcelable;
        Bundle arguments = circuitDetailFragment.getArguments();
        Circuit circuit = null;
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(ARG_CIRCUIT, Circuit.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(ARG_CIRCUIT);
                parcelable = (Circuit) (parcelable2 instanceof Circuit ? parcelable2 : null);
            }
            circuit = (Circuit) parcelable;
        }
        Intrinsics.checkNotNull(circuit);
        return circuit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CircuitDetailViewModel getViewModel() {
        return (CircuitDetailViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CornerByCornerViewModel getActivityViewModel() {
        return (CornerByCornerViewModel) this.activityViewModel.getValue();
    }

    private final SwipeDeleteHelper getLapTimeItemSwipeDeleteCallback() {
        return (SwipeDeleteHelper) this.lapTimeItemSwipeDeleteCallback.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SwipeDeleteHelper lapTimeItemSwipeDeleteCallback_delegate$lambda$0(final CircuitDetailFragment circuitDetailFragment) {
        Context contextRequireContext = circuitDetailFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return new SwipeDeleteHelper(4, contextRequireContext, new Function2() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CircuitDetailFragment.lapTimeItemSwipeDeleteCallback_delegate$lambda$0$0(this.f$0, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lapTimeItemSwipeDeleteCallback_delegate$lambda$0$0(final CircuitDetailFragment circuitDetailFragment, int i, final int i2) {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.WARNING);
        String string = circuitDetailFragment.getString(R.string.dialog_title_confirm);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = circuitDetailFragment.getString(R.string.cxc_confirm_message_delete_telemetry_files);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        dialogSettings.setNegativeButtonLabel(circuitDetailFragment.getString(R.string.cancel));
        dialogSettings.setNegativeButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CircuitDetailFragment.lapTimeItemSwipeDeleteCallback_delegate$lambda$0$0$0$0(this.f$0, i2);
            }
        });
        String string3 = circuitDetailFragment.getString(R.string.cxc_settings_delete);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        dialogSettings.setPositiveButtonColor(Integer.valueOf(ContextCompat.getColor(circuitDetailFragment.requireContext(), R.color.pomegranate)));
        dialogSettings.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CircuitDetailFragment.lapTimeItemSwipeDeleteCallback_delegate$lambda$0$0$0$1(this.f$0, i2);
            }
        });
        circuitDetailFragment.showCustomDialog(dialogSettings);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lapTimeItemSwipeDeleteCallback_delegate$lambda$0$0$0$0(CircuitDetailFragment circuitDetailFragment, int i) {
        TemplateAdapter<LapTime, ItemCircuitHistoryBinding> templateAdapter = circuitDetailFragment.lapTimesAdapter;
        if (templateAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lapTimesAdapter");
            templateAdapter = null;
        }
        templateAdapter.notifyItemChanged(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lapTimeItemSwipeDeleteCallback_delegate$lambda$0$0$0$1(CircuitDetailFragment circuitDetailFragment, int i) {
        CircuitDetailViewModel viewModel = circuitDetailFragment.getViewModel();
        TemplateAdapter<LapTime, ItemCircuitHistoryBinding> templateAdapter = circuitDetailFragment.lapTimesAdapter;
        if (templateAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lapTimesAdapter");
            templateAdapter = null;
        }
        viewModel.sendEvent(new CircuitDetailContract.Event.DeleteHistory(templateAdapter.get(i).getId()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: CircuitDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailFragment$Companion;", "", "<init>", "()V", "ARG_CIRCUIT", "", "newInstance", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailFragment;", "circuit", "Lcom/piaggio/bike/data/model/Circuit;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final CircuitDetailFragment newInstance(Circuit circuit) {
            Intrinsics.checkNotNullParameter(circuit, "circuit");
            CircuitDetailFragment circuitDetailFragment = new CircuitDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(CircuitDetailFragment.ARG_CIRCUIT, circuit);
            circuitDetailFragment.setArguments(bundle);
            return circuitDetailFragment;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        Timber.INSTANCE.d("CircuitDetail bindview", new Object[0]);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity");
        CornerByCornerActivity.setToolbarTitle$default((CornerByCornerActivity) activity, getCircuit().getName(), false, null, 6, null);
        this.tabSelectedListener = new TabLayout.OnTabSelectedListener() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment.bindView.1
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabReselected(TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabSelected(TabLayout.Tab tab) {
                Integer numValueOf = tab != null ? Integer.valueOf(tab.getPosition()) : null;
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    CircuitDetailFragment.this.handleTabSettings();
                } else if (numValueOf != null && numValueOf.intValue() == 1) {
                    CircuitDetailFragment.this.handleTabHistory();
                } else if (numValueOf != null && numValueOf.intValue() == 2) {
                    CircuitDetailFragment.this.handleTabUpload();
                }
                CircuitDetailFragment.this.tabSelected = tab != null ? tab.getPosition() : 0;
            }
        };
        TabLayout tabLayout = ((FragmentCircuitDetailBinding) getViewBinding()).tabLayout;
        TabLayout.OnTabSelectedListener onTabSelectedListener = this.tabSelectedListener;
        Intrinsics.checkNotNull(onTabSelectedListener);
        tabLayout.addOnTabSelectedListener(onTabSelectedListener);
        ((FragmentCircuitDetailBinding) getViewBinding()).tabLayout.selectTab(((FragmentCircuitDetailBinding) getViewBinding()).tabLayout.getTabAt(this.tabSelected));
        int i = this.tabSelected;
        if (i == 0) {
            handleTabSettings();
        } else if (i == 1) {
            handleTabHistory();
        } else if (i == 2) {
            handleTabUpload();
        }
        bindAction();
        getViewModel().sendEvent(new CircuitDetailContract.Event.FetchCircuitDetail(getCircuit().getId()));
        getViewModel().sendEvent(new CircuitDetailContract.Event.FetchCircuitSettings(getCircuit().getId()));
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindState() {
        Timber.INSTANCE.d("CircuitDetail bindstate", new Object[0]);
        super.bindState();
        CircuitDetailFragment circuitDetailFragment = this;
        FragmentKt.setFragmentResultListener(circuitDetailFragment, CircuitSettingFragment.POPBACK_SHOULD_FETCH_CHANGES, new Function2() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CircuitDetailFragment.bindState$lambda$0(this.f$0, (String) obj, (Bundle) obj2);
            }
        });
        FragmentKt.setFragmentResultListener(circuitDetailFragment, CXCFileUploadFragment.POPBACK_FILE_UPLOAD, new Function2() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CircuitDetailFragment.bindState$lambda$1(this.f$0, (String) obj, (Bundle) obj2);
            }
        });
        CircuitDetailFragment circuitDetailFragment2 = this;
        FlowKt.launchIn(FlowKt.onEach(getViewModel().getState(), new AnonymousClass3(null)), LifecycleOwnerKt.getLifecycleScope(circuitDetailFragment2));
        final StateFlow<CircuitDetailContract.State> state = getViewModel().getState();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<List<? extends CornerByCornerSetting>>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$bindState$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super List<? extends CornerByCornerSetting>> flowCollector, Continuation continuation) {
                Object objCollect = state.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$bindState$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$bindState$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$bindState$$inlined$map$1$2", f = "CircuitDetailFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        List<CornerByCornerSetting> circuitSettings = ((CircuitDetailContract.State) obj).getCircuitSettings();
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(circuitSettings, anonymousClass1) == coroutine_suspended) {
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
        }), new AnonymousClass5(null)), LifecycleOwnerKt.getLifecycleScope(circuitDetailFragment2));
        Flow<CircuitDetailContract.SideEffect> sideEffect = getViewModel().getSideEffect();
        Lifecycle.State state2 = Lifecycle.State.RESUMED;
        LifecycleOwner viewLifecycleOwner = circuitDetailFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        FlowKt.launchIn(FlowKt.onEach(FlowExtKt.flowWithLifecycle(sideEffect, viewLifecycleOwner.getLifecycle(), state2), new CircuitDetailFragment$bindState$$inlined$collectInFragment$default$1(null, this)), LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindState$lambda$0(CircuitDetailFragment circuitDetailFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (bundle.getBoolean(CircuitSettingFragment.POPBACK_ARG_SHOULD_FETCH_CHANGES)) {
            circuitDetailFragment.getViewModel().sendEvent(new CircuitDetailContract.Event.FetchCircuitSettings(circuitDetailFragment.getCircuit().getId()));
        }
        String string = bundle.getString(CircuitSettingFragment.POPBACK_PUSHED_SETTING_ID);
        if (string != null && !StringsKt.isBlank(string)) {
            circuitDetailFragment.getViewModel().sendEvent(new CircuitDetailContract.Event.HighlightPushedSetting(string));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit bindState$lambda$1(CircuitDetailFragment circuitDetailFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (bundle.getBoolean(CXCFileUploadFragment.POPBACK_ARG_CANCEL_UPLOAD)) {
            Iterator<T> it2 = circuitDetailFragment.getViewModel().getState().getValue().getCircuitTelemetryFiles().iterator();
            while (it2.hasNext()) {
                ((TelemetryFile) it2.next()).setSelected(false);
                ConstraintLayout clFileActions = ((FragmentCircuitDetailBinding) circuitDetailFragment.getViewBinding()).layoutUpload.clFileActions;
                Intrinsics.checkNotNullExpressionValue(clFileActions, "clFileActions");
                clFileActions.setVisibility(8);
            }
            TemplateAdapter<TelemetryFile, ItemCircuitShareBinding> templateAdapter = circuitDetailFragment.telemetryFilesAdapter;
            if (templateAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("telemetryFilesAdapter");
                templateAdapter = null;
            }
            templateAdapter.submitList(circuitDetailFragment.getViewModel().getState().getValue().getCircuitTelemetryFiles());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$bindState$3, reason: invalid class name */
    /* JADX INFO: compiled from: CircuitDetailFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", ServerProtocol.DIALOG_PARAM_STATE, "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$State;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$bindState$3", f = "CircuitDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CircuitDetailContract.State, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = CircuitDetailFragment.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CircuitDetailContract.State state, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(state, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CircuitDetailContract.State state = (CircuitDetailContract.State) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (state.getLoading()) {
                CircuitDetailFragment.this.showWaitDialog();
            } else {
                CircuitDetailFragment.this.dismissWaitDialog(10L);
                NestedScrollView root = CircuitDetailFragment.access$getViewBinding(CircuitDetailFragment.this).layoutSettings.getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                Object obj2 = null;
                if (root.getVisibility() == 0) {
                    if (DataManager.INSTANCE.checkCornerByCornerUIState().isCornerFeatureEnabled()) {
                        CircuitDetailFragment.access$getViewBinding(CircuitDetailFragment.this).layoutSettings.pushDefaultSettings.setVisibility(8);
                        CircuitDetailFragment.access$getViewBinding(CircuitDetailFragment.this).layoutSettings.pushDefaultSettingsNote.setVisibility(8);
                        CircuitDetailFragment.access$getViewBinding(CircuitDetailFragment.this).layoutSettings.customSettingsView.setVisibility(0);
                    } else {
                        CircuitDetailFragment.access$getViewBinding(CircuitDetailFragment.this).layoutSettings.pushDefaultSettings.setVisibility(0);
                        CircuitDetailFragment.access$getViewBinding(CircuitDetailFragment.this).layoutSettings.pushDefaultSettingsNote.setVisibility(0);
                        CircuitDetailFragment.access$getViewBinding(CircuitDetailFragment.this).layoutSettings.customSettingsView.setVisibility(8);
                        Button pushDefaultSettings = CircuitDetailFragment.access$getViewBinding(CircuitDetailFragment.this).layoutSettings.pushDefaultSettings;
                        Intrinsics.checkNotNullExpressionValue(pushDefaultSettings, "pushDefaultSettings");
                        final CircuitDetailFragment circuitDetailFragment = CircuitDetailFragment.this;
                        ViewExt__ViewExtKt.singleClick$default(pushDefaultSettings, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$bindState$3$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return CircuitDetailFragment.AnonymousClass3.invokeSuspend$lambda$0(circuitDetailFragment, (View) obj3);
                            }
                        }, 1, null);
                        if (DataManager.INSTANCE.getAppStatus().isVehicleConnectedState()) {
                            CircuitDetailFragment.access$getViewBinding(CircuitDetailFragment.this).layoutSettings.pushDefaultSettings.setText("Send finish line to bike");
                            CircuitDetailFragment.access$getViewBinding(CircuitDetailFragment.this).layoutSettings.pushDefaultSettings.setEnabled(true);
                        } else {
                            CircuitDetailFragment.access$getViewBinding(CircuitDetailFragment.this).layoutSettings.pushDefaultSettings.setText("Connect to vehicle");
                            CircuitDetailFragment.access$getViewBinding(CircuitDetailFragment.this).layoutSettings.pushDefaultSettings.setEnabled(false);
                        }
                    }
                    TemplateAdapter templateAdapter = CircuitDetailFragment.this.settingsAdapter;
                    if (templateAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("settingsAdapter");
                        templateAdapter = null;
                    }
                    templateAdapter.submitList(state.getCircuitSettings());
                    CircuitDetail circuitDetail = state.getCircuitDetail();
                    if (circuitDetail != null) {
                        CircuitDetailFragment.this.getActivityViewModel().sendEvent(new CornerByCornerContract.Event.UpdateCircuitDetail(circuitDetail));
                    }
                }
                ConstraintLayout root2 = CircuitDetailFragment.access$getViewBinding(CircuitDetailFragment.this).layoutHistory.getRoot();
                Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
                if (root2.getVisibility() == 0) {
                    List<LapTime> circuitLapTimes = state.getCircuitLapTimes();
                    if (circuitLapTimes != null && !circuitLapTimes.isEmpty()) {
                        Iterator<T> it2 = state.getCircuitLapTimes().iterator();
                        if (!it2.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        Object next = it2.next();
                        if (it2.hasNext()) {
                            long lapTime = ((LapTime) next).getLapTime();
                            do {
                                Object next2 = it2.next();
                                long lapTime2 = ((LapTime) next2).getLapTime();
                                if (lapTime > lapTime2) {
                                    next = next2;
                                    lapTime = lapTime2;
                                }
                            } while (it2.hasNext());
                        }
                        CircuitDetailFragment.this.getActivityViewModel().sendEvent(new CornerByCornerContract.Event.UpdateBestLap((LapTime) next));
                    }
                    TemplateAdapter templateAdapter2 = CircuitDetailFragment.this.lapTimesAdapter;
                    if (templateAdapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lapTimesAdapter");
                        templateAdapter2 = null;
                    }
                    templateAdapter2.submitList(state.getCircuitLapTimes());
                }
                ConstraintLayout root3 = CircuitDetailFragment.access$getViewBinding(CircuitDetailFragment.this).layoutUpload.getRoot();
                Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
                if (root3.getVisibility() == 0) {
                    TemplateAdapter templateAdapter3 = CircuitDetailFragment.this.telemetryFilesAdapter;
                    if (templateAdapter3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("telemetryFilesAdapter");
                        templateAdapter3 = null;
                    }
                    templateAdapter3.submitList(state.getCircuitTelemetryFiles());
                    ConstraintLayout clFileActions = CircuitDetailFragment.access$getViewBinding(CircuitDetailFragment.this).layoutUpload.clFileActions;
                    Intrinsics.checkNotNullExpressionValue(clFileActions, "clFileActions");
                    ConstraintLayout constraintLayout = clFileActions;
                    for (Object obj3 : state.getCircuitTelemetryFiles()) {
                        if (((TelemetryFile) obj3).isSelected()) {
                            obj2 = obj3;
                            break;
                        }
                    }
                    constraintLayout.setVisibility(obj2 != null ? 0 : 8);
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(CircuitDetailFragment circuitDetailFragment, View view) {
            CircuitDetailViewModel viewModel = circuitDetailFragment.getViewModel();
            Context contextRequireContext = circuitDetailFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            viewModel.sendEvent(new CircuitDetailContract.Event.PushDefaultSettings(contextRequireContext));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$bindState$5, reason: invalid class name */
    /* JADX INFO: compiled from: CircuitDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "it", "", "Lcom/piaggio/bike/data/model/CornerByCornerSetting;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$bindState$5", f = "CircuitDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass5 extends SuspendLambda implements Function2<List<? extends CornerByCornerSetting>, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass5 anonymousClass5 = CircuitDetailFragment.this.new AnonymousClass5(continuation);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(List<? extends CornerByCornerSetting> list, Continuation<? super Unit> continuation) {
            return invoke2((List<CornerByCornerSetting>) list, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(List<CornerByCornerSetting> list, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List list = (List) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TemplateAdapter templateAdapter = CircuitDetailFragment.this.settingsAdapter;
            if (templateAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsAdapter");
                templateAdapter = null;
            }
            templateAdapter.submitList(list);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void bindAction() {
        Timber.INSTANCE.d("CircuitDetail bindaction", new Object[0]);
        ViewCircuitDetailSettingsBinding viewCircuitDetailSettingsBinding = ((FragmentCircuitDetailBinding) getViewBinding()).layoutSettings;
        ImageView ivAdd = viewCircuitDetailSettingsBinding.ivAdd;
        Intrinsics.checkNotNullExpressionValue(ivAdd, "ivAdd");
        ViewExt__ViewExtKt.singleClick$default(ivAdd, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitDetailFragment.bindAction$lambda$0$0(this.f$0, (View) obj);
            }
        }, 1, null);
        this.settingsAdapter = AdapterBuilderKt.adapterOf$default(new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitDetailFragment.bindAction$lambda$0$1((ViewGroup) obj);
            }
        }, new Function2() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CircuitDetailFragment.bindAction$lambda$0$2(this.f$0, (RowView) obj, (TemplateAdapter) obj2);
            }
        }, null, 4, null);
        RecyclerView recyclerView = viewCircuitDetailSettingsBinding.rvSetting;
        TemplateAdapter<CornerByCornerSetting, ItemCircuitSettingBinding> templateAdapter = this.settingsAdapter;
        if (templateAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsAdapter");
            templateAdapter = null;
        }
        recyclerView.setAdapter(templateAdapter);
        ViewCircuitDetailHistoryBinding viewCircuitDetailHistoryBinding = ((FragmentCircuitDetailBinding) getViewBinding()).layoutHistory;
        this.lapTimesAdapter = AdapterBuilderKt.adapterOf$default(new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitDetailFragment.bindAction$lambda$1$0((ViewGroup) obj);
            }
        }, new Function2() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CircuitDetailFragment.bindAction$lambda$1$1(this.f$0, (RowView) obj, (TemplateAdapter) obj2);
            }
        }, null, 4, null);
        RecyclerView recyclerView2 = viewCircuitDetailHistoryBinding.rvHistory;
        TemplateAdapter<LapTime, ItemCircuitHistoryBinding> templateAdapter2 = this.lapTimesAdapter;
        if (templateAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lapTimesAdapter");
            templateAdapter2 = null;
        }
        recyclerView2.setAdapter(templateAdapter2);
        new ItemTouchHelper(getLapTimeItemSwipeDeleteCallback()).attachToRecyclerView(viewCircuitDetailHistoryBinding.rvHistory);
        ImageView ivFilter = viewCircuitDetailHistoryBinding.ivFilter;
        Intrinsics.checkNotNullExpressionValue(ivFilter, "ivFilter");
        ViewExt__ViewExtKt.singleClick$default(ivFilter, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitDetailFragment.bindAction$lambda$1$2(this.f$0, (View) obj);
            }
        }, 1, null);
        ViewCircuitDetailUploadBinding viewCircuitDetailUploadBinding = ((FragmentCircuitDetailBinding) getViewBinding()).layoutUpload;
        this.telemetryFilesAdapter = AdapterBuilderKt.adapterOf$default(new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitDetailFragment.bindAction$lambda$2$0((ViewGroup) obj);
            }
        }, new Function2() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CircuitDetailFragment.bindAction$lambda$2$1(this.f$0, (RowView) obj, (TemplateAdapter) obj2);
            }
        }, null, 4, null);
        RecyclerView recyclerView3 = viewCircuitDetailUploadBinding.rvTelemetryFiles;
        TemplateAdapter<TelemetryFile, ItemCircuitShareBinding> templateAdapter3 = this.telemetryFilesAdapter;
        if (templateAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("telemetryFilesAdapter");
            templateAdapter3 = null;
        }
        recyclerView3.setAdapter(templateAdapter3);
        ImageView ivDelete = viewCircuitDetailUploadBinding.ivDelete;
        Intrinsics.checkNotNullExpressionValue(ivDelete, "ivDelete");
        ViewExt__ViewExtKt.singleClick$default(ivDelete, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitDetailFragment.bindAction$lambda$2$2(this.f$0, (View) obj);
            }
        }, 1, null);
        ImageView ivExport = viewCircuitDetailUploadBinding.ivExport;
        Intrinsics.checkNotNullExpressionValue(ivExport, "ivExport");
        ViewExt__ViewExtKt.singleClick$default(ivExport, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitDetailFragment.bindAction$lambda$2$3(this.f$0, (View) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindAction$lambda$0$0(CircuitDetailFragment circuitDetailFragment, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        circuitDetailFragment.getViewModel().sendEvent(new CircuitDetailContract.Event.GenerateDefaultCircuitSetting(circuitDetailFragment.getCircuit().getName()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindAction$lambda$0$2(final CircuitDetailFragment circuitDetailFragment, RowView rowView, TemplateAdapter templateAdapter) {
        Intrinsics.checkNotNullParameter(rowView, "rowView");
        Intrinsics.checkNotNullParameter(templateAdapter, "<unused var>");
        Pair row = rowView.getRow();
        ItemCircuitSettingBinding itemCircuitSettingBinding = (ItemCircuitSettingBinding) row.component1();
        final CornerByCornerSetting cornerByCornerSetting = (CornerByCornerSetting) row.component2();
        itemCircuitSettingBinding.tvName.setText(cornerByCornerSetting.getName());
        if (cornerByCornerSetting.isLastSettingPushed()) {
            itemCircuitSettingBinding.tvName.setTextColor(circuitDetailFragment.getResources().getColor(R.color.appColorPrimary));
        } else {
            itemCircuitSettingBinding.tvName.setTextColor(circuitDetailFragment.getResources().getColor(R.color.black));
        }
        ConstraintLayout root = itemCircuitSettingBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewExt__ViewExtKt.singleClick$default(root, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitDetailFragment.bindAction$lambda$0$2$0(this.f$0, cornerByCornerSetting, (View) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindAction$lambda$0$2$0(final CircuitDetailFragment circuitDetailFragment, final CornerByCornerSetting cornerByCornerSetting, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        CircuitSettingsOptionsDialog.INSTANCE.newInstance(new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitDetailFragment.bindAction$lambda$0$2$0$0(this.f$0, cornerByCornerSetting, (CircuitSettingsOptionsDialog.Option) obj);
            }
        }).show(circuitDetailFragment.getParentFragmentManager(), (String) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindAction$lambda$0$2$0$0(final CircuitDetailFragment circuitDetailFragment, final CornerByCornerSetting cornerByCornerSetting, CircuitSettingsOptionsDialog.Option option) {
        Intrinsics.checkNotNullParameter(option, "option");
        if (Intrinsics.areEqual(option, CircuitSettingsOptionsDialog.Option.Edit.INSTANCE)) {
            FragmentActivity activity = circuitDetailFragment.getActivity();
            AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
            if (appCompatActivity != null) {
                ActivityExtensionKt.replaceFragmentWithAnimation$default(appCompatActivity, R.id.container, CircuitSettingFragment.INSTANCE.newInstance(circuitDetailFragment.getCircuit(), 1, cornerByCornerSetting), null, true, 4, null);
            }
        } else if (Intrinsics.areEqual(option, CircuitSettingsOptionsDialog.Option.Duplicate.INSTANCE)) {
            FragmentActivity activity2 = circuitDetailFragment.getActivity();
            AppCompatActivity appCompatActivity2 = activity2 instanceof AppCompatActivity ? (AppCompatActivity) activity2 : null;
            if (appCompatActivity2 != null) {
                int i = R.id.container;
                CircuitSettingFragment.Companion companion = CircuitSettingFragment.INSTANCE;
                Circuit circuit = circuitDetailFragment.getCircuit();
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ActivityExtensionKt.replaceFragmentWithAnimation$default(appCompatActivity2, i, companion.newInstance(circuit, 2, CornerByCornerSetting.copy$default(cornerByCornerSetting, string, null, null, null, null, null, null, null, 0L, 0L, false, 2046, null)), null, true, 4, null);
            }
        } else if (Intrinsics.areEqual(option, CircuitSettingsOptionsDialog.Option.Delete.INSTANCE)) {
            DialogSettings dialogSettings = new DialogSettings();
            dialogSettings.setType(DialogSettings.Type.WARNING);
            String string2 = circuitDetailFragment.getString(R.string.dialog_title_confirm);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            dialogSettings.setTitle(string2);
            String string3 = circuitDetailFragment.getString(R.string.cxc_confirm_message_delete);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            dialogSettings.setMessage(string3);
            String string4 = circuitDetailFragment.getString(R.string.sos_button_delete);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            dialogSettings.setPositiveButtonLabel(string4);
            dialogSettings.setPositiveButtonColor(Integer.valueOf(SupportMenu.CATEGORY_MASK));
            dialogSettings.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CircuitDetailFragment.bindAction$lambda$0$2$0$0$0$0(this.f$0, cornerByCornerSetting);
                }
            });
            dialogSettings.setNegativeButtonLabel(circuitDetailFragment.getString(R.string.cancel));
            circuitDetailFragment.showCustomDialog(dialogSettings);
        } else if (!Intrinsics.areEqual(option, CircuitSettingsOptionsDialog.Option.Cancel.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindAction$lambda$0$2$0$0$0$0(CircuitDetailFragment circuitDetailFragment, CornerByCornerSetting cornerByCornerSetting) {
        circuitDetailFragment.getViewModel().sendEvent(new CircuitDetailContract.Event.DeleteCircuitSetting(cornerByCornerSetting.getId()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindAction$lambda$1$1(CircuitDetailFragment circuitDetailFragment, RowView rowView, TemplateAdapter templateAdapter) {
        String lapTime;
        Intrinsics.checkNotNullParameter(rowView, "rowView");
        Intrinsics.checkNotNullParameter(templateAdapter, "<unused var>");
        Pair row = rowView.getRow();
        ItemCircuitHistoryBinding itemCircuitHistoryBinding = (ItemCircuitHistoryBinding) row.component1();
        LapTime lapTime2 = (LapTime) row.component2();
        if (StringsKt.isBlank(lapTime2.getSettingName())) {
            lapTime = PMP4Utils.INSTANCE.formatLapTime(lapTime2.getLapTime());
        } else {
            lapTime = PMP4Utils.INSTANCE.formatLapTime(lapTime2.getLapTime()) + " (" + lapTime2.getSettingName() + Constants.CLOSER;
        }
        itemCircuitHistoryBinding.tvLapTime.setText(lapTime);
        itemCircuitHistoryBinding.tvTime.setText(circuitDetailFragment.dateFormatter.format(Long.valueOf(lapTime2.getDate())));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindAction$lambda$1$2(final CircuitDetailFragment circuitDetailFragment, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        CircuitHistoryOptionsDialog.INSTANCE.newInstance(new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitDetailFragment.bindAction$lambda$1$2$0(this.f$0, (CircuitHistoryOptionsDialog.Option) obj);
            }
        }).show(circuitDetailFragment.getParentFragmentManager(), (String) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindAction$lambda$1$2$0(CircuitDetailFragment circuitDetailFragment, CircuitHistoryOptionsDialog.Option option) {
        Intrinsics.checkNotNullParameter(option, "option");
        if (Intrinsics.areEqual(option, CircuitHistoryOptionsDialog.Option.SortByDate.INSTANCE)) {
            circuitDetailFragment.getViewModel().sendEvent(CircuitDetailContract.Event.SortHistoryByDate.INSTANCE);
        } else if (Intrinsics.areEqual(option, CircuitHistoryOptionsDialog.Option.SortByBestTime.INSTANCE)) {
            circuitDetailFragment.getViewModel().sendEvent(CircuitDetailContract.Event.SortHistoryByBestTime.INSTANCE);
        } else if (!Intrinsics.areEqual(option, CircuitHistoryOptionsDialog.Option.Cancel.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit bindAction$lambda$2$1(final CircuitDetailFragment circuitDetailFragment, RowView rowView, final TemplateAdapter adapter) {
        String lapTime;
        boolean z;
        Intrinsics.checkNotNullParameter(rowView, "rowView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Pair row = rowView.getRow();
        ItemCircuitShareBinding itemCircuitShareBinding = (ItemCircuitShareBinding) row.component1();
        final TelemetryFile telemetryFile = (TelemetryFile) row.component2();
        TextView textView = itemCircuitShareBinding.tvName;
        String settingName = telemetryFile.getSettingName();
        if (settingName == null || StringsKt.isBlank(settingName)) {
            lapTime = PMP4Utils.INSTANCE.formatLapTime(telemetryFile.getLapTime());
        } else {
            lapTime = PMP4Utils.INSTANCE.formatLapTime(telemetryFile.getLapTime()) + " (" + telemetryFile.getSettingName() + Constants.CLOSER;
        }
        textView.setText(lapTime);
        itemCircuitShareBinding.tvTime.setText(circuitDetailFragment.dateFormatter.format(Long.valueOf(telemetryFile.getDate())));
        itemCircuitShareBinding.cbFileName.setChecked(telemetryFile.isSelected());
        Iterable currentList = adapter.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        Iterable iterable = currentList;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it2 = iterable.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                if (((TelemetryFile) it2.next()).isSelected()) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        ConstraintLayout clFileActions = ((FragmentCircuitDetailBinding) circuitDetailFragment.getViewBinding()).layoutUpload.clFileActions;
        Intrinsics.checkNotNullExpressionValue(clFileActions, "clFileActions");
        clFileActions.setVisibility(z ? 0 : 8);
        itemCircuitShareBinding.cbFileName.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$$ExternalSyntheticLambda22
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CircuitDetailFragment.bindAction$lambda$2$1$2(adapter, telemetryFile, circuitDetailFragment, view);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void bindAction$lambda$2$1$2(TemplateAdapter templateAdapter, TelemetryFile telemetryFile, CircuitDetailFragment circuitDetailFragment, View view) {
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.google.android.material.checkbox.MaterialCheckBox");
        boolean z = true;
        if (((MaterialCheckBox) view).isChecked()) {
            Iterable<TelemetryFile> currentList = templateAdapter.getCurrentList();
            Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
            for (TelemetryFile telemetryFile2 : currentList) {
                if (!Intrinsics.areEqual(telemetryFile2.getId(), telemetryFile.getId()) && telemetryFile2.isSelected()) {
                    telemetryFile2.setSelected(false);
                    templateAdapter.notifyItemChanged(templateAdapter.getCurrentList().indexOf(telemetryFile2));
                }
            }
            telemetryFile.setSelected(true);
        } else {
            telemetryFile.setSelected(false);
        }
        templateAdapter.notifyItemChanged(templateAdapter.getCurrentList().indexOf(telemetryFile));
        Iterable currentList2 = templateAdapter.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList2, "getCurrentList(...)");
        Iterable iterable = currentList2;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it2 = iterable.iterator();
            do {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
            } while (!((TelemetryFile) it2.next()).isSelected());
        } else {
            z = false;
            break;
        }
        ConstraintLayout clFileActions = ((FragmentCircuitDetailBinding) circuitDetailFragment.getViewBinding()).layoutUpload.clFileActions;
        Intrinsics.checkNotNullExpressionValue(clFileActions, "clFileActions");
        clFileActions.setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindAction$lambda$2$2(final CircuitDetailFragment circuitDetailFragment, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.WARNING);
        String string = circuitDetailFragment.getString(R.string.dialog_title_confirm);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = circuitDetailFragment.getString(R.string.cxc_confirm_message_delete_telemetry_files);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        dialogSettings.setNegativeButtonLabel(circuitDetailFragment.getString(R.string.cancel));
        String string3 = circuitDetailFragment.getString(R.string.cxc_settings_delete);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        dialogSettings.setPositiveButtonColor(Integer.valueOf(ContextCompat.getColor(circuitDetailFragment.requireContext(), R.color.pomegranate)));
        dialogSettings.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CircuitDetailFragment.bindAction$lambda$2$2$0$0(this.f$0);
            }
        });
        circuitDetailFragment.showCustomDialog(dialogSettings);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindAction$lambda$2$2$0$0(CircuitDetailFragment circuitDetailFragment) {
        TemplateAdapter<TelemetryFile, ItemCircuitShareBinding> templateAdapter = circuitDetailFragment.telemetryFilesAdapter;
        if (templateAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("telemetryFilesAdapter");
            templateAdapter = null;
        }
        List<TelemetryFile> currentList = templateAdapter.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        for (TelemetryFile telemetryFile : currentList) {
            if (telemetryFile.isSelected()) {
                CircuitDetailViewModel viewModel = circuitDetailFragment.getViewModel();
                Intrinsics.checkNotNull(telemetryFile);
                viewModel.sendEvent(new CircuitDetailContract.Event.DeleteCircuitTelemetryFile(telemetryFile));
                return Unit.INSTANCE;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindAction$lambda$2$3(CircuitDetailFragment circuitDetailFragment, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        FragmentActivity activity = circuitDetailFragment.getActivity();
        TemplateAdapter<TelemetryFile, ItemCircuitShareBinding> templateAdapter = null;
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity != null) {
            int i = R.id.container;
            CXCFileUploadFragment.Companion companion = CXCFileUploadFragment.INSTANCE;
            TemplateAdapter<TelemetryFile, ItemCircuitShareBinding> templateAdapter2 = circuitDetailFragment.telemetryFilesAdapter;
            if (templateAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("telemetryFilesAdapter");
            } else {
                templateAdapter = templateAdapter2;
            }
            List<TelemetryFile> currentList = templateAdapter.getCurrentList();
            Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : currentList) {
                if (((TelemetryFile) obj).isSelected()) {
                    arrayList.add(obj);
                }
            }
            ActivityExtensionKt.replaceFragmentWithAnimation$default(appCompatActivity, i, companion.newInstance(arrayList), null, true, 4, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        TabLayout.OnTabSelectedListener onTabSelectedListener = this.tabSelectedListener;
        if (onTabSelectedListener != null) {
            ((FragmentCircuitDetailBinding) getViewBinding()).tabLayout.removeOnTabSelectedListener(onTabSelectedListener);
        }
        super.onDestroyView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void handleTabSettings() {
        getActivityViewModel().sendEvent(CornerByCornerContract.Event.ShowCircuitSettings.INSTANCE);
        ((FragmentCircuitDetailBinding) getViewBinding()).layoutSettings.getRoot().setVisibility(0);
        ((FragmentCircuitDetailBinding) getViewBinding()).layoutHistory.getRoot().setVisibility(8);
        ((FragmentCircuitDetailBinding) getViewBinding()).layoutUpload.getRoot().setVisibility(8);
        getViewModel().sendEvent(new CircuitDetailContract.Event.FetchCircuitSettings(getCircuit().getId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void handleTabHistory() {
        getActivityViewModel().sendEvent(CornerByCornerContract.Event.ShowCircuitHistory.INSTANCE);
        ((FragmentCircuitDetailBinding) getViewBinding()).layoutSettings.getRoot().setVisibility(8);
        ((FragmentCircuitDetailBinding) getViewBinding()).layoutHistory.getRoot().setVisibility(0);
        ((FragmentCircuitDetailBinding) getViewBinding()).layoutUpload.getRoot().setVisibility(8);
        getViewModel().sendEvent(new CircuitDetailContract.Event.FetchCircuitLapTimes(getCircuit().getName()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void handleTabUpload() {
        getActivityViewModel().sendEvent(CornerByCornerContract.Event.ShowCircuitUpload.INSTANCE);
        ((FragmentCircuitDetailBinding) getViewBinding()).layoutSettings.getRoot().setVisibility(8);
        ((FragmentCircuitDetailBinding) getViewBinding()).layoutHistory.getRoot().setVisibility(8);
        ((FragmentCircuitDetailBinding) getViewBinding()).layoutUpload.getRoot().setVisibility(0);
        getViewModel().sendEvent(new CircuitDetailContract.Event.FetchCircuitTelemetryFiles(getCircuit().getId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ItemCircuitSettingBinding bindAction$lambda$0$1(ViewGroup adapterOf) {
        Intrinsics.checkNotNullParameter(adapterOf, "$this$adapterOf");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(adapterOf.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        ItemCircuitSettingBinding itemCircuitSettingBindingInflate = ItemCircuitSettingBinding.inflate(layoutInflaterFrom, adapterOf, false);
        Intrinsics.checkNotNull(itemCircuitSettingBindingInflate);
        return itemCircuitSettingBindingInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ItemCircuitHistoryBinding bindAction$lambda$1$0(ViewGroup adapterOf) {
        Intrinsics.checkNotNullParameter(adapterOf, "$this$adapterOf");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(adapterOf.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        ItemCircuitHistoryBinding itemCircuitHistoryBindingInflate = ItemCircuitHistoryBinding.inflate(layoutInflaterFrom, adapterOf, false);
        Intrinsics.checkNotNull(itemCircuitHistoryBindingInflate);
        return itemCircuitHistoryBindingInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ItemCircuitShareBinding bindAction$lambda$2$0(ViewGroup adapterOf) {
        Intrinsics.checkNotNullParameter(adapterOf, "$this$adapterOf");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(adapterOf.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        ItemCircuitShareBinding itemCircuitShareBindingInflate = ItemCircuitShareBinding.inflate(layoutInflaterFrom, adapterOf, false);
        Intrinsics.checkNotNull(itemCircuitShareBindingInflate);
        return itemCircuitShareBindingInflate;
    }
}

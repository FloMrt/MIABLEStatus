package com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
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
import com.piaggio.bike.R;
import com.piaggio.bike.core.extension.ViewExt__ViewExtKt;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.model.ADCMode;
import com.piaggio.bike.data.model.Circuit;
import com.piaggio.bike.data.model.CornerByCornerParameterType;
import com.piaggio.bike.data.model.CornerByCornerSetting;
import com.piaggio.bike.data.model.CornerByCornerSettingPoint;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.databinding.FragmentCircuitSectionSettingBinding;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: CircuitSectionSettingFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0019H\u0016J\b\u0010\u001b\u001a\u00020\u0019H\u0016J\b\u0010\u001c\u001a\u00020\u0019H\u0002J\u0010\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u0011H\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\n\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0017\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/section/CircuitSectionSettingFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentCircuitSectionSettingBinding;", "<init>", "()V", "circuit", "Lcom/piaggio/bike/data/model/Circuit;", "getCircuit", "()Lcom/piaggio/bike/data/model/Circuit;", "circuit$delegate", "Lkotlin/Lazy;", "cornerByCornerSetting", "Lcom/piaggio/bike/data/model/CornerByCornerSetting;", "getCornerByCornerSetting", "()Lcom/piaggio/bike/data/model/CornerByCornerSetting;", "cornerByCornerSetting$delegate", "selectedIndex", "", "viewModel", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/section/CircuitSectionSettingViewModel;", "getViewModel", "()Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/section/CircuitSectionSettingViewModel;", "viewModel$delegate", "updatedCornerByCornerSetting", "bindView", "", "onDestroyView", "bindState", "bindAction", "initSectionSettings", "settingPoint", "Lcom/piaggio/bike/data/model/CornerByCornerSettingPoint;", "selectSectionSettingAt", "position", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class CircuitSectionSettingFragment extends Hilt_CircuitSectionSettingFragment<FragmentCircuitSectionSettingBinding> {
    private static final String ARG_CIRCUIT = "arg_circuit";
    private static final String ARG_CORNER_BY_CORNER_SETTING = "arg_corner_by_corner_setting";
    private static final String ARG_SELECTED_INDEX = "arg_selected_index";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String POPBACK_ARG_CIRCUIT_SETTING = "popback_arg_circuit_setting";
    public static final String POPBACK_CIRCUIT_SETTING = "popback_circuit_setting";

    /* JADX INFO: renamed from: circuit$delegate, reason: from kotlin metadata */
    private final Lazy circuit;

    /* JADX INFO: renamed from: cornerByCornerSetting$delegate, reason: from kotlin metadata */
    private final Lazy cornerByCornerSetting;
    private int selectedIndex;
    private CornerByCornerSetting updatedCornerByCornerSetting;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    @JvmStatic
    public static final CircuitSectionSettingFragment newInstance(Circuit circuit, CornerByCornerSetting cornerByCornerSetting, int i) {
        return INSTANCE.newInstance(circuit, cornerByCornerSetting, i);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: CircuitSectionSettingFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentCircuitSectionSettingBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentCircuitSectionSettingBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentCircuitSectionSettingBinding;", 0);
        }

        public final FragmentCircuitSectionSettingBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentCircuitSectionSettingBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentCircuitSectionSettingBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public CircuitSectionSettingFragment() {
        super(AnonymousClass1.INSTANCE);
        this.circuit = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CircuitSectionSettingFragment.circuit_delegate$lambda$0(this.f$0);
            }
        });
        this.cornerByCornerSetting = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CircuitSectionSettingFragment.cornerByCornerSetting_delegate$lambda$0(this.f$0);
            }
        });
        final CircuitSectionSettingFragment circuitSectionSettingFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return circuitSectionSettingFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(circuitSectionSettingFragment, Reflection.getOrCreateKotlinClass(CircuitSectionSettingViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingFragment$special$$inlined$viewModels$default$5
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
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? circuitSectionSettingFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
    }

    private final Circuit getCircuit() {
        return (Circuit) this.circuit.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Circuit circuit_delegate$lambda$0(CircuitSectionSettingFragment circuitSectionSettingFragment) {
        Parcelable parcelable;
        Bundle arguments = circuitSectionSettingFragment.getArguments();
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

    private final CornerByCornerSetting getCornerByCornerSetting() {
        return (CornerByCornerSetting) this.cornerByCornerSetting.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CornerByCornerSetting cornerByCornerSetting_delegate$lambda$0(CircuitSectionSettingFragment circuitSectionSettingFragment) {
        Parcelable parcelable;
        Bundle arguments = circuitSectionSettingFragment.getArguments();
        CornerByCornerSetting cornerByCornerSetting = null;
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(ARG_CORNER_BY_CORNER_SETTING, CornerByCornerSetting.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(ARG_CORNER_BY_CORNER_SETTING);
                parcelable = (CornerByCornerSetting) (parcelable2 instanceof CornerByCornerSetting ? parcelable2 : null);
            }
            cornerByCornerSetting = (CornerByCornerSetting) parcelable;
        }
        Intrinsics.checkNotNull(cornerByCornerSetting);
        return cornerByCornerSetting;
    }

    private final CircuitSectionSettingViewModel getViewModel() {
        return (CircuitSectionSettingViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: compiled from: CircuitSectionSettingFragment.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/section/CircuitSectionSettingFragment$Companion;", "", "<init>", "()V", "ARG_CIRCUIT", "", "ARG_CORNER_BY_CORNER_SETTING", "ARG_SELECTED_INDEX", "POPBACK_CIRCUIT_SETTING", "POPBACK_ARG_CIRCUIT_SETTING", "newInstance", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/section/CircuitSectionSettingFragment;", "circuit", "Lcom/piaggio/bike/data/model/Circuit;", "cornerByCornerSetting", "Lcom/piaggio/bike/data/model/CornerByCornerSetting;", "selectedIndex", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final CircuitSectionSettingFragment newInstance(Circuit circuit, CornerByCornerSetting cornerByCornerSetting, int selectedIndex) {
            Intrinsics.checkNotNullParameter(circuit, "circuit");
            Intrinsics.checkNotNullParameter(cornerByCornerSetting, "cornerByCornerSetting");
            CircuitSectionSettingFragment circuitSectionSettingFragment = new CircuitSectionSettingFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(CircuitSectionSettingFragment.ARG_CIRCUIT, circuit);
            bundle.putParcelable(CircuitSectionSettingFragment.ARG_CORNER_BY_CORNER_SETTING, cornerByCornerSetting);
            bundle.putInt(CircuitSectionSettingFragment.ARG_SELECTED_INDEX, selectedIndex);
            circuitSectionSettingFragment.setArguments(bundle);
            return circuitSectionSettingFragment;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        getViewModel().sendEvent(CircuitSectionSettingContract.Event.FetchSettingsToHide.INSTANCE);
        FragmentActivity activity = getActivity();
        CornerByCornerActivity cornerByCornerActivity = activity instanceof CornerByCornerActivity ? (CornerByCornerActivity) activity : null;
        if (cornerByCornerActivity != null) {
            CornerByCornerActivity.setToolbarTitle$default(cornerByCornerActivity, getString(R.string.cxc_edit_sections), false, null, 6, null);
        }
        Bundle arguments = getArguments();
        this.selectedIndex = arguments != null ? arguments.getInt(ARG_SELECTED_INDEX) : 0;
        this.updatedCornerByCornerSetting = CornerByCornerSetting.copy$default(getCornerByCornerSetting(), null, null, null, null, null, null, null, null, 0L, 0L, false, 2047, null);
        ((FragmentCircuitSectionSettingBinding) getViewBinding()).llSectionSettings.post(new Runnable() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingFragment$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                CircuitSectionSettingFragment.bindView$lambda$0(this.f$0);
            }
        });
        bindAction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$0(CircuitSectionSettingFragment circuitSectionSettingFragment) {
        CornerByCornerSetting cornerByCornerSetting = circuitSectionSettingFragment.updatedCornerByCornerSetting;
        if (cornerByCornerSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updatedCornerByCornerSetting");
            cornerByCornerSetting = null;
        }
        circuitSectionSettingFragment.initSectionSettings(cornerByCornerSetting.getSettings().get(circuitSectionSettingFragment.selectedIndex));
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        CircuitSectionSettingFragment circuitSectionSettingFragment = this;
        Bundle bundle = new Bundle();
        CornerByCornerSetting cornerByCornerSetting = this.updatedCornerByCornerSetting;
        if (cornerByCornerSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updatedCornerByCornerSetting");
            cornerByCornerSetting = null;
        }
        bundle.putParcelable(POPBACK_ARG_CIRCUIT_SETTING, cornerByCornerSetting);
        Unit unit = Unit.INSTANCE;
        FragmentKt.setFragmentResult(circuitSectionSettingFragment, POPBACK_CIRCUIT_SETTING, bundle);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity");
        ((CornerByCornerActivity) fragmentActivityRequireActivity).selectSectionSettingAt(-1);
        super.onDestroyView();
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindState() {
        super.bindState();
        StateFlow<CircuitSectionSettingContract.State> state = getViewModel().getState();
        Lifecycle.State state2 = Lifecycle.State.RESUMED;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        FlowKt.launchIn(FlowKt.onEach(FlowExtKt.flowWithLifecycle(state, viewLifecycleOwner.getLifecycle(), state2), new CircuitSectionSettingFragment$bindState$$inlined$collectInFragment$default$1(null, this)), LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void bindAction() {
        ImageView ivPrevious = ((FragmentCircuitSectionSettingBinding) getViewBinding()).ivPrevious;
        Intrinsics.checkNotNullExpressionValue(ivPrevious, "ivPrevious");
        ViewExt__ViewExtKt.singleClick$default(ivPrevious, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitSectionSettingFragment.bindAction$lambda$0(this.f$0, (View) obj);
            }
        }, 1, null);
        ImageView ivNext = ((FragmentCircuitSectionSettingBinding) getViewBinding()).ivNext;
        Intrinsics.checkNotNullExpressionValue(ivNext, "ivNext");
        ViewExt__ViewExtKt.singleClick$default(ivNext, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitSectionSettingFragment.bindAction$lambda$1(this.f$0, (View) obj);
            }
        }, 1, null);
        getViewModel().sendEvent(new CircuitSectionSettingContract.Event.FetchCircuitDetail(getCircuit().getId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindAction$lambda$0(CircuitSectionSettingFragment circuitSectionSettingFragment, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        int i = circuitSectionSettingFragment.selectedIndex;
        if (i > 0) {
            circuitSectionSettingFragment.selectSectionSettingAt(i - 1);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindAction$lambda$1(CircuitSectionSettingFragment circuitSectionSettingFragment, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (circuitSectionSettingFragment.selectedIndex < circuitSectionSettingFragment.getCornerByCornerSetting().getSettings().size() - 1) {
            circuitSectionSettingFragment.selectSectionSettingAt(circuitSectionSettingFragment.selectedIndex + 1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initSectionSettings(CornerByCornerSettingPoint settingPoint) {
        String modelId;
        ((FragmentCircuitSectionSettingBinding) getViewBinding()).llSectionSettings.removeAllViews();
        CornerByCornerParameterType.Companion companion = CornerByCornerParameterType.INSTANCE;
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        if (associatedVehicleModel == null || (modelId = associatedVehicleModel.getModelId()) == null) {
            modelId = "";
        }
        for (final CornerByCornerParameterType cornerByCornerParameterType : companion.getCornerByCornerParameters(modelId)) {
            ArrayList arrayList = new ArrayList();
            DataManager.CbcSettingsState cbcSettingsStateCheckCbcSetting = DataManager.INSTANCE.checkCbcSetting();
            if (!cbcSettingsStateCheckCbcSetting.isCbcEngine()) {
                CollectionsKt.addAll(arrayList, CornerByCornerParameterType.INSTANCE.getRACE_PACK_SETTINGS());
            } else if (!cbcSettingsStateCheckCbcSetting.isCbcSuspension()) {
                CollectionsKt.addAll(arrayList, CornerByCornerParameterType.INSTANCE.getSUSPENSION_PACK_SETTINGS());
            }
            if (!arrayList.contains(cornerByCornerParameterType)) {
                int identifier = getResources().getIdentifier(cornerByCornerParameterType.getStringRes(), TypedValues.Custom.S_STRING, requireContext().getPackageName());
                String string = identifier != 0 ? getString(identifier) : cornerByCornerParameterType.getValue();
                Intrinsics.checkNotNull(string);
                if (cornerByCornerParameterType.getIsOptions()) {
                    Context contextRequireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    ItemSectionOptionsSetting itemSectionOptionsSetting = new ItemSectionOptionsSetting(contextRequireContext, null, 0, 6, null);
                    itemSectionOptionsSetting.initData(string, ADCMode.INSTANCE.fromValue(settingPoint.getAdcMode()).getName(), ADCMode.INSTANCE.getNames());
                    itemSectionOptionsSetting.initListeners(new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingFragment$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CircuitSectionSettingFragment.initSectionSettings$lambda$0$0$0(this.f$0, (String) obj);
                        }
                    });
                    ((FragmentCircuitSectionSettingBinding) getViewBinding()).llSectionSettings.addView(itemSectionOptionsSetting.getRootView());
                } else {
                    Context contextRequireContext2 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                    ItemSectionIncreaseDecreaseSetting itemSectionIncreaseDecreaseSetting = new ItemSectionIncreaseDecreaseSetting(contextRequireContext2, null, 0, 6, null);
                    itemSectionIncreaseDecreaseSetting.initData(string, settingPoint.getValueFromParameterType(cornerByCornerParameterType), CornerByCornerParameterType.INSTANCE.getValueRange(cornerByCornerParameterType));
                    itemSectionIncreaseDecreaseSetting.initListeners(new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingFragment$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CircuitSectionSettingFragment.initSectionSettings$lambda$0$1$0(this.f$0, cornerByCornerParameterType, ((Integer) obj).intValue());
                        }
                    }, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingFragment$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CircuitSectionSettingFragment.initSectionSettings$lambda$0$1$1(this.f$0, cornerByCornerParameterType, ((Integer) obj).intValue());
                        }
                    });
                    ((FragmentCircuitSectionSettingBinding) getViewBinding()).llSectionSettings.addView(itemSectionIncreaseDecreaseSetting.getRootView());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initSectionSettings$lambda$0$0$0(CircuitSectionSettingFragment circuitSectionSettingFragment, String option) {
        Intrinsics.checkNotNullParameter(option, "option");
        CornerByCornerSetting cornerByCornerSetting = circuitSectionSettingFragment.updatedCornerByCornerSetting;
        if (cornerByCornerSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updatedCornerByCornerSetting");
            cornerByCornerSetting = null;
        }
        cornerByCornerSetting.getSettings().get(circuitSectionSettingFragment.selectedIndex).setAdcMode(ADCMode.INSTANCE.fromName(option).getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initSectionSettings$lambda$0$1$0(CircuitSectionSettingFragment circuitSectionSettingFragment, CornerByCornerParameterType cornerByCornerParameterType, int i) {
        CornerByCornerSetting cornerByCornerSetting = circuitSectionSettingFragment.updatedCornerByCornerSetting;
        if (cornerByCornerSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updatedCornerByCornerSetting");
            cornerByCornerSetting = null;
        }
        cornerByCornerSetting.getSettings().get(circuitSectionSettingFragment.selectedIndex).applyValueFromParameterType(cornerByCornerParameterType, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initSectionSettings$lambda$0$1$1(CircuitSectionSettingFragment circuitSectionSettingFragment, CornerByCornerParameterType cornerByCornerParameterType, int i) {
        CornerByCornerSetting cornerByCornerSetting = circuitSectionSettingFragment.updatedCornerByCornerSetting;
        if (cornerByCornerSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updatedCornerByCornerSetting");
            cornerByCornerSetting = null;
        }
        cornerByCornerSetting.getSettings().get(circuitSectionSettingFragment.selectedIndex).applyValueFromParameterType(cornerByCornerParameterType, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void selectSectionSettingAt(int position) {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity");
        ((CornerByCornerActivity) fragmentActivityRequireActivity).selectSectionSettingAt(position);
        this.selectedIndex = position;
        ((FragmentCircuitSectionSettingBinding) getViewBinding()).tvSectionName.setText(getString(R.string.cxc_section) + " " + (position + 1));
        CornerByCornerSetting cornerByCornerSetting = this.updatedCornerByCornerSetting;
        if (cornerByCornerSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updatedCornerByCornerSetting");
            cornerByCornerSetting = null;
        }
        initSectionSettings(cornerByCornerSetting.getSettings().get(this.selectedIndex));
    }
}

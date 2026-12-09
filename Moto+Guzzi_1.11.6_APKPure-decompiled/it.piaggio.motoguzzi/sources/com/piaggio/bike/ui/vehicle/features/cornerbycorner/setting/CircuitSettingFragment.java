package com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcherKt;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.os.BundleKt;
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
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;
import com.piaggio.bike.core.adapter.AdapterBuilderKt;
import com.piaggio.bike.core.adapter.RowView;
import com.piaggio.bike.core.adapter.TemplateAdapter;
import com.piaggio.bike.core.extension.CommonExt;
import com.piaggio.bike.core.extension.ViewExt__ViewExtKt;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.model.ADCMode;
import com.piaggio.bike.data.model.Circuit;
import com.piaggio.bike.data.model.CornerByCornerParameterType;
import com.piaggio.bike.data.model.CornerByCornerSetting;
import com.piaggio.bike.data.model.CornerByCornerSettingPoint;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.databinding.FragmentCircuitSettingBinding;
import com.piaggio.bike.databinding.ItemCircuitSectionSettingBinding;
import com.piaggio.bike.ui.commons.DialogSettings;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingFragment;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: CircuitSettingFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020%H\u0016J\b\u0010'\u001a\u00020%H\u0016J\b\u0010(\u001a\u00020%H\u0002J\b\u0010)\u001a\u00020%H\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentCircuitSettingBinding;", "<init>", "()V", "circuit", "Lcom/piaggio/bike/data/model/Circuit;", "getCircuit", "()Lcom/piaggio/bike/data/model/Circuit;", "circuit$delegate", "Lkotlin/Lazy;", "action", "", "getAction", "()I", "action$delegate", "cornerByCornerSetting", "Lcom/piaggio/bike/data/model/CornerByCornerSetting;", "getCornerByCornerSetting", "()Lcom/piaggio/bike/data/model/CornerByCornerSetting;", "cornerByCornerSetting$delegate", "viewModel", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingViewModel;", "getViewModel", "()Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingViewModel;", "viewModel$delegate", "shouldFetchChanges", "", "adapter", "Lcom/piaggio/bike/core/adapter/TemplateAdapter;", "Lcom/piaggio/bike/data/model/CornerByCornerSettingPoint;", "Lcom/piaggio/bike/databinding/ItemCircuitSectionSettingBinding;", "settingTitle", "", "onBackPressedCallback", "Landroidx/activity/OnBackPressedCallback;", "bindView", "", "bindState", "onDestroyView", "showConfirmExitPopup", "showNameNotChangeErrorPopup", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class CircuitSettingFragment extends Hilt_CircuitSettingFragment<FragmentCircuitSettingBinding> {
    public static final int ACTION_ADD = 0;
    public static final int ACTION_DUPLICATE = 2;
    public static final int ACTION_EDIT = 1;
    private static final String ARG_ACTION = "arg_action";
    private static final String ARG_CIRCUIT = "arg_circuit";
    private static final String ARG_CORNER_BY_CORNER_SETTING = "arg_corner_by_corner_setting";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String POPBACK_ARG_SHOULD_FETCH_CHANGES = "popback_arg_should_fetch_changes";
    public static final String POPBACK_PUSHED_SETTING_ID = "popback_pushed_setting_id";
    public static final String POPBACK_SHOULD_FETCH_CHANGES = "popback_should_fetch_changes";

    /* JADX INFO: renamed from: action$delegate, reason: from kotlin metadata */
    private final Lazy action;
    private TemplateAdapter<CornerByCornerSettingPoint, ItemCircuitSectionSettingBinding> adapter;

    /* JADX INFO: renamed from: circuit$delegate, reason: from kotlin metadata */
    private final Lazy circuit;

    /* JADX INFO: renamed from: cornerByCornerSetting$delegate, reason: from kotlin metadata */
    private final Lazy cornerByCornerSetting;
    private OnBackPressedCallback onBackPressedCallback;
    private String settingTitle;
    private boolean shouldFetchChanges;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    @JvmStatic
    public static final CircuitSettingFragment newInstance(Circuit circuit, int i, CornerByCornerSetting cornerByCornerSetting) {
        return INSTANCE.newInstance(circuit, i, cornerByCornerSetting);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: CircuitSettingFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentCircuitSettingBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentCircuitSettingBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentCircuitSettingBinding;", 0);
        }

        public final FragmentCircuitSettingBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentCircuitSettingBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentCircuitSettingBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public CircuitSettingFragment() {
        super(AnonymousClass1.INSTANCE);
        this.circuit = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CircuitSettingFragment.circuit_delegate$lambda$0(this.f$0);
            }
        });
        this.action = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(CircuitSettingFragment.action_delegate$lambda$0(this.f$0));
            }
        });
        this.cornerByCornerSetting = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CircuitSettingFragment.cornerByCornerSetting_delegate$lambda$0(this.f$0);
            }
        });
        final CircuitSettingFragment circuitSettingFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return circuitSettingFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(circuitSettingFragment, Reflection.getOrCreateKotlinClass(CircuitSettingViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment$special$$inlined$viewModels$default$5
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
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? circuitSettingFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
        this.settingTitle = "";
    }

    private final Circuit getCircuit() {
        return (Circuit) this.circuit.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Circuit circuit_delegate$lambda$0(CircuitSettingFragment circuitSettingFragment) {
        Parcelable parcelable;
        Bundle arguments = circuitSettingFragment.getArguments();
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

    private final int getAction() {
        return ((Number) this.action.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int action_delegate$lambda$0(CircuitSettingFragment circuitSettingFragment) {
        Bundle arguments = circuitSettingFragment.getArguments();
        if (arguments != null) {
            return arguments.getInt(ARG_ACTION);
        }
        return 0;
    }

    private final CornerByCornerSetting getCornerByCornerSetting() {
        return (CornerByCornerSetting) this.cornerByCornerSetting.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CornerByCornerSetting cornerByCornerSetting_delegate$lambda$0(CircuitSettingFragment circuitSettingFragment) {
        Parcelable parcelable;
        Bundle arguments = circuitSettingFragment.getArguments();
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

    private final CircuitSettingViewModel getViewModel() {
        return (CircuitSettingViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: compiled from: CircuitSettingFragment.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0015H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingFragment$Companion;", "", "<init>", "()V", "ARG_CIRCUIT", "", "ARG_ACTION", "ARG_CORNER_BY_CORNER_SETTING", "ACTION_ADD", "", "ACTION_EDIT", "ACTION_DUPLICATE", "POPBACK_SHOULD_FETCH_CHANGES", "POPBACK_ARG_SHOULD_FETCH_CHANGES", "POPBACK_PUSHED_SETTING_ID", "newInstance", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingFragment;", "circuit", "Lcom/piaggio/bike/data/model/Circuit;", "action", "cornerByCornerSetting", "Lcom/piaggio/bike/data/model/CornerByCornerSetting;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final CircuitSettingFragment newInstance(Circuit circuit, int action, CornerByCornerSetting cornerByCornerSetting) {
            Intrinsics.checkNotNullParameter(circuit, "circuit");
            Intrinsics.checkNotNullParameter(cornerByCornerSetting, "cornerByCornerSetting");
            CircuitSettingFragment circuitSettingFragment = new CircuitSettingFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(CircuitSettingFragment.ARG_CIRCUIT, circuit);
            bundle.putInt(CircuitSettingFragment.ARG_ACTION, action);
            bundle.putParcelable(CircuitSettingFragment.ARG_CORNER_BY_CORNER_SETTING, cornerByCornerSetting);
            circuitSettingFragment.setArguments(bundle);
            return circuitSettingFragment;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        String name;
        String modelId;
        int action = getAction();
        if (action == 1) {
            name = getCornerByCornerSetting().getName();
        } else if (action == 2) {
            name = getCornerByCornerSetting().getName() + "Copy";
        } else {
            name = "unnamed";
        }
        this.settingTitle = name;
        FragmentActivity activity = getActivity();
        CornerByCornerActivity cornerByCornerActivity = activity instanceof CornerByCornerActivity ? (CornerByCornerActivity) activity : null;
        if (cornerByCornerActivity != null) {
            cornerByCornerActivity.setToolbarTitle(this.settingTitle, true, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CircuitSettingFragment.bindView$lambda$0(this.f$0, (String) obj);
                }
            });
        }
        getViewModel().sendEvent(CircuitSettingContract.Event.FetchSettingsAccess.INSTANCE);
        CornerByCornerParameterType.Companion companion = CornerByCornerParameterType.INSTANCE;
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        if (associatedVehicleModel == null || (modelId = associatedVehicleModel.getModelId()) == null) {
            modelId = "";
        }
        final List<CornerByCornerParameterType> cornerByCornerParameters = companion.getCornerByCornerParameters(modelId);
        LinearLayout linearLayout = ((FragmentCircuitSettingBinding) getViewBinding()).llHeader;
        linearLayout.removeAllViews();
        float f = 3.0f;
        linearLayout.setWeightSum(((cornerByCornerParameters.size() + 1) * 3.0f) + 1);
        TextView textView = new TextView(requireContext());
        textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 3.0f));
        textView.setGravity(17);
        textView.setPadding(CommonExt.toDp(8), 0, CommonExt.toDp(8), 0);
        textView.setTextAppearance(R.style.TextView_Large_Bold);
        textView.setText(getString(R.string.cxc_all_sections));
        textView.setTextSize(14.0f);
        linearLayout.addView(textView);
        for (CornerByCornerParameterType cornerByCornerParameterType : cornerByCornerParameters) {
            TextView textView2 = new TextView(requireContext());
            textView2.setLayoutParams(new LinearLayout.LayoutParams(0, -2, f));
            textView2.setGravity(17);
            textView2.setPadding(CommonExt.toDp(8), 0, CommonExt.toDp(8), 0);
            textView2.setTextAppearance(R.style.TextView_Large_Bold);
            textView2.setText(getString(textView2.getResources().getIdentifier(cornerByCornerParameterType.getStringRes(), TypedValues.Custom.S_STRING, requireContext().getPackageName())));
            textView2.setTextSize(14.0f);
            linearLayout.addView(textView2);
            f = 3.0f;
        }
        this.adapter = AdapterBuilderKt.adapterOf$default(new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitSettingFragment.bindView$lambda$2((ViewGroup) obj);
            }
        }, new Function2() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CircuitSettingFragment.bindView$lambda$3(cornerByCornerParameters, this, (RowView) obj, (TemplateAdapter) obj2);
            }
        }, null, 4, null);
        RecyclerView recyclerView = ((FragmentCircuitSettingBinding) getViewBinding()).recyclerView;
        TemplateAdapter<CornerByCornerSettingPoint, ItemCircuitSectionSettingBinding> templateAdapter = this.adapter;
        if (templateAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            templateAdapter = null;
        }
        recyclerView.setAdapter(templateAdapter);
        if (!DataManager.INSTANCE.getAppStatus().isVehicleConnectedState()) {
            ((FragmentCircuitSettingBinding) getViewBinding()).btnSaveChanges.setText(getString(R.string.cxc_save_changes));
        }
        final MaterialButton materialButton = ((FragmentCircuitSettingBinding) getViewBinding()).btnSaveChanges;
        Intrinsics.checkNotNull(materialButton);
        ViewExt__ViewExtKt.singleClick$default(materialButton, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitSettingFragment.bindView$lambda$4$0(this.f$0, materialButton, (View) obj);
            }
        }, 1, null);
        ((FragmentCircuitSettingBinding) getViewBinding()).recyclerView.post(new Runnable() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                CircuitSettingFragment.bindView$lambda$5(this.f$0);
            }
        });
        this.onBackPressedCallback = OnBackPressedDispatcherKt.addCallback$default(requireActivity().getOnBackPressedDispatcher(), this, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitSettingFragment.bindView$lambda$6(this.f$0, (OnBackPressedCallback) obj);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$0(CircuitSettingFragment circuitSettingFragment, String updatedName) {
        CornerByCornerSetting cornerByCornerSettingCopy$default;
        Intrinsics.checkNotNullParameter(updatedName, "updatedName");
        CornerByCornerSetting cornerByCornerSetting = circuitSettingFragment.getViewModel().getState().getValue().getCornerByCornerSetting();
        if (cornerByCornerSetting != null && (cornerByCornerSettingCopy$default = CornerByCornerSetting.copy$default(cornerByCornerSetting, null, null, null, updatedName, null, null, null, null, 0L, 0L, false, 2039, null)) != null) {
            circuitSettingFragment.settingTitle = updatedName;
            circuitSettingFragment.getViewModel().sendEvent(new CircuitSettingContract.Event.UpdateCornerByCornerSetting(cornerByCornerSettingCopy$default));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$3(List list, final CircuitSettingFragment circuitSettingFragment, RowView rowView, TemplateAdapter templateAdapter) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(rowView, "rowView");
        Intrinsics.checkNotNullParameter(templateAdapter, "<unused var>");
        Pair row = rowView.getRow();
        ItemCircuitSectionSettingBinding itemCircuitSectionSettingBinding = (ItemCircuitSectionSettingBinding) row.component1();
        final CornerByCornerSettingPoint cornerByCornerSettingPoint = (CornerByCornerSettingPoint) row.component2();
        int iIntValue = rowView.getView().getSecond().intValue();
        LinearLayout linearLayout = itemCircuitSectionSettingBinding.llItems;
        linearLayout.removeAllViews();
        linearLayout.setWeightSum(((list.size() + 1) * 3.0f) + 1);
        TextView textView = new TextView(circuitSettingFragment.requireContext());
        textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 3.0f));
        int i = 17;
        textView.setGravity(17);
        textView.setPadding(0, CommonExt.toDp(12), CommonExt.toDp(2), 0);
        textView.setTextAppearance(R.style.TextView_Medium_Regular);
        textView.setText(circuitSettingFragment.getString(R.string.cxc_section) + " " + (iIntValue + 1));
        float f = 12.0f;
        textView.setTextSize(12.0f);
        linearLayout.addView(textView);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            CornerByCornerParameterType cornerByCornerParameterType = (CornerByCornerParameterType) it2.next();
            TextView textView2 = new TextView(circuitSettingFragment.requireContext());
            textView2.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 3.0f));
            textView2.setGravity(i);
            textView2.setPadding(0, CommonExt.toDp(12), 0, CommonExt.toDp(12));
            textView2.setTextAppearance(R.style.TextView_Medium_Regular);
            if (cornerByCornerParameterType == CornerByCornerParameterType.ADC_MODE) {
                strValueOf = ADCMode.INSTANCE.fromValue(cornerByCornerSettingPoint.getValueFromParameterType(cornerByCornerParameterType)).getName();
            } else {
                strValueOf = String.valueOf(cornerByCornerSettingPoint.getValueFromParameterType(cornerByCornerParameterType));
            }
            textView2.setText(strValueOf);
            textView2.setTextSize(f);
            DataManager.CbcSettingsState cbcSettingsStateCheckCbcSetting = DataManager.INSTANCE.checkCbcSetting();
            if (!cbcSettingsStateCheckCbcSetting.isCbcSuspension() && cornerByCornerParameterType == CornerByCornerParameterType.ADC_MODE) {
                textView2.setBackground(ContextCompat.getDrawable(textView2.getContext(), R.drawable.cxc_locked));
                textView2.setText("-");
                textView2.setPadding(0, 0, 0, 0);
                textView2.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 3.0f));
            }
            if (!cbcSettingsStateCheckCbcSetting.isCbcEngine() && CornerByCornerParameterType.INSTANCE.isRacePackSetting(cornerByCornerParameterType)) {
                textView2.setBackground(ContextCompat.getDrawable(textView2.getContext(), R.drawable.cxc_locked));
                textView2.setText("-");
                textView2.setPadding(0, 0, 0, 0);
                textView2.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 3.0f));
            }
            linearLayout.addView(textView2);
            f = 12.0f;
            i = 17;
        }
        ConstraintLayout root = itemCircuitSectionSettingBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewExt__ViewExtKt.singleClick$default(root, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitSettingFragment.bindView$lambda$3$1(this.f$0, cornerByCornerSettingPoint, (View) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$3$1(CircuitSettingFragment circuitSettingFragment, CornerByCornerSettingPoint cornerByCornerSettingPoint, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        TemplateAdapter<CornerByCornerSettingPoint, ItemCircuitSectionSettingBinding> templateAdapter = circuitSettingFragment.adapter;
        TemplateAdapter<CornerByCornerSettingPoint, ItemCircuitSectionSettingBinding> templateAdapter2 = null;
        if (templateAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            templateAdapter = null;
        }
        templateAdapter.select(cornerByCornerSettingPoint);
        FragmentActivity activity = circuitSettingFragment.getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity != null) {
            int i = R.id.container;
            CircuitSectionSettingFragment.Companion companion = CircuitSectionSettingFragment.INSTANCE;
            Circuit circuit = circuitSettingFragment.getCircuit();
            CornerByCornerSetting cornerByCornerSetting = circuitSettingFragment.getViewModel().getState().getValue().getCornerByCornerSetting();
            Intrinsics.checkNotNull(cornerByCornerSetting);
            TemplateAdapter<CornerByCornerSettingPoint, ItemCircuitSectionSettingBinding> templateAdapter3 = circuitSettingFragment.adapter;
            if (templateAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                templateAdapter2 = templateAdapter3;
            }
            ActivityExtensionKt.replaceFragmentWithAnimation$default(appCompatActivity, i, companion.newInstance(circuit, cornerByCornerSetting, templateAdapter2.selectedIndex()), null, true, 4, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$4$0(CircuitSettingFragment circuitSettingFragment, MaterialButton materialButton, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        circuitSettingFragment.shouldFetchChanges = true;
        if (DataManager.INSTANCE.getAppStatus().isVehicleConnectedState()) {
            CircuitSettingViewModel viewModel = circuitSettingFragment.getViewModel();
            Context context = materialButton.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            viewModel.sendEvent(new CircuitSettingContract.Event.SaveAndPushChanges(context));
        } else {
            circuitSettingFragment.getViewModel().sendEvent(new CircuitSettingContract.Event.SaveChanges(false, 1, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$5(CircuitSettingFragment circuitSettingFragment) {
        circuitSettingFragment.getViewModel().sendEvent(new CircuitSettingContract.Event.FetchCircuitDetail(circuitSettingFragment.getCircuit().getId(), CornerByCornerSetting.copy$default(circuitSettingFragment.getCornerByCornerSetting(), null, null, null, circuitSettingFragment.settingTitle, null, null, null, null, 0L, 0L, false, 2039, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$6(CircuitSettingFragment circuitSettingFragment, OnBackPressedCallback addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        if (circuitSettingFragment.getAction() == 1) {
            circuitSettingFragment.getViewModel().sendEvent(CircuitSettingContract.Event.CompareSettingsBeforeExit.INSTANCE);
        } else {
            circuitSettingFragment.showConfirmExitPopup();
        }
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindState() {
        super.bindState();
        CircuitSettingFragment circuitSettingFragment = this;
        FragmentKt.setFragmentResultListener(circuitSettingFragment, CircuitSectionSettingFragment.POPBACK_CIRCUIT_SETTING, new Function2() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CircuitSettingFragment.bindState$lambda$0(this.f$0, (String) obj, (Bundle) obj2);
            }
        });
        StateFlow<CircuitSettingContract.State> state = getViewModel().getState();
        Lifecycle.State state2 = Lifecycle.State.RESUMED;
        LifecycleOwner viewLifecycleOwner = circuitSettingFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        FlowKt.launchIn(FlowKt.onEach(FlowExtKt.flowWithLifecycle(state, viewLifecycleOwner.getLifecycle(), state2), new CircuitSettingFragment$bindState$$inlined$collectInFragment$default$1(null, this)), LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner));
        Flow<CircuitSettingContract.SideEffect> sideEffect = getViewModel().getSideEffect();
        Lifecycle.State state3 = Lifecycle.State.RESUMED;
        LifecycleOwner viewLifecycleOwner2 = circuitSettingFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        FlowKt.launchIn(FlowKt.onEach(FlowExtKt.flowWithLifecycle(sideEffect, viewLifecycleOwner2.getLifecycle(), state3), new CircuitSettingFragment$bindState$$inlined$collectInFragment$default$2(null, this)), LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2));
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() throws Exception {
        View view = getView();
        if (view != null) {
            ViewExtensionKt.hideKeyboard(view);
        }
        OnBackPressedCallback onBackPressedCallback = this.onBackPressedCallback;
        if (onBackPressedCallback != null) {
            onBackPressedCallback.remove();
        }
        FragmentKt.setFragmentResult(this, POPBACK_SHOULD_FETCH_CHANGES, BundleKt.bundleOf(TuplesKt.to(POPBACK_ARG_SHOULD_FETCH_CHANGES, Boolean.valueOf(this.shouldFetchChanges)), TuplesKt.to(POPBACK_PUSHED_SETTING_ID, getCornerByCornerSetting().getId())));
        super.onDestroyView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showConfirmExitPopup() {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.INFO);
        dialogSettings.setIconColor(Integer.valueOf(ContextCompat.getColor(requireContext(), R.color.alert_error)));
        String string = getString(R.string.cxc_attention);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.cxc_setting_popup_confirm_discard_edit);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        String string3 = getString(R.string.cxc_save);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        dialogSettings.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CircuitSettingFragment.showConfirmExitPopup$lambda$0$0(this.f$0);
            }
        });
        dialogSettings.setNegativeButtonLabel(getString(R.string.cxc_discard_chaged));
        dialogSettings.setNegativeButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CircuitSettingFragment.showConfirmExitPopup$lambda$0$1(this.f$0);
            }
        });
        showCustomDialog(dialogSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showConfirmExitPopup$lambda$0$0(CircuitSettingFragment circuitSettingFragment) {
        circuitSettingFragment.shouldFetchChanges = true;
        circuitSettingFragment.getViewModel().sendEvent(new CircuitSettingContract.Event.SaveChanges(false, 1, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showConfirmExitPopup$lambda$0$1(CircuitSettingFragment circuitSettingFragment) {
        circuitSettingFragment.shouldFetchChanges = false;
        OnBackPressedCallback onBackPressedCallback = circuitSettingFragment.onBackPressedCallback;
        if (onBackPressedCallback != null) {
            onBackPressedCallback.setEnabled(false);
        }
        circuitSettingFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showNameNotChangeErrorPopup() {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.WARNING);
        dialogSettings.setIconColor(Integer.valueOf(ContextCompat.getColor(requireContext(), R.color.alert_warning)));
        String string = getString(R.string.cxc_attention);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.cxc_setting_popup_setting_rename);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        String string3 = getString(R.string.cxc_save);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        dialogSettings.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CircuitSettingFragment.showNameNotChangeErrorPopup$lambda$0$0(this.f$0);
            }
        });
        dialogSettings.setNegativeButtonLabel(getString(R.string.cxc_rename));
        dialogSettings.setNegativeButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CircuitSettingFragment.showNameNotChangeErrorPopup$lambda$0$1(this.f$0);
            }
        });
        showCustomDialog(dialogSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showNameNotChangeErrorPopup$lambda$0$0(CircuitSettingFragment circuitSettingFragment) {
        circuitSettingFragment.shouldFetchChanges = true;
        circuitSettingFragment.getViewModel().sendEvent(new CircuitSettingContract.Event.SaveChanges(true));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showNameNotChangeErrorPopup$lambda$0$1(CircuitSettingFragment circuitSettingFragment) {
        FragmentActivity fragmentActivityRequireActivity = circuitSettingFragment.requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity");
        ((CornerByCornerActivity) fragmentActivityRequireActivity).showEditTitleDialog(circuitSettingFragment.settingTitle);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ItemCircuitSectionSettingBinding bindView$lambda$2(ViewGroup adapterOf) {
        Intrinsics.checkNotNullParameter(adapterOf, "$this$adapterOf");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(adapterOf.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        ItemCircuitSectionSettingBinding itemCircuitSectionSettingBindingInflate = ItemCircuitSectionSettingBinding.inflate(layoutInflaterFrom, adapterOf, false);
        Intrinsics.checkNotNull(itemCircuitSectionSettingBindingInflate);
        return itemCircuitSectionSettingBindingInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindState$lambda$0(CircuitSettingFragment circuitSettingFragment, String str, Bundle bundle) {
        Parcelable parcelable;
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (Build.VERSION.SDK_INT >= 33) {
            parcelable = (Parcelable) bundle.getParcelable(CircuitSectionSettingFragment.POPBACK_ARG_CIRCUIT_SETTING, CornerByCornerSetting.class);
        } else {
            Parcelable parcelable2 = bundle.getParcelable(CircuitSectionSettingFragment.POPBACK_ARG_CIRCUIT_SETTING);
            if (!(parcelable2 instanceof CornerByCornerSetting)) {
                parcelable2 = null;
            }
            parcelable = (CornerByCornerSetting) parcelable2;
        }
        CornerByCornerSetting cornerByCornerSetting = (CornerByCornerSetting) parcelable;
        if (cornerByCornerSetting != null) {
            circuitSettingFragment.getViewModel().sendEvent(new CircuitSettingContract.Event.UpdateCornerByCornerSetting(cornerByCornerSetting));
        }
        return Unit.INSTANCE;
    }
}

package com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits;

import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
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
import androidx.viewbinding.ViewBinding;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;
import com.piaggio.bike.R;
import com.piaggio.bike.core.adapter.AdapterBuilderKt;
import com.piaggio.bike.core.adapter.RowView;
import com.piaggio.bike.core.adapter.TemplateAdapter;
import com.piaggio.bike.core.extension.ViewExt;
import com.piaggio.bike.core.extension.ViewExt__ViewExtKt;
import com.piaggio.bike.data.model.Circuit;
import com.piaggio.bike.data.model.CircuitPlaceSuggestion;
import com.piaggio.bike.databinding.FragmentCircuitsBinding;
import com.piaggio.bike.databinding.ItemCircuitSuggestionSearchBinding;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerContract;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerViewModel;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataFragment;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import com.piaggio.bike.utils.extension.LayoutInflateExtensionsKt;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import java.text.Collator;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: CircuitsFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u0000 12\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u00011B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016J\b\u0010\u001e\u001a\u00020\u001cH\u0002J\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0 H\u0002J\u0010\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020&H\u0002J0\u0010'\u001a\u00020\u001c2\f\u0010(\u001a\b\u0012\u0002\b\u0003\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0016J\u0016\u00100\u001a\u00020\u001c2\f\u0010(\u001a\b\u0012\u0002\b\u0003\u0018\u00010)H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsFragment;", "Landroid/widget/AdapterView$OnItemSelectedListener;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentCircuitsBinding;", "<init>", "()V", "viewModel", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsViewModel;", "getViewModel", "()Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "activityViewModel", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerViewModel;", "getActivityViewModel", "()Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerViewModel;", "activityViewModel$delegate", "adapter", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsAdapter;", "suggestionSearchAdapter", "Lcom/piaggio/bike/core/adapter/TemplateAdapter;", "Lcom/piaggio/bike/data/model/CircuitPlaceSuggestion;", "Lcom/piaggio/bike/databinding/ItemCircuitSuggestionSearchBinding;", "countryChooserAdapter", "Landroid/widget/SpinnerAdapter;", SearchIntents.EXTRA_QUERY, "", "bindView", "", "bindState", "bindActions", "parseCircuits", "", "", "circuits", "Lcom/piaggio/bike/data/model/Circuit;", "toggleSuggestionSearch", "isShow", "", "onItemSelected", "parent", "Landroid/widget/AdapterView;", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "position", "", "id", "", "onNothingSelected", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class CircuitsFragment extends Hilt_CircuitsFragment<FragmentCircuitsBinding> implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: activityViewModel$delegate, reason: from kotlin metadata */
    private final Lazy activityViewModel;
    private CircuitsAdapter adapter;
    private SpinnerAdapter countryChooserAdapter;
    private String query;
    private TemplateAdapter<CircuitPlaceSuggestion, ItemCircuitSuggestionSearchBinding> suggestionSearchAdapter;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    @JvmStatic
    public static final CircuitsFragment newInstance() {
        return INSTANCE.newInstance();
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> parent) {
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: CircuitsFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentCircuitsBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentCircuitsBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentCircuitsBinding;", 0);
        }

        public final FragmentCircuitsBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentCircuitsBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentCircuitsBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public CircuitsFragment() {
        super(AnonymousClass1.INSTANCE);
        final CircuitsFragment circuitsFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return circuitsFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(circuitsFragment, Reflection.getOrCreateKotlinClass(CircuitsViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsFragment$special$$inlined$viewModels$default$5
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
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? circuitsFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
        this.activityViewModel = FragmentViewModelLazyKt.createViewModelLazy(circuitsFragment, Reflection.getOrCreateKotlinClass(CornerByCornerViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return circuitsFragment.requireActivity().getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function2 = function1;
                return (function2 == null || (creationExtras = (CreationExtras) function2.invoke()) == null) ? circuitsFragment.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return circuitsFragment.requireActivity().getDefaultViewModelProviderFactory();
            }
        });
    }

    private final CircuitsViewModel getViewModel() {
        return (CircuitsViewModel) this.viewModel.getValue();
    }

    private final CornerByCornerViewModel getActivityViewModel() {
        return (CornerByCornerViewModel) this.activityViewModel.getValue();
    }

    /* JADX INFO: compiled from: CircuitsFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final CircuitsFragment newInstance() {
            return new CircuitsFragment();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        super.bindView();
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity");
        CornerByCornerActivity.setToolbarTitle$default((CornerByCornerActivity) activity, null, false, null, 6, null);
        getActivityViewModel().sendEvent(CornerByCornerContract.Event.ShowCircuits.INSTANCE);
        this.adapter = new CircuitsAdapter(new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitsFragment.bindView$lambda$0(this.f$0, (Circuit) obj);
            }
        });
        RecyclerView recyclerView = ((FragmentCircuitsBinding) getViewBinding()).recyclerView;
        CircuitsAdapter circuitsAdapter = this.adapter;
        TemplateAdapter<CircuitPlaceSuggestion, ItemCircuitSuggestionSearchBinding> templateAdapter = null;
        if (circuitsAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            circuitsAdapter = null;
        }
        recyclerView.setAdapter(circuitsAdapter);
        ArrayAdapter<CharSequence> arrayAdapterCreateFromResource = ArrayAdapter.createFromResource(requireContext(), R.array.cxc_country_dropdown, android.R.layout.simple_spinner_item);
        arrayAdapterCreateFromResource.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        arrayAdapterCreateFromResource.sort(Collator.getInstance());
        ArrayAdapter<CharSequence> arrayAdapter = arrayAdapterCreateFromResource;
        ((FragmentCircuitsBinding) getViewBinding()).countryChooser.setAdapter((SpinnerAdapter) arrayAdapter);
        Intrinsics.checkNotNullExpressionValue(arrayAdapterCreateFromResource, "also(...)");
        this.countryChooserAdapter = arrayAdapter;
        Spinner spinner = ((FragmentCircuitsBinding) getViewBinding()).countryChooser;
        SpinnerAdapter spinnerAdapter = this.countryChooserAdapter;
        if (spinnerAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countryChooserAdapter");
            spinnerAdapter = null;
        }
        spinner.setAdapter(spinnerAdapter);
        ((FragmentCircuitsBinding) getViewBinding()).countryChooser.setOnItemSelectedListener(this);
        this.suggestionSearchAdapter = AdapterBuilderKt.adapterOf$default(new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitsFragment.bindView$lambda$2((ViewGroup) obj);
            }
        }, new Function2() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CircuitsFragment.bindView$lambda$3(this.f$0, (RowView) obj, (TemplateAdapter) obj2);
            }
        }, null, 4, null);
        RecyclerView recyclerView2 = ((FragmentCircuitsBinding) getViewBinding()).rvSuggestionSearch;
        TemplateAdapter<CircuitPlaceSuggestion, ItemCircuitSuggestionSearchBinding> templateAdapter2 = this.suggestionSearchAdapter;
        if (templateAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("suggestionSearchAdapter");
        } else {
            templateAdapter = templateAdapter2;
        }
        recyclerView2.setAdapter(templateAdapter);
        bindActions();
        toggleSuggestionSearch(false);
        ((FragmentCircuitsBinding) getViewBinding()).recyclerView.post(new Runnable() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsFragment$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                CircuitsFragment.bindView$lambda$4(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$0(CircuitsFragment circuitsFragment, Circuit circuit) {
        Intrinsics.checkNotNullParameter(circuit, "circuit");
        if (circuit.getNeedUpdate()) {
            circuitsFragment.getViewModel().sendEvent(new CircuitsContract.Event.FetchCircuitDetail(circuit.getId()));
        } else {
            FragmentActivity activity = circuitsFragment.getActivity();
            AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
            if (appCompatActivity != null) {
                ActivityExtensionKt.replaceFragment$default(appCompatActivity, R.id.container, CircuitDetailFragment.INSTANCE.newInstance(circuit), null, 0, 0, 0, 0, true, 124, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ItemCircuitSuggestionSearchBinding bindView$lambda$2(ViewGroup adapterOf) {
        Intrinsics.checkNotNullParameter(adapterOf, "$this$adapterOf");
        ViewBinding viewBindingInflate = LayoutInflateExtensionsKt.inflate(adapterOf, CircuitsFragment$bindView$3$1.INSTANCE);
        Intrinsics.checkNotNullExpressionValue(viewBindingInflate, "inflate(...)");
        return (ItemCircuitSuggestionSearchBinding) viewBindingInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$3(final CircuitsFragment circuitsFragment, RowView rowView, TemplateAdapter templateAdapter) {
        Intrinsics.checkNotNullParameter(rowView, "rowView");
        Intrinsics.checkNotNullParameter(templateAdapter, "<unused var>");
        Pair row = rowView.getRow();
        ItemCircuitSuggestionSearchBinding itemCircuitSuggestionSearchBinding = (ItemCircuitSuggestionSearchBinding) row.component1();
        final CircuitPlaceSuggestion circuitPlaceSuggestion = (CircuitPlaceSuggestion) row.component2();
        itemCircuitSuggestionSearchBinding.tvName.setText(circuitPlaceSuggestion.getName());
        TextView tvName = itemCircuitSuggestionSearchBinding.tvName;
        Intrinsics.checkNotNullExpressionValue(tvName, "tvName");
        ViewExt__ViewExtKt.singleClick$default(tvName, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitsFragment.bindView$lambda$3$0(this.f$0, circuitPlaceSuggestion, (View) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit bindView$lambda$3$0(CircuitsFragment circuitsFragment, CircuitPlaceSuggestion circuitPlaceSuggestion, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        ((FragmentCircuitsBinding) circuitsFragment.getViewBinding()).etSearch.setText(circuitPlaceSuggestion.getName());
        circuitsFragment.toggleSuggestionSearch(false);
        circuitsFragment.query = circuitPlaceSuggestion.getCountryCode();
        circuitsFragment.getViewModel().sendEvent(new CircuitsContract.Event.LoadCircuits(circuitsFragment.query));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$4(CircuitsFragment circuitsFragment) {
        circuitsFragment.getViewModel().sendEvent(new CircuitsContract.Event.LoadCircuits(circuitsFragment.query));
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindState() {
        super.bindState();
        StateFlow<CircuitsContract.State> state = getViewModel().getState();
        CircuitsFragment circuitsFragment = this;
        Lifecycle.State state2 = Lifecycle.State.RESUMED;
        LifecycleOwner viewLifecycleOwner = circuitsFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        FlowKt.launchIn(FlowKt.onEach(FlowExtKt.flowWithLifecycle(state, viewLifecycleOwner.getLifecycle(), state2), new CircuitsFragment$bindState$$inlined$collectInFragment$default$1(null, this)), LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner));
        Flow<CircuitsContract.SideEffect> sideEffect = getViewModel().getSideEffect();
        Lifecycle.State state3 = Lifecycle.State.RESUMED;
        LifecycleOwner viewLifecycleOwner2 = circuitsFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        FlowKt.launchIn(FlowKt.onEach(FlowExtKt.flowWithLifecycle(sideEffect, viewLifecycleOwner2.getLifecycle(), state3), new CircuitsFragment$bindState$$inlined$collectInFragment$default$2(null, this)), LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void bindActions() {
        TextInputEditText etSearch = ((FragmentCircuitsBinding) getViewBinding()).etSearch;
        Intrinsics.checkNotNullExpressionValue(etSearch, "etSearch");
        final int i = 6;
        etSearch.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsFragment$bindActions$$inlined$setImeActionOnClickListener$1
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId != i) {
                    return false;
                }
                this.toggleSuggestionSearch(false);
                return true;
            }
        });
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        Flow flowOnEach = FlowKt.onEach(ViewExtensionKt.detectKeyboardClose(fragmentActivityRequireActivity), new AnonymousClass2(null));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        FlowKt.launchIn(flowOnEach, LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner));
        TextInputEditText etSearch2 = ((FragmentCircuitsBinding) getViewBinding()).etSearch;
        Intrinsics.checkNotNullExpressionValue(etSearch2, "etSearch");
        Flow flowOnEach2 = FlowKt.onEach(FlowKt.debounce(FlowKt.drop(ViewExt.textChanges(etSearch2), 1), 250L), new AnonymousClass3(null));
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        FlowKt.launchIn(flowOnEach2, LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2));
        TextView tvMyLocation = ((FragmentCircuitsBinding) getViewBinding()).tvMyLocation;
        Intrinsics.checkNotNullExpressionValue(tvMyLocation, "tvMyLocation");
        ViewExt__ViewExtKt.singleClick$default(tvMyLocation, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitsFragment.bindActions$lambda$1(this.f$0, (View) obj);
            }
        }, 1, null);
        MaterialCardView cvAllRideData = ((FragmentCircuitsBinding) getViewBinding()).cvAllRideData;
        Intrinsics.checkNotNullExpressionValue(cvAllRideData, "cvAllRideData");
        ViewExt__ViewExtKt.singleClick$default(cvAllRideData, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitsFragment.bindActions$lambda$2(this.f$0, (View) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsFragment$bindActions$2, reason: invalid class name */
    /* JADX INFO: compiled from: CircuitsFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsFragment$bindActions$2", f = "CircuitsFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CircuitsFragment.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
            return invoke(bool.booleanValue(), continuation);
        }

        public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CircuitsFragment.this.toggleSuggestionSearch(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsFragment$bindActions$3, reason: invalid class name */
    /* JADX INFO: compiled from: CircuitsFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "input", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsFragment$bindActions$3", f = "CircuitsFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CharSequence, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = CircuitsFragment.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CharSequence charSequence, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(charSequence, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CharSequence charSequence = (CharSequence) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if ((charSequence != null ? Boxing.boxInt(charSequence.length()) : null) != null && charSequence.length() > 1) {
                CircuitsFragment.this.toggleSuggestionSearch(true);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit bindActions$lambda$1(CircuitsFragment circuitsFragment, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        ((FragmentCircuitsBinding) circuitsFragment.getViewBinding()).etSearch.setText((CharSequence) null);
        ((FragmentCircuitsBinding) circuitsFragment.getViewBinding()).etSearch.setHint(circuitsFragment.getString(R.string.cxc_search_title));
        circuitsFragment.toggleSuggestionSearch(false);
        circuitsFragment.getViewModel().sendEvent(new CircuitsContract.Event.LoadCircuits(circuitsFragment.query));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindActions$lambda$2(CircuitsFragment circuitsFragment, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        FragmentActivity activity = circuitsFragment.getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity != null) {
            ActivityExtensionKt.replaceFragment$default(appCompatActivity, R.id.container, CircuitAllRideDataFragment.INSTANCE.newInstance(), null, 0, 0, 0, 0, true, 124, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Object> parseCircuits(List<Circuit> circuits) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : circuits) {
            if (((Circuit) obj).getNeedUpdate()) {
                arrayList2.add(obj);
            } else {
                arrayList3.add(obj);
            }
        }
        Pair pair = new Pair(arrayList2, arrayList3);
        List list = (List) pair.component1();
        List list2 = (List) pair.component2();
        if (!list2.isEmpty()) {
            String string = getString(R.string.cxc_downloaded);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            arrayList.add(string);
            arrayList.addAll(list2);
        }
        List list3 = list;
        if (!list3.isEmpty()) {
            String string2 = getString(R.string.cxc_undownload);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            arrayList.add(string2);
            arrayList.addAll(list3);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void toggleSuggestionSearch(boolean isShow) {
        if (isShow) {
            ((FragmentCircuitsBinding) getViewBinding()).etSearch.requestFocus();
            TextInputEditText etSearch = ((FragmentCircuitsBinding) getViewBinding()).etSearch;
            Intrinsics.checkNotNullExpressionValue(etSearch, "etSearch");
            ViewExtensionKt.showKeyboard(etSearch);
            MaterialCardView cvSuggestionSearch = ((FragmentCircuitsBinding) getViewBinding()).cvSuggestionSearch;
            Intrinsics.checkNotNullExpressionValue(cvSuggestionSearch, "cvSuggestionSearch");
            cvSuggestionSearch.setVisibility(0);
            ((FragmentCircuitsBinding) getViewBinding()).cvSuggestionSearch.setZ(100.0f);
            return;
        }
        TextInputEditText etSearch2 = ((FragmentCircuitsBinding) getViewBinding()).etSearch;
        Intrinsics.checkNotNullExpressionValue(etSearch2, "etSearch");
        ViewExtensionKt.hideKeyboard$default(etSearch2, false, 1, null);
        ((FragmentCircuitsBinding) getViewBinding()).cvSuggestionSearch.setZ(-1.0f);
        MaterialCardView cvSuggestionSearch2 = ((FragmentCircuitsBinding) getViewBinding()).cvSuggestionSearch;
        Intrinsics.checkNotNullExpressionValue(cvSuggestionSearch2, "cvSuggestionSearch");
        cvSuggestionSearch2.setVisibility(8);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        String str;
        if (view != null) {
            CharSequence text = ((TextView) view).getText();
            if (Intrinsics.areEqual(text, getString(R.string.cxc_italy))) {
                str = "IT";
            } else if (Intrinsics.areEqual(text, getString(R.string.cxc_england))) {
                str = "UK";
            } else if (Intrinsics.areEqual(text, getString(R.string.cxc_portugal))) {
                str = "PT";
            } else if (Intrinsics.areEqual(text, getString(R.string.cxc_czech_republic))) {
                str = "CZ";
            } else if (Intrinsics.areEqual(text, getString(R.string.cxc_france))) {
                str = "FR";
            } else if (Intrinsics.areEqual(text, getString(R.string.cxc_spain))) {
                str = "ES";
            } else if (Intrinsics.areEqual(text, getString(R.string.cxc_croatia))) {
                str = "HR";
            } else if (Intrinsics.areEqual(text, getString(R.string.cxc_netherlands))) {
                str = "NL";
            } else if (Intrinsics.areEqual(text, getString(R.string.cxc_austria))) {
                str = "AT";
            } else if (Intrinsics.areEqual(text, getString(R.string.cxc_germany))) {
                str = "DE";
            } else if (Intrinsics.areEqual(text, getString(R.string.cxc_us))) {
                str = "US";
            } else if (Intrinsics.areEqual(text, getString(R.string.cxc_uae))) {
                str = "AE";
            } else if (Intrinsics.areEqual(text, getString(R.string.cxc_slovakia))) {
                str = "SK";
            } else {
                str = Intrinsics.areEqual(text, getString(R.string.cxc_belgium)) ? "BE" : null;
            }
            this.query = str;
            getViewModel().sendEvent(new CircuitsContract.Event.LoadCircuits(this.query));
        }
    }
}

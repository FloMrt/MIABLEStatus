package com.piaggio.bike.ui.navigator.gpx.routes;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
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
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.internal.ServerProtocol;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;
import com.here.time.Duration;
import com.piaggio.bike.R;
import com.piaggio.bike.core.adapter.AdapterBuilderKt;
import com.piaggio.bike.core.adapter.RowView;
import com.piaggio.bike.core.adapter.TemplateAdapter;
import com.piaggio.bike.core.extension.ViewExt;
import com.piaggio.bike.core.extension.ViewExt__ViewExtKt;
import com.piaggio.bike.data.gpx.model.Route;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.databinding.FragmentGpxRoutesBinding;
import com.piaggio.bike.databinding.ItemGpxRouteBinding;
import com.piaggio.bike.databinding.ItemGpxRouteGridBinding;
import com.piaggio.bike.ui.navigator.gpx.GpxActivity;
import com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment;
import com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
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

/* JADX INFO: compiled from: GpxRoutesFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\b\u0010\"\u001a\u00020\u001dH\u0016J\b\u0010#\u001a\u00020\u001dH\u0016J\b\u0010$\u001a\u00020\u001dH\u0016J\u0010\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020'H\u0002J\u001e\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0*0)2\b\u0010+\u001a\u0004\u0018\u00010,H\u0002J\b\u0010-\u001a\u00020\u001dH\u0002J\b\u0010.\u001a\u00020\u001dH\u0002J\u0010\u0010/\u001a\u00020\u001d2\u0006\u00100\u001a\u000201H\u0002J\u0010\u00102\u001a\u00020\u001d2\u0006\u00103\u001a\u00020\rH\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00100\fX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u0013\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0016 \u0017*\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00150\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u00065"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentGpxRoutesBinding;", "<init>", "()V", "viewModel", "Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesViewModel;", "getViewModel", "()Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "listRoutesAdapter", "Lcom/piaggio/bike/core/adapter/TemplateAdapter;", "Lcom/piaggio/bike/data/gpx/model/Route;", "Lcom/piaggio/bike/databinding/ItemGpxRouteBinding;", "gridRoutesAdapter", "Lcom/piaggio/bike/databinding/ItemGpxRouteGridBinding;", "routes", "", "openFileLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "", "kotlin.jvm.PlatformType", "gpxActivity", "Lcom/piaggio/bike/ui/navigator/gpx/GpxActivity;", "getGpxActivity", "()Lcom/piaggio/bike/ui/navigator/gpx/GpxActivity;", "onFragmentCreated", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "bindView", "bindState", "onStart", "handleUIState", ServerProtocol.DIALOG_PARAM_STATE, "Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesContract$State;", "searchRoute", "Lkotlinx/coroutines/flow/Flow;", "", "input", "", "changeLayoutManager", "navigateToChooseGpxFilePicker", "navigateToImportRouteScreen", "uri", "Landroid/net/Uri;", "navigateToEditRouteScreen", "route", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class GpxRoutesFragment extends Hilt_GpxRoutesFragment<FragmentGpxRoutesBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private TemplateAdapter<Route, ItemGpxRouteGridBinding> gridRoutesAdapter;
    private TemplateAdapter<Route, ItemGpxRouteBinding> listRoutesAdapter;
    private final ActivityResultLauncher<String[]> openFileLauncher;
    private final List<Route> routes;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    @JvmStatic
    public static final GpxRoutesFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentGpxRoutesBinding access$getViewBinding(GpxRoutesFragment gpxRoutesFragment) {
        return (FragmentGpxRoutesBinding) gpxRoutesFragment.getViewBinding();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: GpxRoutesFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentGpxRoutesBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentGpxRoutesBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentGpxRoutesBinding;", 0);
        }

        public final FragmentGpxRoutesBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentGpxRoutesBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentGpxRoutesBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public GpxRoutesFragment() {
        super(AnonymousClass1.INSTANCE);
        final GpxRoutesFragment gpxRoutesFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return gpxRoutesFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(gpxRoutesFragment, Reflection.getOrCreateKotlinClass(GpxRoutesViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesFragment$special$$inlined$viewModels$default$5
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
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? gpxRoutesFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
        this.routes = new ArrayList();
        ActivityResultLauncher<String[]> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.OpenDocument(), new ActivityResultCallback() { // from class: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesFragment$$ExternalSyntheticLambda0
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                GpxRoutesFragment.openFileLauncher$lambda$0(this.f$0, (Uri) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.openFileLauncher = activityResultLauncherRegisterForActivityResult;
    }

    /* JADX INFO: compiled from: GpxRoutesFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final GpxRoutesFragment newInstance() {
            return new GpxRoutesFragment();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GpxRoutesViewModel getViewModel() {
        return (GpxRoutesViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openFileLauncher$lambda$0(GpxRoutesFragment gpxRoutesFragment, Uri uri) {
        if (uri == null) {
            return;
        }
        gpxRoutesFragment.navigateToImportRouteScreen(uri);
    }

    private final GpxActivity getGpxActivity() {
        FragmentActivity activity = getActivity();
        if (activity instanceof GpxActivity) {
            return (GpxActivity) activity;
        }
        return null;
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void onFragmentCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onFragmentCreated(view, savedInstanceState);
        bindIndicatorEvent(getViewModel());
        getViewModel().sendCommand(GpxRoutesContract.Command.LoadRoutes.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        TemplateAdapter<Route, ItemGpxRouteGridBinding> templateAdapter;
        super.bindView();
        GpxActivity gpxActivity = getGpxActivity();
        if (gpxActivity != null) {
            gpxActivity.enableHomeAsUpNavigation(true);
        }
        RecyclerView recyclerView = ((FragmentGpxRoutesBinding) getViewBinding()).rvRoutes;
        this.listRoutesAdapter = AdapterBuilderKt.adapterOf$default(new Function1() { // from class: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GpxRoutesFragment.bindView$lambda$0$0((ViewGroup) obj);
            }
        }, new Function2() { // from class: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return GpxRoutesFragment.bindView$lambda$0$1(this.f$0, (RowView) obj, (TemplateAdapter) obj2);
            }
        }, null, 4, null);
        this.gridRoutesAdapter = AdapterBuilderKt.adapterOf$default(new Function1() { // from class: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GpxRoutesFragment.bindView$lambda$0$2((ViewGroup) obj);
            }
        }, new Function2() { // from class: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return GpxRoutesFragment.bindView$lambda$0$3(this.f$0, (RowView) obj, (TemplateAdapter) obj2);
            }
        }, null, 4, null);
        recyclerView.setLayoutManager(PersistentPreferences.INSTANCE.isGPXRouteListView() ? new LinearLayoutManager(recyclerView.getContext(), 1, false) : new GridLayoutManager(recyclerView.getContext(), 2));
        if (PersistentPreferences.INSTANCE.isGPXRouteListView()) {
            TemplateAdapter<Route, ItemGpxRouteBinding> templateAdapter2 = this.listRoutesAdapter;
            if (templateAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listRoutesAdapter");
                templateAdapter2 = null;
            }
            templateAdapter = templateAdapter2;
        } else {
            TemplateAdapter<Route, ItemGpxRouteGridBinding> templateAdapter3 = this.gridRoutesAdapter;
            if (templateAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gridRoutesAdapter");
                templateAdapter3 = null;
            }
            templateAdapter = templateAdapter3;
        }
        recyclerView.setAdapter(templateAdapter);
        new ItemTouchHelper(new GpxRoutesItemMoveCallback(new GpxRoutesItemMoveCallback.ItemTouchHelperContract() { // from class: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesFragment$bindView$1$callback$1
            @Override // com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesItemMoveCallback.ItemTouchHelperContract
            public void onRowMoved(int fromPosition, int toPosition) {
                this.this$0.getViewModel().sendCommand(new GpxRoutesContract.Command.UpdateIndex(fromPosition, toPosition));
            }
        })).attachToRecyclerView(recyclerView);
        recyclerView.setItemAnimator(null);
        MaterialButton btnAdd = ((FragmentGpxRoutesBinding) getViewBinding()).btnAdd;
        Intrinsics.checkNotNullExpressionValue(btnAdd, "btnAdd");
        ViewExt__ViewExtKt.singleClick$default(btnAdd, false, new Function1() { // from class: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GpxRoutesFragment.bindView$lambda$1(this.f$0, (View) obj);
            }
        }, 1, null);
        TextView tvListType = ((FragmentGpxRoutesBinding) getViewBinding()).tvListType;
        Intrinsics.checkNotNullExpressionValue(tvListType, "tvListType");
        ViewExt__ViewExtKt.singleClick$default(tvListType, false, new Function1() { // from class: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GpxRoutesFragment.bindView$lambda$2(this.f$0, (View) obj);
            }
        }, 1, null);
        TextInputEditText etSearch = ((FragmentGpxRoutesBinding) getViewBinding()).etSearch;
        Intrinsics.checkNotNullExpressionValue(etSearch, "etSearch");
        Flow flowFlowWithLifecycle = FlowExtKt.flowWithLifecycle(FlowKt.onEach(FlowKt.transformLatest(FlowKt.debounce(ViewExt.textChanges(etSearch), 250L), new GpxRoutesFragment$bindView$$inlined$flatMapLatest$1(null, this)), new AnonymousClass5(null)), getViewLifecycleOwner().getLifecycle(), Lifecycle.State.CREATED);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        FlowKt.launchIn(flowFlowWithLifecycle, LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner));
        TextView tvListType2 = ((FragmentGpxRoutesBinding) getViewBinding()).tvListType;
        Intrinsics.checkNotNullExpressionValue(tvListType2, "tvListType");
        ViewExtensionKt.setDrawable$default(tvListType2, PersistentPreferences.INSTANCE.isGPXRouteListView() ? R.drawable.ic_list_view : R.drawable.ic_grid_view, 0, 0, 0, 14, null);
        ((FragmentGpxRoutesBinding) getViewBinding()).tvListType.setText(PersistentPreferences.INSTANCE.isGPXRouteListView() ? R.string.gpx_routes_list_type : R.string.gpx_routes_grid_type);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$0$1(final GpxRoutesFragment gpxRoutesFragment, RowView rowView, TemplateAdapter templateAdapter) {
        Intrinsics.checkNotNullParameter(rowView, "rowView");
        Intrinsics.checkNotNullParameter(templateAdapter, "<unused var>");
        Pair row = rowView.getRow();
        ItemGpxRouteBinding itemGpxRouteBinding = (ItemGpxRouteBinding) row.component1();
        final Route route = (Route) row.component2();
        MaterialCardView root = itemGpxRouteBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewExt__ViewExtKt.singleClick$default(root, false, new Function1() { // from class: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GpxRoutesFragment.bindView$lambda$0$1$0(this.f$0, route, (View) obj);
            }
        }, 1, null);
        Glide.with(itemGpxRouteBinding.ivPhoto).load(route.getThumbnailPath()).into(itemGpxRouteBinding.ivPhoto);
        itemGpxRouteBinding.tvTitle.setText(route.getTitle());
        Duration durationOfSeconds = Duration.ofSeconds(route.getDuration());
        TextView textView = itemGpxRouteBinding.tvTime;
        Route.Companion companion = Route.INSTANCE;
        Intrinsics.checkNotNull(durationOfSeconds);
        textView.setText(companion.getDurationText(durationOfSeconds));
        itemGpxRouteBinding.tvDistance.setText(Route.INSTANCE.getDistanceText(route.getDistance()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$0$1$0(GpxRoutesFragment gpxRoutesFragment, Route route, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        gpxRoutesFragment.navigateToEditRouteScreen(route);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$0$3(final GpxRoutesFragment gpxRoutesFragment, RowView rowView, TemplateAdapter templateAdapter) {
        Intrinsics.checkNotNullParameter(rowView, "rowView");
        Intrinsics.checkNotNullParameter(templateAdapter, "<unused var>");
        Pair row = rowView.getRow();
        ItemGpxRouteGridBinding itemGpxRouteGridBinding = (ItemGpxRouteGridBinding) row.component1();
        final Route route = (Route) row.component2();
        MaterialCardView root = itemGpxRouteGridBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewExt__ViewExtKt.singleClick$default(root, false, new Function1() { // from class: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesFragment$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GpxRoutesFragment.bindView$lambda$0$3$0(this.f$0, route, (View) obj);
            }
        }, 1, null);
        Glide.with(itemGpxRouteGridBinding.ivPhoto).load(route.getThumbnailPath()).into(itemGpxRouteGridBinding.ivPhoto);
        itemGpxRouteGridBinding.tvTitle.setText(route.getTitle());
        Duration durationOfSeconds = Duration.ofSeconds(route.getDuration());
        TextView textView = itemGpxRouteGridBinding.tvTime;
        Route.Companion companion = Route.INSTANCE;
        Intrinsics.checkNotNull(durationOfSeconds);
        textView.setText(companion.getDurationText(durationOfSeconds));
        itemGpxRouteGridBinding.tvDistance.setText(Route.INSTANCE.getDistanceText(route.getDistance()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$0$3$0(GpxRoutesFragment gpxRoutesFragment, Route route, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        gpxRoutesFragment.navigateToEditRouteScreen(route);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$1(GpxRoutesFragment gpxRoutesFragment, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        gpxRoutesFragment.navigateToChooseGpxFilePicker();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$2(GpxRoutesFragment gpxRoutesFragment, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        gpxRoutesFragment.changeLayoutManager();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesFragment$bindView$5, reason: invalid class name */
    /* JADX INFO: compiled from: GpxRoutesFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "it", "", "Lcom/piaggio/bike/data/gpx/model/Route;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesFragment$bindView$5", f = "GpxRoutesFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass5 extends SuspendLambda implements Function2<List<? extends Route>, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass5 anonymousClass5 = GpxRoutesFragment.this.new AnonymousClass5(continuation);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(List<? extends Route> list, Continuation<? super Unit> continuation) {
            return invoke2((List<Route>) list, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(List<Route> list, Continuation<? super Unit> continuation) {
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
            TextView tvEmpty = GpxRoutesFragment.access$getViewBinding(GpxRoutesFragment.this).tvEmpty;
            Intrinsics.checkNotNullExpressionValue(tvEmpty, "tvEmpty");
            tvEmpty.setVisibility(list.isEmpty() ? 0 : 8);
            TemplateAdapter templateAdapter = GpxRoutesFragment.this.listRoutesAdapter;
            TemplateAdapter templateAdapter2 = null;
            if (templateAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listRoutesAdapter");
                templateAdapter = null;
            }
            templateAdapter.submitList(list);
            TemplateAdapter templateAdapter3 = GpxRoutesFragment.this.gridRoutesAdapter;
            if (templateAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gridRoutesAdapter");
            } else {
                templateAdapter2 = templateAdapter3;
            }
            templateAdapter2.submitList(list);
            return Unit.INSTANCE;
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindState() {
        super.bindState();
        StateFlow<GpxRoutesContract.State> uiState = getViewModel().getUiState();
        Lifecycle.State state = Lifecycle.State.RESUMED;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        FlowKt.launchIn(FlowKt.onEach(FlowExtKt.flowWithLifecycle(uiState, viewLifecycleOwner.getLifecycle(), state), new GpxRoutesFragment$bindState$$inlined$collectInFragment$default$1(null, this)), LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner));
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        GpxActivity gpxActivity = getGpxActivity();
        if (gpxActivity != null) {
            gpxActivity.hideRightToolbarButton();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void handleUIState(GpxRoutesContract.State state) {
        if (state instanceof GpxRoutesContract.State.RoutesState) {
            List<Route> list = this.routes;
            list.clear();
            list.addAll(((GpxRoutesContract.State.RoutesState) state).getData());
            TextView tvEmpty = ((FragmentGpxRoutesBinding) getViewBinding()).tvEmpty;
            Intrinsics.checkNotNullExpressionValue(tvEmpty, "tvEmpty");
            tvEmpty.setVisibility(list.isEmpty() ? 0 : 8);
            TemplateAdapter<Route, ItemGpxRouteBinding> templateAdapter = this.listRoutesAdapter;
            TemplateAdapter<Route, ItemGpxRouteGridBinding> templateAdapter2 = null;
            if (templateAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listRoutesAdapter");
                templateAdapter = null;
            }
            List<Route> list2 = list;
            templateAdapter.submitList(CollectionsKt.toList(list2));
            TemplateAdapter<Route, ItemGpxRouteGridBinding> templateAdapter3 = this.gridRoutesAdapter;
            if (templateAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gridRoutesAdapter");
            } else {
                templateAdapter2 = templateAdapter3;
            }
            templateAdapter2.submitList(CollectionsKt.toList(list2));
            ((FragmentGpxRoutesBinding) getViewBinding()).tvEmpty.setText(getString(list.isEmpty() ? R.string.gpx_routes_empty : R.string.gpx_routes_search_no_results));
            return;
        }
        if (!(state instanceof GpxRoutesContract.State.Idle)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesFragment$searchRoute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GpxRoutesFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/piaggio/bike/data/gpx/model/Route;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesFragment$searchRoute$1", f = "GpxRoutesFragment.kt", i = {0, 1, 1}, l = {211, 214}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "result"}, nl = {213, 216}, s = {"L$0", "L$0", "L$1"}, v = 2)
    static final class C04921 extends SuspendLambda implements Function2<FlowCollector<? super List<? extends Route>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ CharSequence $input;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ GpxRoutesFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04921(CharSequence charSequence, GpxRoutesFragment gpxRoutesFragment, Continuation<? super C04921> continuation) {
            super(2, continuation);
            this.$input = charSequence;
            this.this$0 = gpxRoutesFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04921 c04921 = new C04921(this.$input, this.this$0, continuation);
            c04921.L$0 = obj;
            return c04921;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends Route>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super List<Route>>) flowCollector, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super List<Route>> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04921) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x008e, code lost:
        
            if (r0.emit(r5, r10) == r1) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x00a6, code lost:
        
            if (r0.emit(r10.this$0.routes, r10) == r1) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x00a8, code lost:
        
            return r1;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                CharSequence charSequence = this.$input;
                if (charSequence == null || StringsKt.trim((CharSequence) charSequence.toString()).toString().length() == 0) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.label = 1;
                } else {
                    List list = this.this$0.routes;
                    CharSequence charSequence2 = this.$input;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        String title = ((Route) obj2).getTitle();
                        if (title != null && StringsKt.contains$default((CharSequence) title, charSequence2, false, 2, (Object) null)) {
                            arrayList.add(obj2);
                        }
                    }
                    ArrayList arrayList2 = arrayList;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList2);
                    this.label = 2;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<List<Route>> searchRoute(CharSequence input) {
        return FlowKt.flow(new C04921(input, this, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void changeLayoutManager() {
        RecyclerView.LayoutManager layoutManager = ((FragmentGpxRoutesBinding) getViewBinding()).rvRoutes.getLayoutManager();
        RecyclerView.Adapter adapter = null;
        if (layoutManager instanceof GridLayoutManager) {
            ((FragmentGpxRoutesBinding) getViewBinding()).rvRoutes.setLayoutManager(new LinearLayoutManager(getContext()));
            TextView tvListType = ((FragmentGpxRoutesBinding) getViewBinding()).tvListType;
            Intrinsics.checkNotNullExpressionValue(tvListType, "tvListType");
            ViewExtensionKt.setDrawable$default(tvListType, R.drawable.ic_list_view, 0, 0, 0, 14, null);
            ((FragmentGpxRoutesBinding) getViewBinding()).tvListType.setText(R.string.gpx_routes_list_type);
            RecyclerView recyclerView = ((FragmentGpxRoutesBinding) getViewBinding()).rvRoutes;
            TemplateAdapter<Route, ItemGpxRouteBinding> templateAdapter = this.listRoutesAdapter;
            if (templateAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listRoutesAdapter");
            } else {
                adapter = templateAdapter;
            }
            recyclerView.setAdapter(adapter);
            PersistentPreferences.INSTANCE.setGPXRouteListView(true);
            return;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            ((FragmentGpxRoutesBinding) getViewBinding()).rvRoutes.setLayoutManager(new GridLayoutManager(getContext(), 2));
            TextView tvListType2 = ((FragmentGpxRoutesBinding) getViewBinding()).tvListType;
            Intrinsics.checkNotNullExpressionValue(tvListType2, "tvListType");
            ViewExtensionKt.setDrawable$default(tvListType2, R.drawable.ic_grid_view, 0, 0, 0, 14, null);
            ((FragmentGpxRoutesBinding) getViewBinding()).tvListType.setText(R.string.gpx_routes_grid_type);
            RecyclerView recyclerView2 = ((FragmentGpxRoutesBinding) getViewBinding()).rvRoutes;
            TemplateAdapter<Route, ItemGpxRouteGridBinding> templateAdapter2 = this.gridRoutesAdapter;
            if (templateAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gridRoutesAdapter");
            } else {
                adapter = templateAdapter2;
            }
            recyclerView2.setAdapter(adapter);
            PersistentPreferences.INSTANCE.setGPXRouteListView(false);
        }
    }

    private final void navigateToChooseGpxFilePicker() {
        this.openFileLauncher.launch(new String[]{"application/*"});
    }

    private final void navigateToImportRouteScreen(Uri uri) {
        GpxActivity gpxActivity = getGpxActivity();
        if (gpxActivity != null) {
            int i = R.id.container;
            ImportRouteFragment importRouteFragmentNewInstance = ImportRouteFragment.INSTANCE.newInstance(uri);
            Intrinsics.checkNotNullExpressionValue("ImportRouteFragment", "getSimpleName(...)");
            ActivityExtensionKt.replaceFragmentWithAnimation(gpxActivity, i, importRouteFragmentNewInstance, "ImportRouteFragment", true);
        }
    }

    private final void navigateToEditRouteScreen(Route route) {
        GpxActivity gpxActivity = getGpxActivity();
        if (gpxActivity != null) {
            int i = R.id.container;
            EditRouteFragment editRouteFragmentNewInstance = EditRouteFragment.INSTANCE.newInstance(route);
            Intrinsics.checkNotNullExpressionValue("ImportRouteFragment", "getSimpleName(...)");
            ActivityExtensionKt.replaceFragmentWithAnimation(gpxActivity, i, editRouteFragmentNewInstance, "ImportRouteFragment", true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ItemGpxRouteBinding bindView$lambda$0$0(ViewGroup adapterOf) {
        Intrinsics.checkNotNullParameter(adapterOf, "$this$adapterOf");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(adapterOf.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        ItemGpxRouteBinding itemGpxRouteBindingInflate = ItemGpxRouteBinding.inflate(layoutInflaterFrom, adapterOf, false);
        Intrinsics.checkNotNull(itemGpxRouteBindingInflate);
        return itemGpxRouteBindingInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ItemGpxRouteGridBinding bindView$lambda$0$2(ViewGroup adapterOf) {
        Intrinsics.checkNotNullParameter(adapterOf, "$this$adapterOf");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(adapterOf.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        ItemGpxRouteGridBinding itemGpxRouteGridBindingInflate = ItemGpxRouteGridBinding.inflate(layoutInflaterFrom, adapterOf, false);
        Intrinsics.checkNotNull(itemGpxRouteGridBindingInflate);
        return itemGpxRouteGridBindingInflate;
    }
}

package com.piaggio.bike.ui.navigator.gpx.editroute;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.app.NotificationCompat;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.here.sdk.core.Location;
import com.here.sdk.routing.RoutingError;
import com.here.time.Duration;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.base.IndicatorState;
import com.piaggio.bike.data.gpx.exception.DeleteRouteFailedException;
import com.piaggio.bike.data.gpx.exception.EmptyRouteNameException;
import com.piaggio.bike.data.gpx.model.Route;
import com.piaggio.bike.databinding.DialogEditTextBinding;
import com.piaggio.bike.databinding.FragmentImportRouteBinding;
import com.piaggio.bike.ui.commons.DialogSettings;
import com.piaggio.bike.ui.navigator.OpenMode;
import com.piaggio.bike.ui.navigator.gpx.GpxActivity;
import com.piaggio.bike.ui.navigator.gpx.importroute.adapter.WaypointAdapter;
import com.piaggio.bike.ui.navigator.main.NavigatorActivity;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import io.ticofab.androidgpxparser.parser.domain.WayPoint;
import it.dtales.aprilia.navigator.RouteMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: EditRouteFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u000fH\u0016J\b\u0010\u0015\u001a\u00020\u000fH\u0014J\b\u0010\u0016\u001a\u00020\u000fH\u0014J\b\u0010\u0017\u001a\u00020\u000fH\u0014J\b\u0010\u0018\u001a\u00020\u000fH\u0016J\u0010\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u000fH\u0002J\u0010\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010\u001e\u001a\u00020\u000fH\u0002J\u0010\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010\"\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020#H\u0002J\u0010\u0010$\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020%H\u0002J\u0010\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020(H\u0014J\u0010\u0010)\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020*H\u0014R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006,"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteFragment;", "Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteFragment;", "<init>", "()V", "viewModel", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel;", "getViewModel", "()Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "route", "Lcom/piaggio/bike/data/gpx/model/Route;", "getRoute", "()Lcom/piaggio/bike/data/gpx/model/Route;", "onFragmentCreated", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "bindView", "bindActivityToolbar", "bindEditTitleButton", "bindActionButton", "bindState", "onErrorState", "error", "Lcom/piaggio/bike/base/IndicatorState$Error;", "onEditTitle", "showRouteInfo", "showDeleteRouteConfirmDialog", "showDeleteRouteSuccessfullyDialog", "destination", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiDestination$DeleteRouteSuccessfullyDialog;", "navigateToNavigatorScreen", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiDestination$NavigationScreen;", "showEditTitleDialog", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiDestination$EditTitleDialog;", "onMapReady", NotificationCompat.CATEGORY_EVENT, "Lit/dtales/aprilia/navigator/RouteMap$Event$OnMapReady;", "handleOnCalculatedRoute", "Lit/dtales/aprilia/navigator/RouteMap$Event$OnRouteCalculated;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class EditRouteFragment extends Hilt_EditRouteFragment {
    private static final String ARG_ROUTE = "ARG_ROUTE";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    @JvmStatic
    public static final EditRouteFragment newInstance(Route route) {
        return INSTANCE.newInstance(route);
    }

    public EditRouteFragment() {
        final EditRouteFragment editRouteFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return editRouteFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(editRouteFragment, Reflection.getOrCreateKotlinClass(EditRouteViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$special$$inlined$viewModels$default$5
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
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? editRouteFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
    }

    /* JADX INFO: compiled from: EditRouteFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteFragment$Companion;", "", "<init>", "()V", EditRouteFragment.ARG_ROUTE, "", "newInstance", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteFragment;", "route", "Lcom/piaggio/bike/data/gpx/model/Route;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final EditRouteFragment newInstance(Route route) {
            Intrinsics.checkNotNullParameter(route, "route");
            EditRouteFragment editRouteFragment = new EditRouteFragment();
            editRouteFragment.setArguments(BundleKt.bundleOf(TuplesKt.to(EditRouteFragment.ARG_ROUTE, route)));
            return editRouteFragment;
        }
    }

    private final EditRouteViewModel getViewModel() {
        return (EditRouteViewModel) this.viewModel.getValue();
    }

    private final Route getRoute() {
        Parcelable parcelable = requireArguments().getParcelable(ARG_ROUTE);
        Intrinsics.checkNotNull(parcelable);
        return (Route) parcelable;
    }

    @Override // com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment, com.piaggio.bike.base.BaseViewBindingFragment
    public void onFragmentCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        setupMapView(savedInstanceState);
        bindView();
        bindState();
        bindIndicatorEvent(getViewModel());
        getViewModel().onArgumentReceived(getRoute());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment, com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        super.bindView();
        EditText etName = ((FragmentImportRouteBinding) getViewBinding()).etName;
        Intrinsics.checkNotNullExpressionValue(etName, "etName");
        ViewExtensionKt.disable(etName);
        ((FragmentImportRouteBinding) getViewBinding()).etName.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.onEditTitle();
            }
        });
    }

    @Override // com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment
    protected void bindActivityToolbar() {
        GpxActivity gpxActivity = getGpxActivity();
        if (gpxActivity != null) {
            gpxActivity.enableHomeAsUpNavigation(true);
            gpxActivity.setupRightToolbarButton(R.string.gpx_edit_route_button_delete_route, new Function0() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return EditRouteFragment.bindActivityToolbar$lambda$0$0(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindActivityToolbar$lambda$0$0(EditRouteFragment editRouteFragment) {
        editRouteFragment.showDeleteRouteConfirmDialog();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment
    protected void bindEditTitleButton() {
        ImageButton imageButton = ((FragmentImportRouteBinding) getViewBinding()).imbEdit;
        Intrinsics.checkNotNull(imageButton);
        ViewExtensionKt.expandClickArea$default(imageButton, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.onEditTitle();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment
    protected void bindActionButton() {
        MaterialButton materialButton = ((FragmentImportRouteBinding) getViewBinding()).btnAction;
        materialButton.setText(R.string.gpx_edit_route_button_begin);
        materialButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditRouteFragment.bindActionButton$lambda$0$0(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindActionButton$lambda$0$0(EditRouteFragment editRouteFragment, View view) {
        editRouteFragment.getViewModel().action(EditRouteViewModel.UiAction.OnClickBeginRoute.INSTANCE);
    }

    @Override // com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment, com.piaggio.bike.base.BaseViewBindingFragment
    public void bindState() {
        final StateFlow<EditRouteViewModel.UiState> uiState = getViewModel().getUiState();
        EditRouteFragment editRouteFragment = this;
        FlowKt.launchIn(FlowKt.onEach(new Flow<Route>() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$$inlined$mapNotNull$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Route> flowCollector, Continuation continuation) {
                Object objCollect = uiState.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$$inlined$mapNotNull$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$$inlined$mapNotNull$1$2", f = "EditRouteFragment.kt", i = {0, 0, 0, 0, 0, 0}, l = {52}, m = "emit", n = {"value", "$completion", "value", "$this$mapNotNull_u24lambda_u246", "transformed", "$i$a$-unsafeTransform-FlowKt__TransformKt$mapNotNull$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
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
                        Route route = ((EditRouteViewModel.UiState) obj).getRoute();
                        if (route != null) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(route);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(route, anonymousClass1) == coroutine_suspended) {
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
        }, new AnonymousClass2(this)), LifecycleOwnerKt.getLifecycleScope(editRouteFragment));
        final StateFlow<EditRouteViewModel.UiState> uiState2 = getViewModel().getUiState();
        final Flow<EditRouteViewModel.UiState> flow = new Flow<EditRouteViewModel.UiState>() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$$inlined$filter$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super EditRouteViewModel.UiState> flowCollector, Continuation continuation) {
                Object objCollect = uiState2.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$$inlined$filter$1$2", f = "EditRouteFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        EditRouteViewModel.UiState uiState = (EditRouteViewModel.UiState) obj;
                        if (uiState.isMapReady() && uiState.getWayPoints() != null && uiState.getTracks() != null) {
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
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<Pair<? extends List<? extends WayPoint>, ? extends List<? extends Location>>>() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Pair<? extends List<? extends WayPoint>, ? extends List<? extends Location>>> flowCollector, Continuation continuation) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$$inlined$map$1$2", f = "EditRouteFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        EditRouteViewModel.UiState uiState = (EditRouteViewModel.UiState) obj;
                        List<WayPoint> wayPoints = uiState.getWayPoints();
                        Intrinsics.checkNotNull(wayPoints);
                        List<Location> tracks = uiState.getTracks();
                        Intrinsics.checkNotNull(tracks);
                        Pair pair = new Pair(wayPoints, tracks);
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(pair, anonymousClass1) == coroutine_suspended) {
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
        }), new AnonymousClass5(null)), LifecycleOwnerKt.getLifecycleScope(editRouteFragment));
        final SharedFlow<EditRouteViewModel.UiDestination> uiDestination = getViewModel().getUiDestination();
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$$inlined$filterIsInstance$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = uiDestination.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$$inlined$filterIsInstance$1$2", f = "EditRouteFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof EditRouteViewModel.UiDestination.DeleteRouteSuccessfullyDialog) {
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
        }, new AnonymousClass6(this)), LifecycleOwnerKt.getLifecycleScope(editRouteFragment));
        final SharedFlow<EditRouteViewModel.UiDestination> uiDestination2 = getViewModel().getUiDestination();
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$$inlined$filterIsInstance$2
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = uiDestination2.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$$inlined$filterIsInstance$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$$inlined$filterIsInstance$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$$inlined$filterIsInstance$2$2", f = "EditRouteFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof EditRouteViewModel.UiDestination.NavigationScreen) {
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
        }, new AnonymousClass7(this)), LifecycleOwnerKt.getLifecycleScope(editRouteFragment));
        final SharedFlow<EditRouteViewModel.UiDestination> uiDestination3 = getViewModel().getUiDestination();
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$$inlined$filterIsInstance$3
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = uiDestination3.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$$inlined$filterIsInstance$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$$inlined$filterIsInstance$3$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$$inlined$filterIsInstance$3$2", f = "EditRouteFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof EditRouteViewModel.UiDestination.EditTitleDialog) {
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
        }, new AnonymousClass8(this)), LifecycleOwnerKt.getLifecycleScope(editRouteFragment));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$2, reason: invalid class name */
    /* JADX INFO: compiled from: EditRouteFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function2<Route, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass2(Object obj) {
            super(2, obj, EditRouteFragment.class, "showRouteInfo", "showRouteInfo(Lcom/piaggio/bike/data/gpx/model/Route;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Route route, Continuation<? super Unit> continuation) {
            return EditRouteFragment.bindState$showRouteInfo((EditRouteFragment) this.receiver, route, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$showRouteInfo(EditRouteFragment editRouteFragment, Route route, Continuation continuation) {
        editRouteFragment.showRouteInfo(route);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$5, reason: invalid class name */
    /* JADX INFO: compiled from: EditRouteFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "<destruct>", "Lkotlin/Pair;", "", "Lio/ticofab/androidgpxparser/parser/domain/WayPoint;", "Lcom/here/sdk/core/Location;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$5", f = "EditRouteFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass5 extends SuspendLambda implements Function2<Pair<? extends List<? extends WayPoint>, ? extends List<? extends Location>>, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass5 anonymousClass5 = EditRouteFragment.this.new AnonymousClass5(continuation);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Pair<? extends List<? extends WayPoint>, ? extends List<? extends Location>> pair, Continuation<? super Unit> continuation) {
            return invoke2((Pair<? extends List<? extends WayPoint>, ? extends List<Location>>) pair, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Pair<? extends List<? extends WayPoint>, ? extends List<Location>> pair, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Pair pair = (Pair) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List list = (List) pair.component1();
                EditRouteFragment.this.showTrack(list, (List) pair.component2());
                WaypointAdapter mWaypointAdapter = EditRouteFragment.this.getMWaypointAdapter();
                if (mWaypointAdapter != null) {
                    mWaypointAdapter.submitList(list);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$6, reason: invalid class name */
    /* JADX INFO: compiled from: EditRouteFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass6 extends AdaptedFunctionReference implements Function2<EditRouteViewModel.UiDestination.DeleteRouteSuccessfullyDialog, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass6(Object obj) {
            super(2, obj, EditRouteFragment.class, "showDeleteRouteSuccessfullyDialog", "showDeleteRouteSuccessfullyDialog(Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiDestination$DeleteRouteSuccessfullyDialog;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(EditRouteViewModel.UiDestination.DeleteRouteSuccessfullyDialog deleteRouteSuccessfullyDialog, Continuation<? super Unit> continuation) {
            return EditRouteFragment.bindState$showDeleteRouteSuccessfullyDialog((EditRouteFragment) this.receiver, deleteRouteSuccessfullyDialog, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$showDeleteRouteSuccessfullyDialog(EditRouteFragment editRouteFragment, EditRouteViewModel.UiDestination.DeleteRouteSuccessfullyDialog deleteRouteSuccessfullyDialog, Continuation continuation) {
        editRouteFragment.showDeleteRouteSuccessfullyDialog(deleteRouteSuccessfullyDialog);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$7, reason: invalid class name */
    /* JADX INFO: compiled from: EditRouteFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass7 extends AdaptedFunctionReference implements Function2<EditRouteViewModel.UiDestination.NavigationScreen, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass7(Object obj) {
            super(2, obj, EditRouteFragment.class, "navigateToNavigatorScreen", "navigateToNavigatorScreen(Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiDestination$NavigationScreen;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(EditRouteViewModel.UiDestination.NavigationScreen navigationScreen, Continuation<? super Unit> continuation) {
            return EditRouteFragment.bindState$navigateToNavigatorScreen((EditRouteFragment) this.receiver, navigationScreen, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$navigateToNavigatorScreen(EditRouteFragment editRouteFragment, EditRouteViewModel.UiDestination.NavigationScreen navigationScreen, Continuation continuation) {
        editRouteFragment.navigateToNavigatorScreen(navigationScreen);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$bindState$8, reason: invalid class name */
    /* JADX INFO: compiled from: EditRouteFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass8 extends AdaptedFunctionReference implements Function2<EditRouteViewModel.UiDestination.EditTitleDialog, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass8(Object obj) {
            super(2, obj, EditRouteFragment.class, "showEditTitleDialog", "showEditTitleDialog(Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiDestination$EditTitleDialog;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(EditRouteViewModel.UiDestination.EditTitleDialog editTitleDialog, Continuation<? super Unit> continuation) {
            return EditRouteFragment.bindState$showEditTitleDialog((EditRouteFragment) this.receiver, editTitleDialog, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$showEditTitleDialog(EditRouteFragment editRouteFragment, EditRouteViewModel.UiDestination.EditTitleDialog editTitleDialog, Continuation continuation) {
        editRouteFragment.showEditTitleDialog(editTitleDialog);
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment, com.piaggio.bike.base.BaseViewBindingFragment
    protected void onErrorState(IndicatorState.Error error) {
        Intrinsics.checkNotNullParameter(error, "error");
        BaseFragment.dismissWaitDialog$default(this, 0L, 1, null);
        if (error.getThrowable() instanceof DeleteRouteFailedException) {
            String string = getString(R.string.gpx_edit_route_delete_route_failed_dialog_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(R.string.gpx_edit_route_delete_route_failed_dialog_message);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            BaseViewBindingFragment.showErrorDialog$default(this, string, string2, null, 4, null);
            return;
        }
        if (error.getThrowable() instanceof EmptyRouteNameException) {
            BaseViewBindingFragment.showErrorDialog$default(this, R.string.gpx_import_route_error_empty_title, (Function0) null, 2, (Object) null);
            return;
        }
        Throwable throwable = error.getThrowable();
        String message = throwable != null ? throwable.getMessage() : null;
        if (message == null || message.length() == 0) {
            return;
        }
        EditRouteFragment editRouteFragment = this;
        Throwable throwable2 = error.getThrowable();
        BaseViewBindingFragment.showErrorDialog$default(editRouteFragment, throwable2 != null ? throwable2.getMessage() : null, (Function0) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onEditTitle() {
        getViewModel().action(EditRouteViewModel.UiAction.OnClickEditTitle.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showRouteInfo(Route route) {
        EditText editText = ((FragmentImportRouteBinding) getViewBinding()).etName;
        String title = route.getTitle();
        if (title == null) {
            title = "";
        }
        editText.setText(title);
        Duration durationOfSeconds = Duration.ofSeconds(route.getDuration());
        Intrinsics.checkNotNull(durationOfSeconds);
        setTotalTime(durationOfSeconds);
        setTotalDistance(route.getDistance());
    }

    private final void showDeleteRouteConfirmDialog() {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.INFO);
        String string = getString(R.string.gpx_edit_route_confirm_delete_dialog_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.gpx_edit_route_confirm_delete_dialog_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        Context context = getContext();
        dialogSettings.setTitleColor(context != null ? Integer.valueOf(context.getColor(android.R.color.black)) : null);
        Context context2 = getContext();
        dialogSettings.setMessageColor(context2 != null ? Integer.valueOf(context2.getColor(android.R.color.black)) : null);
        dialogSettings.setBoldPositiveButton(true);
        String string3 = getString(R.string.cancel);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        dialogSettings.setNegativeButtonLabel(getString(R.string.gpx_edit_route_confirm_delete_dialog_negative_button));
        dialogSettings.setNegativeButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EditRouteFragment.showDeleteRouteConfirmDialog$lambda$0$0(this.f$0);
            }
        });
        showCustomDialog(dialogSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDeleteRouteConfirmDialog$lambda$0$0(EditRouteFragment editRouteFragment) {
        editRouteFragment.getViewModel().action(EditRouteViewModel.UiAction.DeleteRoute.INSTANCE);
        return Unit.INSTANCE;
    }

    private final void showDeleteRouteSuccessfullyDialog(EditRouteViewModel.UiDestination.DeleteRouteSuccessfullyDialog destination) {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.INFO);
        String string = getString(R.string.dialog_title_warning);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.gpx_edit_route_delete_route_successfully_dialog_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        Context context = getContext();
        dialogSettings.setTitleColor(context != null ? Integer.valueOf(context.getColor(android.R.color.black)) : null);
        Context context2 = getContext();
        dialogSettings.setMessageColor(context2 != null ? Integer.valueOf(context2.getColor(android.R.color.black)) : null);
        String string3 = getString(R.string.common_ok);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        dialogSettings.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EditRouteFragment.showDeleteRouteSuccessfullyDialog$lambda$0$0(this.f$0);
            }
        });
        showCustomDialog(dialogSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDeleteRouteSuccessfullyDialog$lambda$0$0(EditRouteFragment editRouteFragment) {
        editRouteFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }

    private final void navigateToNavigatorScreen(EditRouteViewModel.UiDestination.NavigationScreen destination) {
        OpenMode.GpxRoute gpxRoute = new OpenMode.GpxRoute(destination.getRouteId(), false, false, null, 14, null);
        Intent intent = new Intent(getContext(), (Class<?>) NavigatorActivity.class);
        intent.putExtra(NavigatorActivity.EXTRA_OPEN_MODE, gpxRoute);
        intent.setFlags(67108864);
        startActivity(intent);
    }

    private final void showEditTitleDialog(EditRouteViewModel.UiDestination.EditTitleDialog destination) {
        final DialogEditTextBinding dialogEditTextBindingInflate = DialogEditTextBinding.inflate(LayoutInflater.from(getContext()));
        Intrinsics.checkNotNullExpressionValue(dialogEditTextBindingInflate, "inflate(...)");
        final AlertDialog alertDialogCreate = new MaterialAlertDialogBuilder(requireContext()).setView((View) dialogEditTextBindingInflate.getRoot()).setCancelable(true).create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        dialogEditTextBindingInflate.dialogTitle.setText(R.string.gpx_edit_route_dialog_title);
        dialogEditTextBindingInflate.dialogEditText.setText(destination.getTitle());
        MaterialButton materialButton = dialogEditTextBindingInflate.dialogNegativeButton;
        materialButton.setText(R.string.cancel);
        materialButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                alertDialogCreate.dismiss();
            }
        });
        MaterialButton materialButton2 = dialogEditTextBindingInflate.dialogPositiveButton;
        materialButton2.setText(R.string.gpx_edit_route_dialog_positive_button);
        materialButton2.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditRouteFragment.showEditTitleDialog$lambda$1$0(dialogEditTextBindingInflate, this, alertDialogCreate, view);
            }
        });
        alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$$ExternalSyntheticLambda9
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                EditRouteFragment.showEditTitleDialog$lambda$2(dialogEditTextBindingInflate, dialogInterface);
            }
        });
        alertDialogCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showEditTitleDialog$lambda$1$0(DialogEditTextBinding dialogEditTextBinding, EditRouteFragment editRouteFragment, AlertDialog alertDialog, View view) {
        AppCompatEditText dialogEditText = dialogEditTextBinding.dialogEditText;
        Intrinsics.checkNotNullExpressionValue(dialogEditText, "dialogEditText");
        ViewExtensionKt.hideKeyboard$default(dialogEditText, false, 1, null);
        editRouteFragment.getViewModel().action(new EditRouteViewModel.UiAction.EditTitle(StringsKt.trim((CharSequence) String.valueOf(dialogEditTextBinding.dialogEditText.getText())).toString()));
        alertDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showEditTitleDialog$lambda$2(DialogEditTextBinding dialogEditTextBinding, DialogInterface dialogInterface) {
        AppCompatEditText dialogEditText = dialogEditTextBinding.dialogEditText;
        Intrinsics.checkNotNullExpressionValue(dialogEditText, "dialogEditText");
        ViewExtensionKt.showKeyboard(dialogEditText);
    }

    @Override // com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment
    protected void onMapReady(RouteMap.Event.OnMapReady event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getViewModel().action(EditRouteViewModel.UiAction.OnMapReady.INSTANCE);
    }

    @Override // com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment
    protected void handleOnCalculatedRoute(RouteMap.Event.OnRouteCalculated event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getError() == RoutingError.SERVER_UNREACHABLE) {
            BaseFragment.dismissWaitDialog$default(this, 0L, 1, null);
            showErrorDialog(R.string.gpx_import_route_error_import_route_offline, new Function0() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return EditRouteFragment.handleOnCalculatedRoute$lambda$0(this.f$0);
                }
            });
        } else if (event.getError() != null || event.getRoute() == null) {
            BaseFragment.dismissWaitDialog$default(this, 0L, 1, null);
            showErrorDialog(R.string.gpx_import_route_error_draw_route_failed, new Function0() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return EditRouteFragment.handleOnCalculatedRoute$lambda$1(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleOnCalculatedRoute$lambda$0(EditRouteFragment editRouteFragment) {
        editRouteFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleOnCalculatedRoute$lambda$1(EditRouteFragment editRouteFragment) {
        editRouteFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }
}

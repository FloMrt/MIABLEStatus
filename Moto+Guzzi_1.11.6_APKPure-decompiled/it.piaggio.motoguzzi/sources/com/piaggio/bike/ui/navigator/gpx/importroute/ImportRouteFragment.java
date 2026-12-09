package com.piaggio.bike.ui.navigator.gpx.importroute;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.button.MaterialButton;
import com.here.sdk.core.Location;
import com.here.sdk.core.engine.UsageStats;
import com.here.sdk.mapview.MapMarker;
import com.here.sdk.mapview.MapView;
import com.here.sdk.routing.Route;
import com.here.sdk.routing.RoutingError;
import com.here.time.Duration;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.base.IndicatorState;
import com.piaggio.bike.data.gpx.exception.EmptyRouteNameException;
import com.piaggio.bike.databinding.FragmentImportRouteBinding;
import com.piaggio.bike.ui.commons.DialogSettings;
import com.piaggio.bike.ui.commons.dialog.MessageDialogKt;
import com.piaggio.bike.ui.navigator.gpx.GpxActivity;
import com.piaggio.bike.ui.navigator.gpx.importroute.adapter.WaypointAdapter;
import com.piaggio.bike.ui.navigator.gpx.importroute.adapter.WaypointItemDecoration;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import io.ticofab.androidgpxparser.parser.domain.WayPoint;
import it.dtales.aprilia.navigator.RouteMap;
import it.dtales.aprilia.navigator.gpx.exception.ParsingGpxException;
import it.dtales.aprilia.navigator.utils.NavigatorUtilsKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import timber.log.Timber;

/* JADX INFO: compiled from: ImportRouteFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0017\u0018\u0000 K2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001KB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u0012\u0010!\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0014J\b\u0010\"\u001a\u00020\u001cH\u0016J\b\u0010#\u001a\u00020\u001cH\u0014J\b\u0010$\u001a\u00020\u001cH\u0014J\b\u0010%\u001a\u00020\u001cH\u0014J\b\u0010&\u001a\u00020\u001cH\u0016J\u0010\u0010'\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020)H\u0014J\b\u0010*\u001a\u00020\u001cH\u0016J\b\u0010+\u001a\u00020\u001cH\u0016J\b\u0010,\u001a\u00020\u001cH\u0016J\u0016\u0010-\u001a\u00020\u001c2\f\u0010.\u001a\b\u0012\u0004\u0012\u0002000/H\u0002J$\u00101\u001a\u00020\u001c2\f\u00102\u001a\b\u0012\u0004\u0012\u0002000/2\f\u00103\u001a\b\u0012\u0004\u0012\u0002040/H\u0004J\u0016\u00105\u001a\u00020\u001c2\f\u00106\u001a\b\u0012\u0004\u0012\u0002000/H\u0002J\u0016\u00107\u001a\u00020\u001c2\f\u00108\u001a\b\u0012\u0004\u0012\u0002040/H\u0002J\b\u00109\u001a\u00020\u001cH\u0002J\u0010\u0010:\u001a\u00020\u001c2\u0006\u0010;\u001a\u00020<H\u0002J\b\u0010=\u001a\u00020\u001cH\u0002J\u0010\u0010>\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020@H\u0014J\u0010\u0010A\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020BH\u0014J\u0010\u0010C\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020DH\u0014J\u0010\u0010E\u001a\u00020\u001c2\u0006\u0010F\u001a\u00020GH\u0004J\u0010\u0010H\u001a\u00020\u001c2\u0006\u0010I\u001a\u00020JH\u0004R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00148DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006L"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentImportRouteBinding;", "<init>", "()V", "viewModel", "Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel;", "getViewModel", "()Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "mRouteMap", "Lit/dtales/aprilia/navigator/RouteMap;", "mWaypointAdapter", "Lcom/piaggio/bike/ui/navigator/gpx/importroute/adapter/WaypointAdapter;", "getMWaypointAdapter", "()Lcom/piaggio/bike/ui/navigator/gpx/importroute/adapter/WaypointAdapter;", "setMWaypointAdapter", "(Lcom/piaggio/bike/ui/navigator/gpx/importroute/adapter/WaypointAdapter;)V", "gpxActivity", "Lcom/piaggio/bike/ui/navigator/gpx/GpxActivity;", "getGpxActivity", "()Lcom/piaggio/bike/ui/navigator/gpx/GpxActivity;", "gpxUri", "Landroid/net/Uri;", "getGpxUri", "()Landroid/net/Uri;", "onFragmentCreated", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "setupMapView", "bindView", "bindActivityToolbar", "bindEditTitleButton", "bindActionButton", "bindState", "onErrorState", "error", "Lcom/piaggio/bike/base/IndicatorState$Error;", "onResume", "onPause", "onDestroy", "showWaypointMetadata", "waypoint", "", "Lio/ticofab/androidgpxparser/parser/domain/WayPoint;", "showTrack", "wayPoints", "trackPoints", "Lcom/here/sdk/core/Location;", "showWaypointMarkers", "waypoints", UsageStats.MethodNames.CALCULATE_ROUTE, "tracks", "showCancelConfirmDialog", "showSaveRouteSuccessfullyDialog", "destination", "Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiDestination$SaveSuccessfullyDialog;", "onClickSaveButton", "onInitializingMap", NotificationCompat.CATEGORY_EVENT, "Lit/dtales/aprilia/navigator/RouteMap$Event$OnInitializing;", "onMapReady", "Lit/dtales/aprilia/navigator/RouteMap$Event$OnMapReady;", "handleOnCalculatedRoute", "Lit/dtales/aprilia/navigator/RouteMap$Event$OnRouteCalculated;", "setTotalTime", TypedValues.TransitionType.S_DURATION, "Lcom/here/time/Duration;", "setTotalDistance", "lengthInMeters", "", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public class ImportRouteFragment extends Hilt_ImportRouteFragment<FragmentImportRouteBinding> {
    private static final String ARG_GPX_FILE_URI = "ARG_GPX_FILE_URI";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private RouteMap mRouteMap;
    private WaypointAdapter mWaypointAdapter;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    @JvmStatic
    public static final ImportRouteFragment newInstance(Uri uri) {
        return INSTANCE.newInstance(uri);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentImportRouteBinding access$getViewBinding(ImportRouteFragment importRouteFragment) {
        return (FragmentImportRouteBinding) importRouteFragment.getViewBinding();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: ImportRouteFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentImportRouteBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentImportRouteBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentImportRouteBinding;", 0);
        }

        public final FragmentImportRouteBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentImportRouteBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentImportRouteBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public ImportRouteFragment() {
        super(AnonymousClass1.INSTANCE);
        final ImportRouteFragment importRouteFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return importRouteFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(importRouteFragment, Reflection.getOrCreateKotlinClass(ImportRouteViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$special$$inlined$viewModels$default$5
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
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? importRouteFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
    }

    /* JADX INFO: compiled from: ImportRouteFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteFragment$Companion;", "", "<init>", "()V", ImportRouteFragment.ARG_GPX_FILE_URI, "", "newInstance", "Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteFragment;", "uri", "Landroid/net/Uri;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final ImportRouteFragment newInstance(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            ImportRouteFragment importRouteFragment = new ImportRouteFragment();
            importRouteFragment.setArguments(BundleKt.bundleOf(TuplesKt.to(ImportRouteFragment.ARG_GPX_FILE_URI, uri)));
            return importRouteFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImportRouteViewModel getViewModel() {
        return (ImportRouteViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final WaypointAdapter getMWaypointAdapter() {
        return this.mWaypointAdapter;
    }

    protected final void setMWaypointAdapter(WaypointAdapter waypointAdapter) {
        this.mWaypointAdapter = waypointAdapter;
    }

    protected final GpxActivity getGpxActivity() {
        FragmentActivity activity = getActivity();
        if (activity instanceof GpxActivity) {
            return (GpxActivity) activity;
        }
        return null;
    }

    private final Uri getGpxUri() {
        Bundle arguments = getArguments();
        Uri uri = arguments != null ? (Uri) arguments.getParcelable(ARG_GPX_FILE_URI) : null;
        Intrinsics.checkNotNull(uri);
        return uri;
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void onFragmentCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        setupMapView(savedInstanceState);
        bindView();
        bindState();
        bindIndicatorEvent(getViewModel());
        getViewModel().onArgumentReceived(getGpxUri());
        getViewModel().action(ImportRouteViewModel.UiAction.ParseFile.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void setupMapView(Bundle savedInstanceState) {
        ((FragmentImportRouteBinding) getViewBinding()).mapView.onCreate(savedInstanceState);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        MapView mapView = ((FragmentImportRouteBinding) getViewBinding()).mapView;
        Intrinsics.checkNotNullExpressionValue(mapView, "mapView");
        RouteMap routeMap = new RouteMap(contextRequireContext, mapView);
        this.mRouteMap = routeMap;
        final SharedFlow<RouteMap.Event> eventSharedFlow = routeMap.getEventSharedFlow();
        ImportRouteFragment importRouteFragment = this;
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$setupMapView$$inlined$filterIsInstance$1

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$setupMapView$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$setupMapView$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$setupMapView$$inlined$filterIsInstance$1$2", f = "ImportRouteFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof RouteMap.Event.OnInitializing) {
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

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = eventSharedFlow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new C04891(this)), LifecycleOwnerKt.getLifecycleScope(importRouteFragment));
        RouteMap routeMap2 = this.mRouteMap;
        RouteMap routeMap3 = null;
        if (routeMap2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRouteMap");
            routeMap2 = null;
        }
        final SharedFlow<RouteMap.Event> eventSharedFlow2 = routeMap2.getEventSharedFlow();
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$setupMapView$$inlined$filterIsInstance$2

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$setupMapView$$inlined$filterIsInstance$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$setupMapView$$inlined$filterIsInstance$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$setupMapView$$inlined$filterIsInstance$2$2", f = "ImportRouteFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof RouteMap.Event.OnMapReady) {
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

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = eventSharedFlow2.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new C04902(this)), LifecycleOwnerKt.getLifecycleScope(importRouteFragment));
        RouteMap routeMap4 = this.mRouteMap;
        if (routeMap4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRouteMap");
            routeMap4 = null;
        }
        final SharedFlow<RouteMap.Event> eventSharedFlow3 = routeMap4.getEventSharedFlow();
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$setupMapView$$inlined$filterIsInstance$3

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$setupMapView$$inlined$filterIsInstance$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$setupMapView$$inlined$filterIsInstance$3$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$setupMapView$$inlined$filterIsInstance$3$2", f = "ImportRouteFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof RouteMap.Event.OnRouteCalculated) {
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

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = eventSharedFlow3.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new AnonymousClass3(this)), LifecycleOwnerKt.getLifecycleScope(importRouteFragment));
        RouteMap routeMap5 = this.mRouteMap;
        if (routeMap5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRouteMap");
            routeMap5 = null;
        }
        final SharedFlow<RouteMap.Event> eventSharedFlow4 = routeMap5.getEventSharedFlow();
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$setupMapView$$inlined$filterIsInstance$4
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = eventSharedFlow4.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$setupMapView$$inlined$filterIsInstance$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$setupMapView$$inlined$filterIsInstance$4$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$setupMapView$$inlined$filterIsInstance$4$2", f = "ImportRouteFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof RouteMap.Event.OnRouteDrawn) {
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
        }, new AnonymousClass4(null)), LifecycleOwnerKt.getLifecycleScope(importRouteFragment));
        RouteMap routeMap6 = this.mRouteMap;
        if (routeMap6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRouteMap");
        } else {
            routeMap3 = routeMap6;
        }
        routeMap3.start();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$setupMapView$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ImportRouteFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C04891 extends AdaptedFunctionReference implements Function2<RouteMap.Event.OnInitializing, Continuation<? super Unit>, Object>, SuspendFunction {
        C04891(Object obj) {
            super(2, obj, ImportRouteFragment.class, "onInitializingMap", "onInitializingMap(Lit/dtales/aprilia/navigator/RouteMap$Event$OnInitializing;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RouteMap.Event.OnInitializing onInitializing, Continuation<? super Unit> continuation) {
            return ImportRouteFragment.setupMapView$onInitializingMap((ImportRouteFragment) this.receiver, onInitializing, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object setupMapView$onInitializingMap(ImportRouteFragment importRouteFragment, RouteMap.Event.OnInitializing onInitializing, Continuation continuation) {
        importRouteFragment.onInitializingMap(onInitializing);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$setupMapView$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ImportRouteFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C04902 extends AdaptedFunctionReference implements Function2<RouteMap.Event.OnMapReady, Continuation<? super Unit>, Object>, SuspendFunction {
        C04902(Object obj) {
            super(2, obj, ImportRouteFragment.class, "onMapReady", "onMapReady(Lit/dtales/aprilia/navigator/RouteMap$Event$OnMapReady;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RouteMap.Event.OnMapReady onMapReady, Continuation<? super Unit> continuation) {
            return ImportRouteFragment.setupMapView$onMapReady((ImportRouteFragment) this.receiver, onMapReady, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object setupMapView$onMapReady(ImportRouteFragment importRouteFragment, RouteMap.Event.OnMapReady onMapReady, Continuation continuation) {
        importRouteFragment.onMapReady(onMapReady);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$setupMapView$3, reason: invalid class name */
    /* JADX INFO: compiled from: ImportRouteFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function2<RouteMap.Event.OnRouteCalculated, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass3(Object obj) {
            super(2, obj, ImportRouteFragment.class, "handleOnCalculatedRoute", "handleOnCalculatedRoute(Lit/dtales/aprilia/navigator/RouteMap$Event$OnRouteCalculated;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RouteMap.Event.OnRouteCalculated onRouteCalculated, Continuation<? super Unit> continuation) {
            return ImportRouteFragment.setupMapView$handleOnCalculatedRoute((ImportRouteFragment) this.receiver, onRouteCalculated, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object setupMapView$handleOnCalculatedRoute(ImportRouteFragment importRouteFragment, RouteMap.Event.OnRouteCalculated onRouteCalculated, Continuation continuation) {
        importRouteFragment.handleOnCalculatedRoute(onRouteCalculated);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$setupMapView$4, reason: invalid class name */
    /* JADX INFO: compiled from: ImportRouteFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lit/dtales/aprilia/navigator/RouteMap$Event$OnRouteDrawn;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$setupMapView$4", f = "ImportRouteFragment.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, nl = {120}, s = {}, v = 2)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<RouteMap.Event.OnRouteDrawn, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ImportRouteFragment.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RouteMap.Event.OnRouteDrawn onRouteDrawn, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(onRouteDrawn, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BaseFragment.dismissWaitDialog$default(ImportRouteFragment.this, 0L, 1, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        bindActivityToolbar();
        RecyclerView recyclerView = ((FragmentImportRouteBinding) getViewBinding()).rvWaypoint;
        WaypointAdapter waypointAdapter = new WaypointAdapter();
        this.mWaypointAdapter = waypointAdapter;
        recyclerView.setAdapter(waypointAdapter);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        recyclerView.addItemDecoration(new WaypointItemDecoration(contextRequireContext));
        EditText etName = ((FragmentImportRouteBinding) getViewBinding()).etName;
        Intrinsics.checkNotNullExpressionValue(etName, "etName");
        final int i = 6;
        etName.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$bindView$$inlined$setImeActionOnClickListener$1
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId != i) {
                    return false;
                }
                EditText etName2 = ImportRouteFragment.access$getViewBinding(this).etName;
                Intrinsics.checkNotNullExpressionValue(etName2, "etName");
                ViewExtensionKt.hideKeyboard$default(etName2, false, 1, null);
                return true;
            }
        });
        bindEditTitleButton();
        bindActionButton();
    }

    protected void bindActivityToolbar() {
        GpxActivity gpxActivity = getGpxActivity();
        if (gpxActivity != null) {
            gpxActivity.enableHomeAsUpNavigation(false);
            gpxActivity.setupRightToolbarButton(R.string.cancel, new Function0() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ImportRouteFragment.bindActivityToolbar$lambda$0$0(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindActivityToolbar$lambda$0$0(ImportRouteFragment importRouteFragment) {
        importRouteFragment.showCancelConfirmDialog();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void bindEditTitleButton() {
        ImageButton imageButton = ((FragmentImportRouteBinding) getViewBinding()).imbEdit;
        Intrinsics.checkNotNull(imageButton);
        ViewExtensionKt.expandClickArea$default(imageButton, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImportRouteFragment.bindEditTitleButton$lambda$0$0(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void bindEditTitleButton$lambda$0$0(ImportRouteFragment importRouteFragment, View view) {
        EditText etName = ((FragmentImportRouteBinding) importRouteFragment.getViewBinding()).etName;
        Intrinsics.checkNotNullExpressionValue(etName, "etName");
        ViewExtensionKt.showKeyboard(etName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void bindActionButton() {
        MaterialButton materialButton = ((FragmentImportRouteBinding) getViewBinding()).btnAction;
        materialButton.setText(R.string.gpx_import_route_button_save);
        Intrinsics.checkNotNull(materialButton);
        ViewExtensionKt.setOnSafeClickListener(materialButton, new Function1() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImportRouteFragment.bindActionButton$lambda$0$0(this.f$0, (View) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindActionButton$lambda$0$0(ImportRouteFragment importRouteFragment, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        ViewExtensionKt.disable(it2);
        importRouteFragment.onClickSaveButton();
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindState() {
        final StateFlow<ImportRouteViewModel.UiState> uiState = getViewModel().getUiState();
        ImportRouteFragment importRouteFragment = this;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<List<? extends WayPoint>>() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$bindState$$inlined$mapNotNull$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super List<? extends WayPoint>> flowCollector, Continuation continuation) {
                Object objCollect = uiState.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$bindState$$inlined$mapNotNull$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$bindState$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$bindState$$inlined$mapNotNull$1$2", f = "ImportRouteFragment.kt", i = {0, 0, 0, 0, 0, 0}, l = {52}, m = "emit", n = {"value", "$completion", "value", "$this$mapNotNull_u24lambda_u246", "transformed", "$i$a$-unsafeTransform-FlowKt__TransformKt$mapNotNull$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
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
                        List<WayPoint> wayPoints = ((ImportRouteViewModel.UiState) obj).getWayPoints();
                        if (wayPoints != null) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(wayPoints);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(wayPoints, anonymousClass1) == coroutine_suspended) {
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
        }), new AnonymousClass2(this)), LifecycleOwnerKt.getLifecycleScope(importRouteFragment));
        final StateFlow<ImportRouteViewModel.UiState> uiState2 = getViewModel().getUiState();
        final Flow<ImportRouteViewModel.UiState> flow = new Flow<ImportRouteViewModel.UiState>() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$bindState$$inlined$filter$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super ImportRouteViewModel.UiState> flowCollector, Continuation continuation) {
                Object objCollect = uiState2.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$bindState$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$bindState$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$bindState$$inlined$filter$1$2", f = "ImportRouteFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        ImportRouteViewModel.UiState uiState = (ImportRouteViewModel.UiState) obj;
                        if (uiState.isMapReady() && uiState.getWayPoints() != null && uiState.getTrackPoints() != null) {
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
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<Pair<? extends List<? extends WayPoint>, ? extends List<? extends Location>>>() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$bindState$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Pair<? extends List<? extends WayPoint>, ? extends List<? extends Location>>> flowCollector, Continuation continuation) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$bindState$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$bindState$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$bindState$$inlined$map$1$2", f = "ImportRouteFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        ImportRouteViewModel.UiState uiState = (ImportRouteViewModel.UiState) obj;
                        List<WayPoint> wayPoints = uiState.getWayPoints();
                        Intrinsics.checkNotNull(wayPoints);
                        List<Location> trackPoints = uiState.getTrackPoints();
                        Intrinsics.checkNotNull(trackPoints);
                        Pair pair = new Pair(wayPoints, trackPoints);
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
        }), new AnonymousClass5(null)), LifecycleOwnerKt.getLifecycleScope(importRouteFragment));
        final SharedFlow<ImportRouteViewModel.UiDestination> uiDestination = getViewModel().getUiDestination();
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$bindState$$inlined$filterIsInstance$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = uiDestination.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$bindState$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$bindState$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$bindState$$inlined$filterIsInstance$1$2", f = "ImportRouteFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof ImportRouteViewModel.UiDestination.SaveSuccessfullyDialog) {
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
        }, new AnonymousClass6(this)), LifecycleOwnerKt.getLifecycleScope(importRouteFragment));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$bindState$2, reason: invalid class name */
    /* JADX INFO: compiled from: ImportRouteFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function2<List<? extends WayPoint>, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass2(Object obj) {
            super(2, obj, ImportRouteFragment.class, "showWaypointMetadata", "showWaypointMetadata(Ljava/util/List;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(List<? extends WayPoint> list, Continuation<? super Unit> continuation) {
            return ImportRouteFragment.bindState$showWaypointMetadata((ImportRouteFragment) this.receiver, list, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$showWaypointMetadata(ImportRouteFragment importRouteFragment, List list, Continuation continuation) {
        importRouteFragment.showWaypointMetadata(list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$bindState$5, reason: invalid class name */
    /* JADX INFO: compiled from: ImportRouteFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "<destruct>", "Lkotlin/Pair;", "", "Lio/ticofab/androidgpxparser/parser/domain/WayPoint;", "Lcom/here/sdk/core/Location;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$bindState$5", f = "ImportRouteFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass5 extends SuspendLambda implements Function2<Pair<? extends List<? extends WayPoint>, ? extends List<? extends Location>>, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass5 anonymousClass5 = ImportRouteFragment.this.new AnonymousClass5(continuation);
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
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ImportRouteFragment.this.showTrack((List) pair.component1(), (List) pair.component2());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$bindState$6, reason: invalid class name */
    /* JADX INFO: compiled from: ImportRouteFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass6 extends AdaptedFunctionReference implements Function2<ImportRouteViewModel.UiDestination.SaveSuccessfullyDialog, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass6(Object obj) {
            super(2, obj, ImportRouteFragment.class, "showSaveRouteSuccessfullyDialog", "showSaveRouteSuccessfullyDialog(Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiDestination$SaveSuccessfullyDialog;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ImportRouteViewModel.UiDestination.SaveSuccessfullyDialog saveSuccessfullyDialog, Continuation<? super Unit> continuation) {
            return ImportRouteFragment.bindState$showSaveRouteSuccessfullyDialog((ImportRouteFragment) this.receiver, saveSuccessfullyDialog, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$showSaveRouteSuccessfullyDialog(ImportRouteFragment importRouteFragment, ImportRouteViewModel.UiDestination.SaveSuccessfullyDialog saveSuccessfullyDialog, Continuation continuation) {
        importRouteFragment.showSaveRouteSuccessfullyDialog(saveSuccessfullyDialog);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    protected void onErrorState(IndicatorState.Error error) {
        Intrinsics.checkNotNullParameter(error, "error");
        Throwable throwable = error.getThrowable();
        if (throwable instanceof ParsingGpxException) {
            BaseFragment.dismissWaitDialog$default(this, 0L, 1, null);
            showErrorDialog(R.string.gpx_import_route_error_parse_failed, new Function0() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ImportRouteFragment.onErrorState$lambda$0(this.f$0);
                }
            });
            return;
        }
        if (throwable instanceof EmptyRouteNameException) {
            BaseFragment.dismissWaitDialog$default(this, 0L, 1, null);
            MaterialButton btnAction = ((FragmentImportRouteBinding) getViewBinding()).btnAction;
            Intrinsics.checkNotNullExpressionValue(btnAction, "btnAction");
            ViewExtensionKt.enable(btnAction);
            BaseViewBindingFragment.showErrorDialog$default(this, R.string.gpx_import_route_error_empty_title, (Function0) null, 2, (Object) null);
            return;
        }
        MaterialButton btnAction2 = ((FragmentImportRouteBinding) getViewBinding()).btnAction;
        Intrinsics.checkNotNullExpressionValue(btnAction2, "btnAction");
        ViewExtensionKt.enable(btnAction2);
        super.onErrorState(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onErrorState$lambda$0(ImportRouteFragment importRouteFragment) {
        importRouteFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ((FragmentImportRouteBinding) getViewBinding()).mapView.onResume();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ((FragmentImportRouteBinding) getViewBinding()).mapView.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        RouteMap routeMap = this.mRouteMap;
        if (routeMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRouteMap");
            routeMap = null;
        }
        routeMap.destroy();
        super.onDestroy();
    }

    private final void showWaypointMetadata(List<? extends WayPoint> waypoint) {
        WaypointAdapter waypointAdapter = this.mWaypointAdapter;
        if (waypointAdapter != null) {
            waypointAdapter.submitList(waypoint);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void showTrack(List<? extends WayPoint> wayPoints, List<Location> trackPoints) {
        Intrinsics.checkNotNullParameter(wayPoints, "wayPoints");
        Intrinsics.checkNotNullParameter(trackPoints, "trackPoints");
        if (trackPoints.isEmpty()) {
            return;
        }
        calculateRoute(trackPoints);
        showWaypointMarkers(wayPoints);
    }

    private final void showWaypointMarkers(List<? extends WayPoint> waypoints) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : waypoints) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            WayPoint wayPoint = (WayPoint) obj;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Double latitude = wayPoint.getLatitude();
            Intrinsics.checkNotNullExpressionValue(latitude, "getLatitude(...)");
            double dDoubleValue = latitude.doubleValue();
            Double longitude = wayPoint.getLongitude();
            Intrinsics.checkNotNullExpressionValue(longitude, "getLongitude(...)");
            MapMarker mapMarkerGenerateMarker = NavigatorUtilsKt.generateMarker(contextRequireContext, i, dDoubleValue, longitude.doubleValue());
            if (mapMarkerGenerateMarker != null) {
                arrayList.add(mapMarkerGenerateMarker);
            }
            i = i2;
        }
        ArrayList arrayList2 = arrayList;
        RouteMap routeMap = this.mRouteMap;
        RouteMap routeMap2 = null;
        if (routeMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRouteMap");
            routeMap = null;
        }
        routeMap.clearMakers();
        RouteMap routeMap3 = this.mRouteMap;
        if (routeMap3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRouteMap");
        } else {
            routeMap2 = routeMap3;
        }
        MapMarker[] mapMarkerArr = (MapMarker[]) arrayList2.toArray(new MapMarker[0]);
        routeMap2.addMarkers((MapMarker[]) Arrays.copyOf(mapMarkerArr, mapMarkerArr.length));
    }

    private final void calculateRoute(List<Location> tracks) {
        Timber.INSTANCE.d("Calculate route!", new Object[0]);
        RouteMap routeMap = this.mRouteMap;
        if (routeMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRouteMap");
            routeMap = null;
        }
        if (routeMap.calculateRoute(tracks)) {
            return;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        MessageDialogKt.createMessageDialog$default(contextRequireContext, "Position not ready. You must ensure that your GPS is enabled", null, 4, null).show();
    }

    private final void showCancelConfirmDialog() {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.WARNING);
        String string = getString(R.string.dialog_title_warning);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.gpx_import_route_confirm_cancel_dialog_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        dialogSettings.setShowIcon(false);
        Context context = getContext();
        dialogSettings.setTitleColor(context != null ? Integer.valueOf(context.getColor(android.R.color.black)) : null);
        Context context2 = getContext();
        dialogSettings.setMessageColor(context2 != null ? Integer.valueOf(context2.getColor(android.R.color.black)) : null);
        dialogSettings.setBoldPositiveButton(true);
        String string3 = getString(R.string.no);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        dialogSettings.setNegativeButtonLabel(getString(R.string.yes));
        dialogSettings.setNegativeButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ImportRouteFragment.showCancelConfirmDialog$lambda$0$0(this.f$0);
            }
        });
        showCustomDialog(dialogSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showCancelConfirmDialog$lambda$0$0(ImportRouteFragment importRouteFragment) {
        importRouteFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }

    private final void showSaveRouteSuccessfullyDialog(ImportRouteViewModel.UiDestination.SaveSuccessfullyDialog destination) {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.INFO);
        String string = getString(R.string.dialog_title_info);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.gpx_import_route_success_dialog_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        Context context = getContext();
        dialogSettings.setTitleColor(context != null ? Integer.valueOf(context.getColor(android.R.color.black)) : null);
        Context context2 = getContext();
        dialogSettings.setMessageColor(context2 != null ? Integer.valueOf(context2.getColor(android.R.color.black)) : null);
        dialogSettings.setBoldPositiveButton(true);
        String string3 = getString(R.string.common_ok);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        dialogSettings.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ImportRouteFragment.showSaveRouteSuccessfullyDialog$lambda$0$0(this.f$0);
            }
        });
        showCustomDialog(dialogSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showSaveRouteSuccessfullyDialog$lambda$0$0(ImportRouteFragment importRouteFragment) {
        importRouteFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$onClickSaveButton$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ImportRouteFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$onClickSaveButton$1", f = "ImportRouteFragment.kt", i = {0}, l = {305}, m = "invokeSuspend", n = {"title"}, nl = {306}, s = {"L$0"}, v = 2)
    static final class C04881 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C04881(Continuation<? super C04881> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ImportRouteFragment.this.new C04881(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04881) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                EditText etName = ImportRouteFragment.access$getViewBinding(ImportRouteFragment.this).etName;
                Intrinsics.checkNotNullExpressionValue(etName, "etName");
                RouteMap routeMap = null;
                ViewExtensionKt.hideKeyboard$default(etName, false, 1, null);
                Editable text = ImportRouteFragment.access$getViewBinding(ImportRouteFragment.this).etName.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                String string = StringsKt.trim(text).toString();
                RouteMap routeMap2 = ImportRouteFragment.this.mRouteMap;
                if (routeMap2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRouteMap");
                } else {
                    routeMap = routeMap2;
                }
                this.L$0 = string;
                this.label = 1;
                Object objTakeScreenshot = routeMap.takeScreenshot(this);
                if (objTakeScreenshot == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = string;
                obj = objTakeScreenshot;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            ImportRouteFragment.this.getViewModel().action(new ImportRouteViewModel.UiAction.SaveRoute(str, (Bitmap) obj));
            return Unit.INSTANCE;
        }
    }

    private final void onClickSaveButton() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C04881(null), 3, null);
    }

    protected void onInitializingMap(RouteMap.Event.OnInitializing event) {
        Intrinsics.checkNotNullParameter(event, "event");
        showWaitDialog();
    }

    protected void onMapReady(RouteMap.Event.OnMapReady event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getViewModel().action(ImportRouteViewModel.UiAction.OnMapReady.INSTANCE);
    }

    protected void handleOnCalculatedRoute(RouteMap.Event.OnRouteCalculated event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getError() == RoutingError.SERVER_UNREACHABLE) {
            BaseFragment.dismissWaitDialog$default(this, 0L, 1, null);
            showErrorDialog(R.string.gpx_import_route_error_import_route_offline, new Function0() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ImportRouteFragment.handleOnCalculatedRoute$lambda$0(this.f$0);
                }
            });
            return;
        }
        if (event.getError() != null || event.getRoute() == null) {
            BaseFragment.dismissWaitDialog$default(this, 0L, 1, null);
            showErrorDialog(R.string.gpx_import_route_error_draw_route_failed, new Function0() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ImportRouteFragment.handleOnCalculatedRoute$lambda$1(this.f$0);
                }
            });
            return;
        }
        if (event.getIsBadRoute()) {
            BaseViewBindingFragment.showErrorDialog$default(this, R.string.gpx_import_route_error_points_too_far_apart, (Function0) null, 2, (Object) null);
        }
        Route route = event.getRoute();
        if (route != null) {
            Duration duration = route.getDuration();
            Intrinsics.checkNotNullExpressionValue(duration, "getDuration(...)");
            setTotalTime(duration);
            setTotalDistance(route.getLengthInMeters());
            getViewModel().action(new ImportRouteViewModel.UiAction.OnRouteCalculated(route.getDuration().getSeconds(), route.getLengthInMeters()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleOnCalculatedRoute$lambda$0(ImportRouteFragment importRouteFragment) {
        importRouteFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleOnCalculatedRoute$lambda$1(ImportRouteFragment importRouteFragment) {
        importRouteFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void setTotalTime(Duration duration) {
        Intrinsics.checkNotNullParameter(duration, "duration");
        ((FragmentImportRouteBinding) getViewBinding()).tvTotalTime.setText(com.piaggio.bike.data.gpx.model.Route.INSTANCE.getDurationText(duration));
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void setTotalDistance(int lengthInMeters) {
        ((FragmentImportRouteBinding) getViewBinding()).tvTotalDistance.setText(com.piaggio.bike.data.gpx.model.Route.INSTANCE.getDistanceText(lengthInMeters));
        getViewModel().action(ImportRouteViewModel.UiAction.OnMapReady.INSTANCE);
    }
}

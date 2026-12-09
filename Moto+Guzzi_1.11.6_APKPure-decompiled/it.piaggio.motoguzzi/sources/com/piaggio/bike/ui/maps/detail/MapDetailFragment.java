package com.piaggio.bike.ui.maps.detail;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.appdoit.utils.intent.IntentUtils;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.piaggio.bike.R;
import com.piaggio.bike.data.model.Dealer;
import com.piaggio.bike.databinding.FragmentDealerLocatorDetailBinding;
import com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorActivity;
import com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel;
import com.piaggio.bike.utils.extension.ContextExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.Serializable;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.olingo.odata2.core.ep.util.XmlMetadataConstants;

/* JADX INFO: compiled from: MapDetailFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0003#$%B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0016J\b\u0010\u0018\u001a\u00020\u0011H\u0016J\u0010\u0010\u0019\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\"H\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006&"}, d2 = {"Lcom/piaggio/bike/ui/maps/detail/MapDetailFragment;", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectFragment;", "Lcom/piaggio/bike/databinding/FragmentDealerLocatorDetailBinding;", "Lcom/google/android/gms/maps/OnMapReadyCallback;", "<init>", "()V", "mapFragment", "Lcom/google/android/gms/maps/SupportMapFragment;", "googleMap", "Lcom/google/android/gms/maps/GoogleMap;", "mapDetailViewModel", "Lcom/piaggio/bike/ui/maps/detail/MapDetailViewModel;", "getMapDetailViewModel", "()Lcom/piaggio/bike/ui/maps/detail/MapDetailViewModel;", "mapDetailViewModel$delegate", "Lkotlin/Lazy;", "onFragmentCreated", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "onMapReady", "bindView", "bindState", "setupMap", "showDealer", DealerLocatorActivity.RESULT_EXTRA_DEALER, "Lcom/piaggio/bike/data/model/Dealer;", "showMarker", "navigateToDialDealerScreen", "destination", "Lcom/piaggio/bike/ui/maps/detail/MapDetailViewModel$UiDestination$Dial;", "navigateToGoogleMap", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination$GoogleMap;", "Companion", "FragmentInterface", XmlMetadataConstants.EDM_FUNCTION_PARAMETER_MODE, "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class MapDetailFragment extends Hilt_MapDetailFragment<FragmentDealerLocatorDetailBinding> implements OnMapReadyCallback {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_DEALER = "DEALER";
    private static final String KEY_MODE = "mode";
    private GoogleMap googleMap;

    /* JADX INFO: renamed from: mapDetailViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mapDetailViewModel;
    private SupportMapFragment mapFragment;

    /* JADX INFO: compiled from: MapDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/maps/detail/MapDetailFragment$FragmentInterface;", "", "onAddToFavourites", "", DealerLocatorActivity.RESULT_EXTRA_DEALER, "Lcom/piaggio/bike/data/model/Dealer;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface FragmentInterface {
        void onAddToFavourites(Dealer dealer);
    }

    /* JADX INFO: compiled from: MapDetailFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/maps/detail/MapDetailFragment$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "SET_FAVOURITE_DEALER", "SELECT_DEALER", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Mode {
        SET_FAVOURITE_DEALER,
        SELECT_DEALER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MapDetailFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Mode.values().length];
            try {
                iArr[Mode.SET_FAVOURITE_DEALER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Mode.SELECT_DEALER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.maps.detail.MapDetailFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: MapDetailFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentDealerLocatorDetailBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentDealerLocatorDetailBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentDealerLocatorDetailBinding;", 0);
        }

        public final FragmentDealerLocatorDetailBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentDealerLocatorDetailBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentDealerLocatorDetailBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public MapDetailFragment() {
        super(AnonymousClass1.INSTANCE);
        final MapDetailFragment mapDetailFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.maps.detail.MapDetailFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return mapDetailFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.maps.detail.MapDetailFragment$special$$inlined$viewModels$default$2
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
        this.mapDetailViewModel = FragmentViewModelLazyKt.createViewModelLazy(mapDetailFragment, Reflection.getOrCreateKotlinClass(MapDetailViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.maps.detail.MapDetailFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.maps.detail.MapDetailFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.maps.detail.MapDetailFragment$special$$inlined$viewModels$default$5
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
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? mapDetailFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
    }

    /* JADX INFO: compiled from: MapDetailFragment.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/piaggio/bike/ui/maps/detail/MapDetailFragment$Companion;", "", "<init>", "()V", "KEY_DEALER", "", "KEY_MODE", "newInstance", "Lcom/piaggio/bike/ui/maps/detail/MapDetailFragment;", DealerLocatorActivity.RESULT_EXTRA_DEALER, "Lcom/piaggio/bike/data/model/Dealer;", MapDetailFragment.KEY_MODE, "Lcom/piaggio/bike/ui/maps/detail/MapDetailFragment$Mode;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ MapDetailFragment newInstance$default(Companion companion, Dealer dealer, Mode mode, int i, Object obj) {
            if ((i & 2) != 0) {
                mode = null;
            }
            return companion.newInstance(dealer, mode);
        }

        public final MapDetailFragment newInstance(Dealer dealer, Mode mode) {
            Intrinsics.checkNotNullParameter(dealer, "dealer");
            MapDetailFragment mapDetailFragment = new MapDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(MapDetailFragment.KEY_DEALER, dealer);
            bundle.putSerializable(MapDetailFragment.KEY_MODE, mode);
            mapDetailFragment.setArguments(bundle);
            return mapDetailFragment;
        }
    }

    private final MapDetailViewModel getMapDetailViewModel() {
        return (MapDetailViewModel) this.mapDetailViewModel.getValue();
    }

    @Override // com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment, com.piaggio.bike.base.BaseViewBindingFragment
    public void onFragmentCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onFragmentCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(KEY_DEALER) : null;
        Dealer dealer = serializable instanceof Dealer ? (Dealer) serializable : null;
        if (dealer == null) {
            throw new IllegalArgumentException("Dealer argument cannot be null");
        }
        getMapDetailViewModel().onArgumentReceived(dealer);
        getNavigatorLicenseRedirectViewModel().onArgumentReceived(dealer);
    }

    @Override // com.google.android.gms.maps.OnMapReadyCallback
    public void onMapReady(GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, "googleMap");
        setupMap(googleMap);
        getMapDetailViewModel().action(MapDetailViewModel.UiAction.OnMapReady.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment, com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        if (this.mapFragment == null) {
            SupportMapFragment supportMapFragmentNewInstance = SupportMapFragment.newInstance();
            supportMapFragmentNewInstance.getMapAsync(this);
            this.mapFragment = supportMapFragmentNewInstance;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        int i = R.id.container;
        SupportMapFragment supportMapFragment = this.mapFragment;
        Intrinsics.checkNotNull(supportMapFragment);
        fragmentTransactionBeginTransaction.replace(i, supportMapFragment).commit();
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(KEY_MODE) : null;
        Mode mode = serializable instanceof Mode ? (Mode) serializable : null;
        ((FragmentDealerLocatorDetailBinding) getViewBinding()).dealerDetailSetAsFavourite.setVisibility(mode != null ? 0 : 8);
        int i2 = mode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
        if (i2 == 1) {
            ((FragmentDealerLocatorDetailBinding) getViewBinding()).dealerDetailSetAsFavourite.setText(getString(R.string.dealer_locator_service_add_to_favourites));
        } else if (i2 == 2) {
            ((FragmentDealerLocatorDetailBinding) getViewBinding()).dealerDetailSetAsFavourite.setText(getString(R.string.dealer_locator_service_select_dealer));
        }
        ((FragmentDealerLocatorDetailBinding) getViewBinding()).dealerDetailSetAsFavourite.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.maps.detail.MapDetailFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapDetailFragment.bindView$lambda$1(this.f$0, view);
            }
        });
        ((FragmentDealerLocatorDetailBinding) getViewBinding()).dealerDetailDirectionsButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.maps.detail.MapDetailFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapDetailFragment.bindView$lambda$2(this.f$0, view);
            }
        });
        ((FragmentDealerLocatorDetailBinding) getViewBinding()).dealerDetailCallButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.maps.detail.MapDetailFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapDetailFragment.bindView$lambda$3(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$1(MapDetailFragment mapDetailFragment, View view) {
        Bundle arguments = mapDetailFragment.getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(KEY_DEALER) : null;
        Dealer dealer = serializable instanceof Dealer ? (Dealer) serializable : null;
        if (dealer != null) {
            KeyEventDispatcher.Component activity = mapDetailFragment.getActivity();
            FragmentInterface fragmentInterface = activity instanceof FragmentInterface ? (FragmentInterface) activity : null;
            if (fragmentInterface != null) {
                fragmentInterface.onAddToFavourites(dealer);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$2(MapDetailFragment mapDetailFragment, View view) {
        String string = mapDetailFragment.requireContext().getString(R.string.brand);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        mapDetailFragment.getNavigatorLicenseRedirectViewModel().action(new NavigatorLicenseRedirectViewModel.UiAction.ClickDirection(string));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$3(MapDetailFragment mapDetailFragment, View view) {
        mapDetailFragment.getMapDetailViewModel().action(MapDetailViewModel.UiAction.ClickCallDealer.INSTANCE);
    }

    @Override // com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment, com.piaggio.bike.base.BaseViewBindingFragment
    public void bindState() {
        super.bindState();
        final SharedFlow<NavigatorLicenseRedirectViewModel.UiDestination> uiDestination = getNavigatorLicenseRedirectViewModel().getUiDestination();
        MapDetailFragment mapDetailFragment = this;
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.maps.detail.MapDetailFragment$bindState$$inlined$filterIsInstance$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = uiDestination.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.maps.detail.MapDetailFragment$bindState$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.maps.detail.MapDetailFragment$bindState$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.maps.detail.MapDetailFragment$bindState$$inlined$filterIsInstance$1$2", f = "MapDetailFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof NavigatorLicenseRedirectViewModel.UiDestination.GoogleMap) {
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
        }, new C04831(this)), LifecycleOwnerKt.getLifecycleScope(mapDetailFragment));
        final StateFlow<MapDetailViewModel.UiState> uiState = getMapDetailViewModel().getUiState();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<Dealer>() { // from class: com.piaggio.bike.ui.maps.detail.MapDetailFragment$bindState$$inlined$mapNotNull$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Dealer> flowCollector, Continuation continuation) {
                Object objCollect = uiState.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.maps.detail.MapDetailFragment$bindState$$inlined$mapNotNull$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.maps.detail.MapDetailFragment$bindState$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.maps.detail.MapDetailFragment$bindState$$inlined$mapNotNull$1$2", f = "MapDetailFragment.kt", i = {0, 0, 0, 0, 0, 0}, l = {52}, m = "emit", n = {"value", "$completion", "value", "$this$mapNotNull_u24lambda_u246", "transformed", "$i$a$-unsafeTransform-FlowKt__TransformKt$mapNotNull$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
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
                        Dealer dealer = ((MapDetailViewModel.UiState) obj).getDealer();
                        if (dealer != null) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(dealer);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(dealer, anonymousClass1) == coroutine_suspended) {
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
        }), new AnonymousClass3(this)), LifecycleOwnerKt.getLifecycleScope(mapDetailFragment));
        final StateFlow<MapDetailViewModel.UiState> uiState2 = getMapDetailViewModel().getUiState();
        final Flow<Pair<? extends Boolean, ? extends Dealer>> flow = new Flow<Pair<? extends Boolean, ? extends Dealer>>() { // from class: com.piaggio.bike.ui.maps.detail.MapDetailFragment$bindState$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Pair<? extends Boolean, ? extends Dealer>> flowCollector, Continuation continuation) {
                Object objCollect = uiState2.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.maps.detail.MapDetailFragment$bindState$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.maps.detail.MapDetailFragment$bindState$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.maps.detail.MapDetailFragment$bindState$$inlined$map$1$2", f = "MapDetailFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        MapDetailViewModel.UiState uiState = (MapDetailViewModel.UiState) obj;
                        Pair pair = new Pair(Boxing.boxBoolean(uiState.isMapReady()), uiState.getDealer());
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
        };
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<Pair<? extends Boolean, ? extends Dealer>>() { // from class: com.piaggio.bike.ui.maps.detail.MapDetailFragment$bindState$$inlined$filter$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Pair<? extends Boolean, ? extends Dealer>> flowCollector, Continuation continuation) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.maps.detail.MapDetailFragment$bindState$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.maps.detail.MapDetailFragment$bindState$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.maps.detail.MapDetailFragment$bindState$$inlined$filter$1$2", f = "MapDetailFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        Pair pair = (Pair) obj;
                        boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
                        Dealer dealer = (Dealer) pair.component2();
                        if (zBooleanValue && dealer != null) {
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
        }, new Function2() { // from class: com.piaggio.bike.ui.maps.detail.MapDetailFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(MapDetailFragment.bindState$lambda$3((Pair) obj, (Pair) obj2));
            }
        }), new AnonymousClass7(null)), LifecycleOwnerKt.getLifecycleScope(mapDetailFragment));
        final SharedFlow<MapDetailViewModel.UiDestination> uiDestination2 = getMapDetailViewModel().getUiDestination();
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.maps.detail.MapDetailFragment$bindState$$inlined$filterIsInstance$2
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = uiDestination2.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.maps.detail.MapDetailFragment$bindState$$inlined$filterIsInstance$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.maps.detail.MapDetailFragment$bindState$$inlined$filterIsInstance$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.maps.detail.MapDetailFragment$bindState$$inlined$filterIsInstance$2$2", f = "MapDetailFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof MapDetailViewModel.UiDestination.Dial) {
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
        }, new AnonymousClass8(this)), LifecycleOwnerKt.getLifecycleScope(mapDetailFragment));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.maps.detail.MapDetailFragment$bindState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MapDetailFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C04831 extends AdaptedFunctionReference implements Function2<NavigatorLicenseRedirectViewModel.UiDestination.GoogleMap, Continuation<? super Unit>, Object>, SuspendFunction {
        C04831(Object obj) {
            super(2, obj, MapDetailFragment.class, "navigateToGoogleMap", "navigateToGoogleMap(Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination$GoogleMap;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NavigatorLicenseRedirectViewModel.UiDestination.GoogleMap googleMap, Continuation<? super Unit> continuation) {
            return MapDetailFragment.bindState$navigateToGoogleMap((MapDetailFragment) this.receiver, googleMap, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$navigateToGoogleMap(MapDetailFragment mapDetailFragment, NavigatorLicenseRedirectViewModel.UiDestination.GoogleMap googleMap, Continuation continuation) {
        mapDetailFragment.navigateToGoogleMap(googleMap);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.maps.detail.MapDetailFragment$bindState$3, reason: invalid class name */
    /* JADX INFO: compiled from: MapDetailFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function2<Dealer, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass3(Object obj) {
            super(2, obj, MapDetailFragment.class, "showDealer", "showDealer(Lcom/piaggio/bike/data/model/Dealer;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Dealer dealer, Continuation<? super Unit> continuation) {
            return MapDetailFragment.bindState$showDealer((MapDetailFragment) this.receiver, dealer, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$showDealer(MapDetailFragment mapDetailFragment, Dealer dealer, Continuation continuation) {
        mapDetailFragment.showDealer(dealer);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean bindState$lambda$3(Pair old, Pair pair) {
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(pair, "new");
        return ((Boolean) old.getFirst()).booleanValue() == ((Boolean) pair.getFirst()).booleanValue();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.maps.detail.MapDetailFragment$bindState$7, reason: invalid class name */
    /* JADX INFO: compiled from: MapDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lkotlin/Pair;", "", "Lcom/piaggio/bike/data/model/Dealer;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.maps.detail.MapDetailFragment$bindState$7", f = "MapDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass7 extends SuspendLambda implements Function2<Pair<? extends Boolean, ? extends Dealer>, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass7(Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass7 anonymousClass7 = MapDetailFragment.this.new AnonymousClass7(continuation);
            anonymousClass7.L$0 = obj;
            return anonymousClass7;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Pair<? extends Boolean, ? extends Dealer> pair, Continuation<? super Unit> continuation) {
            return invoke2((Pair<Boolean, Dealer>) pair, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Pair<Boolean, Dealer> pair, Continuation<? super Unit> continuation) {
            return ((AnonymousClass7) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Pair pair = (Pair) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MapDetailFragment mapDetailFragment = MapDetailFragment.this;
            Object second = pair.getSecond();
            Intrinsics.checkNotNull(second);
            mapDetailFragment.showMarker((Dealer) second);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.maps.detail.MapDetailFragment$bindState$8, reason: invalid class name */
    /* JADX INFO: compiled from: MapDetailFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass8 extends AdaptedFunctionReference implements Function2<MapDetailViewModel.UiDestination.Dial, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass8(Object obj) {
            super(2, obj, MapDetailFragment.class, "navigateToDialDealerScreen", "navigateToDialDealerScreen(Lcom/piaggio/bike/ui/maps/detail/MapDetailViewModel$UiDestination$Dial;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MapDetailViewModel.UiDestination.Dial dial, Continuation<? super Unit> continuation) {
            return MapDetailFragment.bindState$navigateToDialDealerScreen((MapDetailFragment) this.receiver, dial, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$navigateToDialDealerScreen(MapDetailFragment mapDetailFragment, MapDetailViewModel.UiDestination.Dial dial, Continuation continuation) {
        mapDetailFragment.navigateToDialDealerScreen(dial);
        return Unit.INSTANCE;
    }

    private final void setupMap(GoogleMap googleMap) {
        googleMap.getUiSettings().setMyLocationButtonEnabled(true);
        googleMap.getUiSettings().setTiltGesturesEnabled(false);
        googleMap.getUiSettings().setMapToolbarEnabled(false);
        googleMap.getUiSettings().setRotateGesturesEnabled(false);
        this.googleMap = googleMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showDealer(Dealer dealer) {
        ((FragmentDealerLocatorDetailBinding) getViewBinding()).dealerDetailTitle.setText(dealer.getProperties().getCompanyName());
        ((FragmentDealerLocatorDetailBinding) getViewBinding()).dealerDetailAddress.setText(dealer.getProperties().getAddress() + ", " + dealer.getProperties().getCity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showMarker(Dealer dealer) {
        GoogleMap googleMap = this.googleMap;
        GoogleMap googleMap2 = null;
        if (googleMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("googleMap");
            googleMap = null;
        }
        googleMap.clear();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        MarkerOptions markerOptionsSnippet = new MarkerOptions().icon(BitmapDescriptorFactory.fromBitmap(ContextExtensionKt.getBitmapFromDrawable(contextRequireContext, dealer.isDealer() ? R.drawable.ic_poi_stores_on : R.drawable.ic_poi_mechanical_on))).position(new LatLng(dealer.getProperties().getLatitude(), dealer.getProperties().getLongitude())).title(dealer.getProperties().getCompanyName()).snippet(dealer.getProperties().getAddress());
        Intrinsics.checkNotNullExpressionValue(markerOptionsSnippet, "snippet(...)");
        GoogleMap googleMap3 = this.googleMap;
        if (googleMap3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("googleMap");
            googleMap3 = null;
        }
        Marker markerAddMarker = googleMap3.addMarker(markerOptionsSnippet);
        if (markerAddMarker != null) {
            markerAddMarker.setTag(dealer);
        }
        CameraUpdate cameraUpdateNewCameraPosition = CameraUpdateFactory.newCameraPosition(CameraPosition.builder().target(markerOptionsSnippet.getPosition()).zoom(12.0f).build());
        Intrinsics.checkNotNullExpressionValue(cameraUpdateNewCameraPosition, "newCameraPosition(...)");
        GoogleMap googleMap4 = this.googleMap;
        if (googleMap4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("googleMap");
        } else {
            googleMap2 = googleMap4;
        }
        googleMap2.moveCamera(cameraUpdateNewCameraPosition);
    }

    private final void navigateToDialDealerScreen(MapDetailViewModel.UiDestination.Dial destination) {
        IntentUtils intentUtils = IntentUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        intentUtils.dialPhoneNumber(contextRequireContext, destination.getDealer().getProperties().getPhone1());
    }

    private final void navigateToGoogleMap(NavigatorLicenseRedirectViewModel.UiDestination.GoogleMap destination) {
        IntentUtils intentUtils = IntentUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        intentUtils.openDirections(contextRequireContext, destination.getDealer().getProperties().getLatitude(), destination.getDealer().getProperties().getLongitude());
    }
}

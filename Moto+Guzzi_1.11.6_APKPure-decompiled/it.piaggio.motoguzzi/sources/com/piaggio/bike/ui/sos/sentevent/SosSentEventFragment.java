package com.piaggio.bike.ui.sos.sentevent;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.location.Address;
import android.location.Geocoder;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.appbar.AppBarLayout;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.GeoCoordinatesUpdate;
import com.here.sdk.core.GeoOrientationUpdate;
import com.here.sdk.core.Point2D;
import com.here.sdk.mapview.MapCameraAnimation;
import com.here.sdk.mapview.MapCameraAnimationFactory;
import com.here.sdk.mapview.MapError;
import com.here.sdk.mapview.MapImageFactory;
import com.here.sdk.mapview.MapMarker;
import com.here.sdk.mapview.MapMeasure;
import com.here.sdk.mapview.MapScene;
import com.here.sdk.mapview.MapScheme;
import com.here.sdk.mapview.MapView;
import com.here.time.Duration;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.databinding.FragmentSosSentEventBinding;
import com.piaggio.bike.ui.commons.DialogSettings;
import com.piaggio.bike.ui.sos.contact.adapter.SosContactAdapter;
import com.piaggio.bike.ui.sos.model.SosConnection;
import com.piaggio.bike.ui.sos.model.SosEvent;
import com.piaggio.bike.utils.extension.ContextExtensionKt;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import it.dtales.aprilia.navigator.places.SearchPlaceAsyncManager;
import it.dtales.aprilia.navigator.places.model.SearchResult;
import java.io.IOException;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import timber.log.Timber;

/* JADX INFO: compiled from: SosSentEventFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\b\u0007\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0017H\u0016J\b\u0010\u001d\u001a\u00020\u0017H\u0016J\b\u0010\u001e\u001a\u00020\u0017H\u0016J\b\u0010\u001f\u001a\u00020\u0017H\u0016J\b\u0010 \u001a\u00020\u0017H\u0002J\u0016\u0010!\u001a\u00020\u00172\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0#H\u0002J\u0010\u0010$\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0016\u0010%\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0013H\u0082@¢\u0006\u0002\u0010&J\u0016\u0010'\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0013H\u0082@¢\u0006\u0002\u0010&J\u001e\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0002J\u0016\u0010.\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0013H\u0082@¢\u0006\u0002\u0010&J\u0010\u0010/\u001a\u00020\u00172\u0006\u00100\u001a\u00020\u0011H\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0002\b\u0003\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u00062"}, d2 = {"Lcom/piaggio/bike/ui/sos/sentevent/SosSentEventFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentSosSentEventBinding;", "<init>", "()V", "viewModel", "Lcom/piaggio/bike/ui/sos/sentevent/SosSentEventViewModel;", "getViewModel", "()Lcom/piaggio/bike/ui/sos/sentevent/SosSentEventViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "sosContactAdapter", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/piaggio/bike/ui/sos/model/SosConnection;", "triggeredPhoneCall", "", "mMarker", "Lcom/here/sdk/mapview/MapMarker;", "sosEvent", "Lcom/piaggio/bike/ui/sos/model/SosEvent;", "getSosEvent", "()Lcom/piaggio/bike/ui/sos/model/SosEvent;", "onFragmentCreated", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "bindView", "bindState", "onResume", "onPause", "showConfirmSafeDialog", "showContacts", "contacts", "", "showSosLocationInfo", "showSosLocationAddress", "(Lcom/piaggio/bike/ui/sos/model/SosEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showSosLocationAddressWhenLicenseExpired", "getAddress", "Lkotlinx/coroutines/flow/Flow;", "", "latitude", "", "longitude", "showMarker", "centerMapCamera", "marker", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class SosSentEventFragment extends Hilt_SosSentEventFragment<FragmentSosSentEventBinding> {
    private static final String ARG_SOS_EVENT = "ARG_SOS_EVENT";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private MapMarker mMarker;
    private ListAdapter<SosConnection, ?> sosContactAdapter;
    private boolean triggeredPhoneCall;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$showMarker$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosSentEventFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment", f = "SosSentEventFragment.kt", i = {0}, l = {283}, m = "showMarker", n = {"sosEvent"}, nl = {285}, s = {"L$0"}, v = 2)
    static final class C05261 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05261(Continuation<? super C05261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SosSentEventFragment.this.showMarker(null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$showSosLocationAddress$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosSentEventFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment", f = "SosSentEventFragment.kt", i = {0}, l = {232}, m = "showSosLocationAddress", n = {"sosEvent"}, nl = {233}, s = {"L$0"}, v = 2)
    static final class C05271 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05271(Continuation<? super C05271> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SosSentEventFragment.this.showSosLocationAddress(null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$showSosLocationAddressWhenLicenseExpired$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosSentEventFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment", f = "SosSentEventFragment.kt", i = {0, 0, 0}, l = {244}, m = "showSosLocationAddressWhenLicenseExpired", n = {"sosEvent", "searchPlaceManager", "geoCoordinates"}, nl = {246}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class C05281 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C05281(Continuation<? super C05281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SosSentEventFragment.this.showSosLocationAddressWhenLicenseExpired(null, this);
        }
    }

    @JvmStatic
    public static final SosSentEventFragment newInstance() {
        return INSTANCE.newInstance();
    }

    @JvmStatic
    public static final SosSentEventFragment newInstance(SosEvent sosEvent) {
        return INSTANCE.newInstance(sosEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentSosSentEventBinding access$getViewBinding(SosSentEventFragment sosSentEventFragment) {
        return (FragmentSosSentEventBinding) sosSentEventFragment.getViewBinding();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: SosSentEventFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentSosSentEventBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentSosSentEventBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentSosSentEventBinding;", 0);
        }

        public final FragmentSosSentEventBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentSosSentEventBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentSosSentEventBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public SosSentEventFragment() {
        super(AnonymousClass1.INSTANCE);
        final SosSentEventFragment sosSentEventFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return sosSentEventFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(sosSentEventFragment, Reflection.getOrCreateKotlinClass(SosSentEventViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$special$$inlined$viewModels$default$5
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
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? sosSentEventFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
    }

    /* JADX INFO: compiled from: SosSentEventFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0007J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/sos/sentevent/SosSentEventFragment$Companion;", "", "<init>", "()V", SosSentEventFragment.ARG_SOS_EVENT, "", "newInstance", "Lcom/piaggio/bike/ui/sos/sentevent/SosSentEventFragment;", "sosEvent", "Lcom/piaggio/bike/ui/sos/model/SosEvent;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final SosSentEventFragment newInstance() {
            return new SosSentEventFragment();
        }

        @JvmStatic
        public final SosSentEventFragment newInstance(SosEvent sosEvent) {
            SosSentEventFragment sosSentEventFragment = new SosSentEventFragment();
            sosSentEventFragment.setArguments(BundleKt.bundleOf(TuplesKt.to(SosSentEventFragment.ARG_SOS_EVENT, sosEvent)));
            return sosSentEventFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SosSentEventViewModel getViewModel() {
        return (SosSentEventViewModel) this.viewModel.getValue();
    }

    private final SosEvent getSosEvent() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return (SosEvent) arguments.getParcelable(ARG_SOS_EVENT);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void onFragmentCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((FragmentSosSentEventBinding) getViewBinding()).mapView.onCreate(savedInstanceState);
        bindView();
        bindState();
        bindIndicatorEvent(getViewModel());
        SosEvent sosEvent = getSosEvent();
        if (sosEvent != null) {
            getViewModel().onArgumentReceived(sosEvent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        SosSentEventFragment sosSentEventFragment = this;
        AppBarLayout root = ((FragmentSosSentEventBinding) getViewBinding()).toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        BaseFragment.spacingWithStatusBar$default(sosSentEventFragment, root, false, 0, 6, null);
        LinearLayout llInformation = ((FragmentSosSentEventBinding) getViewBinding()).llInformation;
        Intrinsics.checkNotNullExpressionValue(llInformation, "llInformation");
        BaseFragment.spacingWithNavigationBar$default(sosSentEventFragment, llInformation, false, 2, null);
        ImageButton imageButton = ((FragmentSosSentEventBinding) getViewBinding()).imbBack;
        Intrinsics.checkNotNull(imageButton);
        ViewExtensionKt.expandClickArea$default(imageButton, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SosSentEventFragment.bindView$lambda$0$0(this.f$0, view);
            }
        });
        RecyclerView recyclerView = ((FragmentSosSentEventBinding) getViewBinding()).rvContacts;
        SosContactAdapter sosContactAdapter = new SosContactAdapter(false, null, 2, 0 == true ? 1 : 0);
        this.sosContactAdapter = sosContactAdapter;
        recyclerView.setAdapter(sosContactAdapter);
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(recyclerView.getContext(), 1);
        Drawable drawable = ContextCompat.getDrawable(recyclerView.getContext(), R.drawable.divider_light_gray_horizontal_1dp);
        if (drawable != null) {
            dividerItemDecoration.setDrawable(drawable);
        }
        recyclerView.addItemDecoration(dividerItemDecoration);
        ((FragmentSosSentEventBinding) getViewBinding()).btnSafe.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.showConfirmSafeDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$0$0(SosSentEventFragment sosSentEventFragment, View view) {
        sosSentEventFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindState() {
        final StateFlow<SosSentEventViewModel.UiState> uiState = getViewModel().getUiState();
        SosSentEventFragment sosSentEventFragment = this;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<List<? extends SosConnection>>() { // from class: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$mapNotNull$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super List<? extends SosConnection>> flowCollector, Continuation continuation) {
                Object objCollect = uiState.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$mapNotNull$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$mapNotNull$1$2", f = "SosSentEventFragment.kt", i = {0, 0, 0, 0, 0, 0}, l = {52}, m = "emit", n = {"value", "$completion", "value", "$this$mapNotNull_u24lambda_u246", "transformed", "$i$a$-unsafeTransform-FlowKt__TransformKt$mapNotNull$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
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
                        List<SosConnection> contacts = ((SosSentEventViewModel.UiState) obj).getContacts();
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
        }), new AnonymousClass2(this)), LifecycleOwnerKt.getLifecycleScope(sosSentEventFragment));
        final StateFlow<SosSentEventViewModel.UiState> uiState2 = getViewModel().getUiState();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<SosEvent>() { // from class: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$mapNotNull$2
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super SosEvent> flowCollector, Continuation continuation) {
                Object objCollect = uiState2.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$mapNotNull$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$mapNotNull$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$mapNotNull$2$2", f = "SosSentEventFragment.kt", i = {0, 0, 0, 0, 0, 0}, l = {52}, m = "emit", n = {"value", "$completion", "value", "$this$mapNotNull_u24lambda_u246", "transformed", "$i$a$-unsafeTransform-FlowKt__TransformKt$mapNotNull$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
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
                        SosEvent sosEvent = ((SosSentEventViewModel.UiState) obj).getSosEvent();
                        if (sosEvent != null) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(sosEvent);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(sosEvent, anonymousClass1) == coroutine_suspended) {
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
        }), new AnonymousClass4(null)), LifecycleOwnerKt.getLifecycleScope(sosSentEventFragment));
        final StateFlow<SosSentEventViewModel.UiState> uiState3 = getViewModel().getUiState();
        final Flow<SosSentEventViewModel.UiState> flow = new Flow<SosSentEventViewModel.UiState>() { // from class: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$filter$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super SosSentEventViewModel.UiState> flowCollector, Continuation continuation) {
                Object objCollect = uiState3.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$filter$1$2", f = "SosSentEventFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        SosSentEventViewModel.UiState uiState = (SosSentEventViewModel.UiState) obj;
                        if (uiState.getSosEvent() != null && uiState.getNavigatorLicense() != null && !uiState.getNavigatorLicense().isNotFound() && !uiState.getNavigatorLicense().isExpired()) {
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
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<SosEvent>() { // from class: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super SosEvent> flowCollector, Continuation continuation) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$map$1$2", f = "SosSentEventFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        SosEvent sosEvent = ((SosSentEventViewModel.UiState) obj).getSosEvent();
                        Intrinsics.checkNotNull(sosEvent);
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(sosEvent, anonymousClass1) == coroutine_suspended) {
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
        }), new AnonymousClass7(this)), LifecycleOwnerKt.getLifecycleScope(sosSentEventFragment));
        final StateFlow<SosSentEventViewModel.UiState> uiState4 = getViewModel().getUiState();
        final Flow<SosSentEventViewModel.UiState> flow2 = new Flow<SosSentEventViewModel.UiState>() { // from class: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$filter$2
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super SosSentEventViewModel.UiState> flowCollector, Continuation continuation) {
                Object objCollect = uiState4.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$filter$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$filter$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$filter$2$2", f = "SosSentEventFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        SosSentEventViewModel.UiState uiState = (SosSentEventViewModel.UiState) obj;
                        if (uiState.getSosEvent() != null && (uiState.getNavigatorLicense() == null || uiState.getNavigatorLicense().isNotFound() || uiState.getNavigatorLicense().isExpired())) {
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
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<SosEvent>() { // from class: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$map$2
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super SosEvent> flowCollector, Continuation continuation) {
                Object objCollect = flow2.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$map$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$map$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$map$2$2", f = "SosSentEventFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        SosEvent sosEvent = ((SosSentEventViewModel.UiState) obj).getSosEvent();
                        Intrinsics.checkNotNull(sosEvent);
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(sosEvent, anonymousClass1) == coroutine_suspended) {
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
        }), new AnonymousClass10(this)), LifecycleOwnerKt.getLifecycleScope(sosSentEventFragment));
        final StateFlow<SosSentEventViewModel.UiState> uiState5 = getViewModel().getUiState();
        final Flow<SosSentEventViewModel.UiState> flow3 = new Flow<SosSentEventViewModel.UiState>() { // from class: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$filter$3
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super SosSentEventViewModel.UiState> flowCollector, Continuation continuation) {
                Object objCollect = uiState5.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$filter$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$filter$3$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$filter$3$2", f = "SosSentEventFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        SosSentEventViewModel.UiState uiState = (SosSentEventViewModel.UiState) obj;
                        if (uiState.getSosEvent() != null && uiState.isMapReady()) {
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
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<SosEvent>() { // from class: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$map$3
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super SosEvent> flowCollector, Continuation continuation) {
                Object objCollect = flow3.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$map$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$map$3$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$map$3$2", f = "SosSentEventFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        SosEvent sosEvent = ((SosSentEventViewModel.UiState) obj).getSosEvent();
                        Intrinsics.checkNotNull(sosEvent);
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(sosEvent, anonymousClass1) == coroutine_suspended) {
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
        }), new AnonymousClass13(this)), LifecycleOwnerKt.getLifecycleScope(sosSentEventFragment));
        final SharedFlow<SosSentEventViewModel.UiDestination> uiDestination = getViewModel().getUiDestination();
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$filterIsInstance$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = uiDestination.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$$inlined$filterIsInstance$1$2", f = "SosSentEventFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof SosSentEventViewModel.UiDestination.Back) {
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
        }, new AnonymousClass14(null)), LifecycleOwnerKt.getLifecycleScope(sosSentEventFragment));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$2, reason: invalid class name */
    /* JADX INFO: compiled from: SosSentEventFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function2<List<? extends SosConnection>, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass2(Object obj) {
            super(2, obj, SosSentEventFragment.class, "showContacts", "showContacts(Ljava/util/List;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(List<? extends SosConnection> list, Continuation<? super Unit> continuation) {
            return invoke2((List<SosConnection>) list, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(List<SosConnection> list, Continuation<? super Unit> continuation) {
            return SosSentEventFragment.bindState$showContacts((SosSentEventFragment) this.receiver, list, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$showContacts(SosSentEventFragment sosSentEventFragment, List list, Continuation continuation) {
        sosSentEventFragment.showContacts(list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$4, reason: invalid class name */
    /* JADX INFO: compiled from: SosSentEventFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/piaggio/bike/ui/sos/model/SosEvent;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$4", f = "SosSentEventFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<SosEvent, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = SosSentEventFragment.this.new AnonymousClass4(continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SosEvent sosEvent, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(sosEvent, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SosEvent sosEvent = (SosEvent) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (sosEvent.hasValidLocation()) {
                SosSentEventFragment.this.showWaitDialog();
                SosSentEventFragment.access$getViewBinding(SosSentEventFragment.this).mapView.getMapScene().loadScene(MapScheme.NORMAL_DAY, new MapScene.LoadSceneCallback() { // from class: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$4$$ExternalSyntheticLambda0
                    @Override // com.here.sdk.mapview.MapScene.LoadSceneCallback
                    public final void onLoadScene(MapError mapError) {
                        SosSentEventFragment.AnonymousClass4.invokeSuspend$lambda$0(mapError);
                    }
                });
                MapView mapView = SosSentEventFragment.access$getViewBinding(SosSentEventFragment.this).mapView;
                final SosSentEventFragment sosSentEventFragment = SosSentEventFragment.this;
                mapView.setOnReadyListener(new MapView.OnReadyListener() { // from class: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$4$$ExternalSyntheticLambda1
                    @Override // com.here.sdk.mapview.MapView.OnReadyListener
                    public final void onMapViewReady() {
                        SosSentEventFragment.AnonymousClass4.invokeSuspend$lambda$1(sosSentEventFragment);
                    }
                });
            } else {
                SosSentEventFragment.access$getViewBinding(SosSentEventFragment.this).mapView.setVisibility(8);
                SosSentEventFragment.access$getViewBinding(SosSentEventFragment.this).llNoLocation.setVisibility(0);
            }
            SosSentEventFragment.this.showSosLocationInfo(sosEvent);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(MapError mapError) {
            Timber.INSTANCE.d("Loading map failed: mapError: " + (mapError != null ? mapError.name() : null), new Object[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(SosSentEventFragment sosSentEventFragment) {
            sosSentEventFragment.getViewModel().action(SosSentEventViewModel.UiAction.OnMapReady.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$7, reason: invalid class name */
    /* JADX INFO: compiled from: SosSentEventFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements Function2<SosEvent, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass7(Object obj) {
            super(2, obj, SosSentEventFragment.class, "showSosLocationAddress", "showSosLocationAddress(Lcom/piaggio/bike/ui/sos/model/SosEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SosEvent sosEvent, Continuation<? super Unit> continuation) {
            return ((SosSentEventFragment) this.receiver).showSosLocationAddress(sosEvent, continuation);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$10, reason: invalid class name */
    /* JADX INFO: compiled from: SosSentEventFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass10 extends FunctionReferenceImpl implements Function2<SosEvent, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass10(Object obj) {
            super(2, obj, SosSentEventFragment.class, "showSosLocationAddressWhenLicenseExpired", "showSosLocationAddressWhenLicenseExpired(Lcom/piaggio/bike/ui/sos/model/SosEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SosEvent sosEvent, Continuation<? super Unit> continuation) {
            return ((SosSentEventFragment) this.receiver).showSosLocationAddressWhenLicenseExpired(sosEvent, continuation);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$13, reason: invalid class name */
    /* JADX INFO: compiled from: SosSentEventFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass13 extends FunctionReferenceImpl implements Function2<SosEvent, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass13(Object obj) {
            super(2, obj, SosSentEventFragment.class, "showMarker", "showMarker(Lcom/piaggio/bike/ui/sos/model/SosEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SosEvent sosEvent, Continuation<? super Unit> continuation) {
            return ((SosSentEventFragment) this.receiver).showMarker(sosEvent, continuation);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$14, reason: invalid class name */
    /* JADX INFO: compiled from: SosSentEventFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/piaggio/bike/ui/sos/sentevent/SosSentEventViewModel$UiDestination$Back;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$bindState$14", f = "SosSentEventFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass14 extends SuspendLambda implements Function2<SosSentEventViewModel.UiDestination.Back, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass14(Continuation<? super AnonymousClass14> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SosSentEventFragment.this.new AnonymousClass14(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SosSentEventViewModel.UiDestination.Back back, Continuation<? super Unit> continuation) {
            return ((AnonymousClass14) create(back, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SosSentEventFragment.this.requireActivity().getOnBackPressedDispatcher().onBackPressed();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ((FragmentSosSentEventBinding) getViewBinding()).mapView.onResume();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ((FragmentSosSentEventBinding) getViewBinding()).mapView.onPause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showConfirmSafeDialog() {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.INFO);
        String string = getString(R.string.sos_confirm_safe_dialog_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.sos_confirm_safe_dialog_message);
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
        dialogSettings.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SosSentEventFragment.showConfirmSafeDialog$lambda$0$0(this.f$0);
            }
        });
        showCustomDialog(dialogSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showConfirmSafeDialog$lambda$0$0(SosSentEventFragment sosSentEventFragment) {
        sosSentEventFragment.getViewModel().action(SosSentEventViewModel.UiAction.MarkSosSafe.INSTANCE);
        return Unit.INSTANCE;
    }

    private final void showContacts(List<SosConnection> contacts) {
        ListAdapter<SosConnection, ?> listAdapter = this.sosContactAdapter;
        if (listAdapter != null) {
            listAdapter.submitList(contacts);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void showSosLocationInfo(SosEvent sosEvent) {
        String str;
        boolean z = (sosEvent.getLatitude() == 0.0d || sosEvent.getLongitude() == 0.0d) ? false : true;
        TextView textView = ((FragmentSosSentEventBinding) getViewBinding()).tvLatLong;
        if (z) {
            str = sosEvent.getLatitude() + " ° N, " + sosEvent.getLongitude() + " ° W";
        }
        textView.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object showSosLocationAddress(SosEvent sosEvent, Continuation<? super Unit> continuation) {
        C05271 c05271;
        if (continuation instanceof C05271) {
            c05271 = (C05271) continuation;
            if ((c05271.label & Integer.MIN_VALUE) != 0) {
                c05271.label -= Integer.MIN_VALUE;
            } else {
                c05271 = new C05271(continuation);
            }
        } else {
            c05271 = new C05271(continuation);
        }
        Object objFirst = c05271.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05271.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objFirst);
            Flow<String> address = getAddress(sosEvent.getLatitude(), sosEvent.getLongitude());
            c05271.L$0 = SpillingKt.nullOutSpilledVariable(sosEvent);
            c05271.label = 1;
            objFirst = FlowKt.first(address, c05271);
            if (objFirst == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objFirst);
        }
        String str = (String) objFirst;
        if (TextUtils.isEmpty(str)) {
            TextView tvAddress = ((FragmentSosSentEventBinding) getViewBinding()).tvAddress;
            Intrinsics.checkNotNullExpressionValue(tvAddress, "tvAddress");
            ViewExtensionKt.hide(tvAddress);
        } else {
            TextView tvAddress2 = ((FragmentSosSentEventBinding) getViewBinding()).tvAddress;
            Intrinsics.checkNotNullExpressionValue(tvAddress2, "tvAddress");
            ViewExtensionKt.show(tvAddress2);
            ((FragmentSosSentEventBinding) getViewBinding()).tvAddress.setText(str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object showSosLocationAddressWhenLicenseExpired(SosEvent sosEvent, Continuation<? super Unit> continuation) {
        C05281 c05281;
        if (continuation instanceof C05281) {
            c05281 = (C05281) continuation;
            if ((c05281.label & Integer.MIN_VALUE) != 0) {
                c05281.label -= Integer.MIN_VALUE;
            } else {
                c05281 = new C05281(continuation);
            }
        } else {
            c05281 = new C05281(continuation);
        }
        Object objFirst = c05281.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05281.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objFirst);
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            SearchPlaceAsyncManager searchPlaceAsyncManager = new SearchPlaceAsyncManager(contextRequireContext);
            GeoCoordinates geoCoordinates = new GeoCoordinates(sosEvent.getLatitude(), sosEvent.getLongitude());
            Flow<List<SearchResult>> flowSearchDestination = searchPlaceAsyncManager.searchDestination(geoCoordinates);
            c05281.L$0 = SpillingKt.nullOutSpilledVariable(sosEvent);
            c05281.L$1 = SpillingKt.nullOutSpilledVariable(searchPlaceAsyncManager);
            c05281.L$2 = SpillingKt.nullOutSpilledVariable(geoCoordinates);
            c05281.label = 1;
            objFirst = FlowKt.first(flowSearchDestination, c05281);
            if (objFirst == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objFirst);
        }
        SearchResult searchResult = (SearchResult) CollectionsKt.first((List) objFirst);
        if (searchResult.getAddress().length() > 0) {
            TextView tvAddress = ((FragmentSosSentEventBinding) getViewBinding()).tvAddress;
            Intrinsics.checkNotNullExpressionValue(tvAddress, "tvAddress");
            ViewExtensionKt.show(tvAddress);
            ((FragmentSosSentEventBinding) getViewBinding()).tvAddress.setText(searchResult.getAddress());
        } else {
            TextView tvAddress2 = ((FragmentSosSentEventBinding) getViewBinding()).tvAddress;
            Intrinsics.checkNotNullExpressionValue(tvAddress2, "tvAddress");
            ViewExtensionKt.hide(tvAddress2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$getAddress$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosSentEventFragment.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$getAddress$1", f = "SosSentEventFragment.kt", i = {0, 0}, l = {279}, m = "invokeSuspend", n = {"$this$callbackFlow", "geocoder"}, nl = {280}, s = {"L$0", "L$1"}, v = 2)
    static final class C05251 extends SuspendLambda implements Function2<ProducerScope<? super String>, Continuation<? super Unit>, Object> {
        final /* synthetic */ double $latitude;
        final /* synthetic */ double $longitude;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05251(double d, double d2, Continuation<? super C05251> continuation) {
            super(2, continuation);
            this.$latitude = d;
            this.$longitude = d2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C05251 c05251 = SosSentEventFragment.this.new C05251(this.$latitude, this.$longitude, continuation);
            c05251.L$0 = obj;
            return c05251;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super String> producerScope, Continuation<? super Unit> continuation) {
            return ((C05251) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            Geocoder geocoder;
            ProducerScope producerScope;
            Object obj2;
            Address address;
            String addressLine;
            final ProducerScope producerScope2 = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Geocoder geocoder2 = new Geocoder(SosSentEventFragment.this.requireContext());
                if (Build.VERSION.SDK_INT >= 33) {
                    final double d = this.$latitude;
                    final double d2 = this.$longitude;
                    geocoder2.getFromLocation(this.$latitude, this.$longitude, 1, new Geocoder.GeocodeListener() { // from class: com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment$getAddress$1$$ExternalSyntheticLambda0
                        @Override // android.location.Geocoder.GeocodeListener
                        public final void onGeocode(List list) {
                            SosSentEventFragment.C05251.invokeSuspend$lambda$0(producerScope2, d, d2, list);
                        }
                    });
                    geocoder = geocoder2;
                    producerScope = producerScope2;
                } else {
                    geocoder = geocoder2;
                    producerScope = producerScope2;
                    List<Address> fromLocation = geocoder.getFromLocation(this.$latitude, this.$longitude, 1);
                    if (fromLocation != null && (address = (Address) CollectionsKt.first((List) fromLocation)) != null && (addressLine = address.getAddressLine(0)) != null) {
                        double d3 = this.$latitude;
                        double d4 = this.$longitude;
                        String str = addressLine;
                        if (str.length() > 0 && !StringsKt.isBlank(str)) {
                            obj2 = producerScope.mo2891trySendJP2dKIU(addressLine);
                        } else {
                            obj2 = producerScope.mo2891trySendJP2dKIU(d3 + " - " + d4);
                        }
                    } else {
                        obj2 = producerScope.mo2891trySendJP2dKIU(this.$latitude + " - " + this.$longitude);
                    }
                    ChannelResult.m2906boximpl(obj2);
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(geocoder);
                this.label = 1;
                if (ProduceKt.awaitClose$default(producerScope, null, this, 1, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(ProducerScope producerScope, double d, double d2, List list) {
            Intrinsics.checkNotNull(list);
            String addressLine = ((Address) CollectionsKt.first(list)).getAddressLine(0);
            Intrinsics.checkNotNull(addressLine);
            String str = addressLine;
            if (str.length() > 0 && !StringsKt.isBlank(str)) {
                producerScope.mo2891trySendJP2dKIU(addressLine);
                return;
            }
            producerScope.mo2891trySendJP2dKIU(d + " - " + d2);
        }
    }

    private final Flow<String> getAddress(double latitude, double longitude) {
        return FlowKt.callbackFlow(new C05251(latitude, longitude, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object showMarker(SosEvent sosEvent, Continuation<? super Unit> continuation) {
        C05261 c05261;
        if (continuation instanceof C05261) {
            c05261 = (C05261) continuation;
            if ((c05261.label & Integer.MIN_VALUE) != 0) {
                c05261.label -= Integer.MIN_VALUE;
            } else {
                c05261 = new C05261(continuation);
            }
        } else {
            c05261 = new C05261(continuation);
        }
        Object objLoadMarkerBitmap = c05261.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05261.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objLoadMarkerBitmap);
            Context context = getContext();
            if (context != null) {
                c05261.L$0 = sosEvent;
                c05261.label = 1;
                objLoadMarkerBitmap = ContextExtensionKt.loadMarkerBitmap(context, c05261);
                if (objLoadMarkerBitmap == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        sosEvent = (SosEvent) c05261.L$0;
        ResultKt.throwOnFailure(objLoadMarkerBitmap);
        Bitmap bitmap = (Bitmap) objLoadMarkerBitmap;
        if (bitmap != null) {
            MapMarker mapMarker = new MapMarker(new GeoCoordinates(sosEvent.getLatitude(), sosEvent.getLongitude()), MapImageFactory.fromBitmap(bitmap));
            this.mMarker = mapMarker;
            ((FragmentSosSentEventBinding) getViewBinding()).mapView.getMapScene().addMapMarker(mapMarker);
            centerMapCamera(mapMarker);
            BaseFragment.dismissWaitDialog$default(this, 0L, 1, null);
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void centerMapCamera(MapMarker marker) {
        double d = 2;
        ((FragmentSosSentEventBinding) getViewBinding()).mapView.getCamera().setPrincipalPoint(new Point2D(((double) ((FragmentSosSentEventBinding) getViewBinding()).mapView.getWidth()) / d, ((double) ((FragmentSosSentEventBinding) getViewBinding()).mapView.getHeight()) / d));
        MapMeasure mapMeasure = new MapMeasure(MapMeasure.Kind.DISTANCE_IN_METERS, 10000.0d);
        GeoCoordinatesUpdate geoCoordinatesUpdate = new GeoCoordinatesUpdate(marker.getCoordinates());
        Double dValueOf = Double.valueOf(0.0d);
        MapCameraAnimation mapCameraAnimationFlyTo = MapCameraAnimationFactory.flyTo(geoCoordinatesUpdate, new GeoOrientationUpdate(dValueOf, dValueOf), mapMeasure, 10000.0d, Duration.ofMillis(3000L));
        Intrinsics.checkNotNullExpressionValue(mapCameraAnimationFlyTo, "flyTo(...)");
        ((FragmentSosSentEventBinding) getViewBinding()).mapView.getCamera().startAnimation(mapCameraAnimationFlyTo);
    }
}

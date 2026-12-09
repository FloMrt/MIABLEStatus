package com.piaggio.bike.ui.sos.receivedevent;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.appdoit.utils.intent.IntentUtils;
import com.appdoit.utils.string.StringExtensionsKt;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.button.MaterialButton;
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
import com.piaggio.bike.data.model.NavigatorLicense;
import com.piaggio.bike.data.sos.model.SosNotificationType;
import com.piaggio.bike.databinding.FragmentSosReceivedEventBinding;
import com.piaggio.bike.ui.commons.DialogSettings;
import com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel;
import com.piaggio.bike.ui.sos.model.SosConnection;
import com.piaggio.bike.ui.sos.model.SosEvent;
import com.piaggio.bike.utils.extension.ContextExtensionKt;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import it.dtales.aprilia.navigator.places.SearchPlaceAsyncManager;
import it.dtales.aprilia.navigator.places.model.SearchResult;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import timber.log.Timber;

/* JADX INFO: compiled from: SosReceivedEventFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 <2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010!\u001a\u00020\u001cH\u0016J\b\u0010\"\u001a\u00020\u001cH\u0016J\b\u0010#\u001a\u00020\u001cH\u0016J\b\u0010$\u001a\u00020\u001cH\u0016J\b\u0010%\u001a\u00020\u001cH\u0002J\b\u0010&\u001a\u00020\u001cH\u0003J\u0016\u0010'\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u0014H\u0082@¢\u0006\u0002\u0010(J\b\u0010)\u001a\u00020\u001cH\u0002J\b\u0010*\u001a\u00020\u001cH\u0002J\u0016\u0010+\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u0014H\u0082@¢\u0006\u0002\u0010(J\u0010\u0010,\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010-\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020/H\u0002J\u0010\u00100\u001a\u00020\u001c2\u0006\u00101\u001a\u000202H\u0002J\u0010\u00103\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0016\u00104\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u0014H\u0082@¢\u0006\u0002\u0010(J\u0016\u00105\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u0014H\u0082@¢\u0006\u0002\u0010(J\b\u00106\u001a\u00020\u001cH\u0002J\u0010\u00107\u001a\u00020\u001c2\u0006\u00108\u001a\u00020\fH\u0002J\u0010\u00109\u001a\u00020\u001c2\u0006\u0010:\u001a\u00020;H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006="}, d2 = {"Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventFragment;", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectFragment;", "Lcom/piaggio/bike/databinding/FragmentSosReceivedEventBinding;", "<init>", "()V", "mMapFragment", "Lcom/google/android/gms/maps/SupportMapFragment;", "mGoogleMap", "Lcom/google/android/gms/maps/GoogleMap;", "defaultPosition", "Lcom/google/android/gms/maps/model/LatLng;", "mMarker", "Lcom/here/sdk/mapview/MapMarker;", "viewModel", "Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventViewModel;", "getViewModel", "()Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "sosEvent", "Lcom/piaggio/bike/ui/sos/model/SosEvent;", "getSosEvent", "()Lcom/piaggio/bike/ui/sos/model/SosEvent;", "sosNotificationType", "", "getSosNotificationType", "()Ljava/lang/String;", "onFragmentCreated", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "bindView", "bindState", "onResume", "onPause", "initGoogleMap", "getPosition", "showGoogleMapSOSMarker", "(Lcom/piaggio/bike/ui/sos/model/SosEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initHereMap", "handleSafeEventView", "showMarker", "showCallSenderButton", "showConnectionInfo", "connection", "Lcom/piaggio/bike/ui/sos/model/SosConnection;", "showEventTime", "detectionTime", "Ljava/util/Date;", "showSosLocationInfo", "showSosLocationAddress", "showSosLocationAddressGoogle", "showConfirmIgnoreEmergencyEventDialog", "centerMapCamera", "marker", "navigateToGoogleMap", "destination", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination$SosGoogleMap;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class SosReceivedEventFragment extends Hilt_SosReceivedEventFragment<FragmentSosReceivedEventBinding> {
    private static final String ARG_SOS_EVENT = "ARG_SOS_EVENT";
    private static final String ARG_SOS_NOTIFICATION_TYPE = "ARG_SOS_NOTIFICATION_TYPE";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final LatLng defaultPosition;
    private GoogleMap mGoogleMap;
    private SupportMapFragment mMapFragment;
    private MapMarker mMarker;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$showMarker$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosReceivedEventFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment", f = "SosReceivedEventFragment.kt", i = {0}, l = {369}, m = "showMarker", n = {"sosEvent"}, nl = {371}, s = {"L$0"}, v = 2)
    static final class C05231 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05231(Continuation<? super C05231> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SosReceivedEventFragment.this.showMarker(null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$showSosLocationAddress$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosReceivedEventFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment", f = "SosReceivedEventFragment.kt", i = {0, 0, 0}, l = {FacebookRequestErrorClassification.ESC_APP_NOT_INSTALLED}, m = "showSosLocationAddress", n = {"sosEvent", "searchPlaceManager", "geoCoordinates"}, nl = {459}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class C05241 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C05241(Continuation<? super C05241> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SosReceivedEventFragment.this.showSosLocationAddress(null, this);
        }
    }

    @JvmStatic
    public static final SosReceivedEventFragment newInstance(SosEvent sosEvent) {
        return INSTANCE.newInstance(sosEvent);
    }

    @JvmStatic
    public static final SosReceivedEventFragment newInstance(SosEvent sosEvent, String str) {
        return INSTANCE.newInstance(sosEvent, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentSosReceivedEventBinding access$getViewBinding(SosReceivedEventFragment sosReceivedEventFragment) {
        return (FragmentSosReceivedEventBinding) sosReceivedEventFragment.getViewBinding();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: SosReceivedEventFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentSosReceivedEventBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentSosReceivedEventBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentSosReceivedEventBinding;", 0);
        }

        public final FragmentSosReceivedEventBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentSosReceivedEventBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentSosReceivedEventBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public SosReceivedEventFragment() {
        super(AnonymousClass1.INSTANCE);
        this.defaultPosition = new LatLng(41.893056d, 12.482778d);
        final SosReceivedEventFragment sosReceivedEventFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return sosReceivedEventFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(sosReceivedEventFragment, Reflection.getOrCreateKotlinClass(SosReceivedEventViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$special$$inlined$viewModels$default$5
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
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? sosReceivedEventFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
    }

    /* JADX INFO: compiled from: SosReceivedEventFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J\u001c\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventFragment$Companion;", "", "<init>", "()V", SosReceivedEventFragment.ARG_SOS_EVENT, "", SosReceivedEventFragment.ARG_SOS_NOTIFICATION_TYPE, "newInstance", "Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventFragment;", "sosEvent", "Lcom/piaggio/bike/ui/sos/model/SosEvent;", "sosNotificationType", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final SosReceivedEventFragment newInstance(SosEvent sosEvent) {
            SosReceivedEventFragment sosReceivedEventFragment = new SosReceivedEventFragment();
            sosReceivedEventFragment.setArguments(BundleKt.bundleOf(TuplesKt.to(SosReceivedEventFragment.ARG_SOS_EVENT, sosEvent)));
            return sosReceivedEventFragment;
        }

        @JvmStatic
        public final SosReceivedEventFragment newInstance(SosEvent sosEvent, String sosNotificationType) {
            SosReceivedEventFragment sosReceivedEventFragment = new SosReceivedEventFragment();
            sosReceivedEventFragment.setArguments(BundleKt.bundleOf(TuplesKt.to(SosReceivedEventFragment.ARG_SOS_EVENT, sosEvent), TuplesKt.to(SosReceivedEventFragment.ARG_SOS_NOTIFICATION_TYPE, sosNotificationType)));
            return sosReceivedEventFragment;
        }
    }

    private final SosReceivedEventViewModel getViewModel() {
        return (SosReceivedEventViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SosEvent getSosEvent() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return (SosEvent) arguments.getParcelable(ARG_SOS_EVENT);
        }
        return null;
    }

    private final String getSosNotificationType() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString(ARG_SOS_NOTIFICATION_TYPE);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment, com.piaggio.bike.base.BaseViewBindingFragment
    public void onFragmentCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((FragmentSosReceivedEventBinding) getViewBinding()).mapView.onCreate(savedInstanceState);
        handleSafeEventView();
        bindView();
        bindState();
        bindIndicatorEvent(getViewModel());
        getViewModel().onArgumentReceived(getSosEvent(), getSosNotificationType());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment, com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        SosReceivedEventFragment sosReceivedEventFragment = this;
        AppBarLayout root = ((FragmentSosReceivedEventBinding) getViewBinding()).toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        BaseFragment.spacingWithStatusBar$default(sosReceivedEventFragment, root, false, 0, 6, null);
        LinearLayout layoutOverview = ((FragmentSosReceivedEventBinding) getViewBinding()).layoutOverview;
        Intrinsics.checkNotNullExpressionValue(layoutOverview, "layoutOverview");
        BaseFragment.spacingWithNavigationBar$default(sosReceivedEventFragment, layoutOverview, false, 2, null);
        showWaitDialog();
        ImageButton imageButton = ((FragmentSosReceivedEventBinding) getViewBinding()).imbBack;
        Intrinsics.checkNotNull(imageButton);
        ViewExtensionKt.expandClickArea$default(imageButton, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SosReceivedEventFragment.bindView$lambda$0$0(this.f$0, view);
            }
        });
        ImageButton imageButton2 = ((FragmentSosReceivedEventBinding) getViewBinding()).imbClose;
        Intrinsics.checkNotNull(imageButton2);
        ViewExtensionKt.expandClickArea$default(imageButton2, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        imageButton2.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.showConfirmIgnoreEmergencyEventDialog();
            }
        });
        ((FragmentSosReceivedEventBinding) getViewBinding()).btnOpenNavigator.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SosReceivedEventFragment.bindView$lambda$2(this.f$0, view);
            }
        });
        ((FragmentSosReceivedEventBinding) getViewBinding()).tvCallSender.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SosReceivedEventFragment.bindView$lambda$3(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$0$0(SosReceivedEventFragment sosReceivedEventFragment, View view) {
        sosReceivedEventFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$2(SosReceivedEventFragment sosReceivedEventFragment, View view) {
        SosEvent sosEvent = sosReceivedEventFragment.getSosEvent();
        if (sosEvent == null || !sosEvent.isValidSosEvent()) {
            return;
        }
        String string = sosReceivedEventFragment.requireContext().getString(R.string.brand);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        sosReceivedEventFragment.getNavigatorLicenseRedirectViewModel().action(new NavigatorLicenseRedirectViewModel.UiAction.SosClickDirection(string));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$3(SosReceivedEventFragment sosReceivedEventFragment, View view) {
        String senderPhone;
        SosEvent sosEvent = sosReceivedEventFragment.getSosEvent();
        if (sosEvent == null || (senderPhone = sosEvent.getSenderPhone()) == null) {
            return;
        }
        IntentUtils intentUtils = IntentUtils.INSTANCE;
        Context contextRequireContext = sosReceivedEventFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        intentUtils.dialPhoneNumber(contextRequireContext, senderPhone);
    }

    @Override // com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment, com.piaggio.bike.base.BaseViewBindingFragment
    public void bindState() {
        super.bindState();
        final SharedFlow<NavigatorLicenseRedirectViewModel.UiDestination> uiDestination = getNavigatorLicenseRedirectViewModel().getUiDestination();
        SosReceivedEventFragment sosReceivedEventFragment = this;
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$filterIsInstance$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = uiDestination.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$filterIsInstance$1$2", f = "SosReceivedEventFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof NavigatorLicenseRedirectViewModel.UiDestination.SosGoogleMap) {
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
        }, new C05211(this)), LifecycleOwnerKt.getLifecycleScope(sosReceivedEventFragment));
        FlowKt.launchIn(FlowKt.onEach(getNavigatorLicenseRedirectViewModel().getUiState(), new AnonymousClass2(null)), LifecycleOwnerKt.getLifecycleScope(sosReceivedEventFragment));
        final StateFlow<SosReceivedEventViewModel.UiState> uiState = getViewModel().getUiState();
        final Flow<SosReceivedEventViewModel.UiState> flow = new Flow<SosReceivedEventViewModel.UiState>() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$filter$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super SosReceivedEventViewModel.UiState> flowCollector, Continuation continuation) {
                Object objCollect = uiState.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$filter$1$2", f = "SosReceivedEventFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        SosReceivedEventViewModel.UiState uiState = (SosReceivedEventViewModel.UiState) obj;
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
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<SosEvent>() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super SosEvent> flowCollector, Continuation continuation) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$map$1$2", f = "SosReceivedEventFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        SosEvent sosEvent = ((SosReceivedEventViewModel.UiState) obj).getSosEvent();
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
        }), new AnonymousClass5(null)), LifecycleOwnerKt.getLifecycleScope(sosReceivedEventFragment));
        final StateFlow<SosReceivedEventViewModel.UiState> uiState2 = getViewModel().getUiState();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<SosEvent>() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$mapNotNull$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super SosEvent> flowCollector, Continuation continuation) {
                Object objCollect = uiState2.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$mapNotNull$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$mapNotNull$1$2", f = "SosReceivedEventFragment.kt", i = {0, 0, 0, 0, 0, 0}, l = {52}, m = "emit", n = {"value", "$completion", "value", "$this$mapNotNull_u24lambda_u246", "transformed", "$i$a$-unsafeTransform-FlowKt__TransformKt$mapNotNull$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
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
                        SosEvent sosEvent = ((SosReceivedEventViewModel.UiState) obj).getSosEvent();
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
        }), new AnonymousClass7(this)), LifecycleOwnerKt.getLifecycleScope(sosReceivedEventFragment));
        final StateFlow<SosReceivedEventViewModel.UiState> uiState3 = getViewModel().getUiState();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<SosConnection>() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$mapNotNull$2
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super SosConnection> flowCollector, Continuation continuation) {
                Object objCollect = uiState3.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$mapNotNull$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$mapNotNull$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$mapNotNull$2$2", f = "SosReceivedEventFragment.kt", i = {0, 0, 0, 0, 0, 0}, l = {52}, m = "emit", n = {"value", "$completion", "value", "$this$mapNotNull_u24lambda_u246", "transformed", "$i$a$-unsafeTransform-FlowKt__TransformKt$mapNotNull$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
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
                        SosConnection connection = ((SosReceivedEventViewModel.UiState) obj).getConnection();
                        if (connection != null) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(connection);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(connection, anonymousClass1) == coroutine_suspended) {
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
        }), new AnonymousClass9(this)), LifecycleOwnerKt.getLifecycleScope(sosReceivedEventFragment));
        final StateFlow<SosReceivedEventViewModel.UiState> uiState4 = getViewModel().getUiState();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<Date>() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$mapNotNull$3
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Date> flowCollector, Continuation continuation) {
                Object objCollect = uiState4.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$mapNotNull$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$mapNotNull$3$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$mapNotNull$3$2", f = "SosReceivedEventFragment.kt", i = {0, 0, 0, 0, 0, 0}, l = {52}, m = "emit", n = {"value", "$completion", "value", "$this$mapNotNull_u24lambda_u246", "transformed", "$i$a$-unsafeTransform-FlowKt__TransformKt$mapNotNull$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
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
                        SosEvent sosEvent = ((SosReceivedEventViewModel.UiState) obj).getSosEvent();
                        Date createdAt = sosEvent != null ? sosEvent.getCreatedAt() : null;
                        if (createdAt != null) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(createdAt);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(createdAt, anonymousClass1) == coroutine_suspended) {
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
        }), new AnonymousClass11(this)), LifecycleOwnerKt.getLifecycleScope(sosReceivedEventFragment));
        final StateFlow<SosReceivedEventViewModel.UiState> uiState5 = getViewModel().getUiState();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<SosEvent>() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$mapNotNull$4
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super SosEvent> flowCollector, Continuation continuation) {
                Object objCollect = uiState5.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$mapNotNull$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$mapNotNull$4$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$mapNotNull$4$2", f = "SosReceivedEventFragment.kt", i = {0, 0, 0, 0, 0, 0}, l = {52}, m = "emit", n = {"value", "$completion", "value", "$this$mapNotNull_u24lambda_u246", "transformed", "$i$a$-unsafeTransform-FlowKt__TransformKt$mapNotNull$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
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
                        SosEvent sosEvent = ((SosReceivedEventViewModel.UiState) obj).getSosEvent();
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
        }), new AnonymousClass13(null)), LifecycleOwnerKt.getLifecycleScope(sosReceivedEventFragment));
        final StateFlow<SosReceivedEventViewModel.UiState> uiState6 = getViewModel().getUiState();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<SosReceivedEventViewModel.UiState>() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$filter$2
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super SosReceivedEventViewModel.UiState> flowCollector, Continuation continuation) {
                Object objCollect = uiState6.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$filter$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$filter$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$filter$2$2", f = "SosReceivedEventFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (((SosReceivedEventViewModel.UiState) obj).getSosEvent() != null) {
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
        }), new AnonymousClass15(null)), LifecycleOwnerKt.getLifecycleScope(sosReceivedEventFragment));
        final SharedFlow<SosReceivedEventViewModel.UiDestination> uiDestination2 = getViewModel().getUiDestination();
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$filterIsInstance$2
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = uiDestination2.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$filterIsInstance$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$filterIsInstance$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$$inlined$filterIsInstance$2$2", f = "SosReceivedEventFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof SosReceivedEventViewModel.UiDestination.Back) {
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
        }, new AnonymousClass16(null)), LifecycleOwnerKt.getLifecycleScope(sosReceivedEventFragment));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosReceivedEventFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C05211 extends AdaptedFunctionReference implements Function2<NavigatorLicenseRedirectViewModel.UiDestination.SosGoogleMap, Continuation<? super Unit>, Object>, SuspendFunction {
        C05211(Object obj) {
            super(2, obj, SosReceivedEventFragment.class, "navigateToGoogleMap", "navigateToGoogleMap(Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination$SosGoogleMap;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NavigatorLicenseRedirectViewModel.UiDestination.SosGoogleMap sosGoogleMap, Continuation<? super Unit> continuation) {
            return SosReceivedEventFragment.bindState$navigateToGoogleMap((SosReceivedEventFragment) this.receiver, sosGoogleMap, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$navigateToGoogleMap(SosReceivedEventFragment sosReceivedEventFragment, NavigatorLicenseRedirectViewModel.UiDestination.SosGoogleMap sosGoogleMap, Continuation continuation) {
        sosReceivedEventFragment.navigateToGoogleMap(sosGoogleMap);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$2, reason: invalid class name */
    /* JADX INFO: compiled from: SosReceivedEventFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "uiState", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiState;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$2", f = "SosReceivedEventFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<NavigatorLicenseRedirectViewModel.UiState, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = SosReceivedEventFragment.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NavigatorLicenseRedirectViewModel.UiState uiState, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(uiState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            NavigatorLicenseRedirectViewModel.UiState uiState = (NavigatorLicenseRedirectViewModel.UiState) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SosEvent sosEvent = SosReceivedEventFragment.this.getSosEvent();
                if (sosEvent != null && sosEvent.hasValidLocation()) {
                    NavigatorLicense navigatorLicense = uiState.getNavigatorLicense();
                    if (navigatorLicense == null) {
                        SosReceivedEventFragment.this.initGoogleMap();
                    } else {
                        SosReceivedEventFragment sosReceivedEventFragment = SosReceivedEventFragment.this;
                        if (navigatorLicense.isExpired() || navigatorLicense.isNotFound()) {
                            sosReceivedEventFragment.initGoogleMap();
                        } else {
                            sosReceivedEventFragment.initHereMap();
                        }
                    }
                } else {
                    SosReceivedEventFragment.access$getViewBinding(SosReceivedEventFragment.this).mapView.setVisibility(8);
                    SosReceivedEventFragment.access$getViewBinding(SosReceivedEventFragment.this).llNoLocation.setVisibility(0);
                    SosReceivedEventFragment.access$getViewBinding(SosReceivedEventFragment.this).btnOpenNavigator.setVisibility(8);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$5, reason: invalid class name */
    /* JADX INFO: compiled from: SosReceivedEventFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/piaggio/bike/ui/sos/model/SosEvent;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$5", f = "SosReceivedEventFragment.kt", i = {0, 1}, l = {191, 193}, m = "invokeSuspend", n = {"it", "it"}, nl = {193, 194}, s = {"L$0", "L$0"}, v = 2)
    static final class AnonymousClass5 extends SuspendLambda implements Function2<SosEvent, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass5 anonymousClass5 = SosReceivedEventFragment.this.new AnonymousClass5(continuation);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SosEvent sosEvent, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(sosEvent, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x003b, code lost:
        
            if (r5.this$0.showMarker(r0, r5) == r1) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x004f, code lost:
        
            if (r5.this$0.showGoogleMapSOSMarker(r0, r5) == r1) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
        
            return r1;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            SosEvent sosEvent = (SosEvent) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (SosReceivedEventFragment.this.mGoogleMap == null) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(sosEvent);
                    this.label = 1;
                } else {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(sosEvent);
                    this.label = 2;
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$7, reason: invalid class name */
    /* JADX INFO: compiled from: SosReceivedEventFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass7 extends AdaptedFunctionReference implements Function2<SosEvent, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass7(Object obj) {
            super(2, obj, SosReceivedEventFragment.class, "showCallSenderButton", "showCallSenderButton(Lcom/piaggio/bike/ui/sos/model/SosEvent;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SosEvent sosEvent, Continuation<? super Unit> continuation) {
            return SosReceivedEventFragment.bindState$showCallSenderButton((SosReceivedEventFragment) this.receiver, sosEvent, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$showCallSenderButton(SosReceivedEventFragment sosReceivedEventFragment, SosEvent sosEvent, Continuation continuation) {
        sosReceivedEventFragment.showCallSenderButton(sosEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$9, reason: invalid class name */
    /* JADX INFO: compiled from: SosReceivedEventFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass9 extends AdaptedFunctionReference implements Function2<SosConnection, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass9(Object obj) {
            super(2, obj, SosReceivedEventFragment.class, "showConnectionInfo", "showConnectionInfo(Lcom/piaggio/bike/ui/sos/model/SosConnection;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SosConnection sosConnection, Continuation<? super Unit> continuation) {
            return SosReceivedEventFragment.bindState$showConnectionInfo((SosReceivedEventFragment) this.receiver, sosConnection, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$showConnectionInfo(SosReceivedEventFragment sosReceivedEventFragment, SosConnection sosConnection, Continuation continuation) {
        sosReceivedEventFragment.showConnectionInfo(sosConnection);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$11, reason: invalid class name */
    /* JADX INFO: compiled from: SosReceivedEventFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass11 extends AdaptedFunctionReference implements Function2<Date, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass11(Object obj) {
            super(2, obj, SosReceivedEventFragment.class, "showEventTime", "showEventTime(Ljava/util/Date;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Date date, Continuation<? super Unit> continuation) {
            return SosReceivedEventFragment.bindState$showEventTime((SosReceivedEventFragment) this.receiver, date, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$showEventTime(SosReceivedEventFragment sosReceivedEventFragment, Date date, Continuation continuation) {
        sosReceivedEventFragment.showEventTime(date);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$13, reason: invalid class name */
    /* JADX INFO: compiled from: SosReceivedEventFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/piaggio/bike/ui/sos/model/SosEvent;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$13", f = "SosReceivedEventFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass13 extends SuspendLambda implements Function2<SosEvent, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass13(Continuation<? super AnonymousClass13> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass13 anonymousClass13 = SosReceivedEventFragment.this.new AnonymousClass13(continuation);
            anonymousClass13.L$0 = obj;
            return anonymousClass13;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SosEvent sosEvent, Continuation<? super Unit> continuation) {
            return ((AnonymousClass13) create(sosEvent, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SosEvent sosEvent = (SosEvent) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SosEvent sosEvent2 = SosReceivedEventFragment.this.getSosEvent();
                if (sosEvent2 != null && sosEvent2.hasValidLocation()) {
                    NavigatorLicenseRedirectViewModel navigatorLicenseRedirectViewModel = SosReceivedEventFragment.this.getNavigatorLicenseRedirectViewModel();
                    String string = SosReceivedEventFragment.this.getString(R.string.brand);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    navigatorLicenseRedirectViewModel.action(new NavigatorLicenseRedirectViewModel.UiAction.CheckNavigatorLicense(string));
                } else {
                    SosReceivedEventFragment.access$getViewBinding(SosReceivedEventFragment.this).mapView.setVisibility(8);
                    SosReceivedEventFragment.access$getViewBinding(SosReceivedEventFragment.this).googleMapContainer.setVisibility(8);
                    SosReceivedEventFragment.access$getViewBinding(SosReceivedEventFragment.this).llLocationInfo.setVisibility(0);
                }
                SosReceivedEventFragment.this.showSosLocationInfo(sosEvent);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$15, reason: invalid class name */
    /* JADX INFO: compiled from: SosReceivedEventFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventViewModel$UiState;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$15", f = "SosReceivedEventFragment.kt", i = {0, 1}, l = {245, 247}, m = "invokeSuspend", n = {"it", "it"}, nl = {247, 249}, s = {"L$0", "L$0"}, v = 2)
    static final class AnonymousClass15 extends SuspendLambda implements Function2<SosReceivedEventViewModel.UiState, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass15(Continuation<? super AnonymousClass15> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass15 anonymousClass15 = SosReceivedEventFragment.this.new AnonymousClass15(continuation);
            anonymousClass15.L$0 = obj;
            return anonymousClass15;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SosReceivedEventViewModel.UiState uiState, Continuation<? super Unit> continuation) {
            return ((AnonymousClass15) create(uiState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0054, code lost:
        
            if (r6.showSosLocationAddress(r2, r5) == r1) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x006f, code lost:
        
            if (r6.showSosLocationAddressGoogle(r2, r5) == r1) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0071, code lost:
        
            return r1;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            SosReceivedEventViewModel.UiState uiState = (SosReceivedEventViewModel.UiState) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (uiState.getNavigatorLicense() != null && !uiState.getNavigatorLicense().isNotFound() && !uiState.getNavigatorLicense().isExpired()) {
                    SosReceivedEventFragment sosReceivedEventFragment = SosReceivedEventFragment.this;
                    SosEvent sosEvent = uiState.getSosEvent();
                    Intrinsics.checkNotNull(sosEvent);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(uiState);
                    this.label = 1;
                } else {
                    SosReceivedEventFragment sosReceivedEventFragment2 = SosReceivedEventFragment.this;
                    SosEvent sosEvent2 = uiState.getSosEvent();
                    Intrinsics.checkNotNull(sosEvent2);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(uiState);
                    this.label = 2;
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$16, reason: invalid class name */
    /* JADX INFO: compiled from: SosReceivedEventFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventViewModel$UiDestination$Back;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$bindState$16", f = "SosReceivedEventFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass16 extends SuspendLambda implements Function2<SosReceivedEventViewModel.UiDestination.Back, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass16(Continuation<? super AnonymousClass16> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SosReceivedEventFragment.this.new AnonymousClass16(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SosReceivedEventViewModel.UiDestination.Back back, Continuation<? super Unit> continuation) {
            return ((AnonymousClass16) create(back, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SosReceivedEventFragment.this.requireActivity().getOnBackPressedDispatcher().onBackPressed();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ((FragmentSosReceivedEventBinding) getViewBinding()).mapView.onResume();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ((FragmentSosReceivedEventBinding) getViewBinding()).mapView.onPause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void initGoogleMap() {
        ((FragmentSosReceivedEventBinding) getViewBinding()).mapView.setVisibility(8);
        ((FragmentSosReceivedEventBinding) getViewBinding()).googleMapContainer.setVisibility(0);
        SupportMapFragment supportMapFragmentNewInstance = SupportMapFragment.newInstance();
        getChildFragmentManager().beginTransaction().replace(R.id.googleMapContainer, supportMapFragmentNewInstance).commit();
        supportMapFragmentNewInstance.getMapAsync(new OnMapReadyCallback() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$$ExternalSyntheticLambda3
            @Override // com.google.android.gms.maps.OnMapReadyCallback
            public final void onMapReady(GoogleMap googleMap) {
                SosReceivedEventFragment.initGoogleMap$lambda$0$0(this.f$0, googleMap);
            }
        });
        this.mMapFragment = supportMapFragmentNewInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initGoogleMap$lambda$0$0(SosReceivedEventFragment sosReceivedEventFragment, GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, "googleMap");
        sosReceivedEventFragment.mGoogleMap = googleMap;
        googleMap.getUiSettings().setMyLocationButtonEnabled(true);
        googleMap.getUiSettings().setTiltGesturesEnabled(false);
        googleMap.getUiSettings().setMapToolbarEnabled(true);
        googleMap.getUiSettings().setRotateGesturesEnabled(false);
        sosReceivedEventFragment.getPosition();
        sosReceivedEventFragment.getViewModel().action(SosReceivedEventViewModel.UiAction.OnMapReady.INSTANCE);
        SosEvent sosEvent = sosReceivedEventFragment.getSosEvent();
        if (sosEvent != null) {
            sosReceivedEventFragment.getNavigatorLicenseRedirectViewModel().onArgumentReceived(sosEvent);
        }
    }

    private final void getPosition() {
        FusedLocationProviderClient fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient((Activity) requireActivity());
        Intrinsics.checkNotNullExpressionValue(fusedLocationProviderClient, "getFusedLocationProviderClient(...)");
        fusedLocationProviderClient.getLastLocation().addOnCompleteListener(new OnCompleteListener() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$$ExternalSyntheticLambda4
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                SosReceivedEventFragment.getPosition$lambda$0(this.f$0, task);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPosition$lambda$0(SosReceivedEventFragment sosReceivedEventFragment, Task task) {
        LatLng latLng;
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isSuccessful() && task.getResult() != null) {
            GoogleMap googleMap = sosReceivedEventFragment.mGoogleMap;
            if (googleMap != null) {
                googleMap.setMyLocationEnabled(true);
            }
            Object result = task.getResult();
            Intrinsics.checkNotNull(result);
            double latitude = ((Location) result).getLatitude();
            Object result2 = task.getResult();
            Intrinsics.checkNotNull(result2);
            latLng = new LatLng(latitude, ((Location) result2).getLongitude());
        } else {
            Timber.INSTANCE.e("location not found", new Object[0]);
            latLng = sosReceivedEventFragment.defaultPosition;
        }
        GoogleMap googleMap2 = sosReceivedEventFragment.mGoogleMap;
        if (googleMap2 != null) {
            googleMap2.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(latLng.latitude, latLng.longitude), 12.0f));
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$showGoogleMapSOSMarker$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosReceivedEventFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$showGoogleMapSOSMarker$2", f = "SosReceivedEventFragment.kt", i = {1, 1}, l = {TypedValues.AttributesType.TYPE_PIVOT_TARGET, 320}, m = "invokeSuspend", n = {"it", "$i$a$-let-SosReceivedEventFragment$showGoogleMapSOSMarker$2$1"}, nl = {319, 321}, s = {"L$2", "I$0"}, v = 2)
    static final class C05222 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SosEvent $sosEvent;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05222(SosEvent sosEvent, Continuation<? super C05222> continuation) {
            super(2, continuation);
            this.$sosEvent = sosEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SosReceivedEventFragment.this.new C05222(this.$sosEvent, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05222) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x006b  */
        /* JADX WARN: Code duplicated, block: B:23:0x00b6  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            GoogleMap googleMap;
            SosReceivedEventFragment sosReceivedEventFragment;
            SosEvent sosEvent;
            Bitmap bitmap;
            LatLng latLng;
            GoogleMap googleMap2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(250L, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                googleMap = (GoogleMap) this.L$2;
                sosEvent = (SosEvent) this.L$1;
                sosReceivedEventFragment = (SosReceivedEventFragment) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            bitmap = (Bitmap) obj;
            if (bitmap != null) {
                latLng = new LatLng(sosEvent.getLatitude(), sosEvent.getLongitude());
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, 96, (int) (((double) 96) * (((double) bitmap.getHeight()) / ((double) bitmap.getWidth()))), false);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
                googleMap.clear();
                googleMap.addMarker(new MarkerOptions().position(latLng).title(sosEvent.getSenderName()).icon(BitmapDescriptorFactory.fromBitmap(bitmapCreateScaledBitmap)));
                googleMap2 = sosReceivedEventFragment.mGoogleMap;
                if (googleMap2 != null) {
                    googleMap2.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, 12.0f));
                    return Unit.INSTANCE;
                }
            }
            return null;
            GoogleMap googleMap3 = SosReceivedEventFragment.this.mGoogleMap;
            if (googleMap3 != null) {
                SosReceivedEventFragment sosReceivedEventFragment2 = SosReceivedEventFragment.this;
                SosEvent sosEvent2 = this.$sosEvent;
                Context contextRequireContext = sosReceivedEventFragment2.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                this.L$0 = sosReceivedEventFragment2;
                this.L$1 = sosEvent2;
                this.L$2 = googleMap3;
                this.I$0 = 0;
                this.label = 2;
                Object objLoadMarkerBitmap = ContextExtensionKt.loadMarkerBitmap(contextRequireContext, this);
                if (objLoadMarkerBitmap != coroutine_suspended) {
                    googleMap = googleMap3;
                    obj = objLoadMarkerBitmap;
                    sosReceivedEventFragment = sosReceivedEventFragment2;
                    sosEvent = sosEvent2;
                    bitmap = (Bitmap) obj;
                    if (bitmap != null) {
                        latLng = new LatLng(sosEvent.getLatitude(), sosEvent.getLongitude());
                        Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmap, 96, (int) (((double) 96) * (((double) bitmap.getHeight()) / ((double) bitmap.getWidth()))), false);
                        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap2, "createScaledBitmap(...)");
                        googleMap.clear();
                        googleMap.addMarker(new MarkerOptions().position(latLng).title(sosEvent.getSenderName()).icon(BitmapDescriptorFactory.fromBitmap(bitmapCreateScaledBitmap2)));
                        googleMap2 = sosReceivedEventFragment.mGoogleMap;
                        if (googleMap2 != null) {
                            googleMap2.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, 12.0f));
                            return Unit.INSTANCE;
                        }
                    }
                }
                return coroutine_suspended;
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object showGoogleMapSOSMarker(SosEvent sosEvent, Continuation<? super Unit> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C05222(sosEvent, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void initHereMap() {
        ((FragmentSosReceivedEventBinding) getViewBinding()).mapView.setVisibility(0);
        ((FragmentSosReceivedEventBinding) getViewBinding()).googleMapContainer.setVisibility(8);
        ((FragmentSosReceivedEventBinding) getViewBinding()).mapView.getMapScene().loadScene(MapScheme.NORMAL_DAY, new MapScene.LoadSceneCallback() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$$ExternalSyntheticLambda5
            @Override // com.here.sdk.mapview.MapScene.LoadSceneCallback
            public final void onLoadScene(MapError mapError) {
                SosReceivedEventFragment.initHereMap$lambda$0(mapError);
            }
        });
        ((FragmentSosReceivedEventBinding) getViewBinding()).mapView.setOnReadyListener(new MapView.OnReadyListener() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$$ExternalSyntheticLambda6
            @Override // com.here.sdk.mapview.MapView.OnReadyListener
            public final void onMapViewReady() {
                SosReceivedEventFragment.initHereMap$lambda$1(this.f$0);
            }
        });
        SosEvent sosEvent = getSosEvent();
        if (sosEvent != null) {
            getNavigatorLicenseRedirectViewModel().onArgumentReceived(sosEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initHereMap$lambda$0(MapError mapError) {
        Timber.INSTANCE.d("Loading map failed: mapError: " + (mapError != null ? mapError.name() : null), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initHereMap$lambda$1(SosReceivedEventFragment sosReceivedEventFragment) {
        sosReceivedEventFragment.getViewModel().action(SosReceivedEventViewModel.UiAction.OnMapReady.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void handleSafeEventView() {
        if (Intrinsics.areEqual(getSosNotificationType(), SosNotificationType.SOS_REPORT_SAFE)) {
            ((FragmentSosReceivedEventBinding) getViewBinding()).tvTitle.setText(getString(R.string.sos_receive_alert_sos_safe));
            ((FragmentSosReceivedEventBinding) getViewBinding()).tvSignalTitle.setText(getString(R.string.sos_receive_alert_safe_signal));
            ImageButton imbClose = ((FragmentSosReceivedEventBinding) getViewBinding()).imbClose;
            Intrinsics.checkNotNullExpressionValue(imbClose, "imbClose");
            ViewExtensionKt.hide(imbClose);
            MaterialButton btnOpenNavigator = ((FragmentSosReceivedEventBinding) getViewBinding()).btnOpenNavigator;
            Intrinsics.checkNotNullExpressionValue(btnOpenNavigator, "btnOpenNavigator");
            ViewExtensionKt.hide(btnOpenNavigator);
            ((FragmentSosReceivedEventBinding) getViewBinding()).ivSignal.setImageResource(R.drawable.ic_clock);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object showMarker(SosEvent sosEvent, Continuation<? super Unit> continuation) {
        C05231 c05231;
        if (continuation instanceof C05231) {
            c05231 = (C05231) continuation;
            if ((c05231.label & Integer.MIN_VALUE) != 0) {
                c05231.label -= Integer.MIN_VALUE;
            } else {
                c05231 = new C05231(continuation);
            }
        } else {
            c05231 = new C05231(continuation);
        }
        Object objLoadMarkerBitmap = c05231.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05231.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objLoadMarkerBitmap);
            Context context = getContext();
            if (context != null) {
                c05231.L$0 = sosEvent;
                c05231.label = 1;
                objLoadMarkerBitmap = ContextExtensionKt.loadMarkerBitmap(context, c05231);
                if (objLoadMarkerBitmap == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        sosEvent = (SosEvent) c05231.L$0;
        ResultKt.throwOnFailure(objLoadMarkerBitmap);
        Bitmap bitmap = (Bitmap) objLoadMarkerBitmap;
        if (bitmap != null) {
            MapMarker mapMarker = new MapMarker(new GeoCoordinates(sosEvent.getLatitude(), sosEvent.getLongitude()), MapImageFactory.fromBitmap(bitmap));
            this.mMarker = mapMarker;
            ((FragmentSosReceivedEventBinding) getViewBinding()).mapView.getMapScene().addMapMarker(mapMarker);
            centerMapCamera(mapMarker);
            BaseFragment.dismissWaitDialog$default(this, 0L, 1, null);
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showCallSenderButton(SosEvent sosEvent) {
        String senderName = sosEvent.getSenderName();
        if (senderName == null || senderName.length() == 0 || !StringExtensionsKt.isPhoneNumberValid(sosEvent.getSenderPhone())) {
            TextView tvCallSender = ((FragmentSosReceivedEventBinding) getViewBinding()).tvCallSender;
            Intrinsics.checkNotNullExpressionValue(tvCallSender, "tvCallSender");
            ViewExtensionKt.hide(tvCallSender);
        } else {
            TextView textView = ((FragmentSosReceivedEventBinding) getViewBinding()).tvCallSender;
            Intrinsics.checkNotNull(textView);
            ViewExtensionKt.show(textView);
            textView.setText(getString(R.string.sos_receive_alert_button_call_sender, sosEvent.getSenderName()));
            ViewExtensionKt.underline(textView);
            Intrinsics.checkNotNull(textView);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showConnectionInfo(SosConnection connection) {
        String recipientRelationship;
        String recipientRelationship2;
        ((FragmentSosReceivedEventBinding) getViewBinding()).tvName.setText(connection.getSenderName());
        ((FragmentSosReceivedEventBinding) getViewBinding()).tvEmail.setText(connection.getSenderEmail());
        String recipientPhone = connection.getRecipientPhone();
        if (recipientPhone != null && recipientPhone.length() != 0 && (recipientRelationship2 = connection.getRecipientRelationship()) != null && recipientRelationship2.length() != 0) {
            TextView textView = ((FragmentSosReceivedEventBinding) getViewBinding()).tvPhoneNumber;
            textView.setText(connection.getRecipientPhone());
            Intrinsics.checkNotNull(textView);
            textView.setVisibility(0);
            TextView textView2 = ((FragmentSosReceivedEventBinding) getViewBinding()).tvRelationship;
            textView2.setText(connection.getRecipientRelationship());
            Intrinsics.checkNotNull(textView2);
            textView2.setVisibility(0);
            TextView tvDivider = ((FragmentSosReceivedEventBinding) getViewBinding()).tvDivider;
            Intrinsics.checkNotNullExpressionValue(tvDivider, "tvDivider");
            tvDivider.setVisibility(0);
            return;
        }
        String recipientPhone2 = connection.getRecipientPhone();
        if ((recipientPhone2 == null || recipientPhone2.length() == 0) && ((recipientRelationship = connection.getRecipientRelationship()) == null || recipientRelationship.length() == 0)) {
            TextView tvPhoneNumber = ((FragmentSosReceivedEventBinding) getViewBinding()).tvPhoneNumber;
            Intrinsics.checkNotNullExpressionValue(tvPhoneNumber, "tvPhoneNumber");
            tvPhoneNumber.setVisibility(8);
            TextView tvRelationship = ((FragmentSosReceivedEventBinding) getViewBinding()).tvRelationship;
            Intrinsics.checkNotNullExpressionValue(tvRelationship, "tvRelationship");
            tvRelationship.setVisibility(8);
            TextView tvDivider2 = ((FragmentSosReceivedEventBinding) getViewBinding()).tvDivider;
            Intrinsics.checkNotNullExpressionValue(tvDivider2, "tvDivider");
            tvDivider2.setVisibility(8);
            return;
        }
        String recipientPhone3 = connection.getRecipientPhone();
        if (recipientPhone3 == null || recipientPhone3.length() == 0) {
            TextView tvPhoneNumber2 = ((FragmentSosReceivedEventBinding) getViewBinding()).tvPhoneNumber;
            Intrinsics.checkNotNullExpressionValue(tvPhoneNumber2, "tvPhoneNumber");
            tvPhoneNumber2.setVisibility(8);
            TextView tvDivider3 = ((FragmentSosReceivedEventBinding) getViewBinding()).tvDivider;
            Intrinsics.checkNotNullExpressionValue(tvDivider3, "tvDivider");
            tvDivider3.setVisibility(8);
            TextView textView3 = ((FragmentSosReceivedEventBinding) getViewBinding()).tvRelationship;
            textView3.setText(connection.getRecipientRelationship());
            Intrinsics.checkNotNull(textView3);
            textView3.setVisibility(0);
            return;
        }
        String recipientRelationship3 = connection.getRecipientRelationship();
        if (recipientRelationship3 == null || recipientRelationship3.length() == 0) {
            TextView tvRelationship2 = ((FragmentSosReceivedEventBinding) getViewBinding()).tvRelationship;
            Intrinsics.checkNotNullExpressionValue(tvRelationship2, "tvRelationship");
            tvRelationship2.setVisibility(8);
            TextView tvDivider4 = ((FragmentSosReceivedEventBinding) getViewBinding()).tvDivider;
            Intrinsics.checkNotNullExpressionValue(tvDivider4, "tvDivider");
            tvDivider4.setVisibility(8);
            TextView textView4 = ((FragmentSosReceivedEventBinding) getViewBinding()).tvPhoneNumber;
            textView4.setText(connection.getRecipientPhone());
            Intrinsics.checkNotNull(textView4);
            textView4.setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showEventTime(Date detectionTime) {
        ((FragmentSosReceivedEventBinding) getViewBinding()).tvFallSignalTime.setText(new SimpleDateFormat("yyyy MMMM dd, HH:mm", Locale.getDefault()).format(detectionTime));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void showSosLocationInfo(SosEvent sosEvent) {
        String str;
        if (Intrinsics.areEqual(getSosNotificationType(), SosNotificationType.SOS_REPORT_SAFE)) {
            LinearLayout llLocationInfo = ((FragmentSosReceivedEventBinding) getViewBinding()).llLocationInfo;
            Intrinsics.checkNotNullExpressionValue(llLocationInfo, "llLocationInfo");
            ViewExtensionKt.hide(llLocationInfo);
            View vLocationDivider = ((FragmentSosReceivedEventBinding) getViewBinding()).vLocationDivider;
            Intrinsics.checkNotNullExpressionValue(vLocationDivider, "vLocationDivider");
            ViewExtensionKt.hide(vLocationDivider);
            return;
        }
        boolean z = (sosEvent.getLatitude() == 0.0d || sosEvent.getLongitude() == 0.0d) ? false : true;
        TextView textView = ((FragmentSosReceivedEventBinding) getViewBinding()).tvLatLong;
        if (z) {
            str = sosEvent.getLatitude() + " ° N, " + sosEvent.getLongitude() + " ° W";
        }
        textView.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object showSosLocationAddress(SosEvent sosEvent, Continuation<? super Unit> continuation) {
        C05241 c05241;
        if (continuation instanceof C05241) {
            c05241 = (C05241) continuation;
            if ((c05241.label & Integer.MIN_VALUE) != 0) {
                c05241.label -= Integer.MIN_VALUE;
            } else {
                c05241 = new C05241(continuation);
            }
        } else {
            c05241 = new C05241(continuation);
        }
        Object objFirst = c05241.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05241.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objFirst);
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            SearchPlaceAsyncManager searchPlaceAsyncManager = new SearchPlaceAsyncManager(contextRequireContext);
            GeoCoordinates geoCoordinates = new GeoCoordinates(sosEvent.getLatitude(), sosEvent.getLongitude());
            Flow<List<SearchResult>> flowSearchDestination = searchPlaceAsyncManager.searchDestination(geoCoordinates);
            c05241.L$0 = SpillingKt.nullOutSpilledVariable(sosEvent);
            c05241.L$1 = SpillingKt.nullOutSpilledVariable(searchPlaceAsyncManager);
            c05241.L$2 = SpillingKt.nullOutSpilledVariable(geoCoordinates);
            c05241.label = 1;
            objFirst = FlowKt.first(flowSearchDestination, c05241);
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
            TextView tvAddress = ((FragmentSosReceivedEventBinding) getViewBinding()).tvAddress;
            Intrinsics.checkNotNullExpressionValue(tvAddress, "tvAddress");
            ViewExtensionKt.show(tvAddress);
            ((FragmentSosReceivedEventBinding) getViewBinding()).tvAddress.setText(searchResult.getAddress());
        } else {
            TextView tvAddress2 = ((FragmentSosReceivedEventBinding) getViewBinding()).tvAddress;
            Intrinsics.checkNotNullExpressionValue(tvAddress2, "tvAddress");
            ViewExtensionKt.hide(tvAddress2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object showSosLocationAddressGoogle(SosEvent sosEvent, Continuation<? super Unit> continuation) throws IOException {
        Address address;
        Geocoder geocoder = new Geocoder(requireContext());
        if (Build.VERSION.SDK_INT >= 33) {
            geocoder.getFromLocation(sosEvent.getLatitude(), sosEvent.getLongitude(), 1, new Geocoder.GeocodeListener() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$$ExternalSyntheticLambda7
                @Override // android.location.Geocoder.GeocodeListener
                public final void onGeocode(List list) {
                    SosReceivedEventFragment.showSosLocationAddressGoogle$lambda$0(this.f$0, list);
                }
            });
        } else {
            List<Address> fromLocation = geocoder.getFromLocation(sosEvent.getLatitude(), sosEvent.getLongitude(), 1);
            String addressLine = (fromLocation == null || (address = (Address) CollectionsKt.first((List) fromLocation)) == null) ? null : address.getAddressLine(0);
            if (addressLine != null && addressLine.length() != 0) {
                TextView tvAddress = ((FragmentSosReceivedEventBinding) getViewBinding()).tvAddress;
                Intrinsics.checkNotNullExpressionValue(tvAddress, "tvAddress");
                ViewExtensionKt.show(tvAddress);
                ((FragmentSosReceivedEventBinding) getViewBinding()).tvAddress.setText(addressLine);
            } else {
                TextView tvAddress2 = ((FragmentSosReceivedEventBinding) getViewBinding()).tvAddress;
                Intrinsics.checkNotNullExpressionValue(tvAddress2, "tvAddress");
                ViewExtensionKt.hide(tvAddress2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showSosLocationAddressGoogle$lambda$0(SosReceivedEventFragment sosReceivedEventFragment, List addresses) {
        Intrinsics.checkNotNullParameter(addresses, "addresses");
        String addressLine = ((Address) CollectionsKt.first(addresses)).getAddressLine(0);
        if (addressLine != null && addressLine.length() != 0) {
            TextView tvAddress = ((FragmentSosReceivedEventBinding) sosReceivedEventFragment.getViewBinding()).tvAddress;
            Intrinsics.checkNotNullExpressionValue(tvAddress, "tvAddress");
            ViewExtensionKt.show(tvAddress);
            ((FragmentSosReceivedEventBinding) sosReceivedEventFragment.getViewBinding()).tvAddress.setText(addressLine);
            return;
        }
        TextView tvAddress2 = ((FragmentSosReceivedEventBinding) sosReceivedEventFragment.getViewBinding()).tvAddress;
        Intrinsics.checkNotNullExpressionValue(tvAddress2, "tvAddress");
        ViewExtensionKt.hide(tvAddress2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showConfirmIgnoreEmergencyEventDialog() {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.INFO);
        String string = getString(R.string.sos_confirm_exit_emergency_event_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.sos_confirm_exit_emergency_event_message);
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
        dialogSettings.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SosReceivedEventFragment.showConfirmIgnoreEmergencyEventDialog$lambda$0$0(this.f$0);
            }
        });
        showCustomDialog(dialogSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showConfirmIgnoreEmergencyEventDialog$lambda$0$0(SosReceivedEventFragment sosReceivedEventFragment) {
        sosReceivedEventFragment.getViewModel().action(SosReceivedEventViewModel.UiAction.IgnoreEmergencyEvent.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void centerMapCamera(MapMarker marker) {
        double d = 2;
        ((FragmentSosReceivedEventBinding) getViewBinding()).mapView.getCamera().setPrincipalPoint(new Point2D(((double) ((FragmentSosReceivedEventBinding) getViewBinding()).mapView.getWidth()) / d, ((double) ((FragmentSosReceivedEventBinding) getViewBinding()).mapView.getHeight()) / d));
        MapMeasure mapMeasure = new MapMeasure(MapMeasure.Kind.DISTANCE_IN_METERS, 10000.0d);
        GeoCoordinatesUpdate geoCoordinatesUpdate = new GeoCoordinatesUpdate(marker.getCoordinates());
        Double dValueOf = Double.valueOf(0.0d);
        MapCameraAnimation mapCameraAnimationFlyTo = MapCameraAnimationFactory.flyTo(geoCoordinatesUpdate, new GeoOrientationUpdate(dValueOf, dValueOf), mapMeasure, 10000.0d, Duration.ofMillis(3000L));
        Intrinsics.checkNotNullExpressionValue(mapCameraAnimationFlyTo, "flyTo(...)");
        ((FragmentSosReceivedEventBinding) getViewBinding()).mapView.getCamera().startAnimation(mapCameraAnimationFlyTo);
    }

    private final void navigateToGoogleMap(NavigatorLicenseRedirectViewModel.UiDestination.SosGoogleMap destination) {
        IntentUtils intentUtils = IntentUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        intentUtils.openDirections(contextRequireContext, destination.getSosEvent().getLatitude(), destination.getSosEvent().getLongitude());
    }
}

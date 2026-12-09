package com.piaggio.bike.ui.home;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.PowerManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.appdoit.utils.intent.IntentUtils;
import com.appdoit.utils.resources.XRResourcesUtils;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.crashlytics.ktx.FirebaseCrashlyticsKt;
import com.google.firebase.ktx.Firebase;
import com.hella.pmp3lib.BLE;
import com.onesignal.OneSignal;
import com.piaggio.bike.R;
import com.piaggio.bike.connection.event.VehicleInfoEvent;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.analytics.PiaggioAnalyticsKt;
import com.piaggio.bike.data.entities.Country;
import com.piaggio.bike.data.entities.HomeWidget;
import com.piaggio.bike.data.entities.HomeWidgetLink;
import com.piaggio.bike.data.events.AppStatusEvent;
import com.piaggio.bike.data.events.DashboardStatusEvent;
import com.piaggio.bike.data.featureflag.NavigatorFeatureFlag;
import com.piaggio.bike.data.featureflag.NavigatorLicenseFeatureFlag;
import com.piaggio.bike.data.permissions.AppPermissionManager;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.data.sos.SosManager;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.database.entities.Vehicle;
import com.piaggio.bike.databinding.FragmentHomeBinding;
import com.piaggio.bike.databinding.FragmentHomeWidgetConnectBinding;
import com.piaggio.bike.databinding.FragmentHomeWidgetDealerLocatorBinding;
import com.piaggio.bike.databinding.FragmentHomeWidgetFindmybikeBinding;
import com.piaggio.bike.databinding.FragmentHomeWidgetLink1Binding;
import com.piaggio.bike.databinding.FragmentHomeWidgetLink2Binding;
import com.piaggio.bike.databinding.FragmentHomeWidgetLink3Binding;
import com.piaggio.bike.databinding.FragmentHomeWidgetWelcomeBinding;
import com.piaggio.bike.ui.authentication.activity.AuthenticationActivity;
import com.piaggio.bike.ui.commons.WebViewActivity;
import com.piaggio.bike.ui.commons.dialog.MessageDialogKt;
import com.piaggio.bike.ui.findmybike.FindMyBikeActivity;
import com.piaggio.bike.ui.home.header.HomeHeaderAssociatedFragment;
import com.piaggio.bike.ui.home.header.HomeHeaderAuthenticatedFragment;
import com.piaggio.bike.ui.home.header.HomeHeaderGuestFragment;
import com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorActivity;
import com.piaggio.bike.ui.navigator.widget.NavigatorWidgetFragment;
import com.piaggio.bike.ui.sos.widget.SosWidgetFragment;
import com.piaggio.bike.ui.vehicle.features.widget.LockUnlockWidgetFragment;
import com.piaggio.bike.ui.vehicle.features.widget.cornerbycorner.CornerByCornerWidgetFragment;
import com.piaggio.bike.ui.vehicle.pairing.PairingActivity;
import com.piaggio.bike.utils.CrashlyticsConstantsKt;
import com.piaggio.bike.utils.extension.FragmentExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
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
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import timber.log.Timber;
import xyz.kumaraswamy.autostart.Autostart;

/* JADX INFO: compiled from: HomeFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 J2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001JB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u001c\u001a\u00020\u0016H\u0016J\b\u0010#\u001a\u00020\u0016H\u0016J\b\u0010$\u001a\u00020\u0016H\u0002J\b\u0010%\u001a\u00020\u0016H\u0016J\b\u0010&\u001a\u00020\u0016H\u0014J\u0010\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020)H\u0007J\u0010\u0010*\u001a\u00020\u00162\u0006\u0010+\u001a\u00020,H\u0007J\u0010\u0010-\u001a\u00020\u00162\u0006\u0010.\u001a\u00020/H\u0007J\u0010\u00100\u001a\u00020\u00162\u0006\u00101\u001a\u000202H\u0002J\u0010\u00103\u001a\u00020\u00162\u0006\u00101\u001a\u000202H\u0002J\u0010\u00104\u001a\u00020\u00162\u0006\u00101\u001a\u000202H\u0002J*\u00105\u001a\u00020\u00162\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u00072\b\u0010;\u001a\u0004\u0018\u00010\nH\u0002J\u0018\u0010<\u001a\u00020\u00162\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0002J\u0018\u0010=\u001a\u00020\u00162\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0002J\u0018\u0010>\u001a\u00020\u00162\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0002J \u0010?\u001a\u00020\u00162\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010@\u001a\u00020\nH\u0002J \u0010A\u001a\u00020\u00162\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010@\u001a\u00020\nH\u0002J \u0010B\u001a\u00020\u00162\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010@\u001a\u00020\nH\u0002J\u0018\u0010C\u001a\u00020\u00162\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0002J\u0010\u0010D\u001a\u00020\u00162\u0006\u00108\u001a\u000209H\u0002J\u0010\u0010E\u001a\u00020\u00162\u0006\u00108\u001a\u000209H\u0002J\u0010\u0010F\u001a\u00020\u00162\u0006\u00108\u001a\u000209H\u0002J\u0010\u0010G\u001a\u00020\u00162\u0006\u00108\u001a\u000209H\u0002J\u0010\u0010H\u001a\u00020\u00162\u0006\u00108\u001a\u000209H\u0002J\b\u0010I\u001a\u00020\u0016H\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001d\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006K"}, d2 = {"Lcom/piaggio/bike/ui/home/HomeFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentHomeBinding;", "<init>", "()V", "mWidgetList", "", "Lcom/piaggio/bike/data/entities/HomeWidget;", "mHomeWidgetLinkList", "Ljava/util/LinkedList;", "Lcom/piaggio/bike/data/entities/HomeWidgetLink;", "hasNavigatorWidget", "", "appPermissionManager", "Lcom/piaggio/bike/data/permissions/AppPermissionManager;", "getAppPermissionManager", "()Lcom/piaggio/bike/data/permissions/AppPermissionManager;", "setAppPermissionManager", "(Lcom/piaggio/bike/data/permissions/AppPermissionManager;)V", "sosFragment", "Lcom/piaggio/bike/ui/sos/widget/SosWidgetFragment;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "bindView", "sosManager", "Lcom/piaggio/bike/data/sos/SosManager;", "getSosManager", "()Lcom/piaggio/bike/data/sos/SosManager;", "setSosManager", "(Lcom/piaggio/bike/data/sos/SosManager;)V", "onResume", "checkBatteryEnergyOptimizations", "onDestroy", "onAllPMP3PermissionsGranted", "onAppStatusChange", "appStatusEvent", "Lcom/piaggio/bike/data/events/AppStatusEvent;", "onDashboardStatusChange", "dbsEvent", "Lcom/piaggio/bike/data/events/DashboardStatusEvent;", "onVehicleInfoUpdated", NotificationCompat.CATEGORY_EVENT, "Lcom/piaggio/bike/connection/event/VehicleInfoEvent$OnVehicleInfoUpdated;", "setLayoutForAppStatus", "appStatus", "Lcom/piaggio/bike/data/DataManager$AppStatus;", "addHeader", "addWidgets", "addWidget", "layoutInflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "widget", "homeWidgetLink", "addWelcomeWidget", "addConnectWidget", "addFindMyBikeWidget", "addLink1Widget", "link", "addLink2Widget", "addLink3Widget", "addDealerLocatorWidget", "addLockUnlockWidget", "addCornerByCornerWidget", "addNavigatorWidget", "addRemindersWidget", "addSosWidget", "requestPermissionIfNeeded", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class HomeFragment extends Hilt_HomeFragment<FragmentHomeBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public AppPermissionManager appPermissionManager;
    private boolean hasNavigatorWidget;
    private LinkedList<HomeWidgetLink> mHomeWidgetLinkList;
    private List<HomeWidget> mWidgetList;
    private SosWidgetFragment sosFragment;

    @Inject
    public SosManager sosManager;

    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[DataManager.AppStatus.values().length];
            try {
                iArr[DataManager.AppStatus.GUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DataManager.AppStatus.AUTHENTICATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DataManager.AppStatus.VEHICLE_ASSOCIATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DataManager.AppStatus.VEHICLE_CONNECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[HomeWidget.Type.values().length];
            try {
                iArr2[HomeWidget.Type.WELCOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[HomeWidget.Type.CONNECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[HomeWidget.Type.FIND_MY_BIKE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[HomeWidget.Type.LINK_1.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[HomeWidget.Type.LINK_2.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[HomeWidget.Type.LINK_3.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[HomeWidget.Type.LOCK_UNLOCK.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[HomeWidget.Type.DEALER_LOCATOR.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[HomeWidget.Type.NAVIGATOR.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[HomeWidget.Type.SOS_WIDGET.ordinal()] = 10;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[HomeWidget.Type.NEWS.ordinal()] = 11;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[HomeWidget.Type.REMINDERS.ordinal()] = 12;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[HomeWidget.Type.TIPS.ordinal()] = 13;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[HomeWidget.Type.PROMO.ordinal()] = 14;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[HomeWidget.Type.SERVICE_MESSAGES.ordinal()] = 15;
            } catch (NoSuchFieldError unused19) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @JvmStatic
    public static final HomeFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentHomeBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentHomeBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentHomeBinding;", 0);
        }

        public final FragmentHomeBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentHomeBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentHomeBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentHomeBinding access$getViewBinding(HomeFragment homeFragment) {
        return (FragmentHomeBinding) homeFragment.getViewBinding();
    }

    public HomeFragment() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/home/HomeFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/home/HomeFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final HomeFragment newInstance() {
            return new HomeFragment();
        }
    }

    public final AppPermissionManager getAppPermissionManager() {
        AppPermissionManager appPermissionManager = this.appPermissionManager;
        if (appPermissionManager != null) {
            return appPermissionManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appPermissionManager");
        return null;
    }

    public final void setAppPermissionManager(AppPermissionManager appPermissionManager) {
        Intrinsics.checkNotNullParameter(appPermissionManager, "<set-?>");
        this.appPermissionManager = appPermissionManager;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EventBus.getDefault().register(this);
        this.mWidgetList = DataManager.INSTANCE.getHomeWidgetList();
        this.mHomeWidgetLinkList = DataManager.INSTANCE.getHomeWidgetLinkList();
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FirebaseAnalytics firebaseAnalytics = getFirebaseAnalytics();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        PiaggioAnalyticsKt.setScreen(firebaseAnalytics, fragmentActivityRequireActivity, "home");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C04791(null), 3, null);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeFragment$onViewCreated$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.home.HomeFragment$onViewCreated$1", f = "HomeFragment.kt", i = {}, l = {BLE.Interfaces.BLEOperationCallback.EVENT_ID_TRIP_DATA_B4}, m = "invokeSuspend", n = {}, nl = {107}, s = {}, v = 2)
    static final class C04791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C04791(Continuation<? super C04791> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeFragment.this.new C04791(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04791) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(250L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            HomeFragment homeFragment = HomeFragment.this;
            VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
            homeFragment.requestAllPermissions(associatedVehicleModel != null ? associatedVehicleModel.getDashboardModel() : null, DataManager.INSTANCE.getAppStatus());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        setLayoutForAppStatus(DataManager.INSTANCE.getAppStatus());
        ((FragmentHomeBinding) getViewBinding()).swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.piaggio.bike.ui.home.HomeFragment$$ExternalSyntheticLambda1
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                HomeFragment.bindView$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void bindView$lambda$0(HomeFragment homeFragment) {
        SosWidgetFragment sosWidgetFragment = homeFragment.sosFragment;
        if (sosWidgetFragment == null || BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(homeFragment), null, null, new HomeFragment$bindView$1$1$1(homeFragment, sosWidgetFragment, null), 3, null) == null) {
            ((FragmentHomeBinding) homeFragment.getViewBinding()).swipeRefreshLayout.setRefreshing(false);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final SosManager getSosManager() {
        SosManager sosManager = this.sosManager;
        if (sosManager != null) {
            return sosManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sosManager");
        return null;
    }

    public final void setSosManager(SosManager sosManager) {
        Intrinsics.checkNotNullParameter(sosManager, "<set-?>");
        this.sosManager = sosManager;
    }

    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (DataManager.INSTANCE.askForIgnoreBatteryOptimizations()) {
            checkBatteryEnergyOptimizations();
        }
        if (PersistentPreferences.INSTANCE.getCreateUpdateSOSProfileFail()) {
            SosManager sosManager = getSosManager();
            User currentUser = DataManager.INSTANCE.getCurrentUser();
            String email = currentUser != null ? currentUser.getEmail() : null;
            User currentUser2 = DataManager.INSTANCE.getCurrentUser();
            String name = currentUser2 != null ? currentUser2.getName() : null;
            String id = OneSignal.getUser().getPushSubscription().getId();
            String language = Locale.getDefault().getLanguage();
            Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
            String upperCase = language.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            sosManager.createSosUserProfile(email, name, id, upperCase);
        }
        requestPermissionIfNeeded();
    }

    private final void checkBatteryEnergyOptimizations() {
        Timber.INSTANCE.d("[DEBUG]: check battery energy optimizations", new Object[0]);
        Object systemService = requireContext().getSystemService("power");
        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        final String packageName = requireContext().getPackageName();
        if (powerManager == null || !powerManager.isIgnoringBatteryOptimizations(packageName)) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            MessageDialogKt.createMessageDialog$default(contextRequireContext, R.string.navigator_power_saving_whitelist_message, new Function0() { // from class: com.piaggio.bike.ui.home.HomeFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HomeFragment.checkBatteryEnergyOptimizations$lambda$0(this.f$0, packageName);
                }
            }, (Function0) null, 8, (Object) null).show();
        }
        if (Autostart.isXiaomi() && new Autostart(requireContext().getApplicationContext()).getAutoStartState() == Autostart.State.DISABLED) {
            Timber.INSTANCE.d("[DEBUG]: ask user to enable Autostart manually on Xiaomi", new Object[0]);
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            MessageDialogKt.createMessageDialog$default(contextRequireContext2, R.string.navigator_app_autostart_message, new Function0() { // from class: com.piaggio.bike.ui.home.HomeFragment$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HomeFragment.checkBatteryEnergyOptimizations$lambda$1(this.f$0);
                }
            }, (Function0) null, 8, (Object) null).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit checkBatteryEnergyOptimizations$lambda$0(HomeFragment homeFragment, String str) {
        if (homeFragment.isAdded() && homeFragment.getActivity() != null) {
            Intent intent = new Intent();
            intent.setAction("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
            intent.setData(Uri.parse("package:" + str));
            homeFragment.startActivity(intent);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit checkBatteryEnergyOptimizations$lambda$1(HomeFragment homeFragment) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.miui.securitycenter", "com.miui.permcenter.autostart.AutoStartManagementActivity"));
        homeFragment.startActivity(intent);
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    @Override // com.piaggio.bike.base.BaseFragment
    protected void onAllPMP3PermissionsGranted() {
        super.onAllPMP3PermissionsGranted();
        tryDisplayNotificationAccessMessage();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAppStatusChange(AppStatusEvent appStatusEvent) {
        String model;
        Intrinsics.checkNotNullParameter(appStatusEvent, "appStatusEvent");
        Timber.INSTANCE.d("onAppStatusChange: " + appStatusEvent.getAppStatus(), new Object[0]);
        DataManager.AppStatus appStatus = appStatusEvent.getAppStatus();
        if (appStatus == DataManager.AppStatus.VEHICLE_ASSOCIATED || appStatus == DataManager.AppStatus.VEHICLE_CONNECTED) {
            FirebaseCrashlytics crashlytics = FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE);
            Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
            if (associatedVehicle == null || (model = associatedVehicle.getModel()) == null) {
                model = "";
            }
            crashlytics.setCustomKey(CrashlyticsConstantsKt.VEHICLE_MODEL_NAME, model);
        }
        setLayoutForAppStatus(appStatusEvent.getAppStatus());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDashboardStatusChange(DashboardStatusEvent dbsEvent) {
        Intrinsics.checkNotNullParameter(dbsEvent, "dbsEvent");
        Timber.INSTANCE.d("onDashboardStatusChange: " + dbsEvent.getStatus(), new Object[0]);
        setLayoutForAppStatus(DataManager.INSTANCE.getAppStatus());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVehicleInfoUpdated(VehicleInfoEvent.OnVehicleInfoUpdated event) {
        Intrinsics.checkNotNullParameter(event, "event");
        setLayoutForAppStatus(DataManager.INSTANCE.getAppStatus());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setLayoutForAppStatus(DataManager.AppStatus appStatus) {
        ((FragmentHomeBinding) getViewBinding()).mainContainer.removeAllViews();
        this.hasNavigatorWidget = false;
        addHeader(appStatus);
        addWidgets(appStatus);
        if (!NavigatorFeatureFlag.INSTANCE.isEnabled() || this.hasNavigatorWidget) {
            return;
        }
        LinearLayout mainContainer = ((FragmentHomeBinding) getViewBinding()).mainContainer;
        Intrinsics.checkNotNullExpressionValue(mainContainer, "mainContainer");
        addNavigatorWidget(mainContainer);
    }

    private final void addHeader(DataManager.AppStatus appStatus) {
        HomeHeaderGuestFragment homeHeaderGuestFragmentNewInstance;
        int i = WhenMappings.$EnumSwitchMapping$0[appStatus.ordinal()];
        if (i == 1) {
            homeHeaderGuestFragmentNewInstance = HomeHeaderGuestFragment.INSTANCE.newInstance();
        } else if (i == 2) {
            homeHeaderGuestFragmentNewInstance = HomeHeaderAuthenticatedFragment.INSTANCE.newInstance();
        } else {
            if (i != 3 && i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            homeHeaderGuestFragmentNewInstance = HomeHeaderAssociatedFragment.INSTANCE.newInstance();
        }
        getChildFragmentManager().beginTransaction().replace(R.id.headerContainer, homeHeaderGuestFragmentNewInstance).commitNowAllowingStateLoss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void addWidgets(DataManager.AppStatus appStatus) {
        List<HomeWidget> list = this.mWidgetList;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWidgetList");
            list = null;
        }
        for (HomeWidget homeWidget : list) {
            if (homeWidget.hasPermission(appStatus.getStatusId())) {
                String countryCode = PersistentPreferences.INSTANCE.getCountryCode();
                String strM964getType = homeWidget.m964getType();
                if (Intrinsics.areEqual(strM964getType, HomeWidget.Type.LINK_1.getType())) {
                    LinkedList<HomeWidgetLink> linkedList = this.mHomeWidgetLinkList;
                    if (linkedList == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mHomeWidgetLinkList");
                        linkedList = null;
                    }
                    Iterator<HomeWidgetLink> it2 = linkedList.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        HomeWidgetLink next = it2.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        HomeWidgetLink homeWidgetLink = next;
                        if (Intrinsics.areEqual(homeWidgetLink.getLinkType(), HomeWidget.Type.LINK_1.getType()) && Intrinsics.areEqual(homeWidgetLink.getCountry(), countryCode)) {
                            LayoutInflater layoutInflater = getLayoutInflater();
                            Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
                            LinearLayout mainContainer = ((FragmentHomeBinding) getViewBinding()).mainContainer;
                            Intrinsics.checkNotNullExpressionValue(mainContainer, "mainContainer");
                            addWidget(layoutInflater, mainContainer, homeWidget, homeWidgetLink);
                        }
                    }
                } else if (Intrinsics.areEqual(strM964getType, HomeWidget.Type.LINK_2.getType())) {
                    LinkedList<HomeWidgetLink> linkedList2 = this.mHomeWidgetLinkList;
                    if (linkedList2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mHomeWidgetLinkList");
                        linkedList2 = null;
                    }
                    Iterator<HomeWidgetLink> it3 = linkedList2.iterator();
                    Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                    while (it3.hasNext()) {
                        HomeWidgetLink next2 = it3.next();
                        Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                        HomeWidgetLink homeWidgetLink2 = next2;
                        if (Intrinsics.areEqual(homeWidgetLink2.getLinkType(), HomeWidget.Type.LINK_2.getType()) && Intrinsics.areEqual(homeWidgetLink2.getCountry(), countryCode)) {
                            LayoutInflater layoutInflater2 = getLayoutInflater();
                            Intrinsics.checkNotNullExpressionValue(layoutInflater2, "getLayoutInflater(...)");
                            LinearLayout mainContainer2 = ((FragmentHomeBinding) getViewBinding()).mainContainer;
                            Intrinsics.checkNotNullExpressionValue(mainContainer2, "mainContainer");
                            addWidget(layoutInflater2, mainContainer2, homeWidget, homeWidgetLink2);
                        }
                    }
                } else if (Intrinsics.areEqual(strM964getType, HomeWidget.Type.LINK_3.getType())) {
                    LinkedList<HomeWidgetLink> linkedList3 = this.mHomeWidgetLinkList;
                    if (linkedList3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mHomeWidgetLinkList");
                        linkedList3 = null;
                    }
                    Iterator<HomeWidgetLink> it4 = linkedList3.iterator();
                    Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
                    while (it4.hasNext()) {
                        HomeWidgetLink next3 = it4.next();
                        Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
                        HomeWidgetLink homeWidgetLink3 = next3;
                        if (Intrinsics.areEqual(homeWidgetLink3.getLinkType(), HomeWidget.Type.LINK_3.getType()) && homeWidgetLink3.getCountry().equals(countryCode)) {
                            LayoutInflater layoutInflater3 = getLayoutInflater();
                            Intrinsics.checkNotNullExpressionValue(layoutInflater3, "getLayoutInflater(...)");
                            LinearLayout mainContainer3 = ((FragmentHomeBinding) getViewBinding()).mainContainer;
                            Intrinsics.checkNotNullExpressionValue(mainContainer3, "mainContainer");
                            addWidget(layoutInflater3, mainContainer3, homeWidget, homeWidgetLink3);
                        }
                    }
                } else {
                    LayoutInflater layoutInflater4 = getLayoutInflater();
                    Intrinsics.checkNotNullExpressionValue(layoutInflater4, "getLayoutInflater(...)");
                    LinearLayout mainContainer4 = ((FragmentHomeBinding) getViewBinding()).mainContainer;
                    Intrinsics.checkNotNullExpressionValue(mainContainer4, "mainContainer");
                    addWidget(layoutInflater4, mainContainer4, homeWidget, null);
                }
            }
        }
    }

    private final void addWidget(LayoutInflater layoutInflater, ViewGroup container, HomeWidget widget, HomeWidgetLink homeWidgetLink) {
        Map<String, HomeWidgetLink> homeWidgetLinkMap = DataManager.INSTANCE.getHomeWidgetLinkMap();
        HomeWidget.Type type = widget.getType();
        switch (type == null ? -1 : WhenMappings.$EnumSwitchMapping$1[type.ordinal()]) {
            case 1:
                addWelcomeWidget(layoutInflater, container);
                break;
            case 2:
                addConnectWidget(layoutInflater, container);
                break;
            case 3:
                if (!DataManager.INSTANCE.isChineseUser() && PersistentPreferences.INSTANCE.getLastPositionTimeMillis() > 0) {
                    addFindMyBikeWidget(layoutInflater, container);
                    break;
                }
                break;
            case 4:
                if (homeWidgetLink != null) {
                    addLink1Widget(layoutInflater, container, homeWidgetLink);
                } else {
                    HomeWidgetLink homeWidgetLink2 = homeWidgetLinkMap.get(HomeWidget.Type.LINK_1.getType());
                    if (homeWidgetLink2 != null) {
                        addLink1Widget(layoutInflater, container, homeWidgetLink2);
                    }
                }
                break;
            case 5:
                if (homeWidgetLink != null) {
                    addLink1Widget(layoutInflater, container, homeWidgetLink);
                } else {
                    HomeWidgetLink homeWidgetLink3 = homeWidgetLinkMap.get(HomeWidget.Type.LINK_2.getType());
                    if (homeWidgetLink3 != null) {
                        addLink1Widget(layoutInflater, container, homeWidgetLink3);
                    }
                }
                break;
            case 6:
                if (homeWidgetLink != null) {
                    addLink3Widget(layoutInflater, container, homeWidgetLink);
                } else {
                    HomeWidgetLink homeWidgetLink4 = homeWidgetLinkMap.get(HomeWidget.Type.LINK_3.getType());
                    if (homeWidgetLink4 != null) {
                        addLink3Widget(layoutInflater, container, homeWidgetLink4);
                    }
                }
                break;
            case 7:
                VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
                if (associatedVehicleModel != null ? Intrinsics.areEqual((Object) associatedVehicleModel.isPMP4(), (Object) true) : false) {
                    addCornerByCornerWidget(container);
                }
                addLockUnlockWidget(container);
                break;
            case 8:
                addDealerLocatorWidget(layoutInflater, container);
                break;
            case 9:
                addNavigatorWidget(container);
                break;
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
                break;
            case 12:
                addRemindersWidget(container);
                break;
            default:
                Timber.INSTANCE.e("Unhandled widget type: " + widget.m964getType(), new Object[0]);
                break;
        }
    }

    private final void addWelcomeWidget(LayoutInflater layoutInflater, ViewGroup container) {
        FragmentHomeWidgetWelcomeBinding fragmentHomeWidgetWelcomeBindingInflate = FragmentHomeWidgetWelcomeBinding.inflate(layoutInflater, container, false);
        TextView textView = fragmentHomeWidgetWelcomeBindingInflate.widgetWelcomeTitle;
        String string = getString(R.string.home_widget_welcome_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{getString(R.string.brand)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        fragmentHomeWidgetWelcomeBindingInflate.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.home.HomeFragment$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeFragment.addWelcomeWidget$lambda$0$0(this.f$0, view);
            }
        });
        container.addView(fragmentHomeWidgetWelcomeBindingInflate.getRoot());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addWelcomeWidget$lambda$0$0(HomeFragment homeFragment, View view) {
        AuthenticationActivity.Companion companion = AuthenticationActivity.INSTANCE;
        Context contextRequireContext = homeFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        companion.start(contextRequireContext);
    }

    private final void addConnectWidget(LayoutInflater layoutInflater, ViewGroup container) {
        final FragmentHomeWidgetConnectBinding fragmentHomeWidgetConnectBindingInflate = FragmentHomeWidgetConnectBinding.inflate(layoutInflater, container, false);
        TextView textView = fragmentHomeWidgetConnectBindingInflate.widgetPairingTitle;
        String string = getString(R.string.home_widget_pairing_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{getString(R.string.brand)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        TextView textView2 = fragmentHomeWidgetConnectBindingInflate.widgetPairingSubtitle;
        String string2 = getString(R.string.home_widget_pairing_subtitle);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{getString(R.string.brand)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView2.setText(str2);
        TextView textView3 = fragmentHomeWidgetConnectBindingInflate.widgetPairingAction;
        String string3 = getString(R.string.home_widget_pairing_action);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String str3 = String.format(string3, Arrays.copyOf(new Object[]{getString(R.string.brand)}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        textView3.setText(str3);
        TextView textView4 = fragmentHomeWidgetConnectBindingInflate.widgetPairingAction2;
        String string4 = getString(R.string.home_widget_pairing_action);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String str4 = String.format(string4, Arrays.copyOf(new Object[]{getString(R.string.brand)}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        textView4.setText(str4);
        fragmentHomeWidgetConnectBindingInflate.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.home.HomeFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeFragment.addConnectWidget$lambda$0$0(this.f$0, view);
            }
        });
        fragmentHomeWidgetConnectBindingInflate.widgetPairingCollapse.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.home.HomeFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeFragment.addConnectWidget$lambda$0$1(fragmentHomeWidgetConnectBindingInflate, view);
            }
        });
        container.addView(fragmentHomeWidgetConnectBindingInflate.getRoot());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addConnectWidget$lambda$0$0(HomeFragment homeFragment, View view) {
        homeFragment.startActivity(new Intent(homeFragment.requireContext(), (Class<?>) PairingActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addConnectWidget$lambda$0$1(FragmentHomeWidgetConnectBinding fragmentHomeWidgetConnectBinding, View view) {
        fragmentHomeWidgetConnectBinding.widgetPairingAction.setVisibility(fragmentHomeWidgetConnectBinding.widgetPairingAction.getVisibility() == 0 ? 8 : 0);
        fragmentHomeWidgetConnectBinding.widgetPairingAction2.setVisibility(fragmentHomeWidgetConnectBinding.widgetPairingAction2.getVisibility() == 0 ? 8 : 0);
        fragmentHomeWidgetConnectBinding.widgetPairingHeader.setVisibility(fragmentHomeWidgetConnectBinding.widgetPairingHeader.getVisibility() == 0 ? 8 : 0);
        fragmentHomeWidgetConnectBinding.widgetPairingTitle.setVisibility(fragmentHomeWidgetConnectBinding.widgetPairingTitle.getVisibility() == 0 ? 8 : 0);
        fragmentHomeWidgetConnectBinding.widgetPairingIcon.setVisibility(fragmentHomeWidgetConnectBinding.widgetPairingIcon.getVisibility() == 0 ? 8 : 0);
        fragmentHomeWidgetConnectBinding.widgetPairingSubtitle.setVisibility(fragmentHomeWidgetConnectBinding.widgetPairingSubtitle.getVisibility() != 0 ? 0 : 8);
    }

    private final void addFindMyBikeWidget(LayoutInflater layoutInflater, ViewGroup container) {
        FragmentHomeWidgetFindmybikeBinding fragmentHomeWidgetFindmybikeBindingInflate = FragmentHomeWidgetFindmybikeBinding.inflate(layoutInflater, container, false);
        final Function1 function1 = new Function1() { // from class: com.piaggio.bike.ui.home.HomeFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HomeFragment.addFindMyBikeWidget$lambda$0$0(this.f$0, (View) obj);
            }
        };
        fragmentHomeWidgetFindmybikeBindingInflate.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.home.HomeFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                function1.invoke(view);
            }
        });
        fragmentHomeWidgetFindmybikeBindingInflate.widgetFindMyBikeAction.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.home.HomeFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                function1.invoke(view);
            }
        });
        container.addView(fragmentHomeWidgetFindmybikeBindingInflate.getRoot());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addFindMyBikeWidget$lambda$0$0(HomeFragment homeFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        FindMyBikeActivity.Companion companion = FindMyBikeActivity.INSTANCE;
        Context contextRequireContext = homeFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        companion.start(contextRequireContext);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v9, types: [T, java.lang.Object, java.lang.String] */
    private final void addLink1Widget(LayoutInflater layoutInflater, ViewGroup container, final HomeWidgetLink link) {
        FragmentHomeWidgetLink1Binding fragmentHomeWidgetLink1BindingInflate = FragmentHomeWidgetLink1Binding.inflate(layoutInflater, container, false);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (!TextUtils.isEmpty(link.getTitleKey())) {
            XRResourcesUtils xRResourcesUtils = XRResourcesUtils.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            ?? string = getString(xRResourcesUtils.getStringResourceIdFromName(contextRequireContext, link.getTitleKey()), getString(R.string.brand));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            objectRef.element = string;
            fragmentHomeWidgetLink1BindingInflate.widgetLink1Title.setText((CharSequence) objectRef.element);
        }
        TextView textView = fragmentHomeWidgetLink1BindingInflate.widgetLink1Subtitle;
        XRResourcesUtils xRResourcesUtils2 = XRResourcesUtils.INSTANCE;
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        textView.setText(xRResourcesUtils2.getStringResourceByName(contextRequireContext2, link.getDescriptionKey(), ""));
        ImageView imageView = fragmentHomeWidgetLink1BindingInflate.widgetLink1ImageBackground;
        XRResourcesUtils xRResourcesUtils3 = XRResourcesUtils.INSTANCE;
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        imageView.setImageResource(xRResourcesUtils3.getDrawableResourceIdFromName(contextRequireContext3, link.getBackgroundAssetKey()));
        fragmentHomeWidgetLink1BindingInflate.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.home.HomeFragment$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeFragment.addLink1Widget$lambda$0$0(objectRef, link, this, view);
            }
        });
        container.addView(fragmentHomeWidgetLink1BindingInflate.getRoot());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void addLink1Widget$lambda$0$0(Ref.ObjectRef objectRef, HomeWidgetLink homeWidgetLink, HomeFragment homeFragment, View view) {
        String id;
        String str = (String) objectRef.element;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String strReplace$default = StringsKt.replace$default(lowerCase, " ", "_", false, 4, (Object) null);
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        if (currentUser == null || (id = currentUser.getId()) == null) {
            id = "null";
        }
        String str2 = homeWidgetLink.getUrl() + "?utm_source=app&utm_medium=ext_link&utm_campaign=" + strReplace$default + "&userid=" + id;
        IntentUtils intentUtils = IntentUtils.INSTANCE;
        Context contextRequireContext = homeFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        intentUtils.openWebPage(contextRequireContext, str2);
    }

    private final void addLink2Widget(LayoutInflater layoutInflater, ViewGroup container, final HomeWidgetLink link) {
        FragmentHomeWidgetLink2Binding fragmentHomeWidgetLink2BindingInflate = FragmentHomeWidgetLink2Binding.inflate(layoutInflater, container, false);
        XRResourcesUtils xRResourcesUtils = XRResourcesUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        final String string = getString(xRResourcesUtils.getStringResourceIdFromName(contextRequireContext, link.getTitleKey()), getString(R.string.brand));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        fragmentHomeWidgetLink2BindingInflate.widgetLink2Title.setText(string);
        CharSequence text = fragmentHomeWidgetLink2BindingInflate.widgetLink2Title.getText();
        if (text == null || StringsKt.isBlank(text)) {
            fragmentHomeWidgetLink2BindingInflate.widgetLink2Title.setVisibility(8);
        }
        TextView textView = fragmentHomeWidgetLink2BindingInflate.widgetLink2Subtitle;
        XRResourcesUtils xRResourcesUtils2 = XRResourcesUtils.INSTANCE;
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        textView.setText(xRResourcesUtils2.getStringResourceByName(contextRequireContext2, link.getDescriptionKey(), ""));
        CharSequence text2 = fragmentHomeWidgetLink2BindingInflate.widgetLink2Subtitle.getText();
        if (text2 == null || StringsKt.isBlank(text2)) {
            fragmentHomeWidgetLink2BindingInflate.widgetLink2Subtitle.setVisibility(8);
        }
        String assetKey = link.getAssetKey();
        if (assetKey != null) {
            ImageView imageView = fragmentHomeWidgetLink2BindingInflate.widgetLink2Image;
            XRResourcesUtils xRResourcesUtils3 = XRResourcesUtils.INSTANCE;
            Context contextRequireContext3 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            imageView.setImageResource(xRResourcesUtils3.getDrawableResourceIdFromName(contextRequireContext3, assetKey));
        }
        ImageView imageView2 = fragmentHomeWidgetLink2BindingInflate.widgetLink2ImageBackground;
        XRResourcesUtils xRResourcesUtils4 = XRResourcesUtils.INSTANCE;
        Context contextRequireContext4 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
        imageView2.setImageResource(xRResourcesUtils4.getDrawableResourceIdFromName(contextRequireContext4, link.getBackgroundAssetKey()));
        fragmentHomeWidgetLink2BindingInflate.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.home.HomeFragment$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeFragment.addLink2Widget$lambda$0$1(string, link, this, view);
            }
        });
        container.addView(fragmentHomeWidgetLink2BindingInflate.getRoot());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addLink2Widget$lambda$0$1(String str, HomeWidgetLink homeWidgetLink, HomeFragment homeFragment, View view) {
        String id;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String strReplace$default = StringsKt.replace$default(lowerCase, " ", "_", false, 4, (Object) null);
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        if (currentUser == null || (id = currentUser.getId()) == null) {
            id = "null";
        }
        String str2 = homeWidgetLink.getUrl() + "?utm_source=app&utm_medium=ext_link&utm_campaign=" + strReplace$default + "&userid=" + id;
        IntentUtils intentUtils = IntentUtils.INSTANCE;
        Context contextRequireContext = homeFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        intentUtils.openWebPage(contextRequireContext, str2);
    }

    private final void addLink3Widget(LayoutInflater layoutInflater, ViewGroup container, final HomeWidgetLink link) {
        FragmentHomeWidgetLink3Binding fragmentHomeWidgetLink3BindingInflate = FragmentHomeWidgetLink3Binding.inflate(layoutInflater, container, false);
        XRResourcesUtils xRResourcesUtils = XRResourcesUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        final String string = getString(xRResourcesUtils.getStringResourceIdFromName(contextRequireContext, link.getTitleKey()), getString(R.string.brand));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        fragmentHomeWidgetLink3BindingInflate.widgetLink3Title.setText(string);
        TextView textView = fragmentHomeWidgetLink3BindingInflate.widgetLink3Subtitle;
        XRResourcesUtils xRResourcesUtils2 = XRResourcesUtils.INSTANCE;
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        textView.setText(xRResourcesUtils2.getStringResourceByName(contextRequireContext2, link.getDescriptionKey(), ""));
        ImageView imageView = fragmentHomeWidgetLink3BindingInflate.widgetLink3ImageBackground;
        XRResourcesUtils xRResourcesUtils3 = XRResourcesUtils.INSTANCE;
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        imageView.setImageResource(xRResourcesUtils3.getDrawableResourceIdFromName(contextRequireContext3, link.getBackgroundAssetKey()));
        fragmentHomeWidgetLink3BindingInflate.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.home.HomeFragment$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeFragment.addLink3Widget$lambda$0$0(string, link, this, view);
            }
        });
        container.addView(fragmentHomeWidgetLink3BindingInflate.getRoot());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addLink3Widget$lambda$0$0(String str, HomeWidgetLink homeWidgetLink, HomeFragment homeFragment, View view) {
        String id;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String strReplace$default = StringsKt.replace$default(lowerCase, " ", "_", false, 4, (Object) null);
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        if (currentUser == null || (id = currentUser.getId()) == null) {
            id = "null";
        }
        String str2 = homeWidgetLink.getUrl() + "?utm_source=app&utm_medium=ext_link&utm_campaign=" + strReplace$default + "&userid=" + id;
        IntentUtils intentUtils = IntentUtils.INSTANCE;
        Context contextRequireContext = homeFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        intentUtils.openWebPage(contextRequireContext, str2);
    }

    private final void addDealerLocatorWidget(LayoutInflater layoutInflater, ViewGroup container) {
        final FragmentHomeWidgetDealerLocatorBinding fragmentHomeWidgetDealerLocatorBindingInflate = FragmentHomeWidgetDealerLocatorBinding.inflate(layoutInflater, container, false);
        fragmentHomeWidgetDealerLocatorBindingInflate.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.home.HomeFragment$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeFragment.addDealerLocatorWidget$lambda$0$0(fragmentHomeWidgetDealerLocatorBindingInflate, this, view);
            }
        });
        container.addView(fragmentHomeWidgetDealerLocatorBindingInflate.getRoot());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addDealerLocatorWidget$lambda$0$0(FragmentHomeWidgetDealerLocatorBinding fragmentHomeWidgetDealerLocatorBinding, HomeFragment homeFragment, View view) {
        String dealerLocatorUrl;
        Country country = DataManager.INSTANCE.getCountry();
        if (country != null && (dealerLocatorUrl = country.getDealerLocatorUrl()) != null) {
            WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
            Context contextRequireContext = homeFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            companion.start(contextRequireContext, dealerLocatorUrl);
            return;
        }
        DealerLocatorActivity.Companion companion2 = DealerLocatorActivity.INSTANCE;
        Context contextRequireContext2 = homeFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        companion2.start(contextRequireContext2);
    }

    private final void addLockUnlockWidget(final ViewGroup container) {
        if (PersistentPreferences.INSTANCE.getLockUnlockWidgetDismiss() || DataManager.INSTANCE.getAssociatedVehicle() == null || DataManager.INSTANCE.hasAllFeaturesUnlocked()) {
            return;
        }
        final FrameLayout frameLayout = new FrameLayout(requireContext());
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        frameLayout.setId(View.generateViewId());
        container.addView(frameLayout);
        LockUnlockWidgetFragment lockUnlockWidgetFragmentNewInstance = LockUnlockWidgetFragment.INSTANCE.newInstance();
        lockUnlockWidgetFragmentNewInstance.setOnDismissListener(new Function0() { // from class: com.piaggio.bike.ui.home.HomeFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HomeFragment.addLockUnlockWidget$lambda$0$0$0(container, frameLayout);
            }
        });
        FragmentExtensionKt.replaceFragment$default(this, frameLayout.getId(), lockUnlockWidgetFragmentNewInstance, null, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addLockUnlockWidget$lambda$0$0$0(ViewGroup viewGroup, FrameLayout frameLayout) {
        PersistentPreferences.INSTANCE.setLockUnlockWidgetDismiss(true);
        viewGroup.removeView(frameLayout);
        return Unit.INSTANCE;
    }

    private final void addCornerByCornerWidget(ViewGroup container) {
        Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        if (associatedVehicle == null || associatedVehicleModel == null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(requireContext());
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        frameLayout.setId(View.generateViewId());
        container.addView(frameLayout);
        FragmentExtensionKt.replaceFragment$default(this, frameLayout.getId(), CornerByCornerWidgetFragment.INSTANCE.newInstance(), null, false, 4, null);
    }

    private final void addNavigatorWidget(ViewGroup container) {
        if (!DataManager.INSTANCE.isChineseUser() && NavigatorLicenseFeatureFlag.INSTANCE.getInstance().isEnabled()) {
            FrameLayout frameLayout = new FrameLayout(requireContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            frameLayout.setId(View.generateViewId());
            container.addView(frameLayout);
            FragmentExtensionKt.replaceFragment$default(this, frameLayout.getId(), new NavigatorWidgetFragment(), null, false, 4, null);
            this.hasNavigatorWidget = true;
        }
    }

    private final void addRemindersWidget(ViewGroup container) {
        FrameLayout frameLayout = new FrameLayout(requireContext());
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        frameLayout.setId(View.generateViewId());
        container.addView(frameLayout);
        FragmentExtensionKt.replaceFragment$default(this, frameLayout.getId(), HomeReminderFragment.INSTANCE.newInstance(), null, false, 4, null);
    }

    private final void addSosWidget(ViewGroup container) {
        FrameLayout frameLayout = new FrameLayout(requireContext());
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        frameLayout.setId(View.generateViewId());
        container.addView(frameLayout);
        this.sosFragment = SosWidgetFragment.INSTANCE.newInstance();
        HomeFragment homeFragment = this;
        int id = frameLayout.getId();
        SosWidgetFragment sosWidgetFragment = this.sosFragment;
        Intrinsics.checkNotNull(sosWidgetFragment);
        FragmentExtensionKt.replaceFragment$default(homeFragment, id, sosWidgetFragment, null, false, 4, null);
    }

    private final void requestPermissionIfNeeded() {
        getAppPermissionManager().requestBikePermissionIfNeeded(new Function0() { // from class: com.piaggio.bike.ui.home.HomeFragment$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HomeFragment.requestPermissionIfNeeded$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestPermissionIfNeeded$lambda$0(HomeFragment homeFragment) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(homeFragment), null, null, new HomeFragment$requestPermissionIfNeeded$1$1(homeFragment, null), 3, null);
        return Unit.INSTANCE;
    }
}

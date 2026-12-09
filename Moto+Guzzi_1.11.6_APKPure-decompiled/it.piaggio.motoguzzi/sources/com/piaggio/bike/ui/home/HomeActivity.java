package com.piaggio.bike.ui.home;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.viewbinding.ViewBinding;
import androidx.work.WorkManager;
import com.appdoit.utils.UtilsKt;
import com.appdoit.utils.resources.XRResourcesUtils;
import com.gigya.android.sdk.ui.plugin.PluginAuthEventDef;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.messaging.FirebaseMessaging;
import com.onesignal.OneSignal;
import com.onesignal.notifications.IPermissionObserver;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseActivity;
import com.piaggio.bike.base.BaseViewBindingActivity;
import com.piaggio.bike.base.IndicatorState;
import com.piaggio.bike.connection.event.ConnectionEvent;
import com.piaggio.bike.connection.event.VehicleInfoEvent;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.analytics.PiaggioAnalyticsKt;
import com.piaggio.bike.data.authentication.AuthenticationManager;
import com.piaggio.bike.data.entities.Country;
import com.piaggio.bike.data.entities.HomeMenuItem;
import com.piaggio.bike.data.events.AppStatusEvent;
import com.piaggio.bike.data.events.ChangeAppThemeEvent;
import com.piaggio.bike.data.events.DashboardStatusEvent;
import com.piaggio.bike.data.events.HomeTabsEvent;
import com.piaggio.bike.data.events.NavigatorVehicleConnect;
import com.piaggio.bike.data.featureflag.NavigatorLicenseFeatureFlag;
import com.piaggio.bike.data.hds.HDSManager;
import com.piaggio.bike.data.model.NavigatorLicense;
import com.piaggio.bike.data.permissions.AppPermissionManager;
import com.piaggio.bike.data.permissions.PermissionType;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.data.remote.entity.exception.HDSException;
import com.piaggio.bike.data.remote.entity.exception.NavigatorNotSupportedException;
import com.piaggio.bike.data.service.VehicleService;
import com.piaggio.bike.data.sos.SosManager;
import com.piaggio.bike.data.synchronization.SyncManager;
import com.piaggio.bike.data.vehicle.IDashboardConnector;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.data.worker.SOSFallReportWorker;
import com.piaggio.bike.database.entities.Vehicle;
import com.piaggio.bike.databinding.ActivityHomeBinding;
import com.piaggio.bike.databinding.BottomSheetHomeBinding;
import com.piaggio.bike.databinding.FragmentServiceBottomsheetIntroBinding;
import com.piaggio.bike.ui.ThemeUtils;
import com.piaggio.bike.ui.authentication.activity.AuthenticationActivity;
import com.piaggio.bike.ui.commons.DialogSettings;
import com.piaggio.bike.ui.commons.DialogsKt;
import com.piaggio.bike.ui.commons.WebViewActivity;
import com.piaggio.bike.ui.commons.dialog.MessageDialogKt;
import com.piaggio.bike.ui.community.CommunityFragment;
import com.piaggio.bike.ui.contacts.ContactsActivity;
import com.piaggio.bike.ui.device.DeviceConfigurationActivity;
import com.piaggio.bike.ui.home.connectionissue.ConnectionIssueActivity;
import com.piaggio.bike.ui.home.viewmodel.SosHomeViewModel;
import com.piaggio.bike.ui.informative.InformativeActivity;
import com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorActivity;
import com.piaggio.bike.ui.navigator.OpenMode;
import com.piaggio.bike.ui.navigator.detail.NavigatorLicenseDetailActivity;
import com.piaggio.bike.ui.navigator.main.NavigatorActivity;
import com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel;
import com.piaggio.bike.ui.reminder.ReminderActivity;
import com.piaggio.bike.ui.settings.SettingsActivity;
import com.piaggio.bike.ui.settings.backup.tutorial.dialog.TutorialBackupBottomSheetDialogFragment;
import com.piaggio.bike.ui.sos.SosEventActivity;
import com.piaggio.bike.ui.user.UserProfileFragment;
import com.piaggio.bike.ui.vehicle.configuration.VehicleDetailActivity;
import com.piaggio.bike.ui.vehicle.configuration.VehicleListFragment;
import com.piaggio.bike.ui.vehicle.features.VehicleFeaturesActivity;
import com.piaggio.bike.ui.vehicle.livetracking.LiveTrackingActivity;
import com.piaggio.bike.ui.vehicle.statistics.StatisticsFragment;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import com.piaggio.bike.utils.extension.ContextExtensionKt;
import com.piaggio.bike.utils.extension.LayoutInflateExtensionsKt;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import it.dtales.aprilia.navigator.NavigatorMap;
import it.dtales.aprilia.navigator.navigation.TurnByTurnManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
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
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import timber.log.Timber;

/* JADX INFO: compiled from: HomeActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¨\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u008f\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\u008f\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101H\u0016J\b\u00102\u001a\u00020/H\u0016J\u0010\u00103\u001a\u00020/2\u0006\u00104\u001a\u000205H\u0016J\b\u00106\u001a\u00020/H\u0016J\b\u00107\u001a\u00020/H\u0014J\b\u00108\u001a\u00020/H\u0014J\b\u00109\u001a\u00020/H\u0016J\u0010\u0010:\u001a\u00020/2\u0006\u0010;\u001a\u00020<H\u0016J\u0010\u0010=\u001a\u00020/2\u0006\u0010>\u001a\u00020?H\u0007J\u0010\u0010=\u001a\u00020/2\u0006\u0010>\u001a\u00020@H\u0007J\u0010\u0010=\u001a\u00020/2\u0006\u0010>\u001a\u00020AH\u0007J\u0010\u0010B\u001a\u00020/2\u0006\u0010>\u001a\u00020CH\u0007J\u0010\u0010B\u001a\u00020/2\u0006\u0010>\u001a\u00020DH\u0007J\u0010\u0010B\u001a\u00020/2\u0006\u0010>\u001a\u00020EH\u0007J\u0010\u0010F\u001a\u00020/2\u0006\u0010>\u001a\u00020GH\u0007J\u0010\u0010H\u001a\u00020/2\u0006\u0010>\u001a\u00020IH\u0007J\u0010\u0010J\u001a\u00020/2\u0006\u0010>\u001a\u00020KH\u0007J\u0010\u0010L\u001a\u00020/2\u0006\u0010>\u001a\u00020MH\u0007J\u0010\u0010N\u001a\u00020/2\u0006\u0010>\u001a\u00020OH\u0007J\u0010\u0010P\u001a\u00020/2\u0006\u0010>\u001a\u00020QH\u0007J\u0010\u0010R\u001a\u00020/2\u0006\u0010S\u001a\u00020TH\u0007J\u0010\u0010U\u001a\u00020/2\u0006\u0010>\u001a\u00020VH\u0007J\u0010\u0010W\u001a\u00020/2\u0006\u0010>\u001a\u00020XH\u0007J\u0010\u0010Y\u001a\u00020/2\u0006\u0010>\u001a\u00020ZH\u0007J\u0010\u0010[\u001a\u00020/2\u0006\u0010\\\u001a\u00020]H\u0007J\u0010\u0010^\u001a\u00020/2\u0006\u0010>\u001a\u00020_H\u0007J\b\u0010`\u001a\u00020/H\u0003J\u001a\u0010a\u001a\u00020/2\u0006\u0010b\u001a\u00020c2\b\b\u0002\u0010d\u001a\u00020eH\u0002J\b\u0010f\u001a\u00020/H\u0003J\u001e\u0010g\u001a\u00020\t2\u0006\u0010h\u001a\u00020\t2\f\u0010i\u001a\b\u0012\u0004\u0012\u00020k0jH\u0002J\b\u0010l\u001a\u00020/H\u0002J\b\u0010m\u001a\u00020eH\u0002J\b\u0010n\u001a\u00020eH\u0002J\b\u0010o\u001a\u00020/H\u0002J\b\u0010p\u001a\u00020/H\u0002J\u0010\u0010q\u001a\u00020/2\u0006\u0010r\u001a\u00020kH\u0017J\u0010\u0010s\u001a\u00020/2\u0006\u0010t\u001a\u00020uH\u0002J\b\u0010v\u001a\u00020/H\u0002J\u0010\u0010w\u001a\u00020/2\u0006\u0010b\u001a\u00020cH\u0002J\b\u0010x\u001a\u00020/H\u0002J\u0010\u0010y\u001a\u00020/2\u0006\u0010z\u001a\u00020{H\u0002J\u0012\u0010|\u001a\u00020/2\b\u0010}\u001a\u0004\u0018\u00010~H\u0002J\u0010\u0010\u007f\u001a\u00020/2\u0006\u0010b\u001a\u00020cH\u0002J\t\u0010\u0080\u0001\u001a\u00020/H\u0002J\t\u0010\u0081\u0001\u001a\u00020/H\u0002J\t\u0010\u0082\u0001\u001a\u00020/H\u0002J\t\u0010\u0083\u0001\u001a\u00020/H\u0002J\u0013\u0010\u0084\u0001\u001a\u00020/2\b\u0010\u0085\u0001\u001a\u00030\u0086\u0001H\u0002J\u0013\u0010\u0087\u0001\u001a\u00020/2\b\u0010\u0085\u0001\u001a\u00030\u0088\u0001H\u0002J\u0013\u0010\u0089\u0001\u001a\u00020/2\b\u0010\u0085\u0001\u001a\u00030\u008a\u0001H\u0002J\t\u0010\u008b\u0001\u001a\u00020/H\u0002J\t\u0010\u008c\u0001\u001a\u00020/H\u0002J\t\u0010\u008d\u0001\u001a\u00020/H\u0002J\t\u0010\u008e\u0001\u001a\u00020/H\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0015\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010$\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0011\u0010*\u001a\u00020+¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-¨\u0006\u0090\u0001"}, d2 = {"Lcom/piaggio/bike/ui/home/HomeActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivityHomeBinding;", "Lcom/piaggio/bike/ui/home/HomeMenuFragment$InteractionListener;", "<init>", "()V", "mBottomSheetDialog", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "menuItemPreviousIdSelected", "", "navigatorLicenseViewModel", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel;", "getNavigatorLicenseViewModel", "()Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel;", "navigatorLicenseViewModel$delegate", "Lkotlin/Lazy;", "sosHomeViewModel", "Lcom/piaggio/bike/ui/home/viewmodel/SosHomeViewModel;", "getSosHomeViewModel", "()Lcom/piaggio/bike/ui/home/viewmodel/SosHomeViewModel;", "sosHomeViewModel$delegate", "appPermissionManager", "Lcom/piaggio/bike/data/permissions/AppPermissionManager;", "getAppPermissionManager", "()Lcom/piaggio/bike/data/permissions/AppPermissionManager;", "setAppPermissionManager", "(Lcom/piaggio/bike/data/permissions/AppPermissionManager;)V", "requestNotificationPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "sosManager", "Lcom/piaggio/bike/data/sos/SosManager;", "getSosManager", "()Lcom/piaggio/bike/data/sos/SosManager;", "setSosManager", "(Lcom/piaggio/bike/data/sos/SosManager;)V", "hdsManager", "Lcom/piaggio/bike/data/hds/HDSManager;", "getHdsManager", "()Lcom/piaggio/bike/data/hds/HDSManager;", "setHdsManager", "(Lcom/piaggio/bike/data/hds/HDSManager;)V", "stackChangedListener", "Landroidx/fragment/app/FragmentManager$OnBackStackChangedListener;", "getStackChangedListener", "()Landroidx/fragment/app/FragmentManager$OnBackStackChangedListener;", "onActivityCreated", "", "savedInstanceState", "Landroid/os/Bundle;", "bindView", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "bindState", "onStart", "onResume", "onBackPressedActivity", "onErrorState", "error", "Lcom/piaggio/bike/base/IndicatorState$Error;", "onConnected", NotificationCompat.CATEGORY_EVENT, "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2$OnConnected;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp3$OnConnected;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4$OnConnected;", "onDisconnected", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2$OnDisconnected;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp3$OnDisconnected;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4$OnDisconnected;", "onIgnitionStatusChange", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp3$OnIgnitionStatusChanged;", "onExcessiveAuthenticationFailures", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp3$OnExcessiveAuthenticationFailures;", "onConnectionError", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4$OnConnectionError;", "onVehicleInfoInvalid", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4$OnVehicleInfoInvalid;", "onVehicleInfoRetrying", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4$OnVehicleInfoRetrying;", "onVehicleInfoRetrySucceeded", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4$OnVehicleInfoRetrySucceeded;", "onAppStatusChange", "appStatusEvent", "Lcom/piaggio/bike/data/events/AppStatusEvent;", "onChangeAppTheme", "Lcom/piaggio/bike/data/events/ChangeAppThemeEvent;", "onOpenHomeTab", "Lcom/piaggio/bike/data/events/HomeTabsEvent;", "onVehicleInfoUpdated", "Lcom/piaggio/bike/connection/event/VehicleInfoEvent$OnVehicleInfoUpdated;", "onDashboardStatusChange", "dbsEvent", "Lcom/piaggio/bike/data/events/DashboardStatusEvent;", "onNavigatorVehicleEvent", "Lcom/piaggio/bike/data/events/NavigatorVehicleConnect;", "showServiceFirstAccessBottomSheet", "setupFloatingActionButton", "appStatus", "Lcom/piaggio/bike/data/DataManager$AppStatus;", "forceHide", "", "setupNavigationBar", "getHomeMenuItemIndex", "homeMenuId", "menuItemList", "", "Lcom/piaggio/bike/data/entities/HomeMenuItem;", "onMainFabClick", "onMainFabLongClick", "showMissingBluetoothPermissionDialog", "setupAndShowBottomSheetDialog", "setupAndShowBottomSheetDialogActions", "onMenuItemClick", "menuItem", PluginAuthEventDef.LOGOUT, JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "checkNavigatorLicenseAtStartup", "checkNavigatorLicenseWhenAppStatusChange", "checkNavigatorLicenseAndRedirect", "navigateToLicenseDetail", "uiDestination", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiDestination$NavigatorLicenseDetail;", "handleLicenseChange", "navigatorLicense", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "checkBackupTutorialScreenWhenAuthenticated", "showRestoreRemindPopUp", "showForgetBluetoothDeviceGuideDialog", "showVehicleInfoInvalidDialog", "navigateToConnectionIssueScreen", "navigateToSosSendingEventScreen", "destination", "Lcom/piaggio/bike/ui/home/viewmodel/SosHomeViewModel$UiDestination$SosSendingEvent;", "navigateToSosSentEventScreen", "Lcom/piaggio/bike/ui/home/viewmodel/SosHomeViewModel$UiDestination$SosSentEvent;", "navigateToSosSentErrorEventScreen", "Lcom/piaggio/bike/ui/home/viewmodel/SosHomeViewModel$UiDestination$SosSentErrorEvent;", "requestPostNotificationPermission", "getFCMToken", "createContact", "onDestroy", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class HomeActivity extends Hilt_HomeActivity<ActivityHomeBinding> implements HomeMenuFragment.InteractionListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int HOME_ID = 101;
    private static final int REQUEST_CHECK_SETTINGS = 5549;

    @Inject
    public AppPermissionManager appPermissionManager;

    @Inject
    public HDSManager hdsManager;
    private BottomSheetDialog mBottomSheetDialog;
    private int menuItemPreviousIdSelected;

    /* JADX INFO: renamed from: navigatorLicenseViewModel$delegate, reason: from kotlin metadata */
    private final Lazy navigatorLicenseViewModel;
    private final ActivityResultLauncher<String> requestNotificationPermissionLauncher;

    /* JADX INFO: renamed from: sosHomeViewModel$delegate, reason: from kotlin metadata */
    private final Lazy sosHomeViewModel;

    @Inject
    public SosManager sosManager;
    private final FragmentManager.OnBackStackChangedListener stackChangedListener;

    /* JADX INFO: compiled from: HomeActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[DataManager.StartConnectionServiceResult.values().length];
            try {
                iArr[DataManager.StartConnectionServiceResult.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DataManager.StartConnectionServiceResult.BLUETOOTH_OFF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DataManager.StartConnectionServiceResult.GPS_OFF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[DataManager.AppStatus.values().length];
            try {
                iArr2[DataManager.AppStatus.GUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[DataManager.AppStatus.AUTHENTICATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[DataManager.AppStatus.VEHICLE_ASSOCIATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[DataManager.AppStatus.VEHICLE_CONNECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[HomeMenuItem.AppSection.values().length];
            try {
                iArr3[HomeMenuItem.AppSection.HOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[HomeMenuItem.AppSection.FUN.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[HomeMenuItem.AppSection.STATISTICS.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[HomeMenuItem.AppSection.USER_PROFILE.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[HomeMenuItem.AppSection.VEHICLE_MANAGEMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[HomeMenuItem.AppSection.DEVICE_MANAGEMENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[HomeMenuItem.AppSection.NOTIFICATIONS.ordinal()] = 7;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[HomeMenuItem.AppSection.REMINDERS.ordinal()] = 8;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[HomeMenuItem.AppSection.INFORMATIVE.ordinal()] = 9;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[HomeMenuItem.AppSection.CONTACTS.ordinal()] = 10;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[HomeMenuItem.AppSection.SETTINGS.ordinal()] = 11;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[HomeMenuItem.AppSection.SYNC.ordinal()] = 12;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[HomeMenuItem.AppSection.VEHICLE_FEATURES.ordinal()] = 13;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[HomeMenuItem.AppSection.DEALER_LOCATOR.ordinal()] = 14;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr3[HomeMenuItem.AppSection.NAVIGATOR_SUBSCRIPTION.ordinal()] = 15;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr3[HomeMenuItem.AppSection.LOGOUT.ordinal()] = 16;
            } catch (NoSuchFieldError unused23) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    @JvmStatic
    public static final void start(Context context) {
        INSTANCE.start(context);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: HomeActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityHomeBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivityHomeBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivityHomeBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivityHomeBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivityHomeBinding.inflate(p0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ ActivityHomeBinding access$getViewBinding(HomeActivity homeActivity) {
        return (ActivityHomeBinding) homeActivity.getViewBinding();
    }

    public HomeActivity() {
        super(AnonymousClass1.INSTANCE);
        final HomeActivity homeActivity = this;
        final Function0 function0 = null;
        this.navigatorLicenseViewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(NavigatorLicenseViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.home.HomeActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return homeActivity.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.home.HomeActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return homeActivity.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.home.HomeActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                return (function1 == null || (creationExtras = (CreationExtras) function1.invoke()) == null) ? homeActivity.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
        this.sosHomeViewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(SosHomeViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.home.HomeActivity$special$$inlined$viewModels$default$5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return homeActivity.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.home.HomeActivity$special$$inlined$viewModels$default$4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return homeActivity.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.home.HomeActivity$special$$inlined$viewModels$default$6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                return (function1 == null || (creationExtras = (CreationExtras) function1.invoke()) == null) ? homeActivity.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
        this.requestNotificationPermissionLauncher = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.piaggio.bike.ui.home.HomeActivity$$ExternalSyntheticLambda4
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                HomeActivity homeActivity2 = this.f$0;
                ((Boolean) obj).booleanValue();
                homeActivity2.getFCMToken();
            }
        });
        this.stackChangedListener = new FragmentManager.OnBackStackChangedListener() { // from class: com.piaggio.bike.ui.home.HomeActivity$$ExternalSyntheticLambda5
            @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
            public final void onBackStackChanged() {
                HomeActivity.stackChangedListener$lambda$0(this.f$0);
            }
        };
    }

    /* JADX INFO: compiled from: HomeActivity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/piaggio/bike/ui/home/HomeActivity$Companion;", "", "<init>", "()V", "HOME_ID", "", "REQUEST_CHECK_SETTINGS", "start", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final void start(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) HomeActivity.class));
        }
    }

    private final NavigatorLicenseViewModel getNavigatorLicenseViewModel() {
        return (NavigatorLicenseViewModel) this.navigatorLicenseViewModel.getValue();
    }

    private final SosHomeViewModel getSosHomeViewModel() {
        return (SosHomeViewModel) this.sosHomeViewModel.getValue();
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

    public final HDSManager getHdsManager() {
        HDSManager hDSManager = this.hdsManager;
        if (hDSManager != null) {
            return hDSManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hdsManager");
        return null;
    }

    public final void setHdsManager(HDSManager hDSManager) {
        Intrinsics.checkNotNullParameter(hDSManager, "<set-?>");
        this.hdsManager = hDSManager;
    }

    public final FragmentManager.OnBackStackChangedListener getStackChangedListener() {
        return this.stackChangedListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stackChangedListener$lambda$0(HomeActivity homeActivity) {
        Fragment fragmentFindFragmentById = homeActivity.getSupportFragmentManager().findFragmentById(R.id.home_content);
        if (fragmentFindFragmentById != null && !(fragmentFindFragmentById instanceof HomeFragment)) {
            homeActivity.setShouldOverrideOnBackPressed(true);
        } else {
            homeActivity.setShouldOverrideOnBackPressed(false);
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Timber.INSTANCE.d("AppStatus: " + DataManager.INSTANCE.getAppStatus(), new Object[0]);
        bindIndicatorEvent(getNavigatorLicenseViewModel());
        showServiceFirstAccessBottomSheet();
        checkNavigatorLicenseAtStartup();
        final StateFlow<NavigatorLicenseViewModel.UiState> uiState = getNavigatorLicenseViewModel().getUiState();
        HomeActivity homeActivity = this;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<NavigatorLicense>() { // from class: com.piaggio.bike.ui.home.HomeActivity$onActivityCreated$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super NavigatorLicense> flowCollector, Continuation continuation) {
                Object objCollect = uiState.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeActivity$onActivityCreated$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeActivity$onActivityCreated$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.home.HomeActivity$onActivityCreated$$inlined$map$1$2", f = "HomeActivity.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        NavigatorLicense navigatorLicense = ((NavigatorLicenseViewModel.UiState) obj).getNavigatorLicense();
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(navigatorLicense, anonymousClass1) == coroutine_suspended) {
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
        }), new C04732(this)), LifecycleOwnerKt.getLifecycleScope(homeActivity));
        final SharedFlow<NavigatorLicenseViewModel.UiDestination> uiDestination = getNavigatorLicenseViewModel().getUiDestination();
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.home.HomeActivity$onActivityCreated$$inlined$filterIsInstance$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = uiDestination.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeActivity$onActivityCreated$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeActivity$onActivityCreated$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.home.HomeActivity$onActivityCreated$$inlined$filterIsInstance$1$2", f = "HomeActivity.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof NavigatorLicenseViewModel.UiDestination.NavigatorLicenseDetail) {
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
        }, new C04743(this)), LifecycleOwnerKt.getLifecycleScope(homeActivity));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeActivity$onActivityCreated$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HomeActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C04732 extends AdaptedFunctionReference implements Function2<NavigatorLicense, Continuation<? super Unit>, Object>, SuspendFunction {
        C04732(Object obj) {
            super(2, obj, HomeActivity.class, "handleLicenseChange", "handleLicenseChange(Lcom/piaggio/bike/data/model/NavigatorLicense;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NavigatorLicense navigatorLicense, Continuation<? super Unit> continuation) {
            return HomeActivity.onActivityCreated$handleLicenseChange((HomeActivity) this.receiver, navigatorLicense, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object onActivityCreated$handleLicenseChange(HomeActivity homeActivity, NavigatorLicense navigatorLicense, Continuation continuation) {
        homeActivity.handleLicenseChange(navigatorLicense);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeActivity$onActivityCreated$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HomeActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C04743 extends AdaptedFunctionReference implements Function2<NavigatorLicenseViewModel.UiDestination.NavigatorLicenseDetail, Continuation<? super Unit>, Object>, SuspendFunction {
        C04743(Object obj) {
            super(2, obj, HomeActivity.class, "navigateToLicenseDetail", "navigateToLicenseDetail(Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiDestination$NavigatorLicenseDetail;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NavigatorLicenseViewModel.UiDestination.NavigatorLicenseDetail navigatorLicenseDetail, Continuation<? super Unit> continuation) {
            return HomeActivity.onActivityCreated$navigateToLicenseDetail((HomeActivity) this.receiver, navigatorLicenseDetail, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object onActivityCreated$navigateToLicenseDetail(HomeActivity homeActivity, NavigatorLicenseViewModel.UiDestination.NavigatorLicenseDetail navigatorLicenseDetail, Continuation continuation) {
        homeActivity.navigateToLicenseDetail(navigatorLicenseDetail);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void bindView() {
        requestPostNotificationPermission();
        FloatingActionButton floatingActionButton = ((ActivityHomeBinding) getViewBinding()).fab;
        floatingActionButton.setSupportImageTintMode(PorterDuff.Mode.MULTIPLY);
        floatingActionButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.home.HomeActivity$$ExternalSyntheticLambda18
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.onMainFabClick();
            }
        });
        this.mBottomSheetDialog = new BottomSheetDialog(this);
        setupNavigationBar();
        setupFloatingActionButton$default(this, DataManager.INSTANCE.getAppStatus(), false, 2, null);
        getSupportFragmentManager().addOnBackStackChangedListener(this.stackChangedListener);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
    }

    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void bindState() {
        final SharedFlow<SosHomeViewModel.UiDestination> uiDestination = getSosHomeViewModel().getUiDestination();
        HomeActivity homeActivity = this;
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.home.HomeActivity$bindState$$inlined$filterIsInstance$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = uiDestination.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeActivity$bindState$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeActivity$bindState$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.home.HomeActivity$bindState$$inlined$filterIsInstance$1$2", f = "HomeActivity.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof SosHomeViewModel.UiDestination.SosSendingEvent) {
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
        }, new C04681(this)), LifecycleOwnerKt.getLifecycleScope(homeActivity));
        final SharedFlow<SosHomeViewModel.UiDestination> uiDestination2 = getSosHomeViewModel().getUiDestination();
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.home.HomeActivity$bindState$$inlined$filterIsInstance$2
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = uiDestination2.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeActivity$bindState$$inlined$filterIsInstance$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeActivity$bindState$$inlined$filterIsInstance$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.home.HomeActivity$bindState$$inlined$filterIsInstance$2$2", f = "HomeActivity.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof SosHomeViewModel.UiDestination.SosSentEvent) {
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
        }, new AnonymousClass2(this)), LifecycleOwnerKt.getLifecycleScope(homeActivity));
        final SharedFlow<SosHomeViewModel.UiDestination> uiDestination3 = getSosHomeViewModel().getUiDestination();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<Object>() { // from class: com.piaggio.bike.ui.home.HomeActivity$bindState$$inlined$filterIsInstance$3
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = uiDestination3.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeActivity$bindState$$inlined$filterIsInstance$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeActivity$bindState$$inlined$filterIsInstance$3$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.home.HomeActivity$bindState$$inlined$filterIsInstance$3$2", f = "HomeActivity.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof SosHomeViewModel.UiDestination.SosSentErrorEvent) {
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
        }), new AnonymousClass3(this)), LifecycleOwnerKt.getLifecycleScope(homeActivity));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeActivity$bindState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HomeActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C04681 extends AdaptedFunctionReference implements Function2<SosHomeViewModel.UiDestination.SosSendingEvent, Continuation<? super Unit>, Object>, SuspendFunction {
        C04681(Object obj) {
            super(2, obj, HomeActivity.class, "navigateToSosSendingEventScreen", "navigateToSosSendingEventScreen(Lcom/piaggio/bike/ui/home/viewmodel/SosHomeViewModel$UiDestination$SosSendingEvent;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SosHomeViewModel.UiDestination.SosSendingEvent sosSendingEvent, Continuation<? super Unit> continuation) {
            return HomeActivity.bindState$navigateToSosSendingEventScreen((HomeActivity) this.receiver, sosSendingEvent, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$navigateToSosSendingEventScreen(HomeActivity homeActivity, SosHomeViewModel.UiDestination.SosSendingEvent sosSendingEvent, Continuation continuation) {
        homeActivity.navigateToSosSendingEventScreen(sosSendingEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeActivity$bindState$2, reason: invalid class name */
    /* JADX INFO: compiled from: HomeActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function2<SosHomeViewModel.UiDestination.SosSentEvent, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass2(Object obj) {
            super(2, obj, HomeActivity.class, "navigateToSosSentEventScreen", "navigateToSosSentEventScreen(Lcom/piaggio/bike/ui/home/viewmodel/SosHomeViewModel$UiDestination$SosSentEvent;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SosHomeViewModel.UiDestination.SosSentEvent sosSentEvent, Continuation<? super Unit> continuation) {
            return HomeActivity.bindState$navigateToSosSentEventScreen((HomeActivity) this.receiver, sosSentEvent, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$navigateToSosSentEventScreen(HomeActivity homeActivity, SosHomeViewModel.UiDestination.SosSentEvent sosSentEvent, Continuation continuation) {
        homeActivity.navigateToSosSentEventScreen(sosSentEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeActivity$bindState$3, reason: invalid class name */
    /* JADX INFO: compiled from: HomeActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function2<SosHomeViewModel.UiDestination.SosSentErrorEvent, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass3(Object obj) {
            super(2, obj, HomeActivity.class, "navigateToSosSentErrorEventScreen", "navigateToSosSentErrorEventScreen(Lcom/piaggio/bike/ui/home/viewmodel/SosHomeViewModel$UiDestination$SosSentErrorEvent;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SosHomeViewModel.UiDestination.SosSentErrorEvent sosSentErrorEvent, Continuation<? super Unit> continuation) {
            return HomeActivity.bindState$navigateToSosSentErrorEventScreen((HomeActivity) this.receiver, sosSentErrorEvent, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$navigateToSosSentErrorEventScreen(HomeActivity homeActivity, SosHomeViewModel.UiDestination.SosSentErrorEvent sosSentErrorEvent, Continuation continuation) {
        homeActivity.navigateToSosSentErrorEventScreen(sosSentErrorEvent);
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        showRestoreRemindPopUp();
        checkBackupTutorialScreenWhenAuthenticated(DataManager.INSTANCE.getAppStatus());
        getSosHomeViewModel().action(SosHomeViewModel.UiAction.CheckSosEvents.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        IDashboardConnector dashboardConnector;
        super.onResume();
        if (DataManager.INSTANCE.getAppStatus() != DataManager.AppStatus.VEHICLE_ASSOCIATED || (dashboardConnector = DataManager.INSTANCE.getDashboardConnector()) == null || dashboardConnector.getIsConnected() || showMissingBluetoothPermissionDialog() || !getAppPermissionManager().locationPermissionIsGranted()) {
            return;
        }
        FloatingActionButton fab = ((ActivityHomeBinding) getViewBinding()).fab;
        Intrinsics.checkNotNullExpressionValue(fab, "fab");
        ViewExtensionKt.disable(fab);
        try {
            DataManager.INSTANCE.startConnectionService(new Function2() { // from class: com.piaggio.bike.ui.home.HomeActivity$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeActivity.onResume$lambda$0(this.f$0, (DataManager.StartConnectionServiceResult) obj, (ResolvableApiException) obj2);
                }
            });
        } finally {
            FloatingActionButton fab2 = ((ActivityHomeBinding) getViewBinding()).fab;
            Intrinsics.checkNotNullExpressionValue(fab2, "fab");
            ViewExtensionKt.enable(fab2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit onResume$lambda$0(HomeActivity homeActivity, DataManager.StartConnectionServiceResult result, ResolvableApiException resolvableApiException) {
        Intrinsics.checkNotNullParameter(result, "result");
        FloatingActionButton fab = ((ActivityHomeBinding) homeActivity.getViewBinding()).fab;
        Intrinsics.checkNotNullExpressionValue(fab, "fab");
        ViewExtensionKt.enable(fab);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseActivity
    public void onBackPressedActivity() {
        ((ActivityHomeBinding) getViewBinding()).bottomNavigation.setSelectedItemId(101);
        ActivityExtensionKt.replaceFragmentWithAnimation$default(this, R.id.home_content, HomeFragment.INSTANCE.newInstance(), null, false, 12, null);
    }

    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void onErrorState(IndicatorState.Error error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (error.getThrowable() instanceof NavigatorNotSupportedException) {
            dismissWaitDialog();
            String string = getString(R.string.navigator_license_status_unsupported_vehicle_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(R.string.navigator_license_status_unsupported_vehicle_message);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            BaseViewBindingActivity.showErrorDialog$default(this, string, string2, null, 4, null);
            return;
        }
        super.onErrorState(error);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onConnected(ConnectionEvent.Pmp2.OnConnected event) {
        Intrinsics.checkNotNullParameter(event, "event");
        dismissWaitDialog();
        DialogsKt.showToast$default(this, R.string.home_toast_connected_message, 0, 2, (Object) null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onConnected(ConnectionEvent.Pmp3.OnConnected event) {
        Intrinsics.checkNotNullParameter(event, "event");
        dismissWaitDialog();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onConnected(ConnectionEvent.Pmp4.OnConnected event) {
        Intrinsics.checkNotNullParameter(event, "event");
        dismissWaitDialog();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDisconnected(ConnectionEvent.Pmp2.OnDisconnected event) {
        Intrinsics.checkNotNullParameter(event, "event");
        dismissWaitDialog();
        DialogsKt.showToast$default(this, R.string.home_toast_disconnected_message, 0, 2, (Object) null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDisconnected(ConnectionEvent.Pmp3.OnDisconnected event) {
        Intrinsics.checkNotNullParameter(event, "event");
        dismissWaitDialog();
        setupFloatingActionButton$default(this, DataManager.INSTANCE.getAppStatus(), false, 2, null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDisconnected(ConnectionEvent.Pmp4.OnDisconnected event) {
        Intrinsics.checkNotNullParameter(event, "event");
        dismissWaitDialog();
        setupFloatingActionButton$default(this, DataManager.INSTANCE.getAppStatus(), false, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onIgnitionStatusChange(ConnectionEvent.Pmp3.OnIgnitionStatusChanged event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Timber.INSTANCE.d("onIgnitionStatusChange: " + event.getOn(), new Object[0]);
        if (event.getOn()) {
            ((ActivityHomeBinding) getViewBinding()).fab.setImageResource(R.drawable.ic_action_livetracking);
        } else {
            ((ActivityHomeBinding) getViewBinding()).fab.setImageResource(R.drawable.ic_fab_connected);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onExcessiveAuthenticationFailures(ConnectionEvent.Pmp3.OnExcessiveAuthenticationFailures event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Timber.INSTANCE.d("onAuthenticationFailed", new Object[0]);
        if (getIsActive()) {
            dismissWaitDialog();
            showForgetBluetoothDeviceGuideDialog();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onConnectionError(ConnectionEvent.Pmp4.OnConnectionError event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Timber.INSTANCE.d("PMP4: OnConnectionError " + event.getErrorCode(), new Object[0]);
        if (getIsActive()) {
            dismissWaitDialog();
            showForgetBluetoothDeviceGuideDialog();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVehicleInfoInvalid(ConnectionEvent.Pmp4.OnVehicleInfoInvalid event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Timber.INSTANCE.d("PMP4: OnVehicleInfoInvalid", new Object[0]);
        FloatingActionButton fab = ((ActivityHomeBinding) getViewBinding()).fab;
        Intrinsics.checkNotNullExpressionValue(fab, "fab");
        ViewExtensionKt.enable(fab);
        if (getIsActive()) {
            dismissWaitDialog();
            showVehicleInfoInvalidDialog();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVehicleInfoRetrying(ConnectionEvent.Pmp4.OnVehicleInfoRetrying event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Timber.INSTANCE.d("PMP4: OnVehicleInfoRetrying", new Object[0]);
        FloatingActionButton fab = ((ActivityHomeBinding) getViewBinding()).fab;
        Intrinsics.checkNotNullExpressionValue(fab, "fab");
        ViewExtensionKt.disable(fab);
        if (getIsActive()) {
            BaseActivity.showWaitDialog$default(this, 0, false, null, null, false, 31, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVehicleInfoRetrySucceeded(ConnectionEvent.Pmp4.OnVehicleInfoRetrySucceeded event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Timber.INSTANCE.d("PMP4: OnVehicleInfoRetrySucceeded", new Object[0]);
        FloatingActionButton fab = ((ActivityHomeBinding) getViewBinding()).fab;
        Intrinsics.checkNotNullExpressionValue(fab, "fab");
        ViewExtensionKt.enable(fab);
        if (getIsActive()) {
            dismissWaitDialog();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAppStatusChange(AppStatusEvent appStatusEvent) {
        Intrinsics.checkNotNullParameter(appStatusEvent, "appStatusEvent");
        Timber.INSTANCE.d("onAppStatusChange: " + appStatusEvent.getAppStatus(), new Object[0]);
        setupFloatingActionButton$default(this, appStatusEvent.getAppStatus(), false, 2, null);
        checkNavigatorLicenseWhenAppStatusChange(appStatusEvent.getAppStatus());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onChangeAppTheme(ChangeAppThemeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        HomeActivity homeActivity = this;
        ThemeUtils.INSTANCE.setupTheme(homeActivity);
        getWindow().setStatusBarColor(ContextExtensionKt.getColorFromAttr$default(homeActivity, androidx.appcompat.R.attr.colorPrimaryDark, null, false, 6, null));
        ((ActivityHomeBinding) getViewBinding()).bottomNavigation.setItemIconTintList(ContextCompat.getColorStateList(homeActivity, R.color.home_navigation_bar_item_selector));
        ((ActivityHomeBinding) getViewBinding()).bottomNavigation.setItemTextColor(ContextCompat.getColorStateList(homeActivity, R.color.home_navigation_bar_item_selector));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onOpenHomeTab(HomeTabsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!(event instanceof HomeTabsEvent.OpenHomeTab)) {
            throw new NoWhenBranchMatchedException();
        }
        if (((ActivityHomeBinding) getViewBinding()).bottomNavigation.getSelectedItemId() == 101) {
            getAppPermissionManager().setNeedRequestPermissionAfterBikeRegister(true);
        } else {
            ((ActivityHomeBinding) getViewBinding()).bottomNavigation.setSelectedItemId(101);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVehicleInfoUpdated(VehicleInfoEvent.OnVehicleInfoUpdated event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ((ActivityHomeBinding) getViewBinding()).bottomNavigation.getMenu().clear();
        setupNavigationBar();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDashboardStatusChange(DashboardStatusEvent dbsEvent) {
        Intrinsics.checkNotNullParameter(dbsEvent, "dbsEvent");
        ((ActivityHomeBinding) getViewBinding()).bottomNavigation.getMenu().clear();
        setupNavigationBar();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNavigatorVehicleEvent(NavigatorVehicleConnect event) {
        Boolean hasNavigator;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zBooleanValue = false;
        Timber.INSTANCE.d("[ST] onNavigatorVehicleEvent in HomeActivity", new Object[0]);
        NavigatorMap sharedInstance = NavigatorMap.INSTANCE.getSharedInstance();
        Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
        if (associatedVehicle != null && (hasNavigator = associatedVehicle.getHasNavigator()) != null) {
            zBooleanValue = hasNavigator.booleanValue();
        }
        sharedInstance.onVehicleConnect(zBooleanValue, this);
    }

    private final void showServiceFirstAccessBottomSheet() {
        if (PersistentPreferences.INSTANCE.getVehicleServiceFirstInstall()) {
            View viewFindViewById = findViewById(android.R.id.content);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewBinding viewBindingInflate = LayoutInflateExtensionsKt.inflate((ViewGroup) viewFindViewById, HomeActivity$showServiceFirstAccessBottomSheet$bottomSheetInfoBinding$1.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(viewBindingInflate, "inflate(...)");
            FragmentServiceBottomsheetIntroBinding fragmentServiceBottomsheetIntroBinding = (FragmentServiceBottomsheetIntroBinding) viewBindingInflate;
            final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this);
            fragmentServiceBottomsheetIntroBinding.serviceBottomSheetIntroGoToVehicles.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.home.HomeActivity$$ExternalSyntheticLambda14
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeActivity.showServiceFirstAccessBottomSheet$lambda$0(bottomSheetDialog, this, view);
                }
            });
            fragmentServiceBottomsheetIntroBinding.serviceBottomSheetIntroOkButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.home.HomeActivity$$ExternalSyntheticLambda15
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    bottomSheetDialog.dismiss();
                }
            });
            bottomSheetDialog.setContentView(fragmentServiceBottomsheetIntroBinding.getRoot());
            bottomSheetDialog.show();
            PersistentPreferences.INSTANCE.setVehicleServiceFirstInstall(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showServiceFirstAccessBottomSheet$lambda$0(BottomSheetDialog bottomSheetDialog, HomeActivity homeActivity, View view) {
        bottomSheetDialog.dismiss();
        ActivityExtensionKt.replaceFragmentWithAnimation$default(homeActivity, R.id.home_content, VehicleListFragment.INSTANCE.newInstance(), null, false, 12, null);
        ((ActivityHomeBinding) homeActivity.getViewBinding()).bottomNavigation.setSelectedItemId(105);
    }

    static /* synthetic */ void setupFloatingActionButton$default(HomeActivity homeActivity, DataManager.AppStatus appStatus, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        homeActivity.setupFloatingActionButton(appStatus, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setupFloatingActionButton(DataManager.AppStatus appStatus, boolean forceHide) {
        VehicleModel associatedVehicleModel;
        if (forceHide) {
            ((ActivityHomeBinding) getViewBinding()).fab.hide();
            return;
        }
        if (appStatus.isGuestState()) {
            ((ActivityHomeBinding) getViewBinding()).fab.hide();
            return;
        }
        if (appStatus.isAuthenticatedState()) {
            ((ActivityHomeBinding) getViewBinding()).fab.setImageResource(R.drawable.ic_fab_pair);
            ((ActivityHomeBinding) getViewBinding()).fab.show();
            return;
        }
        if (appStatus.isVehicleAssociatedState()) {
            ((ActivityHomeBinding) getViewBinding()).fab.setImageResource(R.drawable.ic_fab_not_connected);
            ((ActivityHomeBinding) getViewBinding()).fab.show();
            return;
        }
        if (appStatus.isVehicleConnectedState()) {
            if (!ActivityExtensionKt.isServiceRunning(this, VehicleService.class)) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.piaggio.bike.ui.home.HomeActivity$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        HomeActivity.setupFloatingActionButton$lambda$0();
                    }
                }, 2000L);
            }
            VehicleModel associatedVehicleModel2 = DataManager.INSTANCE.getAssociatedVehicleModel();
            if (associatedVehicleModel2 != null && associatedVehicleModel2.canManageDevices() && (associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel()) != null && associatedVehicleModel.getDisplayHandleDevices()) {
                ((ActivityHomeBinding) getViewBinding()).fab.setImageResource(R.drawable.ic_fab_connected);
            } else {
                IDashboardConnector dashboardConnector = DataManager.INSTANCE.getDashboardConnector();
                if ((dashboardConnector != null ? dashboardConnector.getIgnitionOn() : null) == null) {
                    ((ActivityHomeBinding) getViewBinding()).fab.setImageResource(R.drawable.ic_action_livetracking);
                } else {
                    IDashboardConnector dashboardConnector2 = DataManager.INSTANCE.getDashboardConnector();
                    if (dashboardConnector2 != null ? Intrinsics.areEqual((Object) dashboardConnector2.getIgnitionOn(), (Object) true) : false) {
                        ((ActivityHomeBinding) getViewBinding()).fab.setImageResource(R.drawable.ic_action_livetracking);
                    } else {
                        ((ActivityHomeBinding) getViewBinding()).fab.setImageResource(R.drawable.ic_fab_connected);
                    }
                }
            }
            ((ActivityHomeBinding) getViewBinding()).fab.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupFloatingActionButton$lambda$0() {
        IDashboardConnector dashboardConnector = DataManager.INSTANCE.getDashboardConnector();
        if (dashboardConnector != null) {
            dashboardConnector.disconnect();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setupNavigationBar() {
        final List<HomeMenuItem> homeMenuItemList = DataManager.INSTANCE.getHomeMenuItemList();
        IntRange intRange = new IntRange(0, 3);
        ArrayList<HomeMenuItem> arrayList = new ArrayList();
        Iterator<Integer> it2 = intRange.iterator();
        while (it2.hasNext()) {
            HomeMenuItem homeMenuItem = (HomeMenuItem) CollectionsKt.getOrNull(homeMenuItemList, ((IntIterator) it2).nextInt());
            if (homeMenuItem != null) {
                arrayList.add(homeMenuItem);
            }
        }
        for (HomeMenuItem homeMenuItem2 : arrayList) {
            HomeActivity homeActivity = this;
            ((ActivityHomeBinding) getViewBinding()).bottomNavigation.getMenu().add(0, homeMenuItem2.getId(), 0, XRResourcesUtils.INSTANCE.getStringResourceByName(homeActivity, homeMenuItem2.getLocalizedStringKey(), homeMenuItem2.getLocalizedStringKey())).setIcon(XRResourcesUtils.INSTANCE.getDrawableResourceIdFromName(homeActivity, homeMenuItem2.getIconName()));
        }
        ((ActivityHomeBinding) getViewBinding()).bottomNavigation.getMenu().add(0, 4, 0, R.string.home_menu_item_other).setIcon(R.drawable.ic_menu);
        ((ActivityHomeBinding) getViewBinding()).bottomNavigation.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() { // from class: com.piaggio.bike.ui.home.HomeActivity$$ExternalSyntheticLambda17
            @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                return HomeActivity.setupNavigationBar$lambda$2(this.f$0, homeMenuItemList, menuItem);
            }
        });
        ((ActivityHomeBinding) getViewBinding()).bottomNavigation.setSelectedItemId(101);
        setShouldOverrideOnBackPressed(false);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C04774(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setupNavigationBar$lambda$2(HomeActivity homeActivity, List list, MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        if (menuItem.getItemId() == homeActivity.menuItemPreviousIdSelected) {
            return false;
        }
        if (menuItem.getItemId() == 4) {
            homeActivity.setShouldOverrideOnBackPressed(true);
            HomeMenuFragment homeMenuFragmentNewInstance = HomeMenuFragment.INSTANCE.newInstance(list.subList(4, list.size()));
            ActivityExtensionKt.replaceFragment(homeActivity, R.id.home_content, homeMenuFragmentNewInstance, homeMenuFragmentNewInstance.getClass().getName(), R.anim.fade_in, R.anim.fade_out, R.anim.fade_in, R.anim.fade_out, false);
        } else {
            homeActivity.onMenuItemClick((HomeMenuItem) list.get(homeActivity.getHomeMenuItemIndex(menuItem.getItemId(), list)));
        }
        homeActivity.menuItemPreviousIdSelected = menuItem.getItemId();
        return true;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeActivity$setupNavigationBar$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HomeActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.home.HomeActivity$setupNavigationBar$4", f = "HomeActivity.kt", i = {}, l = {594}, m = "invokeSuspend", n = {}, nl = {595}, s = {}, v = 2)
    static final class C04774 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C04774(Continuation<? super C04774> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeActivity.this.new C04774(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04774) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(100L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            HomeActivity.access$getViewBinding(HomeActivity.this).bottomNavigation.getMenu().getItem(0).setChecked(true);
            return Unit.INSTANCE;
        }
    }

    private final int getHomeMenuItemIndex(int homeMenuId, List<HomeMenuItem> menuItemList) {
        int size = menuItemList.size();
        for (int i = 0; i < size; i++) {
            if (homeMenuId == menuItemList.get(i).getId()) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:39:0x008c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0098  */
    /* JADX WARN: Code duplicated, block: B:42:0x009c  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onMainFabClick() {
        BottomSheetDialog bottomSheetDialog;
        int i = WhenMappings.$EnumSwitchMapping$1[DataManager.INSTANCE.getAppStatus().ordinal()];
        if (i == 1) {
            AuthenticationActivity.INSTANCE.start(this);
        } else if (i == 2) {
            VehicleDetailActivity.INSTANCE.start(this);
        } else if (i != 3) {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            IDashboardConnector dashboardConnector = DataManager.INSTANCE.getDashboardConnector();
            BottomSheetDialog bottomSheetDialog2 = null;
            if ((dashboardConnector != null ? dashboardConnector.getIgnitionOn() : null) != null) {
                IDashboardConnector dashboardConnector2 = DataManager.INSTANCE.getDashboardConnector();
                if (dashboardConnector2 != null ? Intrinsics.areEqual((Object) dashboardConnector2.getIgnitionOn(), (Object) false) : false) {
                    setupAndShowBottomSheetDialogActions();
                } else {
                    LiveTrackingActivity.Companion.start$default(LiveTrackingActivity.INSTANCE, this, false, 2, null);
                    BottomSheetDialog bottomSheetDialog3 = this.mBottomSheetDialog;
                    if (bottomSheetDialog3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mBottomSheetDialog");
                    } else {
                        bottomSheetDialog2 = bottomSheetDialog3;
                    }
                    bottomSheetDialog2.hide();
                    PiaggioAnalyticsKt.logHomeLiveTrackingButtonClick(getFirebaseAnalytics());
                }
            } else {
                VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
                if (associatedVehicleModel != null && associatedVehicleModel.canManageDevices()) {
                    VehicleModel associatedVehicleModel2 = DataManager.INSTANCE.getAssociatedVehicleModel();
                    if (associatedVehicleModel2 != null && associatedVehicleModel2.getDisplayHandleDevices()) {
                        setupAndShowBottomSheetDialog();
                    } else {
                        LiveTrackingActivity.Companion.start$default(LiveTrackingActivity.INSTANCE, this, false, 2, null);
                        bottomSheetDialog = this.mBottomSheetDialog;
                        if (bottomSheetDialog == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mBottomSheetDialog");
                        } else {
                            bottomSheetDialog2 = bottomSheetDialog;
                        }
                        bottomSheetDialog2.hide();
                        PiaggioAnalyticsKt.logHomeLiveTrackingButtonClick(getFirebaseAnalytics());
                    }
                } else {
                    LiveTrackingActivity.Companion.start$default(LiveTrackingActivity.INSTANCE, this, false, 2, null);
                    bottomSheetDialog = this.mBottomSheetDialog;
                    if (bottomSheetDialog == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mBottomSheetDialog");
                    } else {
                        bottomSheetDialog2 = bottomSheetDialog;
                    }
                    bottomSheetDialog2.hide();
                    PiaggioAnalyticsKt.logHomeLiveTrackingButtonClick(getFirebaseAnalytics());
                }
            }
        } else if (!showMissingBluetoothPermissionDialog() && getAppPermissionManager().locationPermissionIsGranted()) {
            FloatingActionButton fab = ((ActivityHomeBinding) getViewBinding()).fab;
            Intrinsics.checkNotNullExpressionValue(fab, "fab");
            ViewExtensionKt.disable(fab);
            DataManager.INSTANCE.startConnectionService(new Function2() { // from class: com.piaggio.bike.ui.home.HomeActivity$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeActivity.onMainFabClick$lambda$0(this.f$0, (DataManager.StartConnectionServiceResult) obj, (ResolvableApiException) obj2);
                }
            });
        }
        PiaggioAnalyticsKt.logHomeActionButtonClick(getFirebaseAnalytics());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit onMainFabClick$lambda$0(HomeActivity homeActivity, DataManager.StartConnectionServiceResult result, ResolvableApiException resolvableApiException) throws IntentSender.SendIntentException {
        Intrinsics.checkNotNullParameter(result, "result");
        FloatingActionButton fab = ((ActivityHomeBinding) homeActivity.getViewBinding()).fab;
        Intrinsics.checkNotNullExpressionValue(fab, "fab");
        ViewExtensionKt.enable(fab);
        int i = WhenMappings.$EnumSwitchMapping$0[result.ordinal()];
        if (i == 1) {
            homeActivity.showWaitDialog(1, false, homeActivity.getString(R.string.home_connection_wait_for_connection), new Function1() { // from class: com.piaggio.bike.ui.home.HomeActivity$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HomeActivity.onMainFabClick$lambda$0$0((DialogInterface) obj);
                }
            }, false);
        } else if (i == 2) {
            DialogsKt.showToast$default(homeActivity, "Your Bluetooth is off. Turn on it and try to reconnect!", 0, 2, (Object) null);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            if (resolvableApiException != null) {
                resolvableApiException.startResolutionForResult(homeActivity, REQUEST_CHECK_SETTINGS);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMainFabClick$lambda$0$0(DialogInterface it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        DataManager.INSTANCE.forceDisconnect();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean onMainFabLongClick() {
        DataManager.INSTANCE.forceDisconnect();
        return true;
    }

    private final boolean showMissingBluetoothPermissionDialog() {
        if (Build.VERSION.SDK_INT <= 30) {
            return false;
        }
        HomeActivity homeActivity = this;
        if (ContextCompat.checkSelfPermission(homeActivity, "android.permission.BLUETOOTH_CONNECT") == 0) {
            return false;
        }
        MessageDialogKt.createMessageDialog$default(homeActivity, getString(R.string.missingBluetoothPermissionTitle), getString(R.string.missingBluetoothPermissionText), new Function0() { // from class: com.piaggio.bike.ui.home.HomeActivity$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HomeActivity.showMissingBluetoothPermissionDialog$lambda$0(this.f$0);
            }
        }, (Function0) null, 16, (Object) null).show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showMissingBluetoothPermissionDialog$lambda$0(HomeActivity homeActivity) {
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        Uri uriFromParts = Uri.fromParts("package", homeActivity.getPackageName(), null);
        Intrinsics.checkNotNullExpressionValue(uriFromParts, "fromParts(...)");
        intent.setData(uriFromParts);
        homeActivity.startActivity(intent);
        return Unit.INSTANCE;
    }

    private final void setupAndShowBottomSheetDialog() {
        VehicleModel associatedVehicleModel;
        BottomSheetHomeBinding bottomSheetHomeBindingInflate = BottomSheetHomeBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(bottomSheetHomeBindingInflate, "inflate(...)");
        bottomSheetHomeBindingInflate.firstButton.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.ic_action_navigator, 0, 0);
        bottomSheetHomeBindingInflate.secondButton.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.ic_action_livetracking, 0, 0);
        bottomSheetHomeBindingInflate.thirdButton.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.ic_action_manage_devices, 0, 0);
        if (!NavigatorLicenseFeatureFlag.INSTANCE.getInstance().isEnabled()) {
            bottomSheetHomeBindingInflate.firstButton.setVisibility(8);
            bottomSheetHomeBindingInflate.getRoot().setWeightSum(bottomSheetHomeBindingInflate.getRoot().getWeightSum() - 1);
        }
        VehicleModel associatedVehicleModel2 = DataManager.INSTANCE.getAssociatedVehicleModel();
        if ((associatedVehicleModel2 != null && !associatedVehicleModel2.canManageDevices()) || ((associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel()) != null && !associatedVehicleModel.getDisplayHandleDevices())) {
            bottomSheetHomeBindingInflate.thirdButton.setVisibility(8);
            bottomSheetHomeBindingInflate.getRoot().setWeightSum(bottomSheetHomeBindingInflate.getRoot().getWeightSum() - 1);
        }
        bottomSheetHomeBindingInflate.secondButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.home.HomeActivity$$ExternalSyntheticLambda19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeActivity.setupAndShowBottomSheetDialog$lambda$0(this.f$0, view);
            }
        });
        if (!DataManager.INSTANCE.isChineseUser()) {
            bottomSheetHomeBindingInflate.firstButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.home.HomeActivity$$ExternalSyntheticLambda20
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeActivity.setupAndShowBottomSheetDialog$lambda$1(this.f$0, view);
                }
            });
        } else {
            bottomSheetHomeBindingInflate.firstButton.setVisibility(8);
            bottomSheetHomeBindingInflate.getRoot().setWeightSum(bottomSheetHomeBindingInflate.getRoot().getWeightSum() - 1);
        }
        bottomSheetHomeBindingInflate.thirdButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.home.HomeActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeActivity.setupAndShowBottomSheetDialog$lambda$2(this.f$0, view);
            }
        });
        BottomSheetDialog bottomSheetDialog = this.mBottomSheetDialog;
        BottomSheetDialog bottomSheetDialog2 = null;
        if (bottomSheetDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBottomSheetDialog");
            bottomSheetDialog = null;
        }
        bottomSheetDialog.setContentView(bottomSheetHomeBindingInflate.getRoot());
        BottomSheetDialog bottomSheetDialog3 = this.mBottomSheetDialog;
        if (bottomSheetDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBottomSheetDialog");
        } else {
            bottomSheetDialog2 = bottomSheetDialog3;
        }
        bottomSheetDialog2.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupAndShowBottomSheetDialog$lambda$0(HomeActivity homeActivity, View view) {
        BottomSheetDialog bottomSheetDialog = null;
        LiveTrackingActivity.Companion.start$default(LiveTrackingActivity.INSTANCE, homeActivity, false, 2, null);
        BottomSheetDialog bottomSheetDialog2 = homeActivity.mBottomSheetDialog;
        if (bottomSheetDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBottomSheetDialog");
        } else {
            bottomSheetDialog = bottomSheetDialog2;
        }
        bottomSheetDialog.hide();
        PiaggioAnalyticsKt.logHomeLiveTrackingButtonClick(homeActivity.getFirebaseAnalytics());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupAndShowBottomSheetDialog$lambda$1(HomeActivity homeActivity, View view) {
        NavigatorActivity.Companion.start$default(NavigatorActivity.INSTANCE, homeActivity, OpenMode.Normal.INSTANCE, 0, 4, null);
        BottomSheetDialog bottomSheetDialog = homeActivity.mBottomSheetDialog;
        if (bottomSheetDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBottomSheetDialog");
            bottomSheetDialog = null;
        }
        bottomSheetDialog.hide();
        PiaggioAnalyticsKt.logHomeNavigatorButtonClick(homeActivity.getFirebaseAnalytics());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupAndShowBottomSheetDialog$lambda$2(HomeActivity homeActivity, View view) {
        homeActivity.startActivity(new Intent(homeActivity, (Class<?>) DeviceConfigurationActivity.class));
        BottomSheetDialog bottomSheetDialog = homeActivity.mBottomSheetDialog;
        if (bottomSheetDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBottomSheetDialog");
            bottomSheetDialog = null;
        }
        bottomSheetDialog.hide();
        PiaggioAnalyticsKt.logHomeDevicesButtonClick(homeActivity.getFirebaseAnalytics());
    }

    private final void setupAndShowBottomSheetDialogActions() {
        BottomSheetHomeBinding bottomSheetHomeBindingInflate = BottomSheetHomeBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(bottomSheetHomeBindingInflate, "inflate(...)");
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        if (associatedVehicleModel != null && !associatedVehicleModel.hasSeatOpener()) {
            bottomSheetHomeBindingInflate.firstButton.setVisibility(8);
            bottomSheetHomeBindingInflate.getRoot().setWeightSum(bottomSheetHomeBindingInflate.getRoot().getWeightSum() - 1);
        } else {
            bottomSheetHomeBindingInflate.firstButton.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.fab_seat_opener, 0, 0);
            bottomSheetHomeBindingInflate.firstButton.setText("Seat Opener");
            bottomSheetHomeBindingInflate.firstButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.home.HomeActivity$$ExternalSyntheticLambda9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeActivity.setupAndShowBottomSheetDialogActions$lambda$0(this.f$0, view);
                }
            });
        }
        bottomSheetHomeBindingInflate.secondButton.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.fab_find_my_bike, 0, 0);
        bottomSheetHomeBindingInflate.secondButton.setText("Find Me");
        bottomSheetHomeBindingInflate.secondButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.home.HomeActivity$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeActivity.setupAndShowBottomSheetDialogActions$lambda$1(this.f$0, view);
            }
        });
        VehicleModel associatedVehicleModel2 = DataManager.INSTANCE.getAssociatedVehicleModel();
        if (associatedVehicleModel2 != null && associatedVehicleModel2.enableFollowMe()) {
            bottomSheetHomeBindingInflate.thirdButton.setVisibility(0);
            bottomSheetHomeBindingInflate.thirdButton.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.fab_follow_me, 0, 0);
            bottomSheetHomeBindingInflate.thirdButton.setText("Follow Me");
            bottomSheetHomeBindingInflate.thirdButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.home.HomeActivity$$ExternalSyntheticLambda12
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeActivity.setupAndShowBottomSheetDialogActions$lambda$2(this.f$0, view);
                }
            });
        } else {
            bottomSheetHomeBindingInflate.thirdButton.setVisibility(8);
        }
        BottomSheetDialog bottomSheetDialog = this.mBottomSheetDialog;
        BottomSheetDialog bottomSheetDialog2 = null;
        if (bottomSheetDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBottomSheetDialog");
            bottomSheetDialog = null;
        }
        bottomSheetDialog.setContentView(bottomSheetHomeBindingInflate.getRoot());
        BottomSheetDialog bottomSheetDialog3 = this.mBottomSheetDialog;
        if (bottomSheetDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBottomSheetDialog");
        } else {
            bottomSheetDialog2 = bottomSheetDialog3;
        }
        bottomSheetDialog2.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupAndShowBottomSheetDialogActions$lambda$0(HomeActivity homeActivity, View view) {
        IDashboardConnector dashboardConnector = DataManager.INSTANCE.getDashboardConnector();
        if (dashboardConnector != null) {
            dashboardConnector.action(IDashboardConnector.Action.OPEN_SEAT);
        }
        BottomSheetDialog bottomSheetDialog = homeActivity.mBottomSheetDialog;
        if (bottomSheetDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBottomSheetDialog");
            bottomSheetDialog = null;
        }
        bottomSheetDialog.hide();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupAndShowBottomSheetDialogActions$lambda$1(HomeActivity homeActivity, View view) {
        IDashboardConnector dashboardConnector = DataManager.INSTANCE.getDashboardConnector();
        if (dashboardConnector != null) {
            dashboardConnector.action(IDashboardConnector.Action.FIND_ME);
        }
        BottomSheetDialog bottomSheetDialog = homeActivity.mBottomSheetDialog;
        if (bottomSheetDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBottomSheetDialog");
            bottomSheetDialog = null;
        }
        bottomSheetDialog.hide();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupAndShowBottomSheetDialogActions$lambda$2(HomeActivity homeActivity, View view) {
        IDashboardConnector dashboardConnector = DataManager.INSTANCE.getDashboardConnector();
        if (dashboardConnector != null) {
            dashboardConnector.action(IDashboardConnector.Action.FOLLOW_ME);
        }
        BottomSheetDialog bottomSheetDialog = homeActivity.mBottomSheetDialog;
        if (bottomSheetDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBottomSheetDialog");
            bottomSheetDialog = null;
        }
        bottomSheetDialog.hide();
    }

    @Override // com.piaggio.bike.ui.home.HomeMenuFragment.InteractionListener
    public void onMenuItemClick(HomeMenuItem menuItem) {
        String dealerLocatorUrl;
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        Timber.INSTANCE.d("onMenuItemClick: " + menuItem.getSectionName(), new Object[0]);
        HomeMenuItem.AppSection appSection = menuItem.getAppSection();
        switch (appSection == null ? -1 : WhenMappings.$EnumSwitchMapping$2[appSection.ordinal()]) {
            case 1:
                setShouldOverrideOnBackPressed(false);
                setupFloatingActionButton$default(this, DataManager.INSTANCE.getAppStatus(), false, 2, null);
                HomeFragment homeFragmentNewInstance = HomeFragment.INSTANCE.newInstance();
                ActivityExtensionKt.replaceFragment(this, R.id.home_content, homeFragmentNewInstance, homeFragmentNewInstance.getClass().getName(), R.anim.fade_in, R.anim.fade_out, R.anim.fade_in, R.anim.fade_out, false);
                break;
            case 2:
                setShouldOverrideOnBackPressed(true);
                setupFloatingActionButton$default(this, DataManager.INSTANCE.getAppStatus(), false, 2, null);
                CommunityFragment communityFragmentNewInstance = CommunityFragment.INSTANCE.newInstance();
                ActivityExtensionKt.replaceFragment(this, R.id.home_content, communityFragmentNewInstance, communityFragmentNewInstance.getClass().getName(), R.anim.fade_in, R.anim.fade_out, R.anim.fade_in, R.anim.fade_out, false);
                break;
            case 3:
                setShouldOverrideOnBackPressed(true);
                setupFloatingActionButton$default(this, DataManager.INSTANCE.getAppStatus(), false, 2, null);
                StatisticsFragment statisticsFragmentNewInstance = StatisticsFragment.INSTANCE.newInstance();
                ActivityExtensionKt.replaceFragment(this, R.id.home_content, statisticsFragmentNewInstance, statisticsFragmentNewInstance.getClass().getName(), R.anim.fade_in, R.anim.fade_out, R.anim.fade_in, R.anim.fade_out, false);
                break;
            case 4:
                setShouldOverrideOnBackPressed(true);
                setupFloatingActionButton(DataManager.INSTANCE.getAppStatus(), true);
                UserProfileFragment userProfileFragmentNewInstance = UserProfileFragment.INSTANCE.newInstance();
                ActivityExtensionKt.replaceFragment(this, R.id.home_content, userProfileFragmentNewInstance, userProfileFragmentNewInstance.getClass().getName(), R.anim.fade_in, R.anim.fade_out, R.anim.fade_in, R.anim.fade_out, Intrinsics.areEqual(getString(R.string.brand), "VESPA"));
                break;
            case 5:
                setShouldOverrideOnBackPressed(true);
                setupFloatingActionButton$default(this, DataManager.INSTANCE.getAppStatus(), false, 2, null);
                VehicleListFragment vehicleListFragmentNewInstance = VehicleListFragment.INSTANCE.newInstance();
                ActivityExtensionKt.replaceFragment(this, R.id.home_content, vehicleListFragmentNewInstance, vehicleListFragmentNewInstance.getClass().getName(), R.anim.fade_in, R.anim.fade_out, R.anim.fade_in, R.anim.fade_out, false);
                break;
            case 6:
                setupFloatingActionButton$default(this, DataManager.INSTANCE.getAppStatus(), false, 2, null);
                startActivity(new Intent(this, (Class<?>) DeviceConfigurationActivity.class));
                break;
            case 7:
                setupFloatingActionButton$default(this, DataManager.INSTANCE.getAppStatus(), false, 2, null);
                break;
            case 8:
                setupFloatingActionButton$default(this, DataManager.INSTANCE.getAppStatus(), false, 2, null);
                ReminderActivity.INSTANCE.start(this);
                break;
            case 9:
                setupFloatingActionButton$default(this, DataManager.INSTANCE.getAppStatus(), false, 2, null);
                InformativeActivity.INSTANCE.start(this);
                break;
            case 10:
                setupFloatingActionButton$default(this, DataManager.INSTANCE.getAppStatus(), false, 2, null);
                ContactsActivity.INSTANCE.start(this);
                break;
            case 11:
                setupFloatingActionButton$default(this, DataManager.INSTANCE.getAppStatus(), false, 2, null);
                startActivity(new Intent(this, (Class<?>) SettingsActivity.class));
                break;
            case 12:
                setupFloatingActionButton$default(this, DataManager.INSTANCE.getAppStatus(), false, 2, null);
                SyncManager.INSTANCE.startSync();
                break;
            case 13:
                VehicleFeaturesActivity.INSTANCE.start(this);
                break;
            case 14:
                setupFloatingActionButton$default(this, DataManager.INSTANCE.getAppStatus(), false, 2, null);
                Country country = DataManager.INSTANCE.getCountry();
                if (country != null && (dealerLocatorUrl = country.getDealerLocatorUrl()) != null) {
                    WebViewActivity.INSTANCE.start(this, dealerLocatorUrl);
                } else {
                    DealerLocatorActivity.INSTANCE.start(this);
                }
                break;
            case 15:
                NavigatorLicenseDetailActivity.INSTANCE.start(this);
                break;
            case 16:
                setupFloatingActionButton$default(this, DataManager.INSTANCE.getAppStatus(), false, 2, null);
                Context applicationContext = getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                logout(applicationContext);
                break;
            default:
                Timber.INSTANCE.e("unhandled menuItem with sectionId " + menuItem.getSectionName(), new Object[0]);
                break;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeActivity$logout$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HomeActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.home.HomeActivity$logout$1", f = "HomeActivity.kt", i = {0}, l = {972}, m = "invokeSuspend", n = {"$this$flow"}, nl = {973}, s = {"L$0"}, v = 2)
    static final class C04701 extends SuspendLambda implements Function2<FlowCollector<? super Unit>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04701(Context context, Continuation<? super C04701> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04701 c04701 = new C04701(this.$context, continuation);
            c04701.L$0 = obj;
            return c04701;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Unit> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04701) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AuthenticationManager.INSTANCE.logout(this.$context);
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(Unit.INSTANCE, this) == coroutine_suspended) {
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
    }

    private final void logout(Context context) {
        FlowKt.launchIn(FlowKt.onEach(FlowKt.onCompletion(FlowKt.onStart(FlowKt.flowOn(FlowKt.flow(new C04701(context, null)), Dispatchers.getIO()), new C04712(null)), new C04723(null)), new AnonymousClass4(null)), LifecycleOwnerKt.getLifecycleScope(this));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeActivity$logout$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HomeActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.home.HomeActivity$logout$2", f = "HomeActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04712 extends SuspendLambda implements Function2<FlowCollector<? super Unit>, Continuation<? super Unit>, Object> {
        int label;

        C04712(Continuation<? super C04712> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeActivity.this.new C04712(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Unit> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04712) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BaseActivity.showWaitDialog$default(HomeActivity.this, 0, false, null, null, false, 31, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeActivity$logout$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HomeActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.home.HomeActivity$logout$3", f = "HomeActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04723 extends SuspendLambda implements Function3<FlowCollector<? super Unit>, Throwable, Continuation<? super Unit>, Object> {
        int label;

        C04723(Continuation<? super C04723> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super Unit> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return HomeActivity.this.new C04723(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HomeActivity.this.dismissWaitDialog();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeActivity$logout$4, reason: invalid class name */
    /* JADX INFO: compiled from: HomeActivity.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.home.HomeActivity$logout$4", f = "HomeActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeActivity.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HomeActivity.access$getViewBinding(HomeActivity.this).bottomNavigation.setSelectedItemId(101);
            return Unit.INSTANCE;
        }
    }

    private final void checkNavigatorLicenseAtStartup() {
        if (NavigatorLicenseFeatureFlag.INSTANCE.getInstance().isEnabled()) {
            VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
            if (associatedVehicleModel != null ? Intrinsics.areEqual((Object) associatedVehicleModel.isPMP4(), (Object) true) : false) {
                Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
                String realVin = associatedVehicle != null ? associatedVehicle.getRealVin() : null;
                if (realVin == null || realVin.length() == 0) {
                    return;
                }
            }
            String string = getString(R.string.brand);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            getNavigatorLicenseViewModel().action(new NavigatorLicenseViewModel.UiAction.GetNavigatorLicense(string, true));
        }
    }

    private final void checkNavigatorLicenseWhenAppStatusChange(DataManager.AppStatus appStatus) {
        Timber.INSTANCE.d("[ST] Check on app status", new Object[0]);
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        if (associatedVehicleModel != null ? Intrinsics.areEqual((Object) associatedVehicleModel.isPMP4(), (Object) true) : false) {
            Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
            String realVin = associatedVehicle != null ? associatedVehicle.getRealVin() : null;
            if (realVin == null || realVin.length() == 0) {
                return;
            }
        }
        if (!appStatus.isVehicleConnectedState() || NavigatorMap.INSTANCE.getSharedInstance().getNavigationRunningState() == TurnByTurnManager.NavigationState.RUNNING) {
            return;
        }
        checkNavigatorLicenseAndRedirect();
    }

    private final void checkNavigatorLicenseAndRedirect() {
        if (NavigatorLicenseFeatureFlag.INSTANCE.getInstance().isEnabled()) {
            String string = getString(R.string.brand);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            NavigatorLicenseViewModel.UiAction.GetNavigatorLicenseAndRedirect getNavigatorLicenseAndRedirect = new NavigatorLicenseViewModel.UiAction.GetNavigatorLicenseAndRedirect(string);
            Timber.INSTANCE.d("[ST] Call get license and redirect", new Object[0]);
            getNavigatorLicenseViewModel().action(getNavigatorLicenseAndRedirect);
        }
    }

    private final void navigateToLicenseDetail(NavigatorLicenseViewModel.UiDestination.NavigatorLicenseDetail uiDestination) {
        Timber.INSTANCE.d("Navigate to license detail", new Object[0]);
        NavigatorLicenseDetailActivity.INSTANCE.start(this);
    }

    private final void handleLicenseChange(NavigatorLicense navigatorLicense) {
        Boolean hasNavigator;
        Timber.Companion companion = Timber.INSTANCE;
        boolean zBooleanValue = false;
        companion.d("[ST] Nav License change IsActive: " + (navigatorLicense != null ? Boolean.valueOf(navigatorLicense.isActive()) : null), new Object[0]);
        if (navigatorLicense != null && navigatorLicense.isActive() && DataManager.INSTANCE.getAppStatus() == DataManager.AppStatus.VEHICLE_CONNECTED) {
            Timber.INSTANCE.d("[ST] Call onVehicleConnect", new Object[0]);
            NavigatorMap sharedInstance = NavigatorMap.INSTANCE.getSharedInstance();
            Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
            if (associatedVehicle != null && (hasNavigator = associatedVehicle.getHasNavigator()) != null) {
                zBooleanValue = hasNavigator.booleanValue();
            }
            sharedInstance.onVehicleConnect(zBooleanValue, this);
        }
        if (!(getIsActive() && navigatorLicense != null && navigatorLicense.isExpired()) && (navigatorLicense == null || !navigatorLicense.isNotFound())) {
            return;
        }
        NavigatorMap.INSTANCE.getSharedInstance().noLicenseShutoff();
    }

    private final void checkBackupTutorialScreenWhenAuthenticated(DataManager.AppStatus appStatus) {
        if (!appStatus.isAuthenticatedState() || PersistentPreferences.INSTANCE.getBackupTutorialScreenShown() || UtilsKt.isFreshInstall(this)) {
            return;
        }
        TutorialBackupBottomSheetDialogFragment tutorialBackupBottomSheetDialogFragmentNewInstance = TutorialBackupBottomSheetDialogFragment.INSTANCE.newInstance(new Function0() { // from class: com.piaggio.bike.ui.home.HomeActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HomeActivity.checkBackupTutorialScreenWhenAuthenticated$lambda$0(this.f$0);
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        tutorialBackupBottomSheetDialogFragmentNewInstance.show(supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit checkBackupTutorialScreenWhenAuthenticated$lambda$0(HomeActivity homeActivity) {
        homeActivity.startActivity(SettingsActivity.INSTANCE.newIntent(homeActivity));
        return Unit.INSTANCE;
    }

    private final void showRestoreRemindPopUp() {
        if (PersistentPreferences.INSTANCE.getRestoreRemindPopUpShown()) {
            return;
        }
        PersistentPreferences.INSTANCE.setRestoreRemindPopUpShown(true);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C04781(null), 3, null);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeActivity$showRestoreRemindPopUp$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HomeActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.home.HomeActivity$showRestoreRemindPopUp$1", f = "HomeActivity.kt", i = {}, l = {1063}, m = "invokeSuspend", n = {}, nl = {1065}, s = {}, v = 2)
    static final class C04781 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C04781(Continuation<? super C04781> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeActivity.this.new C04781(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04781) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!HomeActivity.this.isDestroyed()) {
                DialogSettings dialogSettings = new DialogSettings();
                HomeActivity homeActivity = HomeActivity.this;
                dialogSettings.setType(DialogSettings.Type.WARNING);
                String string = homeActivity.getString(R.string.settings_restore_remind_forget_bluetooth_dialog_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                dialogSettings.setTitle(string);
                String string2 = homeActivity.getString(R.string.settings_restore_remind_forget_bluetooth_dialog_message);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                dialogSettings.setMessage(string2);
                String string3 = homeActivity.getString(R.string.common_ok);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                dialogSettings.setPositiveButtonLabel(string3);
                dialogSettings.setShowIcon(true);
                HomeActivity homeActivity2 = homeActivity;
                dialogSettings.setTitleColor(Boxing.boxInt(ContextCompat.getColor(homeActivity2, android.R.color.black)));
                dialogSettings.setMessageColor(Boxing.boxInt(ContextCompat.getColor(homeActivity2, android.R.color.black)));
                HomeActivity.this.showCustomDialog(dialogSettings);
            }
            return Unit.INSTANCE;
        }
    }

    private final void showForgetBluetoothDeviceGuideDialog() {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.WARNING);
        String string = getString(R.string.home_warning_dialog_connection_failed_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.home_warning_dialog_connection_failed_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        String string3 = getString(R.string.connect_vehicle_fail_submit_title);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        dialogSettings.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.home.HomeActivity$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HomeActivity.showForgetBluetoothDeviceGuideDialog$lambda$0$0(this.f$0);
            }
        });
        dialogSettings.setNegativeButtonLabel(getString(R.string.add_vehicle_tutorial_close_button));
        dialogSettings.setShowIcon(true);
        HomeActivity homeActivity = this;
        dialogSettings.setTitleColor(Integer.valueOf(ContextCompat.getColor(homeActivity, android.R.color.black)));
        dialogSettings.setMessageColor(Integer.valueOf(ContextCompat.getColor(homeActivity, android.R.color.black)));
        showCustomDialog(dialogSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showForgetBluetoothDeviceGuideDialog$lambda$0$0(HomeActivity homeActivity) {
        homeActivity.navigateToConnectionIssueScreen();
        return Unit.INSTANCE;
    }

    private final void showVehicleInfoInvalidDialog() {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.WARNING);
        String string = getString(R.string.home_warning_dialog_connection_failed_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.home_warning_dialog_vehicle_info_invalid_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        String string3 = getString(R.string.common_ok);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        dialogSettings.setShowIcon(true);
        HomeActivity homeActivity = this;
        dialogSettings.setTitleColor(Integer.valueOf(ContextCompat.getColor(homeActivity, android.R.color.black)));
        dialogSettings.setMessageColor(Integer.valueOf(ContextCompat.getColor(homeActivity, android.R.color.black)));
        showCustomDialog(dialogSettings);
    }

    private final void navigateToConnectionIssueScreen() {
        ConnectionIssueActivity.INSTANCE.start(this);
    }

    private final void navigateToSosSendingEventScreen(SosHomeViewModel.UiDestination.SosSendingEvent destination) {
        SosEventActivity.INSTANCE.startSosSendingEventScreen(this);
    }

    private final void navigateToSosSentEventScreen(SosHomeViewModel.UiDestination.SosSentEvent destination) {
        SosEventActivity.INSTANCE.startSosSentEventScreen(this);
    }

    private final void navigateToSosSentErrorEventScreen(SosHomeViewModel.UiDestination.SosSentErrorEvent destination) {
        Throwable throwable = destination.getThrowable();
        if (throwable != null) {
            startActivity(SosEventActivity.INSTANCE.createSosSendFailEventIntent(this, throwable));
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeActivity$requestPostNotificationPermission$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HomeActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.home.HomeActivity$requestPostNotificationPermission$1", f = "HomeActivity.kt", i = {}, l = {1147}, m = "invokeSuspend", n = {}, nl = {1148}, s = {}, v = 2)
    static final class C04751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C04751(Continuation<? super C04751> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C04751(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04751) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (OneSignal.getNotifications().requestPermission(true, this) == coroutine_suspended) {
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
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeActivity$requestPostNotificationPermission$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HomeActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/piaggio/bike/ui/home/HomeActivity$requestPostNotificationPermission$2", "Lcom/onesignal/notifications/IPermissionObserver;", "onNotificationPermissionChange", "", "permission", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class C04762 implements IPermissionObserver {
        C04762() {
        }

        @Override // com.onesignal.notifications.IPermissionObserver
        public void onNotificationPermissionChange(boolean permission) {
            Timber.INSTANCE.d("[OneSignal] token: " + OneSignal.getUser().getPushSubscription().getToken(), new Object[0]);
            if (permission) {
                PersistentPreferences.INSTANCE.setFirebaseDeviceToken(OneSignal.getUser().getPushSubscription().getToken());
                HomeActivity.this.createContact();
            }
        }
    }

    private final void requestPostNotificationPermission() {
        getAppPermissionManager().requestPermission(this, this.requestNotificationPermissionLauncher, PermissionType.POST_NOTIFICATIONS, new Function0() { // from class: com.piaggio.bike.ui.home.HomeActivity$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HomeActivity.requestPostNotificationPermission$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestPostNotificationPermission$lambda$0(HomeActivity homeActivity) {
        homeActivity.getFCMToken();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getFCMToken() {
        if (NotificationManagerCompat.from(this).areNotificationsEnabled()) {
            FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new OnCompleteListener() { // from class: com.piaggio.bike.ui.home.HomeActivity$$ExternalSyntheticLambda8
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    HomeActivity.getFCMToken$lambda$0(this.f$0, task);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getFCMToken$lambda$0(HomeActivity homeActivity, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (!task.isSuccessful()) {
            Timber.INSTANCE.w(task.getException(), "getInstanceId failed", new Object[0]);
            return;
        }
        String str = (String) task.getResult();
        Timber.INSTANCE.d("Firebase Token: " + str, new Object[0]);
        PersistentPreferences.INSTANCE.setFirebaseDeviceToken(str);
        homeActivity.createContact();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeActivity$createContact$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HomeActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.home.HomeActivity$createContact$1", f = "HomeActivity.kt", i = {}, l = {1204}, m = "invokeSuspend", n = {}, nl = {1208}, s = {}, v = 2)
    static final class C04691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C04691(Continuation<? super C04691> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeActivity.this.new C04691(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04691) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FlowKt.m2928catch(HomeActivity.this.getHdsManager().createContact(), new C00831(null)).collect(new FlowCollector() { // from class: com.piaggio.bike.ui.home.HomeActivity.createContact.1.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        if (z) {
                            Timber.INSTANCE.d("API40 create contact success", new Object[0]);
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeActivity$createContact$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: HomeActivity.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "throwable", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.piaggio.bike.ui.home.HomeActivity$createContact$1$1", f = "HomeActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class C00831 extends SuspendLambda implements Function3<FlowCollector<? super Boolean>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;

            C00831(Continuation<? super C00831> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super Boolean> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                C00831 c00831 = new C00831(continuation);
                c00831.L$0 = th;
                return c00831.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Throwable th = (Throwable) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (th instanceof HDSException) {
                    Timber.INSTANCE.e("API40 create contact failed with " + ((HDSException) th).getCode() + " : " + th.getMessage(), new Object[0]);
                } else {
                    Timber.INSTANCE.e("API40 create contact with error: " + th.getMessage(), new Object[0]);
                }
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createContact() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new C04691(null), 3, null);
    }

    @Override // com.piaggio.bike.ui.home.Hilt_HomeActivity, com.piaggio.bike.base.BaseViewBindingActivity, com.piaggio.bike.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        WorkManager.getInstance(getApplicationContext()).cancelUniqueWork(SOSFallReportWorker.WORKER_NAME);
        setShouldOverrideOnBackPressed(false);
        getSupportFragmentManager().removeOnBackStackChangedListener(this.stackChangedListener);
        super.onDestroy();
    }
}

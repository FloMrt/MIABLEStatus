package com.piaggio.bike.ui.navigator.main;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.appdoit.utils.device.XRDisplayUtils;
import com.appdoit.utils.view.viewpager.ViewPagerIndicator;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.here.posclient.PositionEstimate;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.Location;
import com.here.sdk.core.UnitSystem;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.engine.UsageStats;
import com.here.sdk.maploader.MapLoaderError;
import com.here.sdk.maploader.SDKCache;
import com.here.sdk.maploader.SDKCacheCallback;
import com.here.sdk.mapview.MapView;
import com.here.sdk.navigation.MilestoneStatus;
import com.here.sdk.routing.OptimizationMode;
import com.here.sdk.routing.RoadFeatures;
import com.here.sdk.routing.RoutingError;
import com.here.sdk.search.Place;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseActivity;
import com.piaggio.bike.base.BaseViewBindingActivity;
import com.piaggio.bike.base.IndicatorState;
import com.piaggio.bike.core.extension.CommonExt;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.analytics.PiaggioAnalyticsKt;
import com.piaggio.bike.data.events.VehicleManagerEvent;
import com.piaggio.bike.data.gpx.RouteManager;
import com.piaggio.bike.data.gpx.exception.NoOngoingRouteException;
import com.piaggio.bike.data.gpx.model.Route;
import com.piaggio.bike.data.model.NavigatorLicense;
import com.piaggio.bike.data.permissions.AppPermissionManager;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.data.service.NavigationService;
import com.piaggio.bike.data.vehicle.BaseVehicleDataManager;
import com.piaggio.bike.data.vehicle.DistanceUnit;
import com.piaggio.bike.data.vehicle.IDashboardConnector;
import com.piaggio.bike.database.entities.ParcelablePoints;
import com.piaggio.bike.databinding.ActivityNavigatorBinding;
import com.piaggio.bike.ui.commons.dialog.MessageDialogKt;
import com.piaggio.bike.ui.navigator.OpenMode;
import com.piaggio.bike.ui.navigator.SmartRangeUpdater;
import com.piaggio.bike.ui.navigator.gpx.GpxActivity;
import com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorActivityLayoutState;
import com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorLayoutState;
import com.piaggio.bike.ui.navigator.main.searchview.NavigatorSearchResultView;
import com.piaggio.bike.ui.navigator.main.searchview.NavigatorSearchView;
import com.piaggio.bike.ui.navigator.main.searchview.SearchRecyclerViewAdapter;
import com.piaggio.bike.ui.navigator.main.waypoints.WaypointView;
import com.piaggio.bike.ui.navigator.main.waypoints.adapter.WayPointsRecyclerViewAdapter;
import com.piaggio.bike.ui.navigator.settings.NavigatorSettingsActivity;
import com.piaggio.bike.ui.tutorial.NavigationTutorialPagerAdapter;
import com.piaggio.bike.ui.vehicle.livetracking.LiveTrackingActivity;
import com.piaggio.bike.utils.extension.ContextExtensionKt;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import it.dtales.aprilia.navigator.LanguageCodeConverterKt;
import it.dtales.aprilia.navigator.NavigationData;
import it.dtales.aprilia.navigator.NavigatorMap;
import it.dtales.aprilia.navigator.constant.MapConstant;
import it.dtales.aprilia.navigator.navigation.TurnByTurnManager;
import it.dtales.aprilia.navigator.navigation.VoiceAssistant;
import it.dtales.aprilia.navigator.places.SearchPlaceManager;
import it.dtales.aprilia.navigator.places.model.SavedRoute;
import it.dtales.aprilia.navigator.places.model.SearchResult;
import it.dtales.aprilia.navigator.routing.RoutingManager;
import it.dtales.aprilia.navigator.routing.SmartRangeManager;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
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

/* JADX INFO: compiled from: NavigatorActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¦\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 ¾\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t:\u0002¾\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109H\u0014J\u0010\u0010:\u001a\u0002072\u0006\u0010;\u001a\u00020<H\u0014J\u0012\u0010=\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109H\u0016J\b\u0010>\u001a\u000207H\u0016J\b\u0010?\u001a\u000207H\u0016J\u0010\u0010@\u001a\u0002072\u0006\u0010A\u001a\u00020BH\u0016J\b\u0010C\u001a\u000207H\u0014J\b\u0010D\u001a\u000207H\u0014J\b\u0010E\u001a\u000207H\u0014J\b\u0010F\u001a\u000207H\u0016J\u0010\u0010G\u001a\u00020\u001c2\u0006\u0010;\u001a\u00020<H\u0002J\u0010\u0010H\u001a\u0002072\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J4\u0010I\u001a\u0002072\f\u0010J\u001a\b\u0012\u0004\u0012\u00020L0K2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020N0K2\u000e\u0010O\u001a\n\u0012\u0004\u0012\u00020P\u0018\u00010KH\u0002J\b\u0010Q\u001a\u000207H\u0002J\b\u0010R\u001a\u000207H\u0002J\b\u0010S\u001a\u000207H\u0002J\u0018\u0010T\u001a\u0002072\u0006\u0010U\u001a\u00020 2\u0006\u0010V\u001a\u00020WH\u0016J\u0010\u0010X\u001a\u0002072\u0006\u0010Y\u001a\u00020ZH\u0016J\b\u0010[\u001a\u000207H\u0002J\b\u0010\\\u001a\u000207H\u0002J\b\u0010]\u001a\u000207H\u0002J\b\u0010^\u001a\u000207H\u0002J\u0016\u0010_\u001a\u0002072\f\u0010`\u001a\b\u0012\u0004\u0012\u00020L0KH\u0002J*\u0010a\u001a\u0002072\u0006\u0010b\u001a\u00020N2\f\u0010c\u001a\b\u0012\u0004\u0012\u00020N0K2\n\b\u0002\u0010d\u001a\u0004\u0018\u00010LH\u0002J\u0018\u0010e\u001a\u0002072\u0006\u0010f\u001a\u00020 2\u0006\u0010g\u001a\u00020 H\u0002J\b\u0010h\u001a\u000207H\u0002J\b\u0010i\u001a\u000207H\u0002J\u0016\u0010j\u001a\u0002072\f\u0010M\u001a\b\u0012\u0004\u0012\u00020N0KH\u0002J\b\u0010k\u001a\u000207H\u0002J\"\u0010l\u001a\u0002072\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010m\u001a\u00020n2\b\b\u0002\u0010o\u001a\u00020 H\u0002J\b\u0010p\u001a\u000207H\u0002J\b\u0010q\u001a\u000207H\u0002J\u0010\u0010r\u001a\u0002072\u0006\u0010s\u001a\u00020LH\u0002J\u001c\u0010t\u001a\u0002072\f\u0010`\u001a\b\u0012\u0004\u0012\u00020L0KH\u0082@¢\u0006\u0002\u0010uJ\u0010\u0010v\u001a\u0002072\u0006\u0010g\u001a\u00020 H\u0016J\u0010\u0010w\u001a\u0002072\u0006\u0010x\u001a\u00020yH\u0016J\u0010\u0010z\u001a\u0002072\u0006\u0010{\u001a\u00020 H\u0016J\u0018\u0010|\u001a\u0002072\u0006\u0010}\u001a\u00020\u001e2\u0006\u0010~\u001a\u00020\u007fH\u0016J%\u0010\u0080\u0001\u001a\u0002072\t\u0010A\u001a\u0005\u0018\u00010\u0081\u00012\u000f\u0010\u0082\u0001\u001a\n\u0012\u0004\u0012\u00020y\u0018\u00010KH\u0016J\u001b\u0010\u0083\u0001\u001a\u0002072\b\u0010\u0084\u0001\u001a\u00030\u0085\u00012\u0006\u0010x\u001a\u00020yH\u0016J\t\u0010\u0086\u0001\u001a\u000207H\u0002J\t\u0010\u0087\u0001\u001a\u000207H\u0002J\u0012\u0010\u0088\u0001\u001a\u0002072\u0007\u0010\u0089\u0001\u001a\u00020\u001eH\u0016J\u001a\u0010\u008a\u0001\u001a\u0002072\u0007\u0010\u0089\u0001\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0012\u0010\u008b\u0001\u001a\u0002072\u0007\u0010\u008c\u0001\u001a\u00020 H\u0016J\u0013\u0010\u008d\u0001\u001a\u0002072\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001H\u0016J\t\u0010\u0090\u0001\u001a\u000207H\u0016J\u001b\u0010\u0091\u0001\u001a\u0002072\u0007\u0010\u0092\u0001\u001a\u00020\u001e2\u0007\u0010\u0093\u0001\u001a\u00020\u001eH\u0016J\t\u0010\u0094\u0001\u001a\u000207H\u0016J\t\u0010\u0095\u0001\u001a\u000207H\u0016J\t\u0010\u0096\u0001\u001a\u000207H\u0016J\t\u0010\u0097\u0001\u001a\u00020 H\u0016J\u0012\u0010\u0098\u0001\u001a\u00020 2\u0007\u0010\u0099\u0001\u001a\u00020\u001eH\u0016J\u0012\u0010\u009a\u0001\u001a\u00020 2\u0007\u0010\u0099\u0001\u001a\u00020\u001eH\u0016J\t\u0010\u009b\u0001\u001a\u000207H\u0016J\t\u0010\u009c\u0001\u001a\u000207H\u0016J\u0018\u0010\u009d\u0001\u001a\u0002072\r\u0010\u009e\u0001\u001a\b\u0012\u0004\u0012\u00020L0KH\u0016J'\u0010\u009f\u0001\u001a\u0002072\n\u0010 \u0001\u001a\u0005\u0018\u00010\u0081\u00012\u0010\u0010\u0082\u0001\u001a\u000b\u0012\u0004\u0012\u00020y\u0018\u00010¡\u0001H\u0016J'\u0010¢\u0001\u001a\u0002072\n\u0010 \u0001\u001a\u0005\u0018\u00010\u0081\u00012\u0010\u0010\u0082\u0001\u001a\u000b\u0012\u0004\u0012\u00020y\u0018\u00010¡\u0001H\u0002J\u001a\u0010£\u0001\u001a\u0002072\u0006\u0010x\u001a\u00020y2\u0007\u0010¤\u0001\u001a\u00020 H\u0016J\u0015\u0010¥\u0001\u001a\u0002072\n\u0010¦\u0001\u001a\u0005\u0018\u00010§\u0001H\u0002J\u0013\u0010¨\u0001\u001a\u0002072\b\u0010©\u0001\u001a\u00030ª\u0001H\u0002J\t\u0010«\u0001\u001a\u000207H\u0002J,\u0010¬\u0001\u001a\u0002072!\b\u0002\u0010\u00ad\u0001\u001a\u001a\u0012\u0005\u0012\u00030¯\u0001\u0018\u00010®\u0001j\f\u0012\u0005\u0012\u00030¯\u0001\u0018\u0001`°\u0001H\u0002J \u0010±\u0001\u001a\u0002072\n\b\u0002\u0010x\u001a\u0004\u0018\u00010y2\t\b\u0002\u0010¤\u0001\u001a\u00020 H\u0002J\u0017\u0010²\u0001\u001a\u0002072\f\b\u0002\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u0001H\u0002J\u0015\u0010³\u0001\u001a\u00020 2\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u0001H\u0002J!\u0010´\u0001\u001a\u0005\u0018\u00010µ\u00012\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u00012\u0007\u0010¶\u0001\u001a\u00020 H\u0002J.\u0010·\u0001\u001a\u0002072\n\b\u0002\u0010x\u001a\u0004\u0018\u00010y2\f\b\u0002\u0010¸\u0001\u001a\u0005\u0018\u00010µ\u00012\t\b\u0002\u0010¤\u0001\u001a\u00020 H\u0002J\t\u0010¹\u0001\u001a\u000207H\u0002J\r\u0010º\u0001\u001a\u00020L*\u00020NH\u0002J\u0013\u0010»\u0001\u001a\u0002072\b\u0010¼\u0001\u001a\u00030½\u0001H\u0007R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010*\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001e\u00100\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u0006¿\u0001"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/NavigatorActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivityNavigatorBinding;", "Lit/dtales/aprilia/navigator/places/SearchPlaceManager$Delegate;", "Lit/dtales/aprilia/navigator/routing/RoutingManager$Delegate;", "Lcom/piaggio/bike/ui/navigator/main/waypoints/adapter/WayPointsRecyclerViewAdapter$OnWaypointActionListener;", "Lit/dtales/aprilia/navigator/NavigatorMap$Delegate;", "Lit/dtales/aprilia/navigator/navigation/TurnByTurnManager$NavigationDelegate;", "Lit/dtales/aprilia/navigator/navigation/TurnByTurnManager$NavigationDataDelegate;", "Lit/dtales/aprilia/navigator/routing/SmartRangeManager$Listener;", "<init>", "()V", "volumeFormatter", "Ljava/text/DecimalFormat;", "navigatorLicenseViewModel", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel;", "getNavigatorLicenseViewModel", "()Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel;", "navigatorLicenseViewModel$delegate", "Lkotlin/Lazy;", "gpxNavigatorViewModel", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel;", "getGpxNavigatorViewModel", "()Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel;", "gpxNavigatorViewModel$delegate", "mNavigatorMap", "Lit/dtales/aprilia/navigator/NavigatorMap;", "openMode", "Lcom/piaggio/bike/ui/navigator/OpenMode;", "selectedWaypointIndex", "", "editMode", "", "isUS", "isPaused", "pauseLocationCounter", "resumeFromDashboard", "locationCountDownTimer", "Landroid/os/CountDownTimer;", "isNavInitializing", "navigatorLayoutState", "Lcom/piaggio/bike/ui/navigator/main/layoutstate/NavigatorLayoutState;", "routeManager", "Lcom/piaggio/bike/data/gpx/RouteManager;", "getRouteManager", "()Lcom/piaggio/bike/data/gpx/RouteManager;", "setRouteManager", "(Lcom/piaggio/bike/data/gpx/RouteManager;)V", "appPermissionManager", "Lcom/piaggio/bike/data/permissions/AppPermissionManager;", "getAppPermissionManager", "()Lcom/piaggio/bike/data/permissions/AppPermissionManager;", "setAppPermissionManager", "(Lcom/piaggio/bike/data/permissions/AppPermissionManager;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", SDKConstants.PARAM_INTENT, "Landroid/content/Intent;", "onActivityCreated", "bindView", "bindState", "onErrorState", "error", "Lcom/piaggio/bike/base/IndicatorState$Error;", "onResume", "onPause", "onDestroy", "onBackPressedActivity", "getOpenMode", "handleOpenMode", "handleOpenModeGpxRoute", "waypoints", "", "Lit/dtales/aprilia/navigator/places/model/SearchResult;", "trackPoints", "Lcom/here/sdk/core/Location;", "remainingPoints", "Lcom/piaggio/bike/database/entities/ParcelablePoints;", "showDrivingModesInfoDialog", "showSmartRangeTutorial", "showNavigationTutorialWhenNavigatorStarts", "onSmartRangeDataFiltering", "running", "value", "", "onDrivingModeUpdated", "mode", "Lit/dtales/aprilia/navigator/routing/SmartRangeManager$DrivingMode;", "updateEtaCons", "setNavigationOptions", "showBottomSheet", "hideBottomSheet", UsageStats.MethodNames.CALCULATE_ROUTE, "searchResults", "calculateGpxRoute", "currentLocation", "locations", "destinationWaypoint", "startNavigation", "simulation", "isResume", "stopNavigation", "pauseNavigation", "updatePausedRoute", "setLayoutNotNavigating", "askForStopNavigation", "navigationState", "Lit/dtales/aprilia/navigator/navigation/TurnByTurnManager$NavigationState;", "backPressed", "askForSkipWaypoint", "showFirstAccessInfoDialog", "manageSearchResultSelection", "result", "fetchLatnAddressForSearchResults", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onNavigationStarted", "onNavigationPaused", "route", "Lcom/here/sdk/routing/Route;", "onNavigationStopped", "isFinished", "onStopoverReached", "position", "milestoneStatus", "Lcom/here/sdk/navigation/MilestoneStatus;", "onReroutingResult", "Lcom/here/sdk/routing/RoutingError;", "routeList", "onUpdateNavigationData", "navigationData", "Lit/dtales/aprilia/navigator/NavigationData;", "clearWaypoints", "updateWaypointsUI", "onDelete", "itemPosition", "onItemTap", "onRoundTripChanged", "isRoundTrip", "onStartDrag", "viewHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onDragCompleted", "onItemMoved", "fromPosition", "toPosition", "onNavigatorStartInit", "onNavigatorReady", "onNavigatorReadyWithPosition", "onCommandNavigateToLastDestination", "onCommandNavigateToDestinationAt", "destinationIndex", "onCommandNavigateToGasStationAt", "onLocationUpdated", "onHereConsentReceived", "onSearchResultAvailable", "list", "onRouteCalculated", "routingError", "", "handleCalculatedRoute", "onRouteSelected", "hasTollCost", "updateBadge", "navigatorLicense", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "navigateToNavigatorSettingScreen", "destination", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiDestination$NavigatorSetting;", "setNavigationDefaultLayoutState", "setNavigationInputSearchLayoutState", "totalResults", "Ljava/util/ArrayList;", "Lcom/piaggio/bike/ui/navigator/main/searchview/SearchRecyclerViewAdapter$IRow;", "Lkotlin/collections/ArrayList;", "setNavigationIdleLayoutState", "setNavigationRunningLayoutState", "getVisibleSkipButton", "getDestinationAddress", "", "isGpxRoute", "setNavigationPausedLayoutState", "destinationAddress", "setStateForResumeLastTrip", "toSearchResult", "onDataReceived", NotificationCompat.CATEGORY_EVENT, "Lcom/piaggio/bike/data/events/VehicleManagerEvent$OnLowLatencyDataUpdated;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class NavigatorActivity extends Hilt_NavigatorActivity<ActivityNavigatorBinding> implements SearchPlaceManager.Delegate, RoutingManager.Delegate, WayPointsRecyclerViewAdapter.OnWaypointActionListener, NavigatorMap.Delegate, TurnByTurnManager.NavigationDelegate, TurnByTurnManager.NavigationDataDelegate, SmartRangeManager.Listener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String EXTRA_OPEN_MODE = "EXTRA_OPEN_MODE";

    @Inject
    public AppPermissionManager appPermissionManager;
    private boolean editMode;

    /* JADX INFO: renamed from: gpxNavigatorViewModel$delegate, reason: from kotlin metadata */
    private final Lazy gpxNavigatorViewModel;
    private boolean isNavInitializing;
    private boolean isPaused;
    private boolean isUS;
    private CountDownTimer locationCountDownTimer;
    private NavigatorMap mNavigatorMap;
    private NavigatorLayoutState navigatorLayoutState;

    /* JADX INFO: renamed from: navigatorLicenseViewModel$delegate, reason: from kotlin metadata */
    private final Lazy navigatorLicenseViewModel;
    private OpenMode openMode;
    private int pauseLocationCounter;
    private boolean resumeFromDashboard;

    @Inject
    public RouteManager routeManager;
    private int selectedWaypointIndex;
    private DecimalFormat volumeFormatter;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void askForSkipWaypoint$lambda$1(DialogInterface dialogInterface, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void askForStopNavigation$lambda$1(DialogInterface dialogInterface, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCalculatedRoute$lambda$0$0$0(MapLoaderError mapLoaderError) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ ActivityNavigatorBinding access$getViewBinding(NavigatorActivity navigatorActivity) {
        return (ActivityNavigatorBinding) navigatorActivity.getViewBinding();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityNavigatorBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivityNavigatorBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivityNavigatorBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivityNavigatorBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivityNavigatorBinding.inflate(p0);
        }
    }

    public NavigatorActivity() {
        super(AnonymousClass1.INSTANCE);
        this.volumeFormatter = new DecimalFormat("0.00");
        final NavigatorActivity navigatorActivity = this;
        final Function0 function0 = null;
        this.navigatorLicenseViewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(NavigatorLicenseViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return navigatorActivity.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return navigatorActivity.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                return (function1 == null || (creationExtras = (CreationExtras) function1.invoke()) == null) ? navigatorActivity.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
        this.gpxNavigatorViewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(GpxNavigatorViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$special$$inlined$viewModels$default$5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return navigatorActivity.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$special$$inlined$viewModels$default$4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return navigatorActivity.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$special$$inlined$viewModels$default$6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                return (function1 == null || (creationExtras = (CreationExtras) function1.invoke()) == null) ? navigatorActivity.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
        this.openMode = OpenMode.Normal.INSTANCE;
        this.isUS = Intrinsics.areEqual(Locale.getDefault().getDisplayName(), "en_US");
    }

    /* JADX INFO: compiled from: NavigatorActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/NavigatorActivity$Companion;", "", "<init>", "()V", NavigatorActivity.EXTRA_OPEN_MODE, "", "start", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "openMode", "Lcom/piaggio/bike/ui/navigator/OpenMode;", "flags", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ void start$default(Companion companion, Context context, OpenMode openMode, int i, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                i = 0;
            }
            companion.start(context, openMode, i);
        }

        public final void start(Context context, OpenMode openMode, int flags) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(openMode, "openMode");
            Intent intent = new Intent(context, (Class<?>) NavigatorActivity.class);
            intent.putExtra(NavigatorActivity.EXTRA_OPEN_MODE, openMode);
            if (flags != 0) {
                intent.setFlags(flags);
            }
            context.startActivity(intent);
        }
    }

    private final NavigatorLicenseViewModel getNavigatorLicenseViewModel() {
        return (NavigatorLicenseViewModel) this.navigatorLicenseViewModel.getValue();
    }

    private final GpxNavigatorViewModel getGpxNavigatorViewModel() {
        return (GpxNavigatorViewModel) this.gpxNavigatorViewModel.getValue();
    }

    public final RouteManager getRouteManager() {
        RouteManager routeManager = this.routeManager;
        if (routeManager != null) {
            return routeManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("routeManager");
        return null;
    }

    public final void setRouteManager(RouteManager routeManager) {
        Intrinsics.checkNotNullParameter(routeManager, "<set-?>");
        this.routeManager = routeManager;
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

    @Override // com.piaggio.bike.ui.navigator.main.Hilt_NavigatorActivity, com.piaggio.bike.base.BaseViewBindingActivity, com.piaggio.bike.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        PiaggioAnalyticsKt.setScreen(getFirebaseAnalytics(), this, "navigator");
        if (getIntent() != null) {
            Intent intent = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            this.openMode = getOpenMode(intent);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        Timber.INSTANCE.d("onNewIntent", new Object[0]);
        setNavigationDefaultLayoutState();
        OpenMode openMode = getOpenMode(intent);
        this.openMode = openMode;
        handleOpenMode(openMode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Timber.INSTANCE.d("onActivityCreated", new Object[0]);
        setShouldOverrideOnBackPressed(true);
        ((ActivityNavigatorBinding) getViewBinding()).mapView.onCreate(savedInstanceState);
        NavigatorMap navigatorMap = this.mNavigatorMap;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        MapView mapView = ((ActivityNavigatorBinding) getViewBinding()).mapView;
        Intrinsics.checkNotNullExpressionValue(mapView, "mapView");
        navigatorMap.setMapView(mapView);
        bindIndicatorEvent(getGpxNavigatorViewModel());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void bindView() {
        ViewCompat.setOnApplyWindowInsetsListener(((ActivityNavigatorBinding) getViewBinding()).getRoot(), new OnApplyWindowInsetsListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda11
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return NavigatorActivity.bindView$lambda$0(this.f$0, view, windowInsetsCompat);
            }
        });
        if (Build.VERSION.SDK_INT > 29) {
            ((ActivityNavigatorBinding) getViewBinding()).toolbarNavigation.setPadding(0, 0, 0, 0);
            ((ActivityNavigatorBinding) getViewBinding()).tvToolbarNavigationTitle.setPadding(0, 0, 0, 0);
        }
        setSupportActionBar(((ActivityNavigatorBinding) getViewBinding()).toolbarLayout.toolbar);
        final NavigatorSearchView navigatorSearchView = ((ActivityNavigatorBinding) getViewBinding()).searchView;
        if (Intrinsics.areEqual(getString(R.string.brand), "VESPA")) {
            ViewGroup.LayoutParams layoutParams = navigatorSearchView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.leftMargin = CommonExt.toDp(12);
            layoutParams2.rightMargin = CommonExt.toDp(12);
            navigatorSearchView.setLayoutParams(layoutParams2);
        }
        navigatorSearchView.setOnActionButtonClickListener(new Function0() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NavigatorActivity.bindView$lambda$1$0(this.f$0, navigatorSearchView);
            }
        });
        navigatorSearchView.setOnQueryTextFocusChangeListener(new Function0() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NavigatorActivity.bindView$lambda$1$1(this.f$0);
            }
        });
        navigatorSearchView.setOnQueryTextChangeListener(new Function1() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavigatorActivity.bindView$lambda$1$2(this.f$0, (String) obj);
            }
        });
        navigatorSearchView.setOnQueryTextSubmitListener(new Function1() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavigatorActivity.bindView$lambda$1$3(this.f$0, (String) obj);
            }
        });
        NavigatorSearchResultView navigatorSearchResultView = ((ActivityNavigatorBinding) getViewBinding()).searchResultView;
        navigatorSearchResultView.setOnDeleteRouteListener(new Function1() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavigatorActivity.bindView$lambda$2$0(this.f$0, (SavedRoute) obj);
            }
        });
        navigatorSearchResultView.setOnClickItemListener(new Function1() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavigatorActivity.bindView$lambda$2$1(this.f$0, (SearchRecyclerViewAdapter.IRow) obj);
            }
        });
        ((ActivityNavigatorBinding) getViewBinding()).waypointsRecyclerView.setItemTouchCallback(this);
        ((ActivityNavigatorBinding) getViewBinding()).imbNavigationVolume.setChecked(VoiceAssistant.INSTANCE.getEnabled());
        ((ActivityNavigatorBinding) getViewBinding()).imbNavigationVolume.addOnCheckedChangeListener(new MaterialButton.OnCheckedChangeListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda15
            @Override // com.google.android.material.button.MaterialButton.OnCheckedChangeListener
            public final void onCheckedChanged(MaterialButton materialButton, boolean z) {
                NavigatorActivity.bindView$lambda$3(materialButton, z);
            }
        });
        ((ActivityNavigatorBinding) getViewBinding()).imbUserLocation.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorActivity.bindView$lambda$4(this.f$0, view);
            }
        });
        ((ActivityNavigatorBinding) getViewBinding()).imbLiveTracking.setVisibility(DataManager.INSTANCE.getVehicleDataManager().getIsConnected() ? 0 : 8);
        ((ActivityNavigatorBinding) getViewBinding()).imbLiveTracking.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda17
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorActivity.bindView$lambda$5(this.f$0, view);
            }
        });
        ((ActivityNavigatorBinding) getViewBinding()).imbBackNavigation.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda22
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorActivity.bindView$lambda$6(this.f$0, view);
            }
        });
        ((ActivityNavigatorBinding) getViewBinding()).navigatorDrivingMode.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda32
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorActivity.bindView$lambda$7(this.f$0, view);
            }
        });
        ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationDrivingModesInfoBtn.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda33
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.showDrivingModesInfoDialog();
            }
        });
        ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationDrivingModeSport.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda34
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorActivity.bindView$lambda$9(this.f$0, view);
            }
        });
        ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationDrivingModeNormal.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda35
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorActivity.bindView$lambda$10(this.f$0, view);
            }
        });
        ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationDrivingModeEco.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda36
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorActivity.bindView$lambda$11(this.f$0, view);
            }
        });
        ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationInfoStartNavigation.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda37
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorActivity.bindView$lambda$12(this.f$0, view);
            }
        });
        ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationInfoResumeNavigation.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda38
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.startNavigation(false, true);
            }
        });
        ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationInfoStopNavigation.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorActivity.bindView$lambda$14(this.f$0, view);
            }
        });
        ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationSaveRouteButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorActivity.bindView$lambda$15(this.f$0, view);
            }
        });
        ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationSkipWaypointButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.askForSkipWaypoint();
            }
        });
        ((ActivityNavigatorBinding) getViewBinding()).imbStopNavigation.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorActivity.bindView$lambda$17(this.f$0, view);
            }
        });
        Timber.INSTANCE.d("Nav Activity NavMap apply", new Object[0]);
        NavigatorMap sharedInstance = NavigatorMap.INSTANCE.getSharedInstance();
        sharedInstance.setContext(this);
        sharedInstance.setDelegate(this);
        sharedInstance.setRouteDelegate(this);
        sharedInstance.setSearchDelegate(this);
        sharedInstance.setNavigationDataDelegate(this);
        sharedInstance.setDebug(false);
        sharedInstance.setDebugNavigation(false);
        this.mNavigatorMap = sharedInstance;
        SmartRangeManager companion = SmartRangeManager.INSTANCE.getInstance();
        if (companion != null) {
            companion.addListener(this);
        }
        NavigatorMap.INSTANCE.addNavigationDelegate(this);
        ((ActivityNavigatorBinding) getViewBinding()).viewMenuSettings.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorActivity.bindView$lambda$19(this.f$0, view);
            }
        });
        RouteManager routeManager = getRouteManager();
        NavigatorMap navigatorMap = this.mNavigatorMap;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        this.navigatorLayoutState = new NavigatorLayoutState(this, routeManager, navigatorMap, (ActivityNavigatorBinding) getViewBinding());
        NavigatorMap navigatorMap2 = this.mNavigatorMap;
        if (navigatorMap2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap2 = null;
        }
        if (!navigatorMap2.getNavigationRunningState().isIdle()) {
            setNavigationRunningLayoutState$default(this, null, 1, null);
        }
        ((ActivityNavigatorBinding) getViewBinding()).btnResumeTrip.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorActivity.bindView$lambda$20(this.f$0, view);
            }
        });
        ((ActivityNavigatorBinding) getViewBinding()).btnImportGpx.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorActivity.bindView$lambda$21(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final WindowInsetsCompat bindView$lambda$0(NavigatorActivity navigatorActivity, View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.statusBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        MaterialToolbar root = ((ActivityNavigatorBinding) navigatorActivity.getViewBinding()).toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        MaterialToolbar materialToolbar = root;
        materialToolbar.setPadding(materialToolbar.getPaddingLeft(), insets2.top, materialToolbar.getPaddingRight(), materialToolbar.getPaddingBottom());
        RelativeLayout toolbarNavigation = ((ActivityNavigatorBinding) navigatorActivity.getViewBinding()).toolbarNavigation;
        Intrinsics.checkNotNullExpressionValue(toolbarNavigation, "toolbarNavigation");
        RelativeLayout relativeLayout = toolbarNavigation;
        relativeLayout.setPadding(relativeLayout.getPaddingLeft(), insets2.top, relativeLayout.getPaddingRight(), relativeLayout.getPaddingBottom());
        Insets insets3 = insets.getInsets(WindowInsetsCompat.Type.navigationBars());
        Intrinsics.checkNotNullExpressionValue(insets3, "getInsets(...)");
        ConstraintLayout root2 = ((ActivityNavigatorBinding) navigatorActivity.getViewBinding()).getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        ConstraintLayout constraintLayout = root2;
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), insets3.bottom);
        return WindowInsetsCompat.CONSUMED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x009e  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit bindView$lambda$1$0(NavigatorActivity navigatorActivity, NavigatorSearchView navigatorSearchView) {
        GeoCoordinates geoCoordinates;
        if (navigatorActivity.editMode && navigatorActivity.selectedWaypointIndex == 0) {
            CharSequence query = ((ActivityNavigatorBinding) navigatorActivity.getViewBinding()).searchView.getQuery();
            Intrinsics.checkNotNullExpressionValue(query, "getQuery(...)");
            if (query.length() == 0) {
                NavigatorMap navigatorMap = navigatorActivity.mNavigatorMap;
                NavigatorMap navigatorMap2 = null;
                if (navigatorMap == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap = null;
                }
                SearchResult searchResult = navigatorMap.getWaypointList().get(0);
                String string = navigatorSearchView.getResources().getString(R.string.navigator_waypoints_your_position_label);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                searchResult.setAddress(string);
                NavigatorMap navigatorMap3 = navigatorActivity.mNavigatorMap;
                if (navigatorMap3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap3 = null;
                }
                Location myLocation = navigatorMap3.getMyLocation();
                if (myLocation != null && (geoCoordinates = myLocation.coordinates) != null) {
                    NavigatorMap navigatorMap4 = navigatorActivity.mNavigatorMap;
                    if (navigatorMap4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                        navigatorMap4 = null;
                    }
                    navigatorMap4.getWaypointList().get(0).setLatitude(geoCoordinates.latitude);
                    NavigatorMap navigatorMap5 = navigatorActivity.mNavigatorMap;
                    if (navigatorMap5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                        navigatorMap5 = null;
                    }
                    navigatorMap5.getWaypointList().get(0).setLongitude(geoCoordinates.longitude);
                }
                setNavigationIdleLayoutState$default(navigatorActivity, null, false, 3, null);
                NavigatorMap navigatorMap6 = navigatorActivity.mNavigatorMap;
                if (navigatorMap6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                } else {
                    navigatorMap2 = navigatorMap6;
                }
                navigatorActivity.calculateRoute(navigatorMap2.getWaypointList());
            } else {
                XRDisplayUtils xRDisplayUtils = XRDisplayUtils.INSTANCE;
                NavigatorSearchView searchView = ((ActivityNavigatorBinding) navigatorActivity.getViewBinding()).searchView;
                Intrinsics.checkNotNullExpressionValue(searchView, "searchView");
                xRDisplayUtils.hideSoftInput(searchView);
            }
        } else {
            XRDisplayUtils xRDisplayUtils2 = XRDisplayUtils.INSTANCE;
            NavigatorSearchView searchView2 = ((ActivityNavigatorBinding) navigatorActivity.getViewBinding()).searchView;
            Intrinsics.checkNotNullExpressionValue(searchView2, "searchView");
            xRDisplayUtils2.hideSoftInput(searchView2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$1$1(NavigatorActivity navigatorActivity) {
        NavigatorMap navigatorMap = navigatorActivity.mNavigatorMap;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        navigatorMap.startDestinationSearch("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$1$2(NavigatorActivity navigatorActivity, String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        NavigatorMap navigatorMap = navigatorActivity.mNavigatorMap;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        navigatorMap.startDestinationSearch(query);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$1$3(NavigatorActivity navigatorActivity, String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        NavigatorMap navigatorMap = navigatorActivity.mNavigatorMap;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        navigatorMap.startDestinationSearch(query);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$2$0(NavigatorActivity navigatorActivity, SavedRoute savedRoute) {
        Intrinsics.checkNotNullParameter(savedRoute, "savedRoute");
        NavigatorMap navigatorMap = navigatorActivity.mNavigatorMap;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        navigatorMap.deleteRoute(navigatorActivity, savedRoute);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$2$1(NavigatorActivity navigatorActivity, SearchRecyclerViewAdapter.IRow searchResult) {
        SearchResult searchResult2;
        Intrinsics.checkNotNullParameter(searchResult, "searchResult");
        NavigatorMap navigatorMap = null;
        if (searchResult instanceof SearchRecyclerViewAdapter.SavedRouteRow) {
            NavigatorMap navigatorMap2 = navigatorActivity.mNavigatorMap;
            if (navigatorMap2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap2 = null;
            }
            navigatorMap2.getWaypointList().clear();
            NavigatorMap navigatorMap3 = navigatorActivity.mNavigatorMap;
            if (navigatorMap3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap3 = null;
            }
            ArrayList<SearchResult> waypointList = navigatorMap3.getWaypointList();
            NavigatorMap navigatorMap4 = navigatorActivity.mNavigatorMap;
            if (navigatorMap4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap4 = null;
            }
            Location myLocation = navigatorMap4.getMyLocation();
            SearchResult searchResult3 = myLocation != null ? navigatorActivity.toSearchResult(myLocation) : null;
            if (searchResult3 != null) {
                waypointList.add(searchResult3);
            }
            waypointList.addAll(((SearchRecyclerViewAdapter.SavedRouteRow) searchResult).getSavedRoute().getRouteList());
            setNavigationIdleLayoutState$default(navigatorActivity, null, false, 3, null);
            NavigatorMap navigatorMap5 = navigatorActivity.mNavigatorMap;
            if (navigatorMap5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            } else {
                navigatorMap = navigatorMap5;
            }
            navigatorActivity.calculateRoute(navigatorMap.getWaypointList());
        } else if (searchResult instanceof SearchRecyclerViewAdapter.SearchResultRow) {
            navigatorActivity.manageSearchResultSelection(((SearchRecyclerViewAdapter.SearchResultRow) searchResult).getSearchResult());
        } else if (searchResult instanceof SearchRecyclerViewAdapter.SavedDestinationRow) {
            List<SearchResult> routeList = ((SearchRecyclerViewAdapter.SavedDestinationRow) searchResult).getSavedRoute().getRouteList();
            if (routeList.size() > 1) {
                NavigatorMap navigatorMap6 = navigatorActivity.mNavigatorMap;
                if (navigatorMap6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap6 = null;
                }
                navigatorMap6.getWaypointList().clear();
                NavigatorMap navigatorMap7 = navigatorActivity.mNavigatorMap;
                if (navigatorMap7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap7 = null;
                }
                ArrayList<SearchResult> waypointList2 = navigatorMap7.getWaypointList();
                NavigatorMap navigatorMap8 = navigatorActivity.mNavigatorMap;
                if (navigatorMap8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap8 = null;
                }
                Location myLocation2 = navigatorMap8.getMyLocation();
                SearchResult searchResult4 = myLocation2 != null ? navigatorActivity.toSearchResult(myLocation2) : null;
                if (searchResult4 != null) {
                    NavigatorMap navigatorMap9 = navigatorActivity.mNavigatorMap;
                    if (navigatorMap9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                        navigatorMap9 = null;
                    }
                    navigatorMap9.getWaypointList().add(searchResult4);
                }
                waypointList2.addAll(routeList);
                setNavigationIdleLayoutState$default(navigatorActivity, null, false, 3, null);
                NavigatorMap navigatorMap10 = navigatorActivity.mNavigatorMap;
                if (navigatorMap10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                } else {
                    navigatorMap = navigatorMap10;
                }
                navigatorActivity.calculateRoute(navigatorMap.getWaypointList());
            } else if (routeList.size() == 1 && (searchResult2 = (SearchResult) CollectionsKt.firstOrNull((List) routeList)) != null) {
                navigatorActivity.manageSearchResultSelection(searchResult2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$3(MaterialButton materialButton, boolean z) {
        VoiceAssistant.INSTANCE.setEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$4(NavigatorActivity navigatorActivity, View view) {
        NavigatorMap navigatorMap = navigatorActivity.mNavigatorMap;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        navigatorMap.centerMapCamera();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$5(NavigatorActivity navigatorActivity, View view) {
        LiveTrackingActivity.INSTANCE.start(navigatorActivity, SmartRangeManager.INSTANCE.isDataFiltering());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$6(NavigatorActivity navigatorActivity, View view) {
        navigatorActivity.getOnBackPressedDispatcher().onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$7(NavigatorActivity navigatorActivity, View view) {
        NavigatorLayoutState navigatorLayoutState = navigatorActivity.navigatorLayoutState;
        NavigatorLayoutState navigatorLayoutState2 = null;
        if (navigatorLayoutState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigatorLayoutState");
            navigatorLayoutState = null;
        }
        NavigatorActivityLayoutState state = navigatorLayoutState.getState();
        if (state != null) {
            NavigatorLayoutState navigatorLayoutState3 = navigatorActivity.navigatorLayoutState;
            if (navigatorLayoutState3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navigatorLayoutState");
            } else {
                navigatorLayoutState2 = navigatorLayoutState3;
            }
            navigatorLayoutState2.setState(state.copyState(SmartRangeManager.INSTANCE.isSmartRangeEnabled(), !state.isDrivingModeSheetToggled(), state.getDrivingMode()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$9(NavigatorActivity navigatorActivity, View view) {
        NavigatorLayoutState navigatorLayoutState = navigatorActivity.navigatorLayoutState;
        NavigatorLayoutState navigatorLayoutState2 = null;
        if (navigatorLayoutState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigatorLayoutState");
            navigatorLayoutState = null;
        }
        NavigatorActivityLayoutState state = navigatorLayoutState.getState();
        if (state != null) {
            NavigatorLayoutState navigatorLayoutState3 = navigatorActivity.navigatorLayoutState;
            if (navigatorLayoutState3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navigatorLayoutState");
            } else {
                navigatorLayoutState2 = navigatorLayoutState3;
            }
            navigatorLayoutState2.setState(state.copyState(SmartRangeManager.INSTANCE.isSmartRangeEnabled(), state.isDrivingModeSheetToggled(), SmartRangeManager.DrivingMode.SPORT));
            SmartRangeManager companion = SmartRangeManager.INSTANCE.getInstance();
            if (companion != null) {
                companion.updateDrivingMode(SmartRangeManager.DrivingMode.SPORT);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$10(NavigatorActivity navigatorActivity, View view) {
        NavigatorLayoutState navigatorLayoutState = navigatorActivity.navigatorLayoutState;
        NavigatorLayoutState navigatorLayoutState2 = null;
        if (navigatorLayoutState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigatorLayoutState");
            navigatorLayoutState = null;
        }
        NavigatorActivityLayoutState state = navigatorLayoutState.getState();
        if (state != null) {
            NavigatorLayoutState navigatorLayoutState3 = navigatorActivity.navigatorLayoutState;
            if (navigatorLayoutState3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navigatorLayoutState");
            } else {
                navigatorLayoutState2 = navigatorLayoutState3;
            }
            navigatorLayoutState2.setState(state.copyState(SmartRangeManager.INSTANCE.isSmartRangeEnabled(), state.isDrivingModeSheetToggled(), SmartRangeManager.DrivingMode.NORMAL));
            SmartRangeManager companion = SmartRangeManager.INSTANCE.getInstance();
            if (companion != null) {
                companion.updateDrivingMode(SmartRangeManager.DrivingMode.NORMAL);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$11(NavigatorActivity navigatorActivity, View view) {
        NavigatorLayoutState navigatorLayoutState = navigatorActivity.navigatorLayoutState;
        NavigatorLayoutState navigatorLayoutState2 = null;
        if (navigatorLayoutState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigatorLayoutState");
            navigatorLayoutState = null;
        }
        NavigatorActivityLayoutState state = navigatorLayoutState.getState();
        if (state != null) {
            NavigatorLayoutState navigatorLayoutState3 = navigatorActivity.navigatorLayoutState;
            if (navigatorLayoutState3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navigatorLayoutState");
            } else {
                navigatorLayoutState2 = navigatorLayoutState3;
            }
            navigatorLayoutState2.setState(state.copyState(SmartRangeManager.INSTANCE.isSmartRangeEnabled(), state.isDrivingModeSheetToggled(), SmartRangeManager.DrivingMode.ECO));
            SmartRangeManager companion = SmartRangeManager.INSTANCE.getInstance();
            if (companion != null) {
                companion.updateDrivingMode(SmartRangeManager.DrivingMode.ECO);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$12(NavigatorActivity navigatorActivity, View view) {
        PersistentPreferences.INSTANCE.setLastTripGPXRoute(navigatorActivity.openMode.isGpxRoute());
        navigatorActivity.startNavigation(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$14(NavigatorActivity navigatorActivity, View view) {
        OpenMode openMode = navigatorActivity.openMode;
        NavigatorMap navigatorMap = navigatorActivity.mNavigatorMap;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        askForStopNavigation$default(navigatorActivity, openMode, navigatorMap.getNavigationRunningState(), false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$15(NavigatorActivity navigatorActivity, View view) {
        ArrayList<SearchResult> arrayList = new ArrayList<>();
        NavigatorMap navigatorMap = navigatorActivity.mNavigatorMap;
        NavigatorMap navigatorMap2 = null;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        for (SearchResult searchResult : navigatorMap.getWaypointList()) {
            if (!Intrinsics.areEqual(searchResult.getAddress(), navigatorActivity.getResources().getString(R.string.navigator_waypoints_your_position_label)) && !searchResult.isYourLocation() && !searchResult.isGasStation()) {
                arrayList.add(searchResult);
            }
        }
        NavigatorMap navigatorMap3 = navigatorActivity.mNavigatorMap;
        if (navigatorMap3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
        } else {
            navigatorMap2 = navigatorMap3;
        }
        NavigatorActivity navigatorActivity2 = navigatorActivity;
        navigatorMap2.saveRoute(navigatorActivity2, arrayList);
        Toast.makeText(navigatorActivity2, navigatorActivity.getResources().getString(R.string.navigator_waypoints_save_success_label), 1).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$17(NavigatorActivity navigatorActivity, View view) {
        OpenMode openMode = navigatorActivity.openMode;
        NavigatorMap navigatorMap = navigatorActivity.mNavigatorMap;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        navigatorActivity.askForStopNavigation(openMode, navigatorMap.getNavigationRunningState(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$19(NavigatorActivity navigatorActivity, View view) {
        navigatorActivity.getNavigatorLicenseViewModel().action(NavigatorLicenseViewModel.UiAction.ClickNavigatorSetting.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$20(NavigatorActivity navigatorActivity, View view) {
        navigatorActivity.getGpxNavigatorViewModel().action(GpxNavigatorViewModel.UiAction.ResumeLastTripFromDashboard.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$21(NavigatorActivity navigatorActivity, View view) {
        navigatorActivity.startActivity(GpxActivity.INSTANCE.newIntent(navigatorActivity));
    }

    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void bindState() {
        final StateFlow<NavigatorLicenseViewModel.UiState> uiState = getNavigatorLicenseViewModel().getUiState();
        NavigatorActivity navigatorActivity = this;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<NavigatorLicense>() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super NavigatorLicense> flowCollector, Continuation continuation) {
                Object objCollect = uiState.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$$inlined$map$1$2", f = "NavigatorActivity.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
        }), new AnonymousClass2(this)), LifecycleOwnerKt.getLifecycleScope(navigatorActivity));
        final SharedFlow<NavigatorLicenseViewModel.UiDestination> uiDestination = getNavigatorLicenseViewModel().getUiDestination();
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$$inlined$filterIsInstance$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = uiDestination.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$$inlined$filterIsInstance$1$2", f = "NavigatorActivity.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof NavigatorLicenseViewModel.UiDestination.NavigatorSetting) {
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
        }, new AnonymousClass3(this)), LifecycleOwnerKt.getLifecycleScope(navigatorActivity));
        final StateFlow<GpxNavigatorViewModel.UiState> uiState2 = getGpxNavigatorViewModel().getUiState();
        FlowKt.launchIn(FlowKt.onEach(new Flow<GpxNavigatorViewModel.UiState>() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$$inlined$filter$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super GpxNavigatorViewModel.UiState> flowCollector, Continuation continuation) {
                Object objCollect = uiState2.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$$inlined$filter$1$2", f = "NavigatorActivity.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                    TurnByTurnManager.NavigationState navigationStatus;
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
                        GpxNavigatorViewModel.UiState uiState = (GpxNavigatorViewModel.UiState) obj;
                        if (uiState.getRoute() != null && (navigationStatus = uiState.getNavigationStatus()) != null && navigationStatus.isIdle()) {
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
        }, new AnonymousClass5(null)), LifecycleOwnerKt.getLifecycleScope(navigatorActivity));
        final StateFlow<GpxNavigatorViewModel.UiState> uiState3 = getGpxNavigatorViewModel().getUiState();
        FlowKt.launchIn(FlowKt.onEach(new Flow<GpxNavigatorViewModel.UiState>() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$$inlined$filter$2
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super GpxNavigatorViewModel.UiState> flowCollector, Continuation continuation) {
                Object objCollect = uiState3.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$$inlined$filter$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$$inlined$filter$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$$inlined$filter$2$2", f = "NavigatorActivity.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                    TurnByTurnManager.NavigationState navigationStatus;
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
                        GpxNavigatorViewModel.UiState uiState = (GpxNavigatorViewModel.UiState) obj;
                        if (uiState.getRoute() != null && (navigationStatus = uiState.getNavigationStatus()) != null && navigationStatus.isPausing()) {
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
        }, new AnonymousClass7(null)), LifecycleOwnerKt.getLifecycleScope(navigatorActivity));
        final SharedFlow<GpxNavigatorViewModel.UiDestination> uiDestination2 = getGpxNavigatorViewModel().getUiDestination();
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$$inlined$filterIsInstance$2
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = uiDestination2.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$$inlined$filterIsInstance$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$$inlined$filterIsInstance$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$$inlined$filterIsInstance$2$2", f = "NavigatorActivity.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof GpxNavigatorViewModel.UiDestination.NavigatorActivity) {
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
        }, new AnonymousClass8(null)), LifecycleOwnerKt.getLifecycleScope(navigatorActivity));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$2, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function2<NavigatorLicense, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass2(Object obj) {
            super(2, obj, NavigatorActivity.class, "updateBadge", "updateBadge(Lcom/piaggio/bike/data/model/NavigatorLicense;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NavigatorLicense navigatorLicense, Continuation<? super Unit> continuation) {
            return NavigatorActivity.bindState$updateBadge((NavigatorActivity) this.receiver, navigatorLicense, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$updateBadge(NavigatorActivity navigatorActivity, NavigatorLicense navigatorLicense, Continuation continuation) {
        navigatorActivity.updateBadge(navigatorLicense);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$3, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function2<NavigatorLicenseViewModel.UiDestination.NavigatorSetting, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass3(Object obj) {
            super(2, obj, NavigatorActivity.class, "navigateToNavigatorSettingScreen", "navigateToNavigatorSettingScreen(Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiDestination$NavigatorSetting;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NavigatorLicenseViewModel.UiDestination.NavigatorSetting navigatorSetting, Continuation<? super Unit> continuation) {
            return NavigatorActivity.bindState$navigateToNavigatorSettingScreen((NavigatorActivity) this.receiver, navigatorSetting, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$navigateToNavigatorSettingScreen(NavigatorActivity navigatorActivity, NavigatorLicenseViewModel.UiDestination.NavigatorSetting navigatorSetting, Continuation continuation) {
        navigatorActivity.navigateToNavigatorSettingScreen(navigatorSetting);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$5, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "uiState", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiState;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$5", f = "NavigatorActivity.kt", i = {0}, l = {487}, m = "invokeSuspend", n = {"uiState"}, nl = {488}, s = {"L$0"}, v = 2)
    static final class AnonymousClass5 extends SuspendLambda implements Function2<GpxNavigatorViewModel.UiState, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass5 anonymousClass5 = NavigatorActivity.this.new AnonymousClass5(continuation);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(GpxNavigatorViewModel.UiState uiState, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(uiState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            GpxNavigatorViewModel.UiState uiState = (GpxNavigatorViewModel.UiState) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NavigatorActivity.this.resumeFromDashboard = uiState.getResumeFromDashboard();
                Timber.INSTANCE.d("Call handleOpenModeGpxRoute resumeFromDashboard " + NavigatorActivity.this.resumeFromDashboard, new Object[0]);
                this.L$0 = uiState;
                this.label = 1;
                obj = NavigatorActivity.this.getRouteManager().getOngoingRoute(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Route route = (Route) obj;
            List<ParcelablePoints> remainingPoints = route != null ? route.getRemainingPoints() : null;
            NavigatorActivity navigatorActivity = NavigatorActivity.this;
            List<SearchResult> waypoints = uiState.getWaypoints();
            Intrinsics.checkNotNull(waypoints);
            List<Location> trackPoints = uiState.getTrackPoints();
            Intrinsics.checkNotNull(trackPoints);
            navigatorActivity.handleOpenModeGpxRoute(waypoints, trackPoints, remainingPoints);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$7, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "uiState", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiState;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$7", f = "NavigatorActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass7 extends SuspendLambda implements Function2<GpxNavigatorViewModel.UiState, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass7(Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass7 anonymousClass7 = NavigatorActivity.this.new AnonymousClass7(continuation);
            anonymousClass7.L$0 = obj;
            return anonymousClass7;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(GpxNavigatorViewModel.UiState uiState, Continuation<? super Unit> continuation) {
            return ((AnonymousClass7) create(uiState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            GpxNavigatorViewModel.UiState uiState = (GpxNavigatorViewModel.UiState) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            NavigatorActivity navigatorActivity = NavigatorActivity.this;
            List<Location> trackPoints = uiState.getTrackPoints();
            Intrinsics.checkNotNull(trackPoints);
            navigatorActivity.updatePausedRoute(trackPoints);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$8, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "destination", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiDestination$NavigatorActivity;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.NavigatorActivity$bindState$8", f = "NavigatorActivity.kt", i = {0}, l = {TypedValues.PositionType.TYPE_SIZE_PERCENT}, m = "invokeSuspend", n = {"destination"}, nl = {TypedValues.PositionType.TYPE_PERCENT_X}, s = {"L$0"}, v = 2)
    static final class AnonymousClass8 extends SuspendLambda implements Function2<GpxNavigatorViewModel.UiDestination.NavigatorActivity, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass8(Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass8 anonymousClass8 = NavigatorActivity.this.new AnonymousClass8(continuation);
            anonymousClass8.L$0 = obj;
            return anonymousClass8;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(GpxNavigatorViewModel.UiDestination.NavigatorActivity navigatorActivity, Continuation<? super Unit> continuation) {
            return ((AnonymousClass8) create(navigatorActivity, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            GpxNavigatorViewModel.UiDestination.NavigatorActivity navigatorActivity = (GpxNavigatorViewModel.UiDestination.NavigatorActivity) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Timber.INSTANCE.d("handle uidestination", new Object[0]);
                this.L$0 = navigatorActivity;
                this.label = 1;
                obj = NavigatorActivity.this.getRouteManager().getOngoingRoute(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            boolean z = obj != null;
            if (!PersistentPreferences.INSTANCE.isLastTripGPXRoute() || !z) {
                NavigatorMap navigatorMap = NavigatorActivity.this.mNavigatorMap;
                NavigatorMap navigatorMap2 = null;
                if (navigatorMap == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap = null;
                }
                SavedRoute incompleteTrip = navigatorMap.getIncompleteTrip(NavigatorActivity.this);
                if (incompleteTrip != null) {
                    NavigatorMap navigatorMap3 = NavigatorActivity.this.mNavigatorMap;
                    if (navigatorMap3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                        navigatorMap3 = null;
                    }
                    navigatorMap3.getWaypointList().clear();
                    NavigatorMap navigatorMap4 = NavigatorActivity.this.mNavigatorMap;
                    if (navigatorMap4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                        navigatorMap4 = null;
                    }
                    ArrayList<SearchResult> waypointList = navigatorMap4.getWaypointList();
                    NavigatorActivity navigatorActivity2 = NavigatorActivity.this;
                    NavigatorMap navigatorMap5 = navigatorActivity2.mNavigatorMap;
                    if (navigatorMap5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                        navigatorMap5 = null;
                    }
                    Location myLocation = navigatorMap5.getMyLocation();
                    SearchResult searchResult = myLocation != null ? navigatorActivity2.toSearchResult(myLocation) : null;
                    if (searchResult != null) {
                        waypointList.add(searchResult);
                    }
                    waypointList.addAll(incompleteTrip.getRouteList());
                    NavigatorActivity.setNavigationIdleLayoutState$default(NavigatorActivity.this, null, false, 3, null);
                    NavigatorActivity navigatorActivity3 = NavigatorActivity.this;
                    NavigatorMap navigatorMap6 = navigatorActivity3.mNavigatorMap;
                    if (navigatorMap6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    } else {
                        navigatorMap2 = navigatorMap6;
                    }
                    navigatorActivity3.calculateRoute(navigatorMap2.getWaypointList());
                    NavigatorActivity.this.resumeFromDashboard = true;
                } else {
                    NavigatorMap navigatorMap7 = NavigatorActivity.this.mNavigatorMap;
                    if (navigatorMap7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                        navigatorMap7 = null;
                    }
                    ArrayList<SavedRoute> navigationList = navigatorMap7.getNavigationList(NavigatorActivity.this);
                    if (!navigationList.isEmpty()) {
                        NavigatorMap navigatorMap8 = NavigatorActivity.this.mNavigatorMap;
                        if (navigatorMap8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                            navigatorMap8 = null;
                        }
                        navigatorMap8.getWaypointList().clear();
                        NavigatorMap navigatorMap9 = NavigatorActivity.this.mNavigatorMap;
                        if (navigatorMap9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                            navigatorMap9 = null;
                        }
                        ArrayList<SearchResult> waypointList2 = navigatorMap9.getWaypointList();
                        NavigatorActivity navigatorActivity4 = NavigatorActivity.this;
                        NavigatorMap navigatorMap10 = navigatorActivity4.mNavigatorMap;
                        if (navigatorMap10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                            navigatorMap10 = null;
                        }
                        Location myLocation2 = navigatorMap10.getMyLocation();
                        SearchResult searchResult2 = myLocation2 != null ? navigatorActivity4.toSearchResult(myLocation2) : null;
                        if (searchResult2 != null) {
                            waypointList2.add(searchResult2);
                        }
                        waypointList2.addAll(((SavedRoute) CollectionsKt.first((List) navigationList)).getRouteList());
                        NavigatorActivity.setNavigationIdleLayoutState$default(NavigatorActivity.this, null, false, 3, null);
                        NavigatorActivity navigatorActivity5 = NavigatorActivity.this;
                        NavigatorMap navigatorMap11 = navigatorActivity5.mNavigatorMap;
                        if (navigatorMap11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                        } else {
                            navigatorMap2 = navigatorMap11;
                        }
                        navigatorActivity5.calculateRoute(navigatorMap2.getWaypointList());
                        NavigatorActivity.this.resumeFromDashboard = true;
                    }
                }
            } else {
                Timber.INSTANCE.d("call to openmode GPXRoute", new Object[0]);
                NavigatorActivity.INSTANCE.start(NavigatorActivity.this, new OpenMode.GpxRoute(navigatorActivity.getOngoingRouteId(), true, navigatorActivity.getResumeFromDashboard(), navigatorActivity.getRemainingPoints()), PositionEstimate.Value.CELL_NETWORK_TYPE);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void onErrorState(IndicatorState.Error error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (error.getThrowable() instanceof NoOngoingRouteException) {
            dismissWaitDialog();
            String string = getString(R.string.gpx_edit_route_resume_last_trip_failed_dialog_message);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            BaseViewBindingActivity.showErrorDialog$default(this, string, (Function0) null, 2, (Object) null);
            return;
        }
        super.onErrorState(error);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        Timber.INSTANCE.d("ON RESUME", new Object[0]);
        super.onResume();
        getWindow().addFlags(128);
        setNavigationOptions();
        ((ActivityNavigatorBinding) getViewBinding()).mapView.onResume();
        this.isPaused = false;
        NavigatorMap navigatorMap = this.mNavigatorMap;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        navigatorMap.startLocating();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        Timber.INSTANCE.d("ON PAUSE", new Object[0]);
        getWindow().clearFlags(128);
        super.onPause();
        ((ActivityNavigatorBinding) getViewBinding()).mapView.onPause();
        this.isPaused = true;
    }

    @Override // com.piaggio.bike.ui.navigator.main.Hilt_NavigatorActivity, com.piaggio.bike.base.BaseViewBindingActivity, com.piaggio.bike.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Timber.INSTANCE.d("Nav Activity: ON DESTROY", new Object[0]);
        NavigatorMap.INSTANCE.removeNavigationDelegate(this);
        if (!NavigatorMap.INSTANCE.getSharedInstance().getIsSpeedLimitTrackingEnabled()) {
            NavigatorMap.INSTANCE.clearSharedInstance();
        }
        SmartRangeManager companion = SmartRangeManager.INSTANCE.getInstance();
        if (companion != null) {
            companion.removeListener(this);
        }
        super.onDestroy();
        setShouldOverrideOnBackPressed(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseActivity
    public void onBackPressedActivity() {
        NavigatorMap navigatorMap = this.mNavigatorMap;
        NavigatorMap navigatorMap2 = null;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        if (!navigatorMap.getNavigationRunningState().isIdle()) {
            OpenMode openMode = this.openMode;
            NavigatorMap navigatorMap3 = this.mNavigatorMap;
            if (navigatorMap3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            } else {
                navigatorMap2 = navigatorMap3;
            }
            askForStopNavigation(openMode, navigatorMap2.getNavigationRunningState(), true);
            return;
        }
        NavigatorMap navigatorMap4 = this.mNavigatorMap;
        if (navigatorMap4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap4 = null;
        }
        if (navigatorMap4.getWaypointList().size() > 0) {
            NavigatorSearchView searchView = ((ActivityNavigatorBinding) getViewBinding()).searchView;
            Intrinsics.checkNotNullExpressionValue(searchView, "searchView");
            if (searchView.getVisibility() == 0) {
                setNavigationIdleLayoutState$default(this, null, false, 3, null);
                return;
            }
        }
        NavigatorMap navigatorMap5 = this.mNavigatorMap;
        if (navigatorMap5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
        } else {
            navigatorMap2 = navigatorMap5;
        }
        if (navigatorMap2.getWaypointList().size() > 0) {
            NavigatorSearchView searchView2 = ((ActivityNavigatorBinding) getViewBinding()).searchView;
            Intrinsics.checkNotNullExpressionValue(searchView2, "searchView");
            if (searchView2.getVisibility() == 8) {
                if (this.openMode instanceof OpenMode.GpxRoute) {
                    this.openMode = OpenMode.Normal.INSTANCE;
                    Timber.INSTANCE.d("on back pressed gpx", new Object[0]);
                    getGpxNavigatorViewModel().action(GpxNavigatorViewModel.UiAction.OnBackPressed.INSTANCE);
                }
                clearWaypoints();
                setNavigationDefaultLayoutState();
                return;
            }
        }
        NavigatorSearchResultView searchResultView = ((ActivityNavigatorBinding) getViewBinding()).searchResultView;
        Intrinsics.checkNotNullExpressionValue(searchResultView, "searchResultView");
        if (searchResultView.getVisibility() == 0) {
            XRDisplayUtils xRDisplayUtils = XRDisplayUtils.INSTANCE;
            NavigatorSearchView searchView3 = ((ActivityNavigatorBinding) getViewBinding()).searchView;
            Intrinsics.checkNotNullExpressionValue(searchView3, "searchView");
            xRDisplayUtils.hideSoftInput(searchView3);
            ((ActivityNavigatorBinding) getViewBinding()).searchView.clearFocus();
            setNavigationDefaultLayoutState();
            return;
        }
        finish();
    }

    private final OpenMode getOpenMode(Intent intent) {
        OpenMode openMode;
        OpenMode openMode2;
        if (Build.VERSION.SDK_INT >= 33) {
            Bundle extras = intent.getExtras();
            if (extras == null || (openMode2 = (OpenMode) extras.getParcelable(EXTRA_OPEN_MODE, OpenMode.class)) == null) {
                throw new IllegalArgumentException("OpenMode cannot be null");
            }
            return openMode2;
        }
        Bundle extras2 = intent.getExtras();
        if (extras2 == null || (openMode = (OpenMode) extras2.getParcelable(EXTRA_OPEN_MODE)) == null) {
            throw new IllegalArgumentException("OpenMode cannot be null");
        }
        return openMode;
    }

    private final void handleOpenMode(OpenMode openMode) {
        SearchResult searchResult;
        SearchResult searchResult2;
        Timber.INSTANCE.d("handle OpenMode: " + openMode, new Object[0]);
        this.openMode = openMode;
        if (openMode instanceof OpenMode.FromCurrentLocationToLastDestination) {
            getGpxNavigatorViewModel().action(GpxNavigatorViewModel.UiAction.ResumeLastTripFromDashboard.INSTANCE);
            return;
        }
        NavigatorMap navigatorMap = null;
        if (openMode instanceof OpenMode.FromCurrentLocationToDestinationIndex) {
            NavigatorMap navigatorMap2 = this.mNavigatorMap;
            if (navigatorMap2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap2 = null;
            }
            Location myLocation = navigatorMap2.getMyLocation();
            if (myLocation == null || (searchResult2 = toSearchResult(myLocation)) == null) {
                return;
            }
            NavigatorMap navigatorMap3 = this.mNavigatorMap;
            if (navigatorMap3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap3 = null;
            }
            navigatorMap3.getWaypointList().add(searchResult2);
            SavedRoute savedRoute = (SavedRoute) CollectionsKt.getOrNull(SearchPlaceManager.INSTANCE.getNavigationList(this), ((OpenMode.FromCurrentLocationToDestinationIndex) openMode).getIndex());
            if (savedRoute == null) {
                return;
            }
            NavigatorMap navigatorMap4 = this.mNavigatorMap;
            if (navigatorMap4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap4 = null;
            }
            navigatorMap4.getWaypointList().addAll(savedRoute.getRouteList());
            NavigatorMap navigatorMap5 = this.mNavigatorMap;
            if (navigatorMap5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            } else {
                navigatorMap = navigatorMap5;
            }
            calculateRoute(navigatorMap.getWaypointList());
            return;
        }
        if (openMode instanceof OpenMode.AddNextStopGasStationAtIndex) {
            ArrayList<SearchResult> arrayList = new ArrayList<>();
            NavigatorMap navigatorMap6 = this.mNavigatorMap;
            if (navigatorMap6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap6 = null;
            }
            List<Place> listGasStationList = navigatorMap6.gasStationList();
            Place place = listGasStationList != null ? listGasStationList.get(((OpenMode.AddNextStopGasStationAtIndex) openMode).getIndex()) : null;
            if (place != null) {
                NavigatorMap navigatorMap7 = this.mNavigatorMap;
                if (navigatorMap7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap7 = null;
                }
                Location myLocation2 = navigatorMap7.getMyLocation();
                if (myLocation2 == null) {
                    return;
                }
                double d = myLocation2.coordinates.latitude;
                double d2 = myLocation2.coordinates.longitude;
                String string = getResources().getString(R.string.navigator_waypoints_your_position_label);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                arrayList.add(new SearchResult(d, d2, string, true, false, null, 48, null));
                GeoCoordinates geoCoordinates = place.getGeoCoordinates();
                if (geoCoordinates != null) {
                    double d3 = geoCoordinates.latitude;
                    double d4 = geoCoordinates.longitude;
                    String addressText = place.getAddress().addressText;
                    Intrinsics.checkNotNullExpressionValue(addressText, "addressText");
                    arrayList.add(new SearchResult(d3, d4, addressText, false, true, null, 40, null));
                }
                NavigatorMap navigatorMap8 = this.mNavigatorMap;
                if (navigatorMap8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap8 = null;
                }
                NavigatorMap navigatorMap9 = this.mNavigatorMap;
                if (navigatorMap9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap9 = null;
                }
                int size = navigatorMap9.getWaypointList().size();
                for (int navigationCurrentWaypointIndex = navigatorMap8.getNavigationCurrentWaypointIndex() + 1; navigationCurrentWaypointIndex < size; navigationCurrentWaypointIndex++) {
                    NavigatorMap navigatorMap10 = this.mNavigatorMap;
                    if (navigatorMap10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                        navigatorMap10 = null;
                    }
                    arrayList.add(navigatorMap10.getWaypointList().get(navigationCurrentWaypointIndex));
                }
                NavigatorMap navigatorMap11 = this.mNavigatorMap;
                if (navigatorMap11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap11 = null;
                }
                navigatorMap11.setWaypointList(arrayList);
                this.resumeFromDashboard = true;
                NavigatorMap navigatorMap12 = this.mNavigatorMap;
                if (navigatorMap12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                } else {
                    navigatorMap = navigatorMap12;
                }
                calculateRoute(navigatorMap.getWaypointList());
                return;
            }
            return;
        }
        if (openMode instanceof OpenMode.FromCurrentLocationToLocation) {
            NavigatorMap navigatorMap13 = this.mNavigatorMap;
            if (navigatorMap13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap13 = null;
            }
            Location myLocation3 = navigatorMap13.getMyLocation();
            if (myLocation3 == null || (searchResult = toSearchResult(myLocation3)) == null) {
                return;
            }
            NavigatorMap navigatorMap14 = this.mNavigatorMap;
            if (navigatorMap14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap14 = null;
            }
            navigatorMap14.getWaypointList().add(searchResult);
            SearchResult searchResult3 = ((OpenMode.FromCurrentLocationToLocation) openMode).toSearchResult();
            NavigatorMap navigatorMap15 = this.mNavigatorMap;
            if (navigatorMap15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap15 = null;
            }
            navigatorMap15.getWaypointList().add(searchResult3);
            NavigatorMap navigatorMap16 = this.mNavigatorMap;
            if (navigatorMap16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            } else {
                navigatorMap = navigatorMap16;
            }
            calculateRoute(navigatorMap.getWaypointList());
            return;
        }
        if (openMode instanceof OpenMode.GpxRoute) {
            GpxNavigatorViewModel.UiAction.OnArgumentReceived onArgumentReceived = new GpxNavigatorViewModel.UiAction.OnArgumentReceived((OpenMode.GpxRoute) openMode);
            Timber.INSTANCE.d("Call argument received with openmode", new Object[0]);
            getGpxNavigatorViewModel().action(onArgumentReceived);
        } else if (!(openMode instanceof OpenMode.Normal)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void handleOpenModeGpxRoute(List<SearchResult> waypoints, List<Location> trackPoints, List<ParcelablePoints> remainingPoints) {
        List<ParcelablePoints> list;
        Timber.INSTANCE.d("handleOpenModeGpxRoute trackpoints size: " + trackPoints.size(), new Object[0]);
        NavigatorMap navigatorMap = this.mNavigatorMap;
        NavigatorMap navigatorMap2 = null;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        Location myLocation = navigatorMap.getMyLocation();
        if (myLocation == null) {
            return;
        }
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(toSearchResult(myLocation), CollectionsKt.first((List) waypoints), CollectionsKt.last((List) waypoints));
        NavigatorMap navigatorMap3 = this.mNavigatorMap;
        if (navigatorMap3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap3 = null;
        }
        navigatorMap3.getWaypointList().clear();
        NavigatorMap navigatorMap4 = this.mNavigatorMap;
        if (navigatorMap4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
        } else {
            navigatorMap2 = navigatorMap4;
        }
        navigatorMap2.getWaypointList().addAll(arrayListArrayListOf);
        NavigatorMap.INSTANCE.getSharedInstance().setLastWaypoint((SearchResult) CollectionsKt.last((List) waypoints));
        if (this.resumeFromDashboard && (list = remainingPoints) != null && !list.isEmpty()) {
            trackPoints = Route.INSTANCE.getRemainingPointsAsLocations(remainingPoints);
            Intrinsics.checkNotNull(trackPoints);
        }
        calculateGpxRoute(myLocation, trackPoints, (SearchResult) CollectionsKt.last((List) waypoints));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, android.app.AlertDialog] */
    public final void showDrivingModesInfoDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View viewInflate = getLayoutInflater().inflate(R.layout.smart_range_driving_mode_dialog, (ViewGroup) null);
        MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(R.id.drivingModesInfoCloseBtn);
        MaterialButton materialButton2 = (MaterialButton) viewInflate.findViewById(R.id.drivingModesInfoLearnMoreBtn);
        builder.setView(viewInflate);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = builder.create();
        ((AlertDialog) objectRef.element).show();
        materialButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda18
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorActivity.showDrivingModesInfoDialog$lambda$0(objectRef, view);
            }
        });
        materialButton2.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.showSmartRangeTutorial();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showDrivingModesInfoDialog$lambda$0(Ref.ObjectRef objectRef, View view) {
        ((AlertDialog) objectRef.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, android.app.AlertDialog] */
    public final void showSmartRangeTutorial() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View viewInflate = getLayoutInflater().inflate(R.layout.layout_navigation_tutorial, (ViewGroup) null);
        final ViewPager viewPager = (ViewPager) viewInflate.findViewById(R.id.navigationTutorialPager);
        ViewPagerIndicator viewPagerIndicator = (ViewPagerIndicator) viewInflate.findViewById(R.id.navigationTutorialPagerIndicator);
        Intrinsics.checkNotNull(viewInflate);
        NavigationTutorialPagerAdapter navigationTutorialPagerAdapter = new NavigationTutorialPagerAdapter(this, viewInflate);
        viewPager.setAdapter(navigationTutorialPagerAdapter);
        viewPager.addOnPageChangeListener(navigationTutorialPagerAdapter);
        viewPagerIndicator.setupWithViewPager(viewPager);
        builder.setView(viewInflate);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = builder.create();
        ((MaterialButton) viewInflate.findViewById(R.id.navigationTutorialCloseButton)).setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda28
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorActivity.showSmartRangeTutorial$lambda$0(objectRef, view);
            }
        });
        ((MaterialButton) viewInflate.findViewById(R.id.navigationTutorialNextButton)).setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda29
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorActivity.showSmartRangeTutorial$lambda$1(viewPager, view);
            }
        });
        ((MaterialButton) viewInflate.findViewById(R.id.navigationTutorialCloseButton2)).setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda30
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorActivity.showSmartRangeTutorial$lambda$2(objectRef, view);
            }
        });
        ((AlertDialog) objectRef.element).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showSmartRangeTutorial$lambda$0(Ref.ObjectRef objectRef, View view) {
        ((AlertDialog) objectRef.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSmartRangeTutorial$lambda$1(ViewPager viewPager, View view) {
        PagerAdapter adapter = viewPager.getAdapter();
        if (adapter == null || viewPager.getCurrentItem() >= adapter.getCount() - 1) {
            return;
        }
        viewPager.setCurrentItem(viewPager.getCurrentItem() + 1, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showSmartRangeTutorial$lambda$2(Ref.ObjectRef objectRef, View view) {
        ((AlertDialog) objectRef.element).dismiss();
    }

    private final void showNavigationTutorialWhenNavigatorStarts() {
        if (PersistentPreferences.INSTANCE.getHasSmartRangeTutorialDisplayed() || !SmartRangeManager.INSTANCE.isSmartRangeEnabled()) {
            return;
        }
        showSmartRangeTutorial();
        PersistentPreferences.INSTANCE.setHasSmartRangeTutorialDisplayed(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // it.dtales.aprilia.navigator.routing.SmartRangeManager.Listener
    public void onSmartRangeDataFiltering(boolean running, double value) {
        double dDistanceFromMetricToCurrentUnit;
        ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationInfoSuggestedConsValue.setTextColor(getColor(R.color.black));
        SmartRangeManager companion = SmartRangeManager.INSTANCE.getInstance();
        if (companion != null && companion.getIsElectric()) {
            NavigatorMap navigatorMap = this.mNavigatorMap;
            NavigatorLayoutState navigatorLayoutState = null;
            if (navigatorMap == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap = null;
            }
            if (navigatorMap.getNavigationRunningState() != TurnByTurnManager.NavigationState.RUNNING) {
                double dEnergyConsumptionFromMetricToCurrentUnit = DataManager.INSTANCE.getVehicleDataManager().energyConsumptionFromMetricToCurrentUnit(value);
                ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationInfoSuggestedConsValue.setText(new DecimalFormat(IdManager.DEFAULT_VERSION_NAME).format(dEnergyConsumptionFromMetricToCurrentUnit) + " " + DataManager.INSTANCE.getVehicleDataManager().getEnergyConsumptionUnit().getSymbol());
                ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationInfoSuggestedConsLabel.setText(getString(R.string.smart_range_total_energy_cons_title));
                return;
            }
            NavigatorMap navigatorMap2 = this.mNavigatorMap;
            if (navigatorMap2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap2 = null;
            }
            if (navigatorMap2.getNavigationRunningState() == TurnByTurnManager.NavigationState.RUNNING) {
                BaseVehicleDataManager vehicleDataManager = DataManager.INSTANCE.getVehicleDataManager();
                SmartRangeManager companion2 = SmartRangeManager.INSTANCE.getInstance();
                dDistanceFromMetricToCurrentUnit = vehicleDataManager.distanceFromMetricToCurrentUnit((companion2 != null ? companion2.getRemainingRangeKm() : 0.0d) - (((double) NavigatorMap.INSTANCE.getSharedInstance().getTripDistanceLeftInMeters()) / 1000.0d));
            } else {
                BaseVehicleDataManager vehicleDataManager2 = DataManager.INSTANCE.getVehicleDataManager();
                SmartRangeManager companion3 = SmartRangeManager.INSTANCE.getInstance();
                dDistanceFromMetricToCurrentUnit = vehicleDataManager2.distanceFromMetricToCurrentUnit(companion3 != null ? companion3.getRemainingRangeKm() : 0.0d);
            }
            AppCompatTextView appCompatTextView = ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationInfoSuggestedConsValue;
            NavigatorLayoutState navigatorLayoutState2 = this.navigatorLayoutState;
            if (navigatorLayoutState2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navigatorLayoutState");
            } else {
                navigatorLayoutState = navigatorLayoutState2;
            }
            appCompatTextView.setText(navigatorLayoutState.getDistanceFormatter().format(dDistanceFromMetricToCurrentUnit) + " " + DataManager.INSTANCE.getVehicleDataManager().getDistanceUnit().getSymbol());
            ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationInfoSuggestedConsLabel.setText(getString(R.string.navigator_navigation_remaining_range_label));
            if (dDistanceFromMetricToCurrentUnit <= 0.0d) {
                ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationInfoSuggestedConsValue.setTextColor(getColor(R.color.smart_range_red));
                return;
            }
            return;
        }
        ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationInfoSuggestedConsLabel.setText(getString(R.string.navigator_navigation_suggested_cons_label));
        double dFuelConsumptionFromMetricToCurrentUnit = DataManager.INSTANCE.getVehicleDataManager().fuelConsumptionFromMetricToCurrentUnit(value);
        ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationInfoSuggestedConsValue.setText(new DecimalFormat(IdManager.DEFAULT_VERSION_NAME).format(dFuelConsumptionFromMetricToCurrentUnit) + " " + DataManager.INSTANCE.getVehicleDataManager().getFuelConsumptionUnit().getSymbol());
    }

    @Override // it.dtales.aprilia.navigator.routing.SmartRangeManager.Listener
    public void onDrivingModeUpdated(SmartRangeManager.DrivingMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        updateEtaCons();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateEtaCons() {
        Timber.INSTANCE.d("[SR] updateEtaCons tripDistance: ", new Object[0]);
        ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationInfoEtaConsValue.setTextColor(getColor(R.color.black));
        SmartRangeManager companion = SmartRangeManager.INSTANCE.getInstance();
        if (companion != null && companion.getIsElectric()) {
            NavigatorMap navigatorMap = this.mNavigatorMap;
            NavigatorLayoutState navigatorLayoutState = null;
            if (navigatorMap == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap = null;
            }
            if (navigatorMap.getNavigationRunningState().isRunning()) {
                double tripDistanceLeftInMeters = ((double) NavigatorMap.INSTANCE.getSharedInstance().getTripDistanceLeftInMeters()) / 1000.0d;
                BaseVehicleDataManager vehicleDataManager = DataManager.INSTANCE.getVehicleDataManager();
                SmartRangeManager companion2 = SmartRangeManager.INSTANCE.getInstance();
                double dDistanceFromMetricToCurrentUnit = vehicleDataManager.distanceFromMetricToCurrentUnit((companion2 != null ? companion2.getRemainingRangeKm() : 0.0d) - tripDistanceLeftInMeters);
                AppCompatTextView appCompatTextView = ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationInfoEtaConsValue;
                NavigatorLayoutState navigatorLayoutState2 = this.navigatorLayoutState;
                if (navigatorLayoutState2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navigatorLayoutState");
                } else {
                    navigatorLayoutState = navigatorLayoutState2;
                }
                appCompatTextView.setText(navigatorLayoutState.getDistanceFormatter().format(dDistanceFromMetricToCurrentUnit) + " " + DataManager.INSTANCE.getVehicleDataManager().getDistanceUnit().getSymbol());
                ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationInfoEtaConsLabel.setText(getString(R.string.navigator_navigation_remaining_range_label));
                if (dDistanceFromMetricToCurrentUnit <= 0.0d) {
                    ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationInfoEtaConsValue.setTextColor(getColor(R.color.smart_range_red));
                    return;
                }
                return;
            }
            SmartRangeManager companion3 = SmartRangeManager.INSTANCE.getInstance();
            double dEnergyConsumptionFromMetricToCurrentUnit = DataManager.INSTANCE.getVehicleDataManager().energyConsumptionFromMetricToCurrentUnit(companion3 != null ? companion3.getTotalTripFuelCons() : 0.0d);
            ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationInfoEtaConsValue.setText(new DecimalFormat(IdManager.DEFAULT_VERSION_NAME).format(dEnergyConsumptionFromMetricToCurrentUnit) + " " + DataManager.INSTANCE.getVehicleDataManager().getEnergyConsumptionUnit().getSymbol());
            ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationInfoEtaConsLabel.setText(getString(R.string.smart_range_total_energy_cons_title));
            return;
        }
        SmartRangeManager companion4 = SmartRangeManager.INSTANCE.getInstance();
        double dVolumeFromMetricToCurrentUnit = DataManager.INSTANCE.getVehicleDataManager().volumeFromMetricToCurrentUnit(companion4 != null ? companion4.getTotalTripFuelCons() : 0.0d);
        ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationInfoEtaConsValue.setText(this.volumeFormatter.format(dVolumeFromMetricToCurrentUnit) + " " + DataManager.INSTANCE.getVehicleDataManager().getVolumeUnit().getSymbol());
        ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationInfoEtaConsLabel.setText(getString(R.string.navigator_navigation_suggested_cons_label));
    }

    private final void setNavigationOptions() {
        OptimizationMode optimizationMode;
        UnitSystem unitSystem;
        Timber.INSTANCE.d("setNavigationOptions: " + Locale.getDefault().getDisplayName() + " " + Locale.getDefault().getDisplayLanguage(), new Object[0]);
        if (Integer.parseInt(PersistentPreferences.INSTANCE.getRouteType()) == 1) {
            optimizationMode = OptimizationMode.FASTEST;
        } else {
            optimizationMode = OptimizationMode.SHORTEST;
        }
        NavigatorMap navigatorMap = this.mNavigatorMap;
        NavigatorMap navigatorMap2 = null;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        navigatorMap.getNavigationOptions().routeOptions.optimizationMode = optimizationMode;
        ArrayList arrayList = new ArrayList();
        if (PersistentPreferences.INSTANCE.getAvoidTollRoutes()) {
            arrayList.add(RoadFeatures.TOLL_ROAD);
        }
        if (PersistentPreferences.INSTANCE.getAvoidHighwayRoutes()) {
            arrayList.add(RoadFeatures.CONTROLLED_ACCESS_HIGHWAY);
        }
        if (PersistentPreferences.INSTANCE.getAvoidTunnelRoutes()) {
            arrayList.add(RoadFeatures.TUNNEL);
        }
        if (PersistentPreferences.INSTANCE.getAvoidBoatRoutes()) {
            arrayList.add(RoadFeatures.FERRY);
        }
        if (PersistentPreferences.INSTANCE.getAvoidDirtRoutes()) {
            arrayList.add(RoadFeatures.DIRT_ROAD);
        }
        if (PersistentPreferences.INSTANCE.getAvoidUTurns()) {
            arrayList.add(RoadFeatures.U_TURNS);
        }
        NavigatorMap navigatorMap3 = this.mNavigatorMap;
        if (navigatorMap3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap3 = null;
        }
        navigatorMap3.getNavigationOptions().avoidanceOptions.roadFeatures = arrayList;
        if (DataManager.INSTANCE.getVehicleDataManager().getDistanceUnit() == DistanceUnit.METRIC) {
            unitSystem = UnitSystem.METRIC;
        } else if (this.isUS) {
            unitSystem = UnitSystem.IMPERIAL_US;
        } else {
            unitSystem = UnitSystem.IMPERIAL_UK;
        }
        NavigatorMap navigatorMap4 = this.mNavigatorMap;
        if (navigatorMap4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap4 = null;
        }
        navigatorMap4.setUnitSystem(unitSystem);
        NavigatorMap navigatorMap5 = this.mNavigatorMap;
        if (navigatorMap5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
        } else {
            navigatorMap2 = navigatorMap5;
        }
        navigatorMap2.getNavigationOptions().textOptions.unitSystem = unitSystem;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showBottomSheet() {
        Timber.INSTANCE.d("show bottom sheet", new Object[0]);
        ((ActivityNavigatorBinding) getViewBinding()).guidelineHorizontal.setGuidelinePercent(0.79f);
        ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.getRoot().setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void hideBottomSheet() {
        ((ActivityNavigatorBinding) getViewBinding()).guidelineHorizontal.setGuidelinePercent(1.0f);
        ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.getRoot().setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void calculateRoute(List<SearchResult> searchResults) {
        Timber.INSTANCE.d("Calculate route!", new Object[0]);
        NavigatorMap navigatorMap = this.mNavigatorMap;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        if (navigatorMap.calculateRoute(searchResults)) {
            showWaitDialog(R.string.navigator_wait_calculating_route_message, false);
        } else {
            MessageDialogKt.createMessageDialog$default(this, "Position not ready. You must ensure that your GPS is enabled", null, 4, null).show();
        }
    }

    static /* synthetic */ void calculateGpxRoute$default(NavigatorActivity navigatorActivity, Location location, List list, SearchResult searchResult, int i, Object obj) {
        if ((i & 4) != 0) {
            searchResult = null;
        }
        navigatorActivity.calculateGpxRoute(location, list, searchResult);
    }

    private final void calculateGpxRoute(Location currentLocation, List<Location> locations, SearchResult destinationWaypoint) {
        Timber.INSTANCE.d("Import route!", new Object[0]);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C05001(currentLocation, locations, destinationWaypoint, null), 3, null);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorActivity$calculateGpxRoute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NavigatorActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.NavigatorActivity$calculateGpxRoute$1", f = "NavigatorActivity.kt", i = {}, l = {965}, m = "invokeSuspend", n = {}, nl = {966}, s = {}, v = 2)
    static final class C05001 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Location $currentLocation;
        final /* synthetic */ SearchResult $destinationWaypoint;
        final /* synthetic */ List<Location> $locations;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05001(Location location, List<Location> list, SearchResult searchResult, Continuation<? super C05001> continuation) {
            super(2, continuation);
            this.$currentLocation = location;
            this.$locations = list;
            this.$destinationWaypoint = searchResult;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NavigatorActivity.this.new C05001(this.$currentLocation, this.$locations, this.$destinationWaypoint, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05001) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NavigatorMap navigatorMap = NavigatorActivity.this.mNavigatorMap;
                if (navigatorMap == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap = null;
                }
                this.label = 1;
                obj = navigatorMap.calculateGpxRoute(this.$currentLocation, this.$locations, this.$destinationWaypoint, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            RoutingError routingError = (RoutingError) obj;
            if (routingError == null) {
                NavigatorActivity.this.showWaitDialog(R.string.navigator_wait_calculating_route_message, false);
            } else {
                NavigatorActivity.this.onRouteCalculated(routingError, null);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startNavigation(boolean simulation, boolean isResume) {
        NavigatorMap navigatorMap;
        Timber.INSTANCE.d("startNavigation: simulation = " + simulation, new Object[0]);
        OpenMode openMode = this.openMode;
        if ((openMode instanceof OpenMode.FromCurrentLocationToLastDestination) || (openMode instanceof OpenMode.FromCurrentLocationToDestinationIndex)) {
            this.openMode = OpenMode.Normal.INSTANCE;
        }
        if (!this.openMode.isGpxRoute()) {
            ArrayList arrayList = new ArrayList();
            NavigatorMap navigatorMap2 = this.mNavigatorMap;
            if (navigatorMap2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap2 = null;
            }
            for (SearchResult searchResult : navigatorMap2.getWaypointList()) {
                SearchResult searchResult2 = searchResult;
                if (!searchResult2.isYourLocation() && !searchResult2.isGasStation()) {
                    arrayList.add(searchResult);
                }
            }
            NavigatorMap navigatorMap3 = this.mNavigatorMap;
            if (navigatorMap3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap3 = null;
            }
            if (!navigatorMap3.getNavigationSkipWaypoint()) {
                SavedRoute savedRoute = new SavedRoute(arrayList);
                NavigatorMap navigatorMap4 = this.mNavigatorMap;
                if (navigatorMap4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap4 = null;
                }
                NavigatorActivity navigatorActivity = this;
                navigatorMap4.saveNavigation(navigatorActivity, savedRoute);
                ArrayList arrayList2 = new ArrayList();
                NavigatorMap navigatorMap5 = this.mNavigatorMap;
                if (navigatorMap5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap5 = null;
                }
                for (SearchResult searchResult3 : navigatorMap5.getWaypointList()) {
                    if (!searchResult3.isYourLocation()) {
                        arrayList2.add(searchResult3);
                    }
                }
                NavigatorMap navigatorMap6 = this.mNavigatorMap;
                if (navigatorMap6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap6 = null;
                }
                navigatorMap6.saveIncompleteTrip(navigatorActivity, arrayList2);
            }
        }
        Timber.INSTANCE.d("Turn by Turn navigation should start!", new Object[0]);
        NavigatorMap navigatorMap7 = this.mNavigatorMap;
        if (navigatorMap7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        } else {
            navigatorMap = navigatorMap7;
        }
        navigatorMap.startTurnByTurnNavigation(this, !this.openMode.isGpxRoute(), simulation, isResume, this.openMode.isGpxRoute());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopNavigation() {
        Timber.INSTANCE.d("stopNavigation", new Object[0]);
        NavigatorMap navigatorMap = this.mNavigatorMap;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        navigatorMap.stopTurnByTurnNavigation(false);
        SmartRangeManager companion = SmartRangeManager.INSTANCE.getInstance();
        if (companion != null) {
            companion.stopDataFiltering();
        }
    }

    private final void pauseNavigation() {
        Timber.INSTANCE.d("pauseNavigation", new Object[0]);
        NavigatorMap navigatorMap = this.mNavigatorMap;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        navigatorMap.pauseTurnByTurnNavigation(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updatePausedRoute(List<Location> trackPoints) {
        NavigatorMap navigatorMap = this.mNavigatorMap;
        NavigatorMap navigatorMap2 = null;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        Location myLocation = navigatorMap.getMyLocation();
        if (myLocation == null) {
            return;
        }
        NavigatorMap navigatorMap3 = this.mNavigatorMap;
        if (navigatorMap3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
        } else {
            navigatorMap2 = navigatorMap3;
        }
        List<Location> trackPointsList = navigatorMap2.getTrackPointsList();
        Intrinsics.checkNotNull(trackPointsList);
        calculateGpxRoute$default(this, myLocation, trackPointsList, null, 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setLayoutNotNavigating() {
        CardView root = ((ActivityNavigatorBinding) getViewBinding()).viewMenuSettings.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewExtensionKt.show(root);
        ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationInfoStopNavigation.setVisibility(8);
        ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationInfoStartNavigation.setVisibility(0);
        ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationSaveRouteButton.setVisibility(0);
        ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationSkipWaypointButton.setVisibility(8);
        hideBottomSheet();
        ((ActivityNavigatorBinding) getViewBinding()).toolbarNavigation.setVisibility(8);
        ((ActivityNavigatorBinding) getViewBinding()).toolbarLayout.getRoot().setVisibility(0);
        ((ActivityNavigatorBinding) getViewBinding()).tvToolbarNavigationTitle.setText("");
        ((ActivityNavigatorBinding) getViewBinding()).searchView.setQuery("", false);
        ((ActivityNavigatorBinding) getViewBinding()).searchView.setVisibility(0);
        Window window = getWindow();
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(ContextExtensionKt.getColorFromAttr$default(this, androidx.appcompat.R.attr.colorPrimaryDark, null, false, 6, null));
        }
    }

    static /* synthetic */ void askForStopNavigation$default(NavigatorActivity navigatorActivity, OpenMode openMode, TurnByTurnManager.NavigationState navigationState, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        navigatorActivity.askForStopNavigation(openMode, navigationState, z);
    }

    private final void askForStopNavigation(OpenMode openMode, TurnByTurnManager.NavigationState navigationState, boolean backPressed) {
        if (openMode.isGpxRoute() && navigationState.isRunning() && !backPressed) {
            pauseNavigation();
        } else {
            new MaterialAlertDialogBuilder(this).setMessage(R.string.navigator_stop_navigation_alert_message).setPositiveButton(R.string.yes, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda24
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.f$0.stopNavigation();
                }
            }).setNegativeButton(R.string.no, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda25
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    NavigatorActivity.askForStopNavigation$lambda$1(dialogInterface, i);
                }
            }).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void askForSkipWaypoint() {
        new MaterialAlertDialogBuilder(this).setMessage(R.string.navigator_waypoints_skip_confirm_message).setPositiveButton(R.string.yes, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda21
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                NavigatorActivity.askForSkipWaypoint$lambda$0(this.f$0, dialogInterface, i);
            }
        }).setNegativeButton(R.string.no, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda23
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                NavigatorActivity.askForSkipWaypoint$lambda$1(dialogInterface, i);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void askForSkipWaypoint$lambda$0(NavigatorActivity navigatorActivity, DialogInterface dialogInterface, int i) {
        NavigatorMap navigatorMap = navigatorActivity.mNavigatorMap;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        navigatorMap.skipWaypoint(navigatorActivity, false);
    }

    private final void showFirstAccessInfoDialog() {
        if (PersistentPreferences.INSTANCE.isNaviFirstAccess()) {
            new MaterialAlertDialogBuilder(this).setMessage(R.string.navigator_first_access_message).setPositiveButton(R.string.common_ok, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda20
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    NavigatorActivity.showFirstAccessInfoDialog$lambda$0(this.f$0, dialogInterface, i);
                }
            }).show();
            PersistentPreferences.INSTANCE.setNaviFirstAccess(false);
        } else {
            showNavigationTutorialWhenNavigatorStarts();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showFirstAccessInfoDialog$lambda$0(NavigatorActivity navigatorActivity, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        navigatorActivity.showNavigationTutorialWhenNavigatorStarts();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void manageSearchResultSelection(SearchResult result) {
        SearchResult searchResult;
        NavigatorMap navigatorMap = null;
        if (this.editMode) {
            int i = this.selectedWaypointIndex;
            if (i >= 0) {
                NavigatorMap navigatorMap2 = this.mNavigatorMap;
                if (navigatorMap2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap2 = null;
                }
                if (i < navigatorMap2.getWaypointList().size()) {
                    NavigatorMap navigatorMap3 = this.mNavigatorMap;
                    if (navigatorMap3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                        navigatorMap3 = null;
                    }
                    navigatorMap3.getWaypointList().set(this.selectedWaypointIndex, result);
                    this.editMode = false;
                }
            }
        } else {
            NavigatorMap navigatorMap4 = this.mNavigatorMap;
            if (navigatorMap4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap4 = null;
            }
            if (navigatorMap4.getWaypointList().size() == 0) {
                NavigatorMap navigatorMap5 = this.mNavigatorMap;
                if (navigatorMap5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap5 = null;
                }
                Location myLocation = navigatorMap5.getMyLocation();
                if (myLocation == null || (searchResult = toSearchResult(myLocation)) == null) {
                    return;
                }
                NavigatorMap navigatorMap6 = this.mNavigatorMap;
                if (navigatorMap6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap6 = null;
                }
                navigatorMap6.getWaypointList().add(searchResult);
            }
            NavigatorMap navigatorMap7 = this.mNavigatorMap;
            if (navigatorMap7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap7 = null;
            }
            SearchResult searchResult2 = (SearchResult) CollectionsKt.lastOrNull((List) navigatorMap7.getWaypointList());
            if (Intrinsics.areEqual(searchResult2 != null ? searchResult2.getAddress() : null, getResources().getString(R.string.navigator_waypoints_starting_point_label))) {
                NavigatorMap navigatorMap8 = this.mNavigatorMap;
                if (navigatorMap8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap8 = null;
                }
                ArrayList<SearchResult> waypointList = navigatorMap8.getWaypointList();
                NavigatorMap navigatorMap9 = this.mNavigatorMap;
                if (navigatorMap9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap9 = null;
                }
                waypointList.add(navigatorMap9.getWaypointList().size() - 1, result);
            } else {
                NavigatorMap navigatorMap10 = this.mNavigatorMap;
                if (navigatorMap10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap10 = null;
                }
                navigatorMap10.getWaypointList().add(result);
            }
            WaypointView waypointView = ((ActivityNavigatorBinding) getViewBinding()).waypointsRecyclerView;
            NavigatorMap navigatorMap11 = this.mNavigatorMap;
            if (navigatorMap11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap11 = null;
            }
            waypointView.scrollToPosition(navigatorMap11.getWaypointList().size() - 1);
        }
        setNavigationIdleLayoutState$default(this, null, false, 3, null);
        NavigatorMap navigatorMap12 = this.mNavigatorMap;
        if (navigatorMap12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
        } else {
            navigatorMap = navigatorMap12;
        }
        calculateRoute(navigatorMap.getWaypointList());
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorActivity$fetchLatnAddressForSearchResults$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NavigatorActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.NavigatorActivity$fetchLatnAddressForSearchResults$2", f = "NavigatorActivity.kt", i = {0, 0, 0, 0, 0}, l = {1145}, m = "invokeSuspend", n = {"$this$forEach$iv", "element$iv", "it", "$i$f$forEach", "$i$a$-forEach-NavigatorActivity$fetchLatnAddressForSearchResults$2$1"}, nl = {1146}, s = {"L$0", "L$3", "L$4", "I$0", "I$1"}, v = 2)
    static final class C05012 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<SearchResult> $searchResults;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ NavigatorActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05012(List<SearchResult> list, NavigatorActivity navigatorActivity, Continuation<? super C05012> continuation) {
            super(2, continuation);
            this.$searchResults = list;
            this.this$0 = navigatorActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C05012(this.$searchResults, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05012) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0042  */
        /* JADX WARN: Code duplicated, block: B:15:0x0080  */
        /* JADX WARN: Code duplicated, block: B:18:0x00b0 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:25:0x007a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:27:? A[LOOP:0: B:9:0x003c->B:27:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00ae -> B:19:0x00b1). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 232
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.piaggio.bike.ui.navigator.main.NavigatorActivity.C05012.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchLatnAddressForSearchResults(List<SearchResult> list, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C05012(list, this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // it.dtales.aprilia.navigator.navigation.TurnByTurnManager.NavigationDelegate
    public void onNavigationStarted(boolean isResume) {
        SmartRangeManager companion;
        Timber.INSTANCE.d("onNavigationStart: openMode = " + this.openMode, new Object[0]);
        NavigationService.INSTANCE.start(this);
        setNavigationRunningLayoutState$default(this, null, 1, null);
        if (this.openMode.isGpxRoute()) {
            getGpxNavigatorViewModel().action(new GpxNavigatorViewModel.UiAction.OnRouteStarted(isResume));
        }
        if (SmartRangeManager.INSTANCE.isSmartRangeEnabled() && NavigatorMap.INSTANCE.getSharedInstance().getNavigationRunningState() == TurnByTurnManager.NavigationState.RUNNING && (companion = SmartRangeManager.INSTANCE.getInstance()) != null) {
            companion.startDataFiltering();
        }
    }

    @Override // it.dtales.aprilia.navigator.navigation.TurnByTurnManager.NavigationDelegate
    public void onNavigationPaused(com.here.sdk.routing.Route route) {
        Intrinsics.checkNotNullParameter(route, "route");
        Timber.INSTANCE.d("onNavigationPaused: openMode = " + this.openMode, new Object[0]);
        setNavigationPausedLayoutState$default(this, null, null, false, 7, null);
        if (this.openMode.isGpxRoute()) {
            NavigatorMap navigatorMap = this.mNavigatorMap;
            if (navigatorMap == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap = null;
            }
            Location myLocation = navigatorMap.getMyLocation();
            Intrinsics.checkNotNull(myLocation);
            getGpxNavigatorViewModel().action(new GpxNavigatorViewModel.UiAction.OnRoutePaused(myLocation));
        }
    }

    @Override // it.dtales.aprilia.navigator.navigation.TurnByTurnManager.NavigationDelegate
    public void onNavigationStopped(boolean isFinished) {
        Timber.INSTANCE.d("onNavigationStopped: isFinished = " + isFinished, new Object[0]);
        NavigatorActivity navigatorActivity = this;
        NavigationService.INSTANCE.stop(navigatorActivity);
        SmartRangeManager companion = SmartRangeManager.INSTANCE.getInstance();
        if (companion != null) {
            companion.stopDataFiltering();
        }
        if (this.openMode.isGpxRoute()) {
            getGpxNavigatorViewModel().action(new GpxNavigatorViewModel.UiAction.OnRouteStopped(isFinished));
        } else if (isFinished) {
            NavigatorMap navigatorMap = this.mNavigatorMap;
            if (navigatorMap == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap = null;
            }
            navigatorMap.deleteIncompleteTrip(navigatorActivity);
        }
        if (!isFinished) {
            clearWaypoints();
            setNavigationDefaultLayoutState();
        }
        this.openMode = OpenMode.Normal.INSTANCE;
    }

    @Override // it.dtales.aprilia.navigator.navigation.TurnByTurnManager.NavigationDelegate
    public void onStopoverReached(int position, MilestoneStatus milestoneStatus) {
        Intrinsics.checkNotNullParameter(milestoneStatus, "milestoneStatus");
        NavigatorMap navigatorMap = this.mNavigatorMap;
        NavigatorMap navigatorMap2 = null;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        if (navigatorMap.getWaypointList().size() > position) {
            Timber.Companion companion = Timber.INSTANCE;
            NavigatorMap navigatorMap3 = this.mNavigatorMap;
            if (navigatorMap3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap3 = null;
            }
            companion.d("Reached waypoint position = " + position + " Number of waypoints: " + navigatorMap3.getWaypointList().size(), new Object[0]);
            Timber.Companion companion2 = Timber.INSTANCE;
            NavigatorMap navigatorMap4 = this.mNavigatorMap;
            if (navigatorMap4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap4 = null;
            }
            companion2.d("Reached at: " + position + " " + navigatorMap4.getWaypointList().get(position).getAddress(), new Object[0]);
            NavigatorMap navigatorMap5 = this.mNavigatorMap;
            if (navigatorMap5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap5 = null;
            }
            navigatorMap5.setNavigationCurrentWaypointIndex(position);
            if (this.openMode.isGpxRoute()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            NavigatorMap navigatorMap6 = this.mNavigatorMap;
            if (navigatorMap6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap6 = null;
            }
            int size = navigatorMap6.getWaypointList().size();
            for (int i = position + 1; i < size; i++) {
                NavigatorMap navigatorMap7 = this.mNavigatorMap;
                if (navigatorMap7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap7 = null;
                }
                arrayList.add(navigatorMap7.getWaypointList().get(i));
            }
            NavigatorMap navigatorMap8 = this.mNavigatorMap;
            if (navigatorMap8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            } else {
                navigatorMap2 = navigatorMap8;
            }
            navigatorMap2.saveIncompleteTrip(this, arrayList);
        }
    }

    @Override // it.dtales.aprilia.navigator.navigation.TurnByTurnManager.NavigationDelegate
    public void onReroutingResult(RoutingError error, List<com.here.sdk.routing.Route> routeList) {
        com.here.sdk.routing.Route route;
        SmartRangeManager companion;
        if (routeList == null || (route = routeList.get(0)) == null || (companion = SmartRangeManager.INSTANCE.getInstance()) == null) {
            return;
        }
        companion.recalculateSmartRange(route);
    }

    @Override // it.dtales.aprilia.navigator.navigation.TurnByTurnManager.NavigationDataDelegate
    public void onUpdateNavigationData(NavigationData navigationData, com.here.sdk.routing.Route route) {
        Intrinsics.checkNotNullParameter(navigationData, "navigationData");
        Intrinsics.checkNotNullParameter(route, "route");
        Timber.INSTANCE.d("on update navigation data", new Object[0]);
        setNavigationRunningLayoutState(navigationData);
    }

    private final void clearWaypoints() {
        NavigatorMap navigatorMap = this.mNavigatorMap;
        NavigatorMap navigatorMap2 = null;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        navigatorMap.getWaypointList().clear();
        Timber.INSTANCE.d("clear waypoints", new Object[0]);
        updateWaypointsUI();
        NavigatorMap navigatorMap3 = this.mNavigatorMap;
        if (navigatorMap3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap3 = null;
        }
        navigatorMap3.getWaypointList().clear();
        NavigatorMap navigatorMap4 = this.mNavigatorMap;
        if (navigatorMap4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap4 = null;
        }
        navigatorMap4.clearAllRoutes();
        setLayoutNotNavigating();
        NavigatorMap navigatorMap5 = this.mNavigatorMap;
        if (navigatorMap5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
        } else {
            navigatorMap2 = navigatorMap5;
        }
        navigatorMap2.centerMapCamera();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateWaypointsUI() {
        NavigatorMap navigatorMap = this.mNavigatorMap;
        NavigatorMap navigatorMap2 = null;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        if (navigatorMap.getWaypointList().size() > 0) {
            ((ActivityNavigatorBinding) getViewBinding()).searchView.setVisibility(8);
            ((ActivityNavigatorBinding) getViewBinding()).waypointsContainer.setVisibility(0);
            ((ActivityNavigatorBinding) getViewBinding()).searchResultView.setVisibility(8);
            Timber.INSTANCE.d("reload waypoints", new Object[0]);
            showBottomSheet();
        } else {
            ((ActivityNavigatorBinding) getViewBinding()).searchView.setVisibility(0);
            ((ActivityNavigatorBinding) getViewBinding()).waypointsContainer.setVisibility(8);
            hideBottomSheet();
        }
        NavigatorMap navigatorMap3 = this.mNavigatorMap;
        if (navigatorMap3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
        } else {
            navigatorMap2 = navigatorMap3;
        }
        if (navigatorMap2.getWaypointList().size() > 2) {
            ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationSaveRouteButton.setVisibility(0);
        } else {
            ((ActivityNavigatorBinding) getViewBinding()).bottomSheetNavigator.navigationSaveRouteButton.setVisibility(8);
        }
    }

    @Override // com.piaggio.bike.ui.navigator.main.waypoints.adapter.WayPointsRecyclerViewAdapter.OnWaypointActionListener
    public void onDelete(int itemPosition) {
        Timber.INSTANCE.d("on waypoint delete", new Object[0]);
        NavigatorMap navigatorMap = this.mNavigatorMap;
        NavigatorMap navigatorMap2 = null;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        if (navigatorMap.getWaypointList().size() > 2) {
            NavigatorMap navigatorMap3 = this.mNavigatorMap;
            if (navigatorMap3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap3 = null;
            }
            navigatorMap3.getWaypointList().remove(itemPosition);
            setNavigationIdleLayoutState$default(this, null, false, 3, null);
            NavigatorMap navigatorMap4 = this.mNavigatorMap;
            if (navigatorMap4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            } else {
                navigatorMap2 = navigatorMap4;
            }
            calculateRoute(navigatorMap2.getWaypointList());
            return;
        }
        clearWaypoints();
        setNavigationDefaultLayoutState();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.ui.navigator.main.waypoints.adapter.WayPointsRecyclerViewAdapter.OnWaypointActionListener
    public void onItemTap(int itemPosition, boolean editMode) {
        Timber.INSTANCE.d("on item tap " + itemPosition + "  " + editMode, new Object[0]);
        if (editMode) {
            NavigatorMap navigatorMap = this.mNavigatorMap;
            if (navigatorMap == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap = null;
            }
            if (navigatorMap.getWaypointList().get(itemPosition).isYourLocation()) {
                ((ActivityNavigatorBinding) getViewBinding()).searchView.setQueryHint(getResources().getString(R.string.navigator_waypoints_your_position_label));
            } else {
                NavigatorSearchView navigatorSearchView = ((ActivityNavigatorBinding) getViewBinding()).searchView;
                NavigatorMap navigatorMap2 = this.mNavigatorMap;
                if (navigatorMap2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap2 = null;
                }
                navigatorSearchView.setQuery(navigatorMap2.getWaypointList().get(itemPosition).getAddress(), false);
            }
            this.selectedWaypointIndex = itemPosition;
        }
        Timber.INSTANCE.d("add button clicked", new Object[0]);
        this.editMode = editMode;
        setNavigationInputSearchLayoutState$default(this, null, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.ui.navigator.main.waypoints.adapter.WayPointsRecyclerViewAdapter.OnWaypointActionListener
    public void onRoundTripChanged(boolean isRoundTrip) {
        GeoCoordinates geoCoordinates;
        NavigatorMap navigatorMap = null;
        if (isRoundTrip) {
            NavigatorMap navigatorMap2 = this.mNavigatorMap;
            if (navigatorMap2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap2 = null;
            }
            Location myLocation = navigatorMap2.getMyLocation();
            if (myLocation == null || (geoCoordinates = myLocation.coordinates) == null) {
                return;
            }
            NavigatorMap navigatorMap3 = this.mNavigatorMap;
            if (navigatorMap3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap3 = null;
            }
            ArrayList<SearchResult> waypointList = navigatorMap3.getWaypointList();
            double d = geoCoordinates.latitude;
            double d2 = geoCoordinates.longitude;
            String string = getResources().getString(R.string.navigator_waypoints_starting_point_label);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            waypointList.add(new SearchResult(d, d2, string, true, false, null, 48, null));
        } else {
            NavigatorMap navigatorMap4 = this.mNavigatorMap;
            if (navigatorMap4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap4 = null;
            }
            ArrayList<SearchResult> waypointList2 = navigatorMap4.getWaypointList();
            NavigatorMap navigatorMap5 = this.mNavigatorMap;
            if (navigatorMap5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap5 = null;
            }
            Intrinsics.checkNotNull(waypointList2.remove(CollectionsKt.getLastIndex(navigatorMap5.getWaypointList())));
        }
        NavigatorMap navigatorMap6 = this.mNavigatorMap;
        if (navigatorMap6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
        } else {
            navigatorMap = navigatorMap6;
        }
        calculateRoute(navigatorMap.getWaypointList());
        RecyclerView.Adapter adapter = ((ActivityNavigatorBinding) getViewBinding()).waypointsRecyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.ui.navigator.main.waypoints.adapter.WayPointsRecyclerViewAdapter.OnWaypointActionListener
    public void onStartDrag(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        ((ActivityNavigatorBinding) getViewBinding()).waypointsRecyclerView.startDrag(viewHolder);
    }

    @Override // com.piaggio.bike.ui.navigator.main.waypoints.adapter.WayPointsRecyclerViewAdapter.OnWaypointActionListener
    public void onDragCompleted() {
        NavigatorMap navigatorMap = null;
        setNavigationIdleLayoutState$default(this, null, false, 3, null);
        NavigatorMap navigatorMap2 = this.mNavigatorMap;
        if (navigatorMap2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
        } else {
            navigatorMap = navigatorMap2;
        }
        calculateRoute(navigatorMap.getWaypointList());
    }

    @Override // com.piaggio.bike.ui.navigator.main.waypoints.adapter.WayPointsRecyclerViewAdapter.OnWaypointActionListener
    public void onItemMoved(int fromPosition, int toPosition) {
        NavigatorMap navigatorMap = this.mNavigatorMap;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        Collections.swap(navigatorMap.getWaypointList(), fromPosition, toPosition);
        setNavigationIdleLayoutState$default(this, null, false, 3, null);
    }

    @Override // it.dtales.aprilia.navigator.NavigatorMap.Delegate
    public void onNavigatorStartInit() {
        Timber.INSTANCE.d("HereSDK Map: on navigator start init", new Object[0]);
        this.isNavInitializing = true;
        IDashboardConnector dashboardConnector = DataManager.INSTANCE.getDashboardConnector();
        if (dashboardConnector != null) {
            dashboardConnector.pauseReading();
        }
        BaseActivity.showWaitDialog$default(this, 0, false, null, null, false, 31, null);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0037  */
    @Override // it.dtales.aprilia.navigator.NavigatorMap.Delegate
    public void onNavigatorReady() {
        Timber.INSTANCE.d("HereSDK Map: on navigator ready", new Object[0]);
        if (this.isNavInitializing) {
            CountDownTimerC05021 countDownTimerC05021 = new CountDownTimerC05021();
            this.locationCountDownTimer = countDownTimerC05021;
            countDownTimerC05021.start();
            this.isNavInitializing = false;
        }
        if (getAppPermissionManager().locationPermissionIsGranted()) {
            NavigatorMap navigatorMap = this.mNavigatorMap;
            if (navigatorMap == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap = null;
            }
            if (navigatorMap.getMyLocation() != null) {
                dismissWaitDialog();
            }
        } else {
            dismissWaitDialog();
        }
        NavigatorLayoutState navigatorLayoutState = this.navigatorLayoutState;
        if (navigatorLayoutState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigatorLayoutState");
            navigatorLayoutState = null;
        }
        NavigatorActivityLayoutState state = navigatorLayoutState.getState();
        if (state != null) {
            NavigatorLayoutState navigatorLayoutState2 = this.navigatorLayoutState;
            if (navigatorLayoutState2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navigatorLayoutState");
                navigatorLayoutState2 = null;
            }
            boolean zIsSmartRangeEnabled = SmartRangeManager.INSTANCE.isSmartRangeEnabled();
            boolean zIsDrivingModeSheetToggled = state.isDrivingModeSheetToggled();
            SmartRangeManager companion = SmartRangeManager.INSTANCE.getInstance();
            navigatorLayoutState2.setState(state.copyState(zIsSmartRangeEnabled, zIsDrivingModeSheetToggled, companion != null ? companion.getDrivingMode() : null));
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorActivity$onNavigatorReady$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NavigatorActivity.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"com/piaggio/bike/ui/navigator/main/NavigatorActivity$onNavigatorReady$1", "Landroid/os/CountDownTimer;", "onTick", "", "millisUntilFinished", "", "onFinish", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CountDownTimerC05021 extends CountDownTimer {
        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
        }

        CountDownTimerC05021() {
            super(15000L, 15000L);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            NavigatorActivity.this.dismissWaitDialog();
            NavigatorActivity navigatorActivity = NavigatorActivity.this;
            int i = R.string.location_service_error;
            final NavigatorActivity navigatorActivity2 = NavigatorActivity.this;
            navigatorActivity.showErrorDialog(i, (Function0<Unit>) new Function0() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$onNavigatorReady$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return NavigatorActivity.CountDownTimerC05021.onFinish$lambda$0(navigatorActivity2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onFinish$lambda$0(NavigatorActivity navigatorActivity) {
            navigatorActivity.finish();
            return Unit.INSTANCE;
        }
    }

    @Override // it.dtales.aprilia.navigator.NavigatorMap.Delegate
    public void onNavigatorReadyWithPosition() {
        Timber.INSTANCE.d("HereSDK Map: on navigator ready with position", new Object[0]);
        CountDownTimer countDownTimer = this.locationCountDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.locationCountDownTimer = null;
        dismissWaitDialog();
        showFirstAccessInfoDialog();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda27
            @Override // java.lang.Runnable
            public final void run() {
                NavigatorActivity.onNavigatorReadyWithPosition$lambda$0();
            }
        }, 2000L);
        handleOpenMode(this.openMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onNavigatorReadyWithPosition$lambda$0() {
        IDashboardConnector dashboardConnector = DataManager.INSTANCE.getDashboardConnector();
        if (dashboardConnector != null) {
            dashboardConnector.resumeReading();
        }
    }

    @Override // it.dtales.aprilia.navigator.NavigatorMap.Delegate
    public boolean onCommandNavigateToLastDestination() {
        handleOpenMode(OpenMode.FromCurrentLocationToLastDestination.INSTANCE);
        return true;
    }

    @Override // it.dtales.aprilia.navigator.NavigatorMap.Delegate
    public boolean onCommandNavigateToDestinationAt(int destinationIndex) {
        handleOpenMode(new OpenMode.FromCurrentLocationToDestinationIndex(destinationIndex));
        return true;
    }

    @Override // it.dtales.aprilia.navigator.NavigatorMap.Delegate
    public boolean onCommandNavigateToGasStationAt(int destinationIndex) {
        handleOpenMode(new OpenMode.AddNextStopGasStationAtIndex(destinationIndex));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // it.dtales.aprilia.navigator.NavigatorMap.Delegate
    public void onLocationUpdated() {
        CountDownTimer countDownTimer = this.locationCountDownTimer;
        NavigatorMap navigatorMap = null;
        if (countDownTimer != null) {
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.locationCountDownTimer = null;
        }
        if (this.isPaused && !DataManager.INSTANCE.getVehicleDataManager().getIsConnected()) {
            int i = this.pauseLocationCounter + 1;
            this.pauseLocationCounter = i;
            if (i >= 200) {
                NavigatorMap navigatorMap2 = this.mNavigatorMap;
                if (navigatorMap2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap2 = null;
                }
                NavigatorMap.stopLocating$default(navigatorMap2, false, 1, null);
                this.pauseLocationCounter = 0;
                Timber.INSTANCE.d("Stopped location after app  backgrounded and disconnected from vehicle after 200 updates", new Object[0]);
            }
        }
        NavigatorMap navigatorMap3 = this.mNavigatorMap;
        if (navigatorMap3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap3 = null;
        }
        if (navigatorMap3.getIsGPXRoute()) {
            NavigatorMap navigatorMap4 = this.mNavigatorMap;
            if (navigatorMap4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap4 = null;
            }
            List<Location> trackPointsList = navigatorMap4.getTrackPointsList();
            if (trackPointsList == null || trackPointsList.size() != 1) {
                return;
            }
            NavigatorMap navigatorMap5 = this.mNavigatorMap;
            if (navigatorMap5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap5 = null;
            }
            if (navigatorMap5.getMyLocation() != null) {
                NavigatorMap navigatorMap6 = this.mNavigatorMap;
                if (navigatorMap6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap6 = null;
                }
                Location myLocation = navigatorMap6.getMyLocation();
                Intrinsics.checkNotNull(myLocation);
                GeoCoordinates geoCoordinates = myLocation.coordinates;
                NavigatorMap navigatorMap7 = this.mNavigatorMap;
                if (navigatorMap7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap7 = null;
                }
                List<Location> trackPointsList2 = navigatorMap7.getTrackPointsList();
                Intrinsics.checkNotNull(trackPointsList2);
                if (geoCoordinates.distanceTo(((Location) CollectionsKt.last((List) trackPointsList2)).coordinates) <= 10.0d) {
                    NavigatorMap navigatorMap8 = this.mNavigatorMap;
                    if (navigatorMap8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                        navigatorMap8 = null;
                    }
                    navigatorMap8.setTrackPointsList(CollectionsKt.emptyList());
                    NavigatorMap navigatorMap9 = this.mNavigatorMap;
                    if (navigatorMap9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    } else {
                        navigatorMap = navigatorMap9;
                    }
                    navigatorMap.manualStopForGPXNavigation();
                    ((ActivityNavigatorBinding) getViewBinding()).tvToolbarNavigationTitle.setText(getString(R.string.gpx_navigation_title_arrive));
                }
            }
        }
    }

    @Override // it.dtales.aprilia.navigator.NavigatorMap.Delegate
    public void onHereConsentReceived() {
        setNavigationOptions();
        this.isPaused = false;
        NavigatorMap navigatorMap = this.mNavigatorMap;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        navigatorMap.startLocating();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // it.dtales.aprilia.navigator.places.SearchPlaceManager.Delegate
    public void onSearchResultAvailable(List<SearchResult> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList<SearchRecyclerViewAdapter.IRow> arrayList = new ArrayList<>();
        CharSequence query = ((ActivityNavigatorBinding) getViewBinding()).searchView.getQuery();
        Intrinsics.checkNotNullExpressionValue(query, "getQuery(...)");
        NavigatorMap navigatorMap = null;
        if (query.length() > 0) {
            ArrayList arrayList2 = new ArrayList();
            NavigatorMap navigatorMap2 = this.mNavigatorMap;
            if (navigatorMap2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap2 = null;
            }
            NavigatorActivity navigatorActivity = this;
            Iterator<SavedRoute> it2 = navigatorMap2.getNavigationList(navigatorActivity).iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                SavedRoute next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                SavedRoute savedRoute = next;
                Iterator<SearchResult> it3 = savedRoute.getRouteList().iterator();
                while (it3.hasNext()) {
                    String address = it3.next().getAddress();
                    CharSequence query2 = ((ActivityNavigatorBinding) getViewBinding()).searchView.getQuery();
                    Intrinsics.checkNotNullExpressionValue(query2, "getQuery(...)");
                    if (StringsKt.contains((CharSequence) address, query2, true)) {
                        arrayList2.add(new SearchRecyclerViewAdapter.SavedDestinationRow(savedRoute));
                        break;
                    }
                }
            }
            if (arrayList2.size() > 0) {
                arrayList2.add(0, new SearchRecyclerViewAdapter.HeaderRow(R.string.navigator_waypoints_search_last_destination_results_label));
                arrayList.addAll(arrayList2);
            }
            ArrayList arrayList3 = new ArrayList();
            NavigatorMap navigatorMap3 = this.mNavigatorMap;
            if (navigatorMap3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            } else {
                navigatorMap = navigatorMap3;
            }
            Iterator<SavedRoute> it4 = navigatorMap.getSavedRouteList(navigatorActivity).iterator();
            Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
            while (it4.hasNext()) {
                SavedRoute next2 = it4.next();
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                SavedRoute savedRoute2 = next2;
                Iterator<SearchResult> it5 = savedRoute2.getRouteList().iterator();
                while (it5.hasNext()) {
                    String address2 = it5.next().getAddress();
                    CharSequence query3 = ((ActivityNavigatorBinding) getViewBinding()).searchView.getQuery();
                    Intrinsics.checkNotNullExpressionValue(query3, "getQuery(...)");
                    if (StringsKt.contains((CharSequence) address2, query3, true)) {
                        arrayList3.add(new SearchRecyclerViewAdapter.SavedRouteRow(savedRoute2));
                    }
                }
            }
            if (arrayList3.size() > 0) {
                arrayList3.add(0, new SearchRecyclerViewAdapter.HeaderRow(R.string.navigator_waypoints_saved_results_label));
                arrayList.addAll(arrayList3);
            }
            arrayList.add(new SearchRecyclerViewAdapter.HeaderRow(R.string.navigator_waypoints_search_results_label));
            Iterator<SearchResult> it6 = list.iterator();
            while (it6.hasNext()) {
                arrayList.add(new SearchRecyclerViewAdapter.SearchResultRow(it6.next()));
            }
        } else {
            ArrayList arrayList4 = new ArrayList();
            NavigatorMap navigatorMap4 = this.mNavigatorMap;
            if (navigatorMap4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap4 = null;
            }
            NavigatorActivity navigatorActivity2 = this;
            SavedRoute lastDestination = navigatorMap4.getLastDestination(navigatorActivity2);
            List<SearchResult> routeList = lastDestination != null ? lastDestination.getRouteList() : null;
            if (routeList != null && !routeList.isEmpty()) {
                Intrinsics.checkNotNull(lastDestination);
                arrayList4.add(new SearchRecyclerViewAdapter.SavedDestinationRow(lastDestination));
            }
            NavigatorMap navigatorMap5 = this.mNavigatorMap;
            if (navigatorMap5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap5 = null;
            }
            for (SavedRoute savedRoute3 : navigatorMap5.getNavigationList(navigatorActivity2)) {
                if (!Intrinsics.areEqual(savedRoute3, lastDestination)) {
                    arrayList4.add(new SearchRecyclerViewAdapter.SavedDestinationRow(savedRoute3));
                }
            }
            if (arrayList4.size() > 0) {
                arrayList4.add(0, new SearchRecyclerViewAdapter.HeaderRow(R.string.navigator_waypoints_search_last_destination_results_label));
                arrayList.addAll(arrayList4);
            }
            ArrayList arrayList5 = new ArrayList();
            NavigatorMap navigatorMap6 = this.mNavigatorMap;
            if (navigatorMap6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            } else {
                navigatorMap = navigatorMap6;
            }
            Iterator<SavedRoute> it7 = navigatorMap.getSavedRouteList(navigatorActivity2).iterator();
            while (it7.hasNext()) {
                arrayList5.add(new SearchRecyclerViewAdapter.SavedRouteRow(it7.next()));
            }
            if (arrayList5.size() > 0) {
                arrayList5.add(0, new SearchRecyclerViewAdapter.HeaderRow(R.string.navigator_waypoints_saved_results_label));
                arrayList.addAll(arrayList5);
            }
        }
        setNavigationInputSearchLayoutState(arrayList);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorActivity$onRouteCalculated$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NavigatorActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.NavigatorActivity$onRouteCalculated$1", f = "NavigatorActivity.kt", i = {}, l = {1563}, m = "invokeSuspend", n = {}, nl = {1564}, s = {}, v = 2)
    static final class C05031 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<com.here.sdk.routing.Route> $routeList;
        final /* synthetic */ RoutingError $routingError;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05031(RoutingError routingError, List<com.here.sdk.routing.Route> list, Continuation<? super C05031> continuation) {
            super(2, continuation);
            this.$routingError = routingError;
            this.$routeList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NavigatorActivity.this.new C05031(this.$routingError, this.$routeList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05031) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (LanguageCodeConverterKt.isLatin(MapConstant.INSTANCE.getMapLanguageCode())) {
                    NavigatorActivity.this.handleCalculatedRoute(this.$routingError, this.$routeList);
                } else {
                    NavigatorActivity navigatorActivity = NavigatorActivity.this;
                    NavigatorMap navigatorMap = navigatorActivity.mNavigatorMap;
                    if (navigatorMap == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                        navigatorMap = null;
                    }
                    this.label = 1;
                    if (navigatorActivity.fetchLatnAddressForSearchResults(navigatorMap.getWaypointList(), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            NavigatorActivity.this.handleCalculatedRoute(this.$routingError, this.$routeList);
            return Unit.INSTANCE;
        }
    }

    @Override // it.dtales.aprilia.navigator.routing.RoutingManager.Delegate
    public void onRouteCalculated(RoutingError routingError, List<com.here.sdk.routing.Route> routeList) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C05031(routingError, routeList, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleCalculatedRoute(RoutingError routingError, List<com.here.sdk.routing.Route> routeList) {
        dismissWaitDialog();
        NavigatorMap navigatorMap = null;
        if (routingError != null) {
            Timber.INSTANCE.d("routing error: " + routingError.name(), new Object[0]);
            if (routingError == RoutingError.SERVER_UNREACHABLE) {
                BaseViewBindingActivity.showErrorDialog$default(this, R.string.gpx_import_route_error_import_route_offline, (Function0) null, 2, (Object) null);
            } else if (routingError == RoutingError.AUTHENTICATION_FAILED) {
                String string = getString(R.string.navigator_license_error_authentication);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                showErrorDialog(string, new Function0() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NavigatorActivity.handleCalculatedRoute$lambda$0(this.f$0);
                    }
                });
            } else {
                String string2 = getString(R.string.navigator_no_route_found_error);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str = String.format(string2, Arrays.copyOf(new Object[]{routingError.name()}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                BaseViewBindingActivity.showErrorDialog$default(this, str, (Function0) null, 2, (Object) null);
            }
            clearWaypoints();
            if (this.openMode.isGpxRoute()) {
                this.openMode = OpenMode.Normal.INSTANCE;
                return;
            }
            return;
        }
        List<com.here.sdk.routing.Route> list = routeList;
        if (list == null || list.isEmpty()) {
            String string3 = getString(R.string.navigator_no_route_found_error);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String str2 = String.format(string3, Arrays.copyOf(new Object[]{""}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            BaseViewBindingActivity.showErrorDialog$default(this, str2, (Function0) null, 2, (Object) null);
            return;
        }
        if (this.openMode.isGpxRoute()) {
            NavigatorMap navigatorMap2 = this.mNavigatorMap;
            if (navigatorMap2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap2 = null;
            }
            NavigatorMap navigatorMap3 = this.mNavigatorMap;
            if (navigatorMap3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap3 = null;
            }
            navigatorMap2.drawGpxRouteMarker(navigatorMap3.getWaypointList());
        }
        OpenMode openMode = this.openMode;
        if (!(openMode instanceof OpenMode.FromCurrentLocationToLastDestination) && !(openMode instanceof OpenMode.FromCurrentLocationToDestinationIndex)) {
            NavigatorMap navigatorMap4 = this.mNavigatorMap;
            if (navigatorMap4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            } else {
                navigatorMap = navigatorMap4;
            }
            if (!navigatorMap.getNavigationSkipWaypoint() && !this.resumeFromDashboard) {
                return;
            }
        }
        this.resumeFromDashboard = false;
        startNavigation(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleCalculatedRoute$lambda$0(NavigatorActivity navigatorActivity) {
        SDKNativeEngine sharedInstance = SDKNativeEngine.getSharedInstance();
        if (sharedInstance != null) {
            SDKCache.fromEngine(sharedInstance).clearCache(new SDKCacheCallback() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorActivity$$ExternalSyntheticLambda31
                @Override // com.here.sdk.maploader.SDKCacheCallback
                public final void onCompleted(MapLoaderError mapLoaderError) {
                    NavigatorActivity.handleCalculatedRoute$lambda$0$0$0(mapLoaderError);
                }
            });
        }
        navigatorActivity.finish();
        return Unit.INSTANCE;
    }

    @Override // it.dtales.aprilia.navigator.routing.RoutingManager.Delegate
    public void onRouteSelected(com.here.sdk.routing.Route route, boolean hasTollCost) {
        Intrinsics.checkNotNullParameter(route, "route");
        SmartRangeManager companion = SmartRangeManager.INSTANCE.getInstance();
        if (companion != null) {
            companion.saveRoute(route);
        }
        NavigatorMap navigatorMap = this.mNavigatorMap;
        NavigatorMap navigatorMap2 = null;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        if (navigatorMap.getNavigationRunningState().isPausing()) {
            NavigatorMap navigatorMap3 = this.mNavigatorMap;
            if (navigatorMap3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            } else {
                navigatorMap2 = navigatorMap3;
            }
            setNavigationPausedLayoutState(route, ((SearchResult) CollectionsKt.last((List) navigatorMap2.getWaypointList())).getAddress(), hasTollCost);
        } else {
            setNavigationIdleLayoutState(route, hasTollCost);
        }
        if (SmartRangeManager.INSTANCE.isSmartRangeEnabled()) {
            updateEtaCons();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateBadge(NavigatorLicense navigatorLicense) {
        if (navigatorLicense == null || navigatorLicense.isNotFound()) {
            return;
        }
        if (navigatorLicense.isExpired()) {
            View vBadge = ((ActivityNavigatorBinding) getViewBinding()).viewMenuSettings.vBadge;
            Intrinsics.checkNotNullExpressionValue(vBadge, "vBadge");
            ViewExtensionKt.show(vBadge);
            ((ActivityNavigatorBinding) getViewBinding()).viewMenuSettings.vBadge.setBackgroundResource(R.drawable.navigator_expired_badge);
            return;
        }
        if (navigatorLicense.isActive()) {
            if (navigatorLicense.isExpiredSoon()) {
                View vBadge2 = ((ActivityNavigatorBinding) getViewBinding()).viewMenuSettings.vBadge;
                Intrinsics.checkNotNullExpressionValue(vBadge2, "vBadge");
                ViewExtensionKt.show(vBadge2);
                ((ActivityNavigatorBinding) getViewBinding()).viewMenuSettings.vBadge.setBackgroundResource(R.drawable.navigator_expire_soon_badge);
                return;
            }
            View vBadge3 = ((ActivityNavigatorBinding) getViewBinding()).viewMenuSettings.vBadge;
            Intrinsics.checkNotNullExpressionValue(vBadge3, "vBadge");
            ViewExtensionKt.hide(vBadge3);
        }
    }

    private final void navigateToNavigatorSettingScreen(NavigatorLicenseViewModel.UiDestination.NavigatorSetting destination) {
        startActivity(NavigatorSettingsActivity.INSTANCE.newIntent(this, destination.getNavigatorLicense()));
    }

    private final void setNavigationDefaultLayoutState() {
        SmartRangeManager.DrivingMode drivingMode;
        boolean zIsSmartRangeEnabled = SmartRangeManager.INSTANCE.isSmartRangeEnabled();
        SmartRangeManager companion = SmartRangeManager.INSTANCE.getInstance();
        if (companion == null || (drivingMode = companion.getDrivingMode()) == null) {
            drivingMode = SmartRangeManager.DrivingMode.NORMAL;
        }
        NavigatorActivityLayoutState.Default r0 = new NavigatorActivityLayoutState.Default(zIsSmartRangeEnabled, false, drivingMode);
        NavigatorLayoutState navigatorLayoutState = this.navigatorLayoutState;
        if (navigatorLayoutState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigatorLayoutState");
            navigatorLayoutState = null;
        }
        navigatorLayoutState.setState(r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void setNavigationInputSearchLayoutState$default(NavigatorActivity navigatorActivity, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            arrayList = null;
        }
        navigatorActivity.setNavigationInputSearchLayoutState(arrayList);
    }

    private final void setNavigationInputSearchLayoutState(ArrayList<SearchRecyclerViewAdapter.IRow> totalResults) {
        NavigatorActivityLayoutState.InputSearch inputSearch;
        SmartRangeManager.DrivingMode drivingMode;
        NavigatorLayoutState navigatorLayoutState = this.navigatorLayoutState;
        NavigatorLayoutState navigatorLayoutState2 = null;
        if (navigatorLayoutState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigatorLayoutState");
            navigatorLayoutState = null;
        }
        NavigatorActivityLayoutState state = navigatorLayoutState.getState();
        if (state != null) {
            inputSearch = new NavigatorActivityLayoutState.InputSearch(totalResults, state.isSmartRangeEnabled(), state.isDrivingModeSheetToggled(), state.getDrivingMode());
        } else {
            boolean zIsSmartRangeEnabled = SmartRangeManager.INSTANCE.isSmartRangeEnabled();
            SmartRangeManager companion = SmartRangeManager.INSTANCE.getInstance();
            if (companion == null || (drivingMode = companion.getDrivingMode()) == null) {
                drivingMode = SmartRangeManager.DrivingMode.NORMAL;
            }
            inputSearch = new NavigatorActivityLayoutState.InputSearch(totalResults, zIsSmartRangeEnabled, false, drivingMode);
        }
        NavigatorLayoutState navigatorLayoutState3 = this.navigatorLayoutState;
        if (navigatorLayoutState3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigatorLayoutState");
        } else {
            navigatorLayoutState2 = navigatorLayoutState3;
        }
        navigatorLayoutState2.setState(inputSearch);
    }

    static /* synthetic */ void setNavigationIdleLayoutState$default(NavigatorActivity navigatorActivity, com.here.sdk.routing.Route route, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            route = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        navigatorActivity.setNavigationIdleLayoutState(route, z);
    }

    private final void setNavigationIdleLayoutState(com.here.sdk.routing.Route route, boolean hasTollCost) {
        NavigatorActivityLayoutState.NavigationIdle navigationIdle;
        SmartRangeManager.DrivingMode drivingMode;
        boolean z = !this.openMode.isGpxRoute();
        boolean z2 = !this.openMode.isGpxRoute();
        NavigatorLayoutState navigatorLayoutState = this.navigatorLayoutState;
        NavigatorLayoutState navigatorLayoutState2 = null;
        if (navigatorLayoutState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigatorLayoutState");
            navigatorLayoutState = null;
        }
        NavigatorActivityLayoutState state = navigatorLayoutState.getState();
        if (state != null) {
            Timber.INSTANCE.d("Old State in Idle creation: " + state, new Object[0]);
            NavigatorMap navigatorMap = this.mNavigatorMap;
            if (navigatorMap == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap = null;
            }
            navigationIdle = new NavigatorActivityLayoutState.NavigationIdle(navigatorMap.getWaypointList(), route, hasTollCost, z2, z, state.isSmartRangeEnabled(), state.isDrivingModeSheetToggled(), state.getDrivingMode());
        } else {
            NavigatorMap navigatorMap2 = this.mNavigatorMap;
            if (navigatorMap2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap2 = null;
            }
            ArrayList<SearchResult> waypointList = navigatorMap2.getWaypointList();
            boolean zIsSmartRangeEnabled = SmartRangeManager.INSTANCE.isSmartRangeEnabled();
            SmartRangeManager companion = SmartRangeManager.INSTANCE.getInstance();
            if (companion == null || (drivingMode = companion.getDrivingMode()) == null) {
                drivingMode = SmartRangeManager.DrivingMode.NORMAL;
            }
            navigationIdle = new NavigatorActivityLayoutState.NavigationIdle(waypointList, route, hasTollCost, z2, z, zIsSmartRangeEnabled, false, drivingMode);
        }
        NavigatorLayoutState navigatorLayoutState3 = this.navigatorLayoutState;
        if (navigatorLayoutState3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigatorLayoutState");
        } else {
            navigatorLayoutState2 = navigatorLayoutState3;
        }
        navigatorLayoutState2.setState(navigationIdle);
    }

    static /* synthetic */ void setNavigationRunningLayoutState$default(NavigatorActivity navigatorActivity, NavigationData navigationData, int i, Object obj) {
        if ((i & 1) != 0) {
            navigationData = null;
        }
        navigatorActivity.setNavigationRunningLayoutState(navigationData);
    }

    private final void setNavigationRunningLayoutState(NavigationData navigationData) {
        NavigatorActivityLayoutState.NavigationRunning navigationRunning;
        SmartRangeManager.DrivingMode drivingMode;
        boolean visibleSkipButton = getVisibleSkipButton(navigationData);
        String destinationAddress = getDestinationAddress(navigationData, this.openMode.isGpxRoute());
        NavigatorLayoutState navigatorLayoutState = this.navigatorLayoutState;
        NavigatorLayoutState navigatorLayoutState2 = null;
        if (navigatorLayoutState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigatorLayoutState");
            navigatorLayoutState = null;
        }
        NavigatorActivityLayoutState state = navigatorLayoutState.getState();
        if (state != null) {
            navigationRunning = new NavigatorActivityLayoutState.NavigationRunning(navigationData, destinationAddress, visibleSkipButton, this.openMode.isGpxRoute(), state.isSmartRangeEnabled(), state.isDrivingModeSheetToggled(), state.getDrivingMode());
        } else {
            boolean zIsGpxRoute = this.openMode.isGpxRoute();
            boolean zIsSmartRangeEnabled = SmartRangeManager.INSTANCE.isSmartRangeEnabled();
            SmartRangeManager companion = SmartRangeManager.INSTANCE.getInstance();
            if (companion == null || (drivingMode = companion.getDrivingMode()) == null) {
                drivingMode = SmartRangeManager.DrivingMode.NORMAL;
            }
            navigationRunning = new NavigatorActivityLayoutState.NavigationRunning(navigationData, destinationAddress, visibleSkipButton, zIsGpxRoute, zIsSmartRangeEnabled, false, drivingMode);
        }
        NavigatorLayoutState navigatorLayoutState3 = this.navigatorLayoutState;
        if (navigatorLayoutState3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigatorLayoutState");
        } else {
            navigatorLayoutState2 = navigatorLayoutState3;
        }
        navigatorLayoutState2.setState(navigationRunning);
    }

    private final boolean getVisibleSkipButton(NavigationData navigationData) {
        if (navigationData == null || this.openMode.isGpxRoute()) {
            return false;
        }
        NavigatorMap navigatorMap = this.mNavigatorMap;
        NavigatorMap navigatorMap2 = null;
        if (navigatorMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
            navigatorMap = null;
        }
        int navigationCurrentWaypointIndex = navigatorMap.getNavigationCurrentWaypointIndex() + 1;
        NavigatorMap navigatorMap3 = this.mNavigatorMap;
        if (navigatorMap3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
        } else {
            navigatorMap2 = navigatorMap3;
        }
        return navigationCurrentWaypointIndex < CollectionsKt.getLastIndex(navigatorMap2.getWaypointList());
    }

    private final String getDestinationAddress(NavigationData navigationData, boolean isGpxRoute) {
        String address;
        if (navigationData != null) {
            NavigatorMap navigatorMap = this.mNavigatorMap;
            if (navigatorMap == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap = null;
            }
            if (!navigatorMap.getWaypointList().isEmpty()) {
                if (isGpxRoute) {
                    NavigatorMap navigatorMap2 = this.mNavigatorMap;
                    if (navigatorMap2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                        navigatorMap2 = null;
                    }
                    SearchResult searchResult = (SearchResult) CollectionsKt.lastOrNull((List) navigatorMap2.getWaypointList());
                    if (searchResult != null) {
                        return searchResult.getAddress();
                    }
                    return null;
                }
                NavigatorMap navigatorMap3 = this.mNavigatorMap;
                if (navigatorMap3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap3 = null;
                }
                int navigationCurrentWaypointIndex = navigatorMap3.getNavigationCurrentWaypointIndex() + 1;
                NavigatorMap navigatorMap4 = this.mNavigatorMap;
                if (navigatorMap4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                    navigatorMap4 = null;
                }
                if (navigationCurrentWaypointIndex >= CollectionsKt.getLastIndex(navigatorMap4.getWaypointList())) {
                    NavigatorMap navigatorMap5 = this.mNavigatorMap;
                    if (navigatorMap5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                        navigatorMap5 = null;
                    }
                    address = ((SearchResult) CollectionsKt.last((List) navigatorMap5.getWaypointList())).getAddress();
                } else {
                    NavigatorMap navigatorMap6 = this.mNavigatorMap;
                    if (navigatorMap6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                        navigatorMap6 = null;
                    }
                    ArrayList<SearchResult> waypointList = navigatorMap6.getWaypointList();
                    NavigatorMap navigatorMap7 = this.mNavigatorMap;
                    if (navigatorMap7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                        navigatorMap7 = null;
                    }
                    SearchResult searchResult2 = waypointList.get(navigatorMap7.getNavigationCurrentWaypointIndex() + 1);
                    Intrinsics.checkNotNullExpressionValue(searchResult2, "get(...)");
                    address = searchResult2.getAddress();
                }
                if (address.length() <= 25) {
                    return address;
                }
                String str = address;
                if (!StringsKt.contains$default((CharSequence) str, (CharSequence) ",", false, 2, (Object) null)) {
                    return address;
                }
                String strSubstring = address.substring(0, StringsKt.lastIndexOf$default((CharSequence) str, ",", 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return strSubstring;
            }
        }
        return null;
    }

    static /* synthetic */ void setNavigationPausedLayoutState$default(NavigatorActivity navigatorActivity, com.here.sdk.routing.Route route, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            route = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        navigatorActivity.setNavigationPausedLayoutState(route, str, z);
    }

    private final void setNavigationPausedLayoutState(com.here.sdk.routing.Route route, String destinationAddress, boolean hasTollCost) {
        NavigatorActivityLayoutState.NavigationPaused navigationPaused;
        SmartRangeManager.DrivingMode drivingMode;
        boolean zIsGpxRoute = this.openMode.isGpxRoute();
        NavigatorLayoutState navigatorLayoutState = this.navigatorLayoutState;
        NavigatorLayoutState navigatorLayoutState2 = null;
        if (navigatorLayoutState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigatorLayoutState");
            navigatorLayoutState = null;
        }
        NavigatorActivityLayoutState state = navigatorLayoutState.getState();
        if (state != null) {
            navigationPaused = new NavigatorActivityLayoutState.NavigationPaused(route, destinationAddress, hasTollCost, zIsGpxRoute, state.isSmartRangeEnabled(), state.isDrivingModeSheetToggled(), state.getDrivingMode());
        } else {
            boolean zIsSmartRangeEnabled = SmartRangeManager.INSTANCE.isSmartRangeEnabled();
            SmartRangeManager companion = SmartRangeManager.INSTANCE.getInstance();
            if (companion == null || (drivingMode = companion.getDrivingMode()) == null) {
                drivingMode = SmartRangeManager.DrivingMode.NORMAL;
            }
            navigationPaused = new NavigatorActivityLayoutState.NavigationPaused(route, destinationAddress, hasTollCost, zIsGpxRoute, zIsSmartRangeEnabled, false, drivingMode);
        }
        NavigatorLayoutState navigatorLayoutState3 = this.navigatorLayoutState;
        if (navigatorLayoutState3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigatorLayoutState");
        } else {
            navigatorLayoutState2 = navigatorLayoutState3;
        }
        navigatorLayoutState2.setState(navigationPaused);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorActivity$setStateForResumeLastTrip$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NavigatorActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.NavigatorActivity$setStateForResumeLastTrip$1", f = "NavigatorActivity.kt", i = {}, l = {1809}, m = "invokeSuspend", n = {}, nl = {1810}, s = {}, v = 2)
    static final class C05041 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05041(Continuation<? super C05041> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NavigatorActivity.this.new C05041(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05041) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = NavigatorActivity.this.getRouteManager().getOngoingRoute(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            boolean z = obj != null;
            NavigatorMap navigatorMap = NavigatorActivity.this.mNavigatorMap;
            if (navigatorMap == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNavigatorMap");
                navigatorMap = null;
            }
            ArrayList<SavedRoute> navigationList = navigatorMap.getNavigationList(NavigatorActivity.this);
            if (z || !navigationList.isEmpty()) {
                NavigatorActivity.access$getViewBinding(NavigatorActivity.this).btnResumeTrip.setEnabled(true);
                NavigatorActivity.access$getViewBinding(NavigatorActivity.this).btnResumeTrip.setBackgroundTintList(ColorStateList.valueOf(-1));
                NavigatorActivity.access$getViewBinding(NavigatorActivity.this).btnResumeTrip.setAlpha(1.0f);
            } else {
                NavigatorActivity.access$getViewBinding(NavigatorActivity.this).btnResumeTrip.setEnabled(false);
                NavigatorActivity.access$getViewBinding(NavigatorActivity.this).btnResumeTrip.setBackgroundTintList(ColorStateList.valueOf(-3355444));
                NavigatorActivity.access$getViewBinding(NavigatorActivity.this).btnResumeTrip.setAlpha(0.8f);
            }
            return Unit.INSTANCE;
        }
    }

    private final void setStateForResumeLastTrip() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C05041(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SearchResult toSearchResult(Location location) {
        double d = location.coordinates.latitude;
        double d2 = location.coordinates.longitude;
        String string = getResources().getString(R.string.navigator_waypoints_your_position_label);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new SearchResult(d, d2, string, true, false, null, 48, null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDataReceived(VehicleManagerEvent.OnLowLatencyDataUpdated event) {
        Intrinsics.checkNotNullParameter(event, "event");
        SmartRangeUpdater.INSTANCE.onDataReceived(event);
    }
}

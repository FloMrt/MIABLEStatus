package com.piaggio.bike.data;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.preference.PreferenceManager;
import com.appdoit.utils.device.XRLocaleUtils;
import com.appdoit.utils.image.XRImageUtils;
import com.appdoit.utils.resources.XRResourcesUtils;
import com.appdoit.utils.string.XRHashUtilsKt;
import com.dquid.dquidpmp2.core.PMP2;
import com.dquid.sdk.core.DQData;
import com.dquid.sdk.core.DQProperty;
import com.facebook.appevents.UserDataStore;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.ServerProtocol;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.crashlytics.ktx.FirebaseCrashlyticsKt;
import com.google.firebase.ktx.Firebase;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.here.sdk.navigation.MilestoneStatus;
import com.here.sdk.routing.Route;
import com.here.sdk.routing.RoutingError;
import com.piaggio.bike.R;
import com.piaggio.bike.connection.event.ConnectionEvent;
import com.piaggio.bike.connection.event.VehicleInfoEvent;
import com.piaggio.bike.connection.pmp4.PMP4Data;
import com.piaggio.bike.connection.pmp4.PMP4Manager;
import com.piaggio.bike.connection.pmp4.PMP4VehicleInfo;
import com.piaggio.bike.data.analytics.PiaggioAnalyticsKt;
import com.piaggio.bike.data.entities.Contacts;
import com.piaggio.bike.data.entities.Country;
import com.piaggio.bike.data.entities.HomeMenuItem;
import com.piaggio.bike.data.entities.HomeWidget;
import com.piaggio.bike.data.entities.HomeWidgetLink;
import com.piaggio.bike.data.entities.Language;
import com.piaggio.bike.data.entities.TutorialItem;
import com.piaggio.bike.data.events.AppStatusEvent;
import com.piaggio.bike.data.events.ChangeAppThemeEvent;
import com.piaggio.bike.data.events.DashboardStatusEvent;
import com.piaggio.bike.data.events.NavigatorVehicleConnect;
import com.piaggio.bike.data.featureflag.NavigatorLicenseFeatureFlag;
import com.piaggio.bike.data.manager.NavigatorLicenseManager;
import com.piaggio.bike.data.manager.UnlockFeatureManager;
import com.piaggio.bike.data.model.AdvancedFeatureStatus;
import com.piaggio.bike.data.model.NavigatorLicense;
import com.piaggio.bike.data.model.request.CheckDashboardStatusRequest;
import com.piaggio.bike.data.model.response.CheckDashboardStatusResponse;
import com.piaggio.bike.data.network.WSClient;
import com.piaggio.bike.data.notification.AppAlarmManager;
import com.piaggio.bike.data.notification.AppNotificationManager;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.data.service.VehicleService;
import com.piaggio.bike.data.synchronization.SyncManager;
import com.piaggio.bike.data.vehicle.BaseVehicleData;
import com.piaggio.bike.data.vehicle.BaseVehicleDataManager;
import com.piaggio.bike.data.vehicle.IDashboardConnector;
import com.piaggio.bike.data.vehicle.IVehicleModel;
import com.piaggio.bike.data.vehicle.PMP2DashboardConnector;
import com.piaggio.bike.data.vehicle.PMP3DashboardConnector;
import com.piaggio.bike.data.vehicle.PMP4DashboardConnector;
import com.piaggio.bike.data.vehicle.VehicleDataManager;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.database.AppDatabase;
import com.piaggio.bike.database.dao.ActivityDao;
import com.piaggio.bike.database.dao.ReminderDao;
import com.piaggio.bike.database.dao.UserDao;
import com.piaggio.bike.database.dao.VehicleDao;
import com.piaggio.bike.database.entities.Reminder;
import com.piaggio.bike.database.entities.Service;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.database.entities.Vehicle;
import com.piaggio.bike.ui.commons.LocationUtilsKt;
import com.piaggio.bike.utils.CrashlyticsConstantsKt;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import dagger.hilt.EntryPoints;
import it.dtales.aprilia.navigator.NavigationData;
import it.dtales.aprilia.navigator.NavigatorMap;
import it.dtales.aprilia.navigator.navigation.TurnByTurnManager;
import it.dtales.aprilia.navigator.routing.SmartRangeManager;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import org.apache.olingo.odata2.api.edm.Edm;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import timber.log.Timber;

/* JADX INFO: compiled from: DataManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¡\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n*\u0001c\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\fµ\u0002¶\u0002·\u0002¸\u0002¹\u0002º\u0002B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010a\u001a\u00020`H\u0002J\u000e\u0010f\u001a\u00020g2\u0006\u0010h\u001a\u00020\u0014J\u001c\u0010i\u001a\u00020g2\b\u0010j\u001a\u0004\u0018\u00010k2\b\u0010l\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010m\u001a\u00020gH\u0002J\u0010\u0010n\u001a\u00020g2\u0006\u0010o\u001a\u00020pH\u0007J*\u0010q\u001a\u00020g2\u0006\u0010r\u001a\u00020s2\u0018\u0010t\u001a\u0014\u0012\u0004\u0012\u00020v\u0012\n\u0012\b\u0012\u0004\u0012\u00020x0w0uH\u0016J\u0010\u0010y\u001a\u00020g2\u0006\u0010o\u001a\u00020zH\u0007J\u0010\u0010n\u001a\u00020g2\u0006\u0010o\u001a\u00020{H\u0007J\u0017\u0010q\u001a\u00020g2\u0006\u0010|\u001a\u00020}H\u0016¢\u0006\u0004\b~\u0010\u007fJ\u0019\u0010\u0080\u0001\u001a\u00020g2\u0006\u0010|\u001a\u00020}H\u0016¢\u0006\u0005\b\u0081\u0001\u0010\u007fJ\u0012\u0010\u0084\u0001\u001a\u00020g2\u0007\u0010o\u001a\u00030\u0085\u0001H\u0007J\u0011\u0010y\u001a\u00020g2\u0007\u0010o\u001a\u00030\u0086\u0001H\u0007J\u0011\u0010n\u001a\u00020g2\u0007\u0010o\u001a\u00030\u0087\u0001H\u0007J\u0011\u0010y\u001a\u00020g2\u0007\u0010o\u001a\u00030\u0088\u0001H\u0007J\u0012\u0010\u0089\u0001\u001a\u00020g2\u0007\u0010o\u001a\u00030\u008a\u0001H\u0007J\u0011\u0010q\u001a\u00020g2\u0007\u0010|\u001a\u00030\u008b\u0001H\u0016J\u0015\u0010\u008c\u0001\u001a\u00020g2\n\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008e\u0001H\u0016J\t\u0010\u008f\u0001\u001a\u00020gH\u0002J\u0010\u0010\u0090\u0001\u001a\u00020g2\u0007\u0010\u0091\u0001\u001a\u00020DJ\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u0001J\u0007\u0010\u0094\u0001\u001a\u00020IJ\u0010\u0010\u0095\u0001\u001a\u00020g2\u0007\u0010\u0096\u0001\u001a\u00020\u0011J\u001c\u0010\u0097\u0001\u001a\u00020g2\u0007\u0010\u0098\u0001\u001a\u0002052\n\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u009a\u0001J\u0007\u0010\u009b\u0001\u001a\u00020gJ\u0018\u0010\u009c\u0001\u001a\u00020g2\u0007\u0010\u009d\u0001\u001a\u00020\u00112\u0006\u0010,\u001a\u00020DJ\u001a\u0010\u009e\u0001\u001a\u00020g2\u0007\u0010\u009f\u0001\u001a\u00020\u00112\b\u0010 \u0001\u001a\u00030¡\u0001J\u0010\u0010¢\u0001\u001a\u00020g2\u0007\u0010\u0098\u0001\u001a\u000205J\u0007\u0010£\u0001\u001a\u00020gJ\u0014\u0010¤\u0001\u001a\u0004\u0018\u00010A2\t\u0010\u0098\u0001\u001a\u0004\u0018\u000105J\t\u0010¥\u0001\u001a\u0004\u0018\u00010AJ\u001f\u0010¦\u0001\u001a\u00020g2\n\u0010§\u0001\u001a\u0005\u0018\u00010\u0093\u00012\n\u0010¨\u0001\u001a\u0005\u0018\u00010\u009a\u0001J\u001f\u0010¦\u0001\u001a\u00020g2\n\u0010§\u0001\u001a\u0005\u0018\u00010\u0093\u00012\n\u0010 \u0001\u001a\u0005\u0018\u00010¡\u0001J\u0015\u0010©\u0001\u001a\u0004\u0018\u00010A2\n\u0010§\u0001\u001a\u0005\u0018\u00010\u0093\u0001J\u001b\u0010ª\u0001\u001a\u00020g2\f\b\u0002\u0010«\u0001\u001a\u0005\u0018\u00010¬\u0001¢\u0006\u0003\u0010\u00ad\u0001J\u001a\u0010®\u0001\u001a\u00020g2\b\u0010¯\u0001\u001a\u00030°\u00012\u0007\u0010\u0098\u0001\u001a\u000205J\u0011\u0010±\u0001\u001a\u00020g2\b\u0010¯\u0001\u001a\u00030°\u0001J\u001a\u0010²\u0001\u001a\u00020g2\b\u0010¯\u0001\u001a\u00030°\u00012\u0007\u0010\u0098\u0001\u001a\u000205J\n\u0010³\u0001\u001a\u0005\u0018\u00010´\u0001J\u0011\u0010µ\u0001\u001a\u00020g2\b\u0010¶\u0001\u001a\u00030·\u0001J\u0007\u0010¸\u0001\u001a\u00020gJ\u0010\u0010¹\u0001\u001a\u00020g2\u0007\u0010º\u0001\u001a\u00020<J\u0019\u0010»\u0001\u001a\u00020g2\u0007\u0010¼\u0001\u001a\u00020D2\u0007\u0010½\u0001\u001a\u00020\u0011J\u0007\u0010¾\u0001\u001a\u00020gJ\u0010\u0010¿\u0001\u001a\u00020g2\u0007\u0010À\u0001\u001a\u00020\u0011J\u0007\u0010Æ\u0001\u001a\u00020IJM\u0010Ç\u0001\u001a\u00020g2D\u0010È\u0001\u001a?\u0012\u0017\u0012\u00150Ê\u0001¢\u0006\u000f\bË\u0001\u0012\n\bÌ\u0001\u0012\u0005\b\b(Í\u0001\u0012\u0019\u0012\u0017\u0018\u00010Î\u0001¢\u0006\u000f\bË\u0001\u0012\n\bÌ\u0001\u0012\u0005\b\b(Ï\u0001\u0012\u0004\u0012\u00020g\u0018\u00010É\u0001J\u0012\u0010Ð\u0001\u001a\u00020g2\u0007\u0010º\u0001\u001a\u00020<H\u0002J\u0007\u0010\u0089\u0001\u001a\u00020gJ\u000f\u0010Ñ\u0001\u001a\u00020g2\u0006\u0010h\u001a\u00020\u0014J\u0011\u0010Ò\u0001\u001a\u00020g2\b\u0010Ó\u0001\u001a\u00030Ô\u0001J\u000f\u0010Õ\u0001\u001a\u00020g2\u0006\u0010h\u001a\u00020\u0014J\u000f\u0010Ö\u0001\u001a\u00020g2\u0006\u0010h\u001a\u00020\u0014J%\u0010×\u0001\u001a\u00030Ø\u00012\u0007\u0010Ù\u0001\u001a\u00020D2\u0007\u0010Ú\u0001\u001a\u00020\u00112\u0007\u0010Û\u0001\u001a\u00020\u0011H\u0002J\b\u0010Ü\u0001\u001a\u00030Ý\u0001J\u000e\u0010ñ\u0001\u001a\t\u0012\u0005\u0012\u00030ò\u00010wJ\u000e\u0010ó\u0001\u001a\t\u0012\u0005\u0012\u00030ô\u00010wJ\u0014\u0010õ\u0001\u001a\u0004\u0018\u00010<2\t\u0010\u0098\u0001\u001a\u0004\u0018\u000105J\b\u0010ö\u0001\u001a\u00030÷\u0001J\u000e\u0010ø\u0001\u001a\t\u0012\u0005\u0012\u00030ù\u00010wJ\u000e\u0010ú\u0001\u001a\t\u0012\u0005\u0012\u00030ù\u00010wJ\u000e\u0010û\u0001\u001a\t\u0012\u0005\u0012\u00030ù\u00010wJ\u000e\u0010ü\u0001\u001a\t\u0012\u0005\u0012\u00030ù\u00010wJ\u0013\u0010\u0081\u0002\u001a\u0005\u0018\u00010þ\u00012\u0007\u0010\u0082\u0002\u001a\u00020\u0011J\u0011\u0010\u0083\u0002\u001a\u00020g2\b\u0010\u0084\u0002\u001a\u00030ô\u0001J\n\u0010\u0085\u0002\u001a\u0005\u0018\u00010ô\u0001J\u000e\u0010\u0086\u0002\u001a\t\u0012\u0005\u0012\u00030ô\u00010wJ\u0015\u0010\u008d\u0002\u001a\u00020g2\n\u0010\u008e\u0002\u001a\u0005\u0018\u00010\u008f\u0002H\u0002J\u0013\u0010\u0090\u0002\u001a\u00020g2\b\u0010\u0091\u0002\u001a\u00030\u0092\u0002H\u0002J\u0019\u0010\u0093\u0002\u001a\u00020I2\u0007\u0010\u0094\u0002\u001a\u00020DH\u0086@¢\u0006\u0003\u0010\u0095\u0002J\u001f\u0010\u0096\u0002\u001a\u000b\u0012\u0004\u0012\u00020g\u0018\u00010\u0097\u00022\u0007\u0010\u0098\u0002\u001a\u00020\u0011¢\u0006\u0003\b\u0099\u0002J\u0012\u0010\u009a\u0002\u001a\u00020g2\u0007\u0010\u009b\u0002\u001a\u00020IH\u0016J\u0013\u0010\u009c\u0002\u001a\u00020g2\b\u0010\u009d\u0002\u001a\u00030\u009e\u0002H\u0016J\u0012\u0010\u009f\u0002\u001a\u00020g2\u0007\u0010 \u0002\u001a\u00020IH\u0016J\u001c\u0010¡\u0002\u001a\u00020g2\u0007\u0010¢\u0002\u001a\u00020D2\b\u0010£\u0002\u001a\u00030¤\u0002H\u0016J'\u0010¥\u0002\u001a\u00020g2\n\u0010¦\u0002\u001a\u0005\u0018\u00010§\u00022\u0010\u0010¨\u0002\u001a\u000b\u0012\u0005\u0012\u00030\u009e\u0002\u0018\u00010wH\u0016J\u001b\u0010©\u0002\u001a\u00020g2\u0007\u0010ª\u0002\u001a\u00020I2\u0007\u0010,\u001a\u00030¬\u0001H\u0016J\u0013\u0010«\u0002\u001a\u00020g2\b\u0010¬\u0002\u001a\u00030\u00ad\u0002H\u0016J\b\u0010®\u0002\u001a\u00030¯\u0002J\b\u0010°\u0002\u001a\u00030±\u0002J\u0007\u0010²\u0002\u001a\u00020IJ\u0007\u0010³\u0002\u001a\u00020IJ\u0007\u0010´\u0002\u001a\u00020IR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R+\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020 8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020-@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u001e\u00102\u001a\u0002012\u0006\u0010,\u001a\u000201@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\"\u00106\u001a\u0004\u0018\u0001052\b\u0010,\u001a\u0004\u0018\u000105@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\"\u00109\u001a\u0004\u0018\u00010\u00112\b\u0010,\u001a\u0004\u0018\u00010\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\"\u0010=\u001a\u0004\u0018\u00010<2\b\u0010,\u001a\u0004\u0018\u00010<@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u000e\u0010@\u001a\u00020AX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020AX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020DX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020DX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020GX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010H\u001a\u00020IX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001c\u0010N\u001a\u0004\u0018\u00010OX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u000e\u0010T\u001a\u00020IX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020DX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010V\u001a\u00020I2\u0006\u0010,\u001a\u00020I@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010K\"\u0004\bX\u0010MR\u001a\u0010Y\u001a\u00020IX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010K\"\u0004\b[\u0010MR\u000e\u0010\\\u001a\u00020IX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020^X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010_\u001a\u0004\u0018\u00010`X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010b\u001a\u00020c8\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010dR\u0010\u0010e\u001a\u0004\u0018\u00010`X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0082\u0001\u001a\u0004\u0018\u00010IX\u0082\u000e¢\u0006\u0005\n\u0003\u0010\u0083\u0001R\u0018\u0010Á\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u0001050Â\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010Ã\u0001\u001a\r\u0012\u0006\u0012\u0004\u0018\u000105\u0018\u00010Ä\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Å\u0001\u001a\u00020IX\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010Þ\u0001\u001a\b\u0012\u0004\u0012\u00020<0w8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bá\u0001\u0010â\u0001\u001a\u0006\bß\u0001\u0010à\u0001R'\u0010ã\u0001\u001a\t\u0012\u0005\u0012\u00030ä\u00010w8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bæ\u0001\u0010â\u0001\u001a\u0006\bå\u0001\u0010à\u0001R(\u0010ç\u0001\u001a\n\u0012\u0005\u0012\u00030é\u00010è\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bì\u0001\u0010â\u0001\u001a\u0006\bê\u0001\u0010ë\u0001R-\u0010í\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0012\u0005\u0012\u00030é\u00010u8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bð\u0001\u0010â\u0001\u001a\u0006\bî\u0001\u0010ï\u0001R-\u0010ý\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0012\u0005\u0012\u00030þ\u00010u8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0080\u0002\u0010â\u0001\u001a\u0006\bÿ\u0001\u0010ï\u0001R\u001f\u0010\u0087\u0002\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0089\u0002\u0010â\u0001\u001a\u0005\b\u0088\u0002\u0010;R\u001f\u0010\u008a\u0002\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u008c\u0002\u0010â\u0001\u001a\u0005\b\u008b\u0002\u0010;¨\u0006»\u0002"}, d2 = {"Lcom/piaggio/bike/data/DataManager;", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "Lcom/piaggio/bike/data/vehicle/PMP2DashboardConnector$DataListener;", "Lcom/piaggio/bike/data/vehicle/PMP3DashboardConnector$DataListener;", "Lcom/piaggio/bike/data/vehicle/PMP4DashboardConnector$DataListener;", "Lit/dtales/aprilia/navigator/navigation/TurnByTurnManager$NavigationDelegate;", "Lit/dtales/aprilia/navigator/routing/SmartRangeManager$Listener;", "<init>", "()V", "delegate", "Lcom/piaggio/bike/data/DataManager$DataManagerDelegate;", "getDelegate", "()Lcom/piaggio/bike/data/DataManager$DataManagerDelegate;", "setDelegate", "(Lcom/piaggio/bike/data/DataManager$DataManagerDelegate;)V", "NAVIGATION_DISTANCE_SWAP_MODELS", "", "", "[Ljava/lang/String;", "mContext", "Landroid/content/Context;", "mUserDao", "Lcom/piaggio/bike/database/dao/UserDao;", "mVehicleDao", "Lcom/piaggio/bike/database/dao/VehicleDao;", "mActivityDao", "Lcom/piaggio/bike/database/dao/ActivityDao;", "mReminderDao", "Lcom/piaggio/bike/database/dao/ReminderDao;", "firebaseAnalytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "<set-?>", "Lcom/piaggio/bike/data/DataManager$AppStatus;", "appStatus", "getAppStatus", "()Lcom/piaggio/bike/data/DataManager$AppStatus;", "setAppStatus", "(Lcom/piaggio/bike/data/DataManager$AppStatus;)V", "appStatus$delegate", "Lkotlin/properties/ReadWriteProperty;", "mMapper", "Lcom/google/gson/Gson;", "mMainHandler", "Landroid/os/Handler;", "value", "Lcom/piaggio/bike/data/network/WSClient;", "wsClient", "getWsClient", "()Lcom/piaggio/bike/data/network/WSClient;", "Lcom/piaggio/bike/data/vehicle/BaseVehicleDataManager;", "vehicleDataManager", "getVehicleDataManager", "()Lcom/piaggio/bike/data/vehicle/BaseVehicleDataManager;", "Lcom/piaggio/bike/database/entities/Vehicle;", "associatedVehicle", "getAssociatedVehicle", "()Lcom/piaggio/bike/database/entities/Vehicle;", "associatedVehicleSerial", "getAssociatedVehicleSerial", "()Ljava/lang/String;", "Lcom/piaggio/bike/data/vehicle/VehicleModel;", "associatedVehicleModel", "getAssociatedVehicleModel", "()Lcom/piaggio/bike/data/vehicle/VehicleModel;", "getVehicleImageDir", "Ljava/io/File;", "getUserImageDir", "mUpdateNavigationDataCounter", "", "mUpdateDataCounter", "prevDataSentTimestamp", "", "firebaseTrackLater", "", "getFirebaseTrackLater", "()Z", "setFirebaseTrackLater", "(Z)V", "dashboardConnector", "Lcom/piaggio/bike/data/vehicle/IDashboardConnector;", "getDashboardConnector", "()Lcom/piaggio/bike/data/vehicle/IDashboardConnector;", "setDashboardConnector", "(Lcom/piaggio/bike/data/vehicle/IDashboardConnector;)V", "reconnectAfterBluetoothOff", "counterNaviStart", "canSendNaviData", "getCanSendNaviData", "setCanSendNaviData", "clockSyncComplete", "getClockSyncComplete", "setClockSyncComplete", "requestSent", "mBluetoothStateReceiver", "Landroid/content/BroadcastReceiver;", "bleReconnectTimer", "Landroid/os/CountDownTimer;", "newBleReconnectTimer", "bluetoothConnectionReceiver", "com/piaggio/bike/data/DataManager$bluetoothConnectionReceiver$1", "Lcom/piaggio/bike/data/DataManager$bluetoothConnectionReceiver$1;", "simulationTimer", "init", "", JexlScriptEngine.CONTEXT_KEY, "onSharedPreferenceChanged", "sharedPreferences", "Landroid/content/SharedPreferences;", SDKConstants.PARAM_KEY, "startNavTracking", "onConnected", NotificationCompat.CATEGORY_EVENT, "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2$OnConnected;", "onDataReceived", "pmp2", "Lcom/dquid/dquidpmp2/core/PMP2;", "properties", "", "Lcom/dquid/sdk/core/DQProperty;", "", "Lcom/dquid/sdk/core/DQData;", "onDisconnect", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2$OnDisconnected;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp3$OnConnected;", "data", "Lkotlin/UByteArray;", "onDataReceived-GBYM_sE", "([B)V", "onCustomDataReceived", "onCustomDataReceived-GBYM_sE", "previousIgnitionStatus", "Ljava/lang/Boolean;", "onIgnitionStatusChange", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp3$OnIgnitionStatusChanged;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp3$OnDisconnected;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4$OnConnected;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4$OnDisconnected;", "forceDisconnect", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4$ForceDisconnect;", "Lcom/piaggio/bike/connection/pmp4/PMP4Data;", "onVehicleInfoReceived", "info", "Lcom/piaggio/bike/connection/pmp4/PMP4VehicleInfo;", "onCanSendNaviDataEnabled", "onDashboardStatusUpdate", "status", "getCurrentUser", "Lcom/piaggio/bike/database/entities/User;", "isChineseUser", "updateRealVIN", "vin", "insertOrUpdateVehicle", "vehicle", "vehicleImageUri", "Landroid/net/Uri;", "updateCurrentVehicle", "updateNonDashboardVehicleFeature", "sku", "createVehicleImageFile", "imageFilename", "bitmap", "Landroid/graphics/Bitmap;", "deleteVehicle", "deleteAllActivitiesForCurrentVehicle", "getVehiclePhotoFile", "getAssociatedVehiclePhotoFile", "saveUserProfilePhoto", "user", "photoUri", "getUserProfilePhotoFile", "setVehicleLastService", "lastServiceKm", "", "(Ljava/lang/Double;)V", "insertOrUpdateReminder", "reminder", "Lcom/piaggio/bike/database/entities/Reminder;", "deleteReminder", "insertOrIgnoreReminder", "getPMP4Manager", "Lcom/piaggio/bike/connection/pmp4/PMP4Manager;", "insertOrUpdateService", "service", "Lcom/piaggio/bike/database/entities/Service;", "updateAppStatus", "setupDashboardConnector", "vehicleModel", "startDiscovery", "dbcRawResourceId", "dbcFileName", "stopDiscovery", "setBluetoothDeviceAddress", "bluetoothAddress", "pairedVehicleObserver", "Landroidx/lifecycle/Observer;", "liveDataVehicle", "Landroidx/lifecycle/LiveData;", "ignoreBatteryOptimizationsAsked", "askForIgnoreBatteryOptimizations", "startConnectionService", "callback", "Lkotlin/Function2;", "Lcom/piaggio/bike/data/DataManager$StartConnectionServiceResult;", "Lkotlin/ParameterName;", "name", "result", "Lcom/google/android/gms/common/api/ResolvableApiException;", "exception", "internalStartConnectionService", "onServiceDestroyed", "setupConnectionLooper", "looper", "Landroid/os/Looper;", "registerReceiver", "unregisterReceiver", "getConnectionServiceIntent", "Landroid/content/Intent;", VehicleService.EXTRA_DBC_RESOURCE_ID, VehicleService.EXTRA_DBC_FILENAME, "vehicleSerial", "getCurrentLocale", "Ljava/util/Locale;", "vehicleModelList", "getVehicleModelList", "()Ljava/util/List;", "vehicleModelList$delegate", "Lkotlin/Lazy;", "homeWidgetList", "Lcom/piaggio/bike/data/entities/HomeWidget;", "getHomeWidgetList", "homeWidgetList$delegate", "homeWidgetLinkList", "Ljava/util/LinkedList;", "Lcom/piaggio/bike/data/entities/HomeWidgetLink;", "getHomeWidgetLinkList", "()Ljava/util/LinkedList;", "homeWidgetLinkList$delegate", "homeWidgetLinkMap", "getHomeWidgetLinkMap", "()Ljava/util/Map;", "homeWidgetLinkMap$delegate", "getHomeMenuItemList", "Lcom/piaggio/bike/data/entities/HomeMenuItem;", "getSplashCountryList", "Lcom/piaggio/bike/data/entities/Country;", "getVehicleModel", "getContacts", "Lcom/piaggio/bike/data/entities/Contacts;", "getTutorialItemList", "Lcom/piaggio/bike/data/entities/TutorialItem;", "getNavigationTutorialItemList", "getTutorialVehicleItemList", "getSosTutorialItemList", "languageMap", "Lcom/piaggio/bike/data/entities/Language;", "getLanguageMap", "languageMap$delegate", "getLanguage", "languageCode", "setCountry", UserDataStore.COUNTRY, "getCountry", "getCountryListFromDevice", "popupInfoPacketLine1Message", "getPopupInfoPacketLine1Message", "popupInfoPacketLine1Message$delegate", "popupInfoPacketLine2Message", "getPopupInfoPacketLine2Message", "popupInfoPacketLine2Message$delegate", "sendNavigationData", "navigationData", "Lit/dtales/aprilia/navigator/NavigationData;", "sendRequest", "type", "Lcom/piaggio/bike/data/vehicle/BaseVehicleData$RequestType;", "requestFeatureUnlockWith", "dbs", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "callEmergencyContact", "Lkotlin/Result;", "phoneNumber", "callEmergencyContact-CmtIpJM", "onNavigationStarted", "isResume", "onNavigationPaused", "route", "Lcom/here/sdk/routing/Route;", "onNavigationStopped", "isFinished", "onStopoverReached", "position", "milestoneStatus", "Lcom/here/sdk/navigation/MilestoneStatus;", "onReroutingResult", "error", "Lcom/here/sdk/routing/RoutingError;", "routeList", "onSmartRangeDataFiltering", "running", "onDrivingModeUpdated", "mode", "Lit/dtales/aprilia/navigator/routing/SmartRangeManager$DrivingMode;", "checkCornerByCornerUIState", "Lcom/piaggio/bike/data/DataManager$CbcUIState;", "checkCbcSetting", "Lcom/piaggio/bike/data/DataManager$CbcSettingsState;", "hasAllFeaturesUnlocked", "hasFeaturesAvailableToPurchase", "hasGPSModule", "DataManagerDelegate", "DataManagerDependencyInterface", "StartConnectionServiceResult", "CbcUIState", "CbcSettingsState", "AppStatus", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DataManager implements SharedPreferences.OnSharedPreferenceChangeListener, PMP2DashboardConnector.DataListener, PMP3DashboardConnector.DataListener, PMP4DashboardConnector.DataListener, TurnByTurnManager.NavigationDelegate, SmartRangeManager.Listener {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(DataManager.class, "appStatus", "getAppStatus()Lcom/piaggio/bike/data/DataManager$AppStatus;", 0))};
    public static final DataManager INSTANCE;
    private static final String[] NAVIGATION_DISTANCE_SWAP_MODELS;

    /* JADX INFO: renamed from: appStatus$delegate, reason: from kotlin metadata */
    private static final ReadWriteProperty appStatus;
    private static Vehicle associatedVehicle;
    private static VehicleModel associatedVehicleModel;
    private static String associatedVehicleSerial;
    private static CountDownTimer bleReconnectTimer;
    private static final DataManager$bluetoothConnectionReceiver$1 bluetoothConnectionReceiver;
    private static boolean canSendNaviData;
    private static boolean clockSyncComplete;
    private static int counterNaviStart;
    private static IDashboardConnector dashboardConnector;
    private static DataManagerDelegate delegate;
    private static FirebaseAnalytics firebaseAnalytics;
    private static boolean firebaseTrackLater;
    private static File getUserImageDir;
    private static File getVehicleImageDir;

    /* JADX INFO: renamed from: homeWidgetLinkList$delegate, reason: from kotlin metadata */
    private static final Lazy homeWidgetLinkList;

    /* JADX INFO: renamed from: homeWidgetLinkMap$delegate, reason: from kotlin metadata */
    private static final Lazy homeWidgetLinkMap;

    /* JADX INFO: renamed from: homeWidgetList$delegate, reason: from kotlin metadata */
    private static final Lazy homeWidgetList;
    private static boolean ignoreBatteryOptimizationsAsked;

    /* JADX INFO: renamed from: languageMap$delegate, reason: from kotlin metadata */
    private static final Lazy languageMap;
    private static LiveData<Vehicle> liveDataVehicle;
    private static ActivityDao mActivityDao;
    private static final BroadcastReceiver mBluetoothStateReceiver;
    private static Context mContext;
    private static Handler mMainHandler;
    private static final Gson mMapper;
    private static ReminderDao mReminderDao;
    private static int mUpdateDataCounter;
    private static int mUpdateNavigationDataCounter;
    private static UserDao mUserDao;
    private static VehicleDao mVehicleDao;
    private static final Observer<Vehicle> pairedVehicleObserver;

    /* JADX INFO: renamed from: popupInfoPacketLine1Message$delegate, reason: from kotlin metadata */
    private static final Lazy popupInfoPacketLine1Message;

    /* JADX INFO: renamed from: popupInfoPacketLine2Message$delegate, reason: from kotlin metadata */
    private static final Lazy popupInfoPacketLine2Message;
    private static long prevDataSentTimestamp;
    private static Boolean previousIgnitionStatus;
    private static boolean reconnectAfterBluetoothOff;
    private static boolean requestSent;
    private static CountDownTimer simulationTimer;
    private static BaseVehicleDataManager vehicleDataManager;

    /* JADX INFO: renamed from: vehicleModelList$delegate, reason: from kotlin metadata */
    private static final Lazy vehicleModelList;
    private static WSClient wsClient;

    /* JADX INFO: compiled from: DataManager.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/DataManager$DataManagerDelegate;", "", "onFeatureUnlockStateChanged", "", ServerProtocol.DIALOG_PARAM_STATE, "Lcom/piaggio/bike/data/vehicle/BaseVehicleData$FeatureUnlockState;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface DataManagerDelegate {
        void onFeatureUnlockStateChanged(BaseVehicleData.FeatureUnlockState state);
    }

    /* JADX INFO: compiled from: DataManager.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/DataManager$DataManagerDependencyInterface;", "", "getNavigatorLicenseManager", "Lcom/piaggio/bike/data/manager/NavigatorLicenseManager;", "getUnlockFeatureManager", "Lcom/piaggio/bike/data/manager/UnlockFeatureManager;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface DataManagerDependencyInterface {
        NavigatorLicenseManager getNavigatorLicenseManager();

        UnlockFeatureManager getUnlockFeatureManager();
    }

    /* JADX INFO: compiled from: DataManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/piaggio/bike/data/DataManager$StartConnectionServiceResult;", "", "<init>", "(Ljava/lang/String;I)V", "DONE", "BLUETOOTH_OFF", "GPS_OFF", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum StartConnectionServiceResult {
        DONE,
        BLUETOOTH_OFF,
        GPS_OFF;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<StartConnectionServiceResult> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: DataManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IVehicleModel.DashboardModel.values().length];
            try {
                iArr[IVehicleModel.DashboardModel.PMP2.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IVehicleModel.DashboardModel.PMP3.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IVehicleModel.DashboardModel.PMP4.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.DataManager$requestFeatureUnlockWith$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DataManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.DataManager", f = "DataManager.kt", i = {0, 1, 1, 1}, l = {1598, 1601}, m = "requestFeatureUnlockWith", n = {"dbs", "it", "dbs", "$i$a$-let-DataManager$requestFeatureUnlockWith$2"}, nl = {1599, 1602}, s = {"I$0", "L$0", "I$0", "I$1"}, v = 2)
    static final class C03681 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C03681(Continuation<? super C03681> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DataManager.this.requestFeatureUnlockWith(0, this);
        }
    }

    private static final boolean hasAllFeaturesUnlocked$lambda$0$isBitSet(int i, int i2) {
        return (i & (1 << i2)) != 0;
    }

    private final void onCanSendNaviDataEnabled() {
    }

    @Override // it.dtales.aprilia.navigator.routing.SmartRangeManager.Listener
    public void onDrivingModeUpdated(SmartRangeManager.DrivingMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
    }

    @Override // it.dtales.aprilia.navigator.navigation.TurnByTurnManager.NavigationDelegate
    public void onNavigationPaused(Route route) {
        Intrinsics.checkNotNullParameter(route, "route");
    }

    @Override // it.dtales.aprilia.navigator.navigation.TurnByTurnManager.NavigationDelegate
    public void onReroutingResult(RoutingError error, List<Route> routeList) {
    }

    @Override // it.dtales.aprilia.navigator.navigation.TurnByTurnManager.NavigationDelegate
    public void onStopoverReached(int position, MilestoneStatus milestoneStatus) {
        Intrinsics.checkNotNullParameter(milestoneStatus, "milestoneStatus");
    }

    private DataManager() {
    }

    public final DataManagerDelegate getDelegate() {
        return delegate;
    }

    public final void setDelegate(DataManagerDelegate dataManagerDelegate) {
        delegate = dataManagerDelegate;
    }

    private final void setAppStatus(AppStatus appStatus2) {
        appStatus.setValue(this, $$delegatedProperties[0], appStatus2);
    }

    public final AppStatus getAppStatus() {
        return (AppStatus) appStatus.getValue(this, $$delegatedProperties[0]);
    }

    public final WSClient getWsClient() {
        WSClient wSClient = wsClient;
        if (wSClient != null) {
            return wSClient;
        }
        Intrinsics.throwUninitializedPropertyAccessException("wsClient");
        return null;
    }

    public final BaseVehicleDataManager getVehicleDataManager() {
        return vehicleDataManager;
    }

    public final Vehicle getAssociatedVehicle() {
        return associatedVehicle;
    }

    public final String getAssociatedVehicleSerial() {
        return associatedVehicleSerial;
    }

    public final VehicleModel getAssociatedVehicleModel() {
        return associatedVehicleModel;
    }

    public final boolean getFirebaseTrackLater() {
        return firebaseTrackLater;
    }

    public final void setFirebaseTrackLater(boolean z) {
        firebaseTrackLater = z;
    }

    public final IDashboardConnector getDashboardConnector() {
        return dashboardConnector;
    }

    public final void setDashboardConnector(IDashboardConnector iDashboardConnector) {
        dashboardConnector = iDashboardConnector;
    }

    public final boolean getCanSendNaviData() {
        return canSendNaviData;
    }

    public final void setCanSendNaviData(boolean z) {
        canSendNaviData = z;
        if (z) {
            onCanSendNaviDataEnabled();
        }
    }

    public final boolean getClockSyncComplete() {
        return clockSyncComplete;
    }

    public final void setClockSyncComplete(boolean z) {
        clockSyncComplete = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CountDownTimer newBleReconnectTimer() {
        return new CountDownTimer() { // from class: com.piaggio.bike.data.DataManager.newBleReconnectTimer.1
            @Override // android.os.CountDownTimer
            public void onFinish() {
            }

            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
                if (DataManager.INSTANCE.getDashboardConnector() instanceof PMP3DashboardConnector) {
                    Timber.INSTANCE.d("[DM] PMP3 classic device is connected, try reconnect BLE device", new Object[0]);
                    IDashboardConnector dashboardConnector2 = DataManager.INSTANCE.getDashboardConnector();
                    Intrinsics.checkNotNull(dashboardConnector2, "null cannot be cast to non-null type com.piaggio.bike.data.vehicle.PMP3DashboardConnector");
                    ((PMP3DashboardConnector) dashboardConnector2).reconnect();
                }
            }
        };
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mContext = applicationContext;
        Context context2 = null;
        if (applicationContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            applicationContext = null;
        }
        File filesDir = applicationContext.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        getVehicleImageDir = filesDir;
        Context context3 = mContext;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context3 = null;
        }
        File filesDir2 = context3.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir2, "getFilesDir(...)");
        getUserImageDir = filesDir2;
        FirebaseAnalytics firebaseAnalytics2 = FirebaseAnalytics.getInstance(context);
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics2, "getInstance(...)");
        firebaseAnalytics = firebaseAnalytics2;
        EventBus.getDefault().register(this);
        Context context4 = mContext;
        if (context4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
        } else {
            context2 = context4;
        }
        PreferenceManager.getDefaultSharedPreferences(context2).registerOnSharedPreferenceChangeListener(this);
        mUserDao = AppDatabase.INSTANCE.getINSTANCE().users();
        mVehicleDao = AppDatabase.INSTANCE.getINSTANCE().vehicle();
        mActivityDao = AppDatabase.INSTANCE.getINSTANCE().activity();
        mReminderDao = AppDatabase.INSTANCE.getINSTANCE().reminder();
        mMainHandler = new Handler(context.getMainLooper());
        wsClient = new WSClient(context, "");
        updateAppStatus();
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String key) {
        String string;
        Context context = mContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        Resources resources = context.getResources();
        if (Intrinsics.areEqual(key, resources.getString(R.string.KEY_PREF_DISTANCE_UNIT))) {
            string = sharedPreferences != null ? sharedPreferences.getString(key, null) : null;
            Timber.INSTANCE.d("onSharedPreferenceChanged: " + key + ", new value: " + string, new Object[0]);
            vehicleDataManager.setForceMetricUnit(Boolean.valueOf(PersistentPreferences.INSTANCE.isMetricUnitAppSetting()));
            return;
        }
        if (Intrinsics.areEqual(key, resources.getString(R.string.KEY_PREF_TEMPERATURE_UNIT))) {
            string = sharedPreferences != null ? sharedPreferences.getString(key, null) : null;
            Timber.INSTANCE.d("onSharedPreferenceChanged: " + key + ", new value: " + string, new Object[0]);
            vehicleDataManager.setForceCelsiusUnit(Boolean.valueOf(PersistentPreferences.INSTANCE.isCelsiusUnitAppSetting()));
            return;
        }
        Timber.INSTANCE.d("onSharedPreferenceChanged: " + key, new Object[0]);
    }

    private final void startNavTracking() {
        Timber.INSTANCE.d("[ST] Start nav tracking in DataManager", new Object[0]);
        if (NavigatorLicenseFeatureFlag.INSTANCE.getInstance().isEnabled()) {
            Timber.INSTANCE.d("[ST] DataManager is nav flag enabled", new Object[0]);
            Context context = mContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            }
            NavigatorLicenseManager navigatorLicenseManager = ((DataManagerDependencyInterface) EntryPoints.get(context, DataManagerDependencyInterface.class)).getNavigatorLicenseManager();
            Context context2 = mContext;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context2 = null;
            }
            String string = context2.getString(R.string.brand);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String vid = NavigatorLicenseFeatureFlag.INSTANCE.getInstance().getVid();
            User currentUser = getCurrentUser();
            String id = currentUser != null ? currentUser.getId() : null;
            if (vid == null || id == null) {
                return;
            }
            Timber.INSTANCE.d("[ST] Launching main scope", new Object[0]);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new C03691(navigatorLicenseManager, vid, id, string, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.DataManager$startNavTracking$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DataManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.DataManager$startNavTracking$1", f = "DataManager.kt", i = {}, l = {395}, m = "invokeSuspend", n = {}, nl = {404}, s = {}, v = 2)
    static final class C03691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $brand;
        final /* synthetic */ NavigatorLicenseManager $licenseManager;
        final /* synthetic */ String $uid;
        final /* synthetic */ String $vid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03691(NavigatorLicenseManager navigatorLicenseManager, String str, String str2, String str3, Continuation<? super C03691> continuation) {
            super(2, continuation);
            this.$licenseManager = navigatorLicenseManager;
            this.$vid = str;
            this.$uid = str2;
            this.$brand = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C03691(this.$licenseManager, this.$vid, this.$uid, this.$brand, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C03691) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Timber.INSTANCE.d("[ST] Grab license", new Object[0]);
                this.label = 1;
                if (FlowKt.m2928catch(this.$licenseManager.getNavigatorLicense(this.$vid, this.$uid, this.$brand), new C00771(null)).collect(new FlowCollector() { // from class: com.piaggio.bike.data.DataManager.startNavTracking.1.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((NavigatorLicense) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(NavigatorLicense navigatorLicense, Continuation<? super Unit> continuation) {
                        Timber.INSTANCE.d("[ST] License retrieved " + navigatorLicense, new Object[0]);
                        if (navigatorLicense.isActive()) {
                            Timber.INSTANCE.d("[ST] Start nav tracking", new Object[0]);
                            Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
                            if (associatedVehicle != null ? Intrinsics.areEqual(associatedVehicle.getHasNavigator(), Boxing.boxBoolean(true)) : false) {
                                EventBus.getDefault().post(NavigatorVehicleConnect.INSTANCE);
                            }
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

        /* JADX INFO: renamed from: com.piaggio.bike.data.DataManager$startNavTracking$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: DataManager.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.piaggio.bike.data.DataManager$startNavTracking$1$1", f = "DataManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class C00771 extends SuspendLambda implements Function3<FlowCollector<? super NavigatorLicense>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;

            C00771(Continuation<? super C00771> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super NavigatorLicense> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                C00771 c00771 = new C00771(continuation);
                c00771.L$0 = th;
                return c00771.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Throwable th = (Throwable) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Timber.INSTANCE.e(th);
                return Unit.INSTANCE;
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onConnected(ConnectionEvent.Pmp2.OnConnected event) {
        SmartRangeManager companion;
        SmartRangeManager companion2;
        Intrinsics.checkNotNullParameter(event, "event");
        Timber.INSTANCE.d("onConnected", new Object[0]);
        counterNaviStart = 8;
        if (associatedVehicleModel != null && associatedVehicle != null) {
            BaseVehicleDataManager baseVehicleDataManager = vehicleDataManager;
            PMP2 pmp2 = event.getPmp2();
            Vehicle vehicle = associatedVehicle;
            Intrinsics.checkNotNull(vehicle);
            VehicleModel vehicleModel = associatedVehicleModel;
            Intrinsics.checkNotNull(vehicleModel);
            baseVehicleDataManager.onConnected$app_motoguzziRelease(pmp2, vehicle, vehicleModel);
            setAppStatus(AppStatus.VEHICLE_CONNECTED);
            FirebaseAnalytics firebaseAnalytics2 = firebaseAnalytics;
            if (firebaseAnalytics2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firebaseAnalytics");
                firebaseAnalytics2 = null;
            }
            Country country = getCountry();
            PiaggioAnalyticsKt.setUserStatus(firebaseAnalytics2, "connected", country != null ? country.getCode() : null, null);
            reconnectAfterBluetoothOff = true;
            startNavTracking();
        } else {
            Timber.INSTANCE.e("Cannot connect vehicle with serial " + event.getPmp2().getSerial() + ": vehicleModel not found!", new Object[0]);
        }
        mUpdateNavigationDataCounter = 0;
        mUpdateDataCounter = 0;
        SmartRangeManager.Companion companion3 = SmartRangeManager.INSTANCE;
        VehicleModel vehicleModel2 = vehicleDataManager.getVehicleModel();
        companion3.setVehicleModel(vehicleModel2 != null ? vehicleModel2.getModelId() : null);
        if (SmartRangeManager.INSTANCE.isSmartRangeEnabled() && (companion2 = SmartRangeManager.INSTANCE.getInstance()) != null) {
            companion2.addListener(this);
        }
        if (SmartRangeManager.INSTANCE.isSmartRangeEnabled() && NavigatorMap.INSTANCE.getSharedInstance().getNavigationRunningState() == TurnByTurnManager.NavigationState.RUNNING && (companion = SmartRangeManager.INSTANCE.getInstance()) != null) {
            companion.startDataFiltering();
        }
    }

    @Override // com.piaggio.bike.data.vehicle.PMP2DashboardConnector.DataListener
    public void onDataReceived(PMP2 pmp2, Map<DQProperty, ? extends List<? extends DQData>> properties) {
        BaseVehicleData vehicleData;
        Intrinsics.checkNotNullParameter(pmp2, "pmp2");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Vehicle vehicle = associatedVehicle;
        if (vehicle != null && associatedVehicleModel != null) {
            BaseVehicleDataManager baseVehicleDataManager = vehicleDataManager;
            Intrinsics.checkNotNull(vehicle);
            VehicleModel vehicleModel = associatedVehicleModel;
            Intrinsics.checkNotNull(vehicleModel);
            baseVehicleDataManager.onDataReceived$app_motoguzziRelease(pmp2, vehicle, vehicleModel, properties);
        }
        int i = mUpdateDataCounter + 1;
        mUpdateDataCounter = i;
        if (i % 3 == 0) {
            sendNavigationData(NavigatorMap.INSTANCE.getSharedInstance().getLiveNavigationData());
        }
        VehicleModel vehicleModel2 = associatedVehicleModel;
        if (vehicleModel2 == null || !vehicleModel2.enableClockSync() || !PersistentPreferences.INSTANCE.getClockSyncEnabled() || (vehicleData = vehicleDataManager.getVehicleData()) == null) {
            return;
        }
        BaseVehicleData.synchronizeClockFromData$default(vehicleData, false, 1, null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDisconnect(ConnectionEvent.Pmp2.OnDisconnected event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Timber.INSTANCE.d("onDisconnect", new Object[0]);
        if (event.getPmp2() != null && vehicleDataManager.getIsConnected()) {
            AppNotificationManager appNotificationManager = AppNotificationManager.INSTANCE;
            Context context = mContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            }
            appNotificationManager.showFindMyBikeNotification(context);
        }
        BaseVehicleDataManager baseVehicleDataManager = vehicleDataManager;
        Vehicle vehicle = associatedVehicle;
        Intrinsics.checkNotNull(vehicle);
        baseVehicleDataManager.onDisconnected$app_motoguzziRelease(vehicle);
        if (associatedVehicle != null) {
            setAppStatus(AppStatus.VEHICLE_ASSOCIATED);
        }
        FirebaseAnalytics firebaseAnalytics2 = firebaseAnalytics;
        if (firebaseAnalytics2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firebaseAnalytics");
            firebaseAnalytics2 = null;
        }
        Country country = getCountry();
        PiaggioAnalyticsKt.setUserStatus(firebaseAnalytics2, "paired", country != null ? country.getCode() : null, null);
        NavigatorMap.INSTANCE.getSharedInstance().onVehicleDisconnect();
        SmartRangeManager companion = SmartRangeManager.INSTANCE.getInstance();
        if (companion != null) {
            companion.removeAllListener();
        }
        SmartRangeManager companion2 = SmartRangeManager.INSTANCE.getInstance();
        if (companion2 != null) {
            companion2.stopDataFiltering();
        }
        clockSyncComplete = false;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onConnected(ConnectionEvent.Pmp3.OnConnected event) {
        SmartRangeManager companion;
        SmartRangeManager companion2;
        Intrinsics.checkNotNullParameter(event, "event");
        Timber.INSTANCE.d("onConnected", new Object[0]);
        setCanSendNaviData(true);
        if (associatedVehicleModel != null && associatedVehicle != null) {
            setAppStatus(AppStatus.VEHICLE_CONNECTED);
            FirebaseAnalytics firebaseAnalytics2 = firebaseAnalytics;
            if (firebaseAnalytics2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firebaseAnalytics");
                firebaseAnalytics2 = null;
            }
            Country country = getCountry();
            PiaggioAnalyticsKt.setUserStatus(firebaseAnalytics2, "connected", country != null ? country.getCode() : null, null);
            reconnectAfterBluetoothOff = true;
            startNavTracking();
        } else {
            Timber.INSTANCE.e("Cannot connect vehicle with serial " + event.getVehicleSerial() + ": vehicleModel not found!", new Object[0]);
        }
        SmartRangeManager.Companion companion3 = SmartRangeManager.INSTANCE;
        VehicleModel vehicleModel = vehicleDataManager.getVehicleModel();
        companion3.setVehicleModel(vehicleModel != null ? vehicleModel.getModelId() : null);
        if (SmartRangeManager.INSTANCE.isSmartRangeEnabled() && (companion2 = SmartRangeManager.INSTANCE.getInstance()) != null) {
            companion2.addListener(this);
        }
        if (SmartRangeManager.INSTANCE.isSmartRangeEnabled() && NavigatorMap.INSTANCE.getSharedInstance().getNavigationRunningState() == TurnByTurnManager.NavigationState.RUNNING && (companion = SmartRangeManager.INSTANCE.getInstance()) != null) {
            companion.startDataFiltering();
        }
        clockSyncComplete = false;
    }

    @Override // com.piaggio.bike.data.vehicle.PMP3DashboardConnector.DataListener
    /* JADX INFO: renamed from: onDataReceived-GBYM_sE, reason: not valid java name */
    public void mo956onDataReceivedGBYM_sE(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Timber.INSTANCE.d("onDataReceived PMP3", new Object[0]);
        Timber.Companion forest = Timber.INSTANCE;
        Vehicle vehicle = associatedVehicle;
        String vin = vehicle != null ? vehicle.getVin() : null;
        forest.d("onDataReceived with vehicle vin = " + vin + " and model = " + associatedVehicleModel, new Object[0]);
        Vehicle vehicle2 = associatedVehicle;
        if (vehicle2 != null && associatedVehicleModel != null) {
            BaseVehicleDataManager baseVehicleDataManager = vehicleDataManager;
            Intrinsics.checkNotNull(vehicle2);
            VehicleModel vehicleModel = associatedVehicleModel;
            Intrinsics.checkNotNull(vehicleModel);
            baseVehicleDataManager.m1005onDataReceived7tiRaYo$app_motoguzziRelease(vehicle2, vehicleModel, data);
        }
        VehicleModel vehicleModel2 = associatedVehicleModel;
        if (vehicleModel2 != null && vehicleModel2.getAdvancedFeatureEnabled() && !requestSent) {
            Vehicle vehicle3 = associatedVehicle;
            sendRequest((vehicle3 != null ? vehicle3.getRealVin() : null) == null ? BaseVehicleData.RequestType.VIN : BaseVehicleData.RequestType.DBS);
            requestSent = true;
        }
        VehicleModel vehicleModel3 = associatedVehicleModel;
        if (vehicleModel3 != null && vehicleModel3.enableClockSync() && PersistentPreferences.INSTANCE.getClockSyncEnabled() && canSendNaviData && !clockSyncComplete) {
            Timber.INSTANCE.d("SYNC clock", new Object[0]);
            BaseVehicleData vehicleData = vehicleDataManager.getVehicleData();
            if (vehicleData != null) {
                vehicleData.synchronizeClockFromData(true);
            }
        } else {
            clockSyncComplete = true;
        }
        Timber.INSTANCE.d("Update Data Counter: " + mUpdateDataCounter, new Object[0]);
        if (mUpdateDataCounter % 1 == 0) {
            Timber.INSTANCE.d("Update Data Counter: " + counterNaviStart, new Object[0]);
            if (counterNaviStart == 0 && canSendNaviData && clockSyncComplete) {
                Vehicle vehicle4 = associatedVehicle;
                if (vehicle4 != null ? Intrinsics.areEqual((Object) vehicle4.getHasNavigator(), (Object) true) : false) {
                    Timber.INSTANCE.d("Sending navigation data", new Object[0]);
                    sendNavigationData(NavigatorMap.INSTANCE.getSharedInstance().getLiveNavigationData());
                }
            }
        }
        int i = counterNaviStart - 1;
        counterNaviStart = i;
        if (i < 0) {
            counterNaviStart = 0;
        }
        mUpdateDataCounter++;
    }

    @Override // com.piaggio.bike.data.vehicle.PMP3DashboardConnector.DataListener, com.piaggio.bike.data.vehicle.PMP4DashboardConnector.DataListener
    /* JADX INFO: renamed from: onCustomDataReceived-GBYM_sE, reason: not valid java name */
    public void mo955onCustomDataReceivedGBYM_sE(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Vehicle vehicle = associatedVehicle;
        if (vehicle == null || associatedVehicleModel == null) {
            return;
        }
        BaseVehicleDataManager baseVehicleDataManager = vehicleDataManager;
        Intrinsics.checkNotNull(vehicle);
        VehicleModel vehicleModel = associatedVehicleModel;
        Intrinsics.checkNotNull(vehicleModel);
        baseVehicleDataManager.m1004onCustomDataReceived7tiRaYo$app_motoguzziRelease(vehicle, vehicleModel, data);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onIgnitionStatusChange(ConnectionEvent.Pmp3.OnIgnitionStatusChanged event) {
        Vehicle vehicle;
        Intrinsics.checkNotNullParameter(event, "event");
        Timber.INSTANCE.d("onIgnitionStatusChange: " + event.getOn(), new Object[0]);
        Context context = null;
        if (event.getOn()) {
            if (associatedVehicleModel != null && (vehicle = associatedVehicle) != null) {
                BaseVehicleDataManager baseVehicleDataManager = vehicleDataManager;
                Intrinsics.checkNotNull(vehicle);
                VehicleModel vehicleModel = associatedVehicleModel;
                Intrinsics.checkNotNull(vehicleModel);
                baseVehicleDataManager.onConnected$app_motoguzziRelease(null, vehicle, vehicleModel);
            }
            mUpdateNavigationDataCounter = 0;
            mUpdateDataCounter = 0;
        } else {
            BaseVehicleDataManager baseVehicleDataManager2 = vehicleDataManager;
            Vehicle vehicle2 = associatedVehicle;
            Intrinsics.checkNotNull(vehicle2);
            baseVehicleDataManager2.onDisconnected$app_motoguzziRelease(vehicle2);
            if (Intrinsics.areEqual((Object) previousIgnitionStatus, (Object) true)) {
                AppNotificationManager appNotificationManager = AppNotificationManager.INSTANCE;
                Context context2 = mContext;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContext");
                } else {
                    context = context2;
                }
                appNotificationManager.showFindMyBikeNotification(context);
            }
            requestSent = false;
        }
        previousIgnitionStatus = Boolean.valueOf(event.getOn());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDisconnect(ConnectionEvent.Pmp3.OnDisconnected event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Timber.INSTANCE.d("onDisconnect", new Object[0]);
        requestSent = false;
        Vehicle vehicle = associatedVehicle;
        if (vehicle != null) {
            vehicleDataManager.onDisconnected$app_motoguzziRelease(vehicle);
        }
        previousIgnitionStatus = null;
        if (associatedVehicle != null) {
            setAppStatus(AppStatus.VEHICLE_ASSOCIATED);
        }
        FirebaseAnalytics firebaseAnalytics2 = firebaseAnalytics;
        if (firebaseAnalytics2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firebaseAnalytics");
            firebaseAnalytics2 = null;
        }
        Country country = getCountry();
        PiaggioAnalyticsKt.setUserStatus(firebaseAnalytics2, "paired", country != null ? country.getCode() : null, null);
        NavigatorMap.INSTANCE.getSharedInstance().onVehicleDisconnect();
        SmartRangeManager companion = SmartRangeManager.INSTANCE.getInstance();
        if (companion != null) {
            companion.removeAllListener();
        }
        SmartRangeManager companion2 = SmartRangeManager.INSTANCE.getInstance();
        if (companion2 != null) {
            companion2.stopDataFiltering();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onConnected(ConnectionEvent.Pmp4.OnConnected event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Timber.INSTANCE.d("PMP4: onConnected", new Object[0]);
        setCanSendNaviData(false);
        VehicleModel vehicleModel = associatedVehicleModel;
        if (vehicleModel != null) {
            DataManager dataManager = INSTANCE;
            Vehicle vehicle = associatedVehicle;
            if (vehicle != null) {
                vehicleDataManager.onConnected$app_motoguzziRelease(null, vehicle, vehicleModel);
                dataManager.setAppStatus(AppStatus.VEHICLE_CONNECTED);
                reconnectAfterBluetoothOff = true;
                dataManager.startNavTracking();
                FirebaseAnalytics firebaseAnalytics2 = firebaseAnalytics;
                if (firebaseAnalytics2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("firebaseAnalytics");
                    firebaseAnalytics2 = null;
                }
                Country country = dataManager.getCountry();
                PiaggioAnalyticsKt.setUserStatus(firebaseAnalytics2, "connected", country != null ? country.getCode() : null, null);
                return;
            }
            return;
        }
        if (vehicleModel == null) {
            Timber.INSTANCE.e("PMP4 onConnected error: " + event.getVehicleSerial() + ": vehicleModel not found!", new Object[0]);
        }
        if (associatedVehicle == null) {
            Timber.INSTANCE.e("PMP4 onConnected error: " + event.getVehicleSerial() + ": no associatedVehicle!", new Object[0]);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDisconnect(ConnectionEvent.Pmp4.OnDisconnected event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Timber.INSTANCE.d("PMP4: onDisconnect", new Object[0]);
        requestSent = false;
        Vehicle vehicle = associatedVehicle;
        if (vehicle != null) {
            DataManager dataManager = INSTANCE;
            vehicleDataManager.onDisconnected$app_motoguzziRelease(vehicle);
            dataManager.setAppStatus(AppStatus.VEHICLE_ASSOCIATED);
            AppNotificationManager appNotificationManager = AppNotificationManager.INSTANCE;
            Context context = mContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            }
            appNotificationManager.showFindMyBikeNotification(context);
        }
        NavigatorMap.INSTANCE.getSharedInstance().onVehicleDisconnect();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void forceDisconnect(ConnectionEvent.Pmp4.ForceDisconnect event) {
        Intrinsics.checkNotNullParameter(event, "event");
        forceDisconnect();
    }

    @Override // com.piaggio.bike.data.vehicle.PMP4DashboardConnector.DataListener
    public void onDataReceived(PMP4Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Vehicle vehicle = associatedVehicle;
        if (vehicle != null && associatedVehicleModel != null) {
            BaseVehicleDataManager baseVehicleDataManager = vehicleDataManager;
            Intrinsics.checkNotNull(vehicle);
            VehicleModel vehicleModel = associatedVehicleModel;
            Intrinsics.checkNotNull(vehicleModel);
            baseVehicleDataManager.onDataReceived$app_motoguzziRelease(vehicle, vehicleModel, data);
        }
        Timber.INSTANCE.d("Update Data Counter: " + mUpdateDataCounter, new Object[0]);
        if (mUpdateDataCounter % 2 == 0) {
            Timber.INSTANCE.d("Update Data Counter: " + counterNaviStart, new Object[0]);
            if (counterNaviStart == 0) {
                Timber.INSTANCE.d("Sending navigation data", new Object[0]);
                if (canSendNaviData) {
                    sendNavigationData(NavigatorMap.INSTANCE.getSharedInstance().getLiveNavigationData());
                }
            }
        }
        int i = counterNaviStart - 1;
        counterNaviStart = i;
        if (i < 0) {
            counterNaviStart = 0;
        }
        mUpdateDataCounter++;
    }

    @Override // com.piaggio.bike.data.vehicle.PMP4DashboardConnector.DataListener
    public void onVehicleInfoReceived(PMP4VehicleInfo info) {
        VehicleModel vehicleModel;
        if (info == null) {
            Vehicle vehicle = associatedVehicle;
            if ((vehicle != null ? vehicle.getRealVin() : null) == null) {
                BaseVehicleData.RequestType requestType = BaseVehicleData.RequestType.VIN;
                Timber.INSTANCE.d("[DEBUG FU] PMP4 onVehicleinfo recieved", new Object[0]);
                sendRequest(requestType);
                requestSent = true;
                return;
            }
            setCanSendNaviData(true);
            PMP4Manager pMP4Manager = getPMP4Manager();
            if (pMP4Manager != null) {
                pMP4Manager.startLiveTracking();
            }
            EventBus.getDefault().post(new VehicleInfoEvent.OnVehicleInfoUpdated());
            return;
        }
        Vehicle vehicle2 = associatedVehicle;
        if (vehicle2 != null) {
            vehicle2.setIdModelV(Integer.valueOf(info.m940getIdModelVpVg5ArA()));
        }
        Vehicle vehicle3 = associatedVehicle;
        if (vehicle3 != null) {
            vehicle3.setVeicfg2(Integer.valueOf(info.m944getVeicfg2pVg5ArA()));
        }
        Vehicle vehicle4 = associatedVehicle;
        if (vehicle4 != null) {
            vehicle4.setGpsPresent(Integer.valueOf(info.m939getGpspVg5ArA()));
        }
        Vehicle vehicle5 = associatedVehicle;
        if (vehicle5 != null) {
            vehicle5.setDbs(Integer.valueOf(info.m942getPpucfg2pVg5ArA()));
        }
        Timber.INSTANCE.d("[DEBUG FU] Vehicle info updated idmodelv: " + UInt.m1514toStringimpl(info.m940getIdModelVpVg5ArA()), new Object[0]);
        Timber.INSTANCE.d("[DEBUG FU] Vehicle info updated v2: " + UInt.m1514toStringimpl(info.m944getVeicfg2pVg5ArA()), new Object[0]);
        Timber.INSTANCE.d("[DEBUG FU] Vehicle info updated gps: " + UInt.m1514toStringimpl(info.m939getGpspVg5ArA()), new Object[0]);
        Timber.INSTANCE.d("[DEBUG FU] Vehicle info updated ppucfg: " + UInt.m1514toStringimpl(info.m942getPpucfg2pVg5ArA()), new Object[0]);
        Vehicle vehicle6 = associatedVehicle;
        if ((vehicle6 != null ? vehicle6.getRealVin() : null) == null || ((vehicleModel = associatedVehicleModel) != null && vehicleModel.getAdvancedFeatureEnabled() && !requestSent)) {
            Vehicle vehicle7 = associatedVehicle;
            BaseVehicleData.RequestType requestType2 = (vehicle7 != null ? vehicle7.getRealVin() : null) == null ? BaseVehicleData.RequestType.VIN : BaseVehicleData.RequestType.DBS;
            Timber.INSTANCE.d("[DEBUG FU] PMP4 onVehicleinfo recieved", new Object[0]);
            sendRequest(requestType2);
            requestSent = true;
            return;
        }
        setCanSendNaviData(true);
        PMP4Manager pMP4Manager2 = getPMP4Manager();
        if (pMP4Manager2 != null) {
            pMP4Manager2.startLiveTracking();
        }
        EventBus.getDefault().post(new VehicleInfoEvent.OnVehicleInfoUpdated());
    }

    public final void onDashboardStatusUpdate(int status) {
        EventBus.getDefault().post(new DashboardStatusEvent(Integer.valueOf(status)));
    }

    public final User getCurrentUser() {
        UserDao userDao = mUserDao;
        if (userDao == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUserDao");
            userDao = null;
        }
        return userDao.getUser(PersistentPreferences.INSTANCE.getUserUid());
    }

    public final boolean isChineseUser() {
        UserDao userDao = mUserDao;
        if (userDao == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUserDao");
            userDao = null;
        }
        User user = userDao.getUser(PersistentPreferences.INSTANCE.getUserUid());
        return user != null && Intrinsics.areEqual(user.getCountryCode(), "zh");
    }

    public final void updateRealVIN(String vin) {
        Intrinsics.checkNotNullParameter(vin, "vin");
        Timber.INSTANCE.d("Update Real VIN", new Object[0]);
        Vehicle vehicle = associatedVehicle;
        if (vehicle != null) {
            vehicle.setRealVin(vin);
        }
        startNavTracking();
    }

    public final void insertOrUpdateVehicle(Vehicle vehicle, Uri vehicleImageUri) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        User currentUser = getCurrentUser();
        if (currentUser != null) {
            vehicle.setUserId(currentUser.getId());
            VehicleDao vehicleDao = null;
            if (vehicleImageUri != null) {
                String str = vehicle.getSerial() + ".jpg";
                vehicle.setImageFileName(str);
                File file = getVehicleImageDir;
                if (file == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("getVehicleImageDir");
                    file = null;
                }
                File file2 = new File(file, str);
                XRImageUtils xRImageUtils = XRImageUtils.INSTANCE;
                Context context = mContext;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContext");
                    context = null;
                }
                XRImageUtils.INSTANCE.saveBitmapToFile(xRImageUtils.createBitmapFromUri(context, vehicleImageUri, 1000, 1000), file2, Bitmap.CompressFormat.JPEG, 90);
            }
            vehicle.setUpdateTimestamp(System.currentTimeMillis());
            VehicleDao vehicleDao2 = mVehicleDao;
            if (vehicleDao2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVehicleDao");
            } else {
                vehicleDao = vehicleDao2;
            }
            vehicleDao.insertOrUpdate(vehicle);
            INSTANCE.updateAppStatus();
            FirebaseCrashlytics crashlytics = FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE);
            String model = vehicle.getModel();
            if (model == null) {
                model = "";
            }
            crashlytics.setCustomKey(CrashlyticsConstantsKt.VEHICLE_MODEL_NAME, model);
            Timber.INSTANCE.d("savingVehicle: " + vehicle, new Object[0]);
            SyncManager.INSTANCE.addToSync(vehicle);
        }
    }

    public final void updateCurrentVehicle() {
        Vehicle vehicle = associatedVehicle;
        if (vehicle != null) {
            VehicleDao vehicleDao = mVehicleDao;
            if (vehicleDao == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVehicleDao");
                vehicleDao = null;
            }
            vehicleDao.update(vehicle);
            Timber.INSTANCE.d("savingVehicle: " + vehicle, new Object[0]);
        }
    }

    public final void updateNonDashboardVehicleFeature(String sku, int value) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        if (Intrinsics.areEqual(sku, "aprilia_feature_race_pack")) {
            Vehicle vehicle = associatedVehicle;
            if (vehicle != null) {
                vehicle.setCbcFlag(Boolean.valueOf(value == 1));
            }
            updateCurrentVehicle();
            EventBus.getDefault().post(new DashboardStatusEvent(null, 1, null));
        }
    }

    public final void createVehicleImageFile(String imageFilename, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(imageFilename, "imageFilename");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        File file = getVehicleImageDir;
        if (file == null) {
            Intrinsics.throwUninitializedPropertyAccessException("getVehicleImageDir");
            file = null;
        }
        XRImageUtils.INSTANCE.saveBitmapToFile(bitmap, new File(file, imageFilename), Bitmap.CompressFormat.JPEG, 90);
    }

    public final void deleteVehicle(Vehicle vehicle) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        IDashboardConnector iDashboardConnector = dashboardConnector;
        if (iDashboardConnector != null) {
            iDashboardConnector.disconnect();
        }
        PersistentPreferences.INSTANCE.setLockUnlockWidgetDismiss(false);
        PersistentPreferences.INSTANCE.setIdmodelv("");
        PersistentPreferences.INSTANCE.setPmp2SoftwareVersion("");
        PersistentPreferences.INSTANCE.setCornerByCornerLogEnabled(false);
        VehicleDao vehicleDao = mVehicleDao;
        if (vehicleDao == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVehicleDao");
            vehicleDao = null;
        }
        vehicleDao.delete(vehicle);
        File vehiclePhotoFile = getVehiclePhotoFile(vehicle);
        if (vehiclePhotoFile != null) {
            vehiclePhotoFile.delete();
        }
        updateAppStatus();
        FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).setCustomKey(CrashlyticsConstantsKt.VEHICLE_MODEL_NAME, "");
        SyncManager.INSTANCE.removeFromSync(vehicle);
    }

    public final void deleteAllActivitiesForCurrentVehicle() {
        String str = associatedVehicleSerial;
        if (str != null) {
            ActivityDao activityDao = mActivityDao;
            if (activityDao == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivityDao");
                activityDao = null;
            }
            activityDao.deleteAll(str);
        }
    }

    public final File getVehiclePhotoFile(Vehicle vehicle) {
        String imageFileName;
        if (vehicle != null && (imageFileName = vehicle.getImageFileName()) != null) {
            File file = getVehicleImageDir;
            if (file == null) {
                Intrinsics.throwUninitializedPropertyAccessException("getVehicleImageDir");
                file = null;
            }
            File file2 = new File(file, imageFileName);
            if (file2.exists()) {
                return file2;
            }
        }
        return null;
    }

    public final File getAssociatedVehiclePhotoFile() {
        return getVehiclePhotoFile(associatedVehicle);
    }

    public final void saveUserProfilePhoto(User user, Uri photoUri) {
        if (user == null || photoUri == null) {
            return;
        }
        user.setPhotoFileName(XRHashUtilsKt.md5(user.getId()) + ".jpg");
        File file = getUserImageDir;
        Context context = null;
        if (file == null) {
            Intrinsics.throwUninitializedPropertyAccessException("getUserImageDir");
            file = null;
        }
        File file2 = new File(file, user.getPhotoFileName());
        XRImageUtils xRImageUtils = XRImageUtils.INSTANCE;
        Context context2 = mContext;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
        } else {
            context = context2;
        }
        XRImageUtils.INSTANCE.saveBitmapToFile(xRImageUtils.createBitmapFromUri(context, photoUri, 1000, 1000), file2, Bitmap.CompressFormat.JPEG, 90);
    }

    public final void saveUserProfilePhoto(User user, Bitmap bitmap) {
        if (user == null || bitmap == null) {
            return;
        }
        user.setPhotoFileName(XRHashUtilsKt.md5(user.getId()) + ".jpg");
        File file = getUserImageDir;
        if (file == null) {
            Intrinsics.throwUninitializedPropertyAccessException("getUserImageDir");
            file = null;
        }
        String photoFileName = user.getPhotoFileName();
        Intrinsics.checkNotNull(photoFileName);
        XRImageUtils.INSTANCE.saveBitmapToFile(bitmap, new File(file, photoFileName), Bitmap.CompressFormat.JPEG, 100);
    }

    public final File getUserProfilePhotoFile(User user) {
        String photoFileName;
        File file = null;
        if (user == null || (photoFileName = user.getPhotoFileName()) == null) {
            return null;
        }
        File file2 = getUserImageDir;
        if (file2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("getUserImageDir");
        } else {
            file = file2;
        }
        return new File(file, photoFileName);
    }

    public static /* synthetic */ void setVehicleLastService$default(DataManager dataManager, Double d, int i, Object obj) {
        if ((i & 1) != 0) {
            d = null;
        }
        dataManager.setVehicleLastService(d);
    }

    public final void setVehicleLastService(Double lastServiceKm) {
        Double lastServiceKm2;
        Vehicle vehicle = associatedVehicle;
        if (vehicle != null) {
            if (lastServiceKm == null) {
                Double totalMileage = vehicle.getTotalMileage();
                double dDoubleValue = 0.0d;
                double dDoubleValue2 = totalMileage != null ? totalMileage.doubleValue() : 0.0d;
                Vehicle vehicle2 = associatedVehicle;
                if (vehicle2 != null && (lastServiceKm2 = vehicle2.getLastServiceKm()) != null) {
                    dDoubleValue = lastServiceKm2.doubleValue();
                }
                vehicle.setLastServiceKm(Double.valueOf(Math.max(dDoubleValue2, dDoubleValue)));
            } else {
                vehicle.setLastServiceKm(lastServiceKm);
            }
            VehicleDao vehicleDao = mVehicleDao;
            if (vehicleDao == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVehicleDao");
                vehicleDao = null;
            }
            vehicleDao.update(vehicle);
        }
    }

    public final void insertOrUpdateReminder(Reminder reminder, Vehicle vehicle) {
        Intrinsics.checkNotNullParameter(reminder, "reminder");
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Timber.INSTANCE.d("insertOrUpdateReminder: " + reminder, new Object[0]);
        Context context = null;
        if (!reminder.getDone()) {
            AppAlarmManager.Companion companion = AppAlarmManager.INSTANCE;
            Context context2 = mContext;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
            } else {
                context = context2;
            }
            String name = vehicle.getName();
            if (name == null) {
                name = "";
            }
            companion.setReminderAlarm(context, reminder, name);
        } else {
            AppAlarmManager.Companion companion2 = AppAlarmManager.INSTANCE;
            Context context3 = mContext;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
            } else {
                context = context3;
            }
            companion2.deleteReminderAlarm(context, reminder);
        }
        reminder.setUpdateTimestamp(System.currentTimeMillis());
        AppDatabase.INSTANCE.getINSTANCE().reminder().insertOrUpdate(reminder);
        SyncManager.INSTANCE.addToSync(reminder);
    }

    public final void deleteReminder(Reminder reminder) {
        Intrinsics.checkNotNullParameter(reminder, "reminder");
        Timber.INSTANCE.d("deleteReminder: " + reminder, new Object[0]);
        AppAlarmManager.Companion companion = AppAlarmManager.INSTANCE;
        Context context = mContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        companion.deleteReminderAlarm(context, reminder);
        AppDatabase.INSTANCE.getINSTANCE().reminder().delete(reminder);
        SyncManager.INSTANCE.removeFromSync(reminder);
    }

    public final void insertOrIgnoreReminder(Reminder reminder, Vehicle vehicle) {
        Intrinsics.checkNotNullParameter(reminder, "reminder");
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Timber.INSTANCE.d("insertOrIgnoreReminder: " + reminder, new Object[0]);
        if (AppDatabase.INSTANCE.getINSTANCE().reminder().insertOrIgnore(reminder) > 0) {
            Context context = null;
            if (!reminder.getDone()) {
                AppAlarmManager.Companion companion = AppAlarmManager.INSTANCE;
                Context context2 = mContext;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContext");
                } else {
                    context = context2;
                }
                String name = vehicle.getName();
                if (name == null) {
                    name = "";
                }
                companion.setReminderAlarm(context, reminder, name);
                return;
            }
            AppAlarmManager.Companion companion2 = AppAlarmManager.INSTANCE;
            Context context3 = mContext;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
            } else {
                context = context3;
            }
            companion2.deleteReminderAlarm(context, reminder);
            return;
        }
        Timber.INSTANCE.w("insertOrIgnoreReminder: ignored", new Object[0]);
    }

    public final PMP4Manager getPMP4Manager() {
        IDashboardConnector iDashboardConnector = dashboardConnector;
        if (!(iDashboardConnector instanceof PMP4DashboardConnector)) {
            return null;
        }
        Intrinsics.checkNotNull(iDashboardConnector, "null cannot be cast to non-null type com.piaggio.bike.data.vehicle.PMP4DashboardConnector");
        return ((PMP4DashboardConnector) iDashboardConnector).getPmp4Manager();
    }

    public final void insertOrUpdateService(Service service) {
        Intrinsics.checkNotNullParameter(service, "service");
        Timber.INSTANCE.d("insertOrUpdateService: " + service, new Object[0]);
        service.setUpdateTimestamp(System.currentTimeMillis());
        AppDatabase.INSTANCE.getINSTANCE().service().insertOrUpdate(service);
        SyncManager.INSTANCE.addToSync(service);
    }

    public final void updateAppStatus() {
        AppStatus appStatus2;
        AppStatus appStatus3;
        VehicleModel vehicleModel;
        User currentUser = getCurrentUser();
        Handler handler = null;
        if (currentUser == null) {
            appStatus2 = AppStatus.GUEST;
            associatedVehicle = null;
            associatedVehicleModel = null;
            associatedVehicleSerial = null;
            vehicleDataManager.setVehicleModel(null);
            Handler handler2 = mMainHandler;
            if (handler2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMainHandler");
                handler2 = null;
            }
            handler2.post(new Runnable() { // from class: com.piaggio.bike.data.DataManager$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    DataManager.updateAppStatus$lambda$0();
                }
            });
            FirebaseAnalytics firebaseAnalytics2 = firebaseAnalytics;
            if (firebaseAnalytics2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firebaseAnalytics");
                firebaseAnalytics2 = null;
            }
            Country country = getCountry();
            PiaggioAnalyticsKt.setUserStatus(firebaseAnalytics2, "guest", country != null ? country.getCode() : null, null);
        } else {
            VehicleDao vehicleDao = mVehicleDao;
            if (vehicleDao == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVehicleDao");
                vehicleDao = null;
            }
            Vehicle paired = vehicleDao.getPaired(currentUser.getId());
            associatedVehicle = paired;
            associatedVehicleModel = getVehicleModel(paired);
            Vehicle vehicle = associatedVehicle;
            associatedVehicleSerial = vehicle != null ? vehicle.getSerial() : null;
            if (dashboardConnector == null && (vehicleModel = associatedVehicleModel) != null) {
                Intrinsics.checkNotNull(vehicleModel);
                setupDashboardConnector(vehicleModel);
            }
            VehicleModel vehicleModel2 = associatedVehicleModel;
            if (vehicleModel2 != null) {
                vehicleDataManager.setVehicleModel(vehicleModel2);
                if (vehicleModel2.dataUnitsFromAppSettings()) {
                    vehicleDataManager.setForceMetricUnit(Boolean.valueOf(PersistentPreferences.INSTANCE.isMetricUnitAppSetting()));
                    vehicleDataManager.setForceCelsiusUnit(Boolean.valueOf(PersistentPreferences.INSTANCE.isCelsiusUnitAppSetting()));
                }
            }
            if (associatedVehicle != null) {
                if (vehicleDataManager.getIsConnected()) {
                    appStatus3 = AppStatus.VEHICLE_CONNECTED;
                    FirebaseAnalytics firebaseAnalytics3 = firebaseAnalytics;
                    if (firebaseAnalytics3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("firebaseAnalytics");
                        firebaseAnalytics3 = null;
                    }
                    Country country2 = getCountry();
                    PiaggioAnalyticsKt.setUserStatus(firebaseAnalytics3, "connected", country2 != null ? country2.getCode() : null, currentUser.getId());
                } else {
                    appStatus3 = AppStatus.VEHICLE_ASSOCIATED;
                    FirebaseAnalytics firebaseAnalytics4 = firebaseAnalytics;
                    if (firebaseAnalytics4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("firebaseAnalytics");
                        firebaseAnalytics4 = null;
                    }
                    Country country3 = getCountry();
                    PiaggioAnalyticsKt.setUserStatus(firebaseAnalytics4, "paired", country3 != null ? country3.getCode() : null, currentUser.getId());
                }
                if (liveDataVehicle == null) {
                    VehicleDao vehicleDao2 = mVehicleDao;
                    if (vehicleDao2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mVehicleDao");
                        vehicleDao2 = null;
                    }
                    liveDataVehicle = vehicleDao2.getPairedLive(currentUser.getId());
                    Handler handler3 = mMainHandler;
                    if (handler3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMainHandler");
                    } else {
                        handler = handler3;
                    }
                    handler.post(new Runnable() { // from class: com.piaggio.bike.data.DataManager$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            DataManager.updateAppStatus$lambda$2();
                        }
                    });
                }
                appStatus2 = appStatus3;
            } else {
                AppStatus appStatus4 = AppStatus.AUTHENTICATED;
                associatedVehicle = null;
                FirebaseAnalytics firebaseAnalytics5 = firebaseAnalytics;
                if (firebaseAnalytics5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("firebaseAnalytics");
                    firebaseAnalytics5 = null;
                }
                Country country4 = getCountry();
                PiaggioAnalyticsKt.setUserStatus(firebaseAnalytics5, "logged", country4 != null ? country4.getCode() : null, currentUser.getId());
                associatedVehicleModel = null;
                associatedVehicleSerial = null;
                vehicleDataManager.setVehicleModel(null);
                appStatus2 = appStatus4;
            }
        }
        setAppStatus(appStatus2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAppStatus$lambda$0() {
        LiveData<Vehicle> liveData = liveDataVehicle;
        if (liveData != null) {
            liveData.removeObserver(pairedVehicleObserver);
        }
        liveDataVehicle = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAppStatus$lambda$2() {
        LiveData<Vehicle> liveData = liveDataVehicle;
        if (liveData != null) {
            liveData.observeForever(pairedVehicleObserver);
        }
    }

    public final void setupDashboardConnector(VehicleModel vehicleModel) {
        PMP2DashboardConnector pMP2DashboardConnector;
        Intrinsics.checkNotNullParameter(vehicleModel, "vehicleModel");
        int i = WhenMappings.$EnumSwitchMapping$0[vehicleModel.getDashboardModel().ordinal()];
        if (i == 1) {
            PMP2DashboardConnector pMP2DashboardConnector2 = new PMP2DashboardConnector();
            pMP2DashboardConnector2.setListener$app_motoguzziRelease(INSTANCE);
            pMP2DashboardConnector = pMP2DashboardConnector2;
        } else if (i == 2) {
            PMP3DashboardConnector pMP3DashboardConnector = new PMP3DashboardConnector(vehicleModel.getModelId());
            pMP3DashboardConnector.setListener$app_motoguzziRelease(INSTANCE);
            pMP2DashboardConnector = pMP3DashboardConnector;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            Context context = mContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            }
            PMP4DashboardConnector pMP4DashboardConnector = new PMP4DashboardConnector(context);
            pMP4DashboardConnector.setListener$app_motoguzziRelease(INSTANCE);
            pMP2DashboardConnector = pMP4DashboardConnector;
        }
        dashboardConnector = pMP2DashboardConnector;
    }

    public final void startDiscovery(int dbcRawResourceId, String dbcFileName) {
        Intrinsics.checkNotNullParameter(dbcFileName, "dbcFileName");
        IDashboardConnector iDashboardConnector = dashboardConnector;
        if (iDashboardConnector != null) {
            iDashboardConnector.startDiscovery(dbcRawResourceId, dbcFileName);
        }
    }

    public final void stopDiscovery() {
        IDashboardConnector iDashboardConnector = dashboardConnector;
        if (iDashboardConnector != null) {
            iDashboardConnector.stopDiscovery();
        }
    }

    public final void setBluetoothDeviceAddress(String bluetoothAddress) {
        Intrinsics.checkNotNullParameter(bluetoothAddress, "bluetoothAddress");
        IDashboardConnector iDashboardConnector = dashboardConnector;
        if (iDashboardConnector != null) {
            iDashboardConnector.setBluetoothDeviceAddress(bluetoothAddress);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pairedVehicleObserver$lambda$0(Vehicle vehicle) {
        Timber.INSTANCE.d("pairedVehicleObserver fired! " + vehicle, new Object[0]);
        associatedVehicle = vehicle;
    }

    public final boolean askForIgnoreBatteryOptimizations() {
        Context context = mContext;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        Object systemService = context.getSystemService("power");
        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        Context context3 = mContext;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
        } else {
            context2 = context3;
        }
        String packageName = context2.getPackageName();
        if (ignoreBatteryOptimizationsAsked || getAppStatus() != AppStatus.VEHICLE_ASSOCIATED) {
            return false;
        }
        if (powerManager != null && powerManager.isIgnoringBatteryOptimizations(packageName)) {
            return false;
        }
        ignoreBatteryOptimizationsAsked = true;
        return true;
    }

    public final void startConnectionService(final Function2<? super StartConnectionServiceResult, ? super ResolvableApiException, Unit> callback) {
        Timber.INSTANCE.d("startConnectionService", new Object[0]);
        Context context = mContext;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        Object systemService = context.getSystemService("bluetooth");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
        if (!((BluetoothManager) systemService).getAdapter().isEnabled()) {
            Timber.INSTANCE.d("Bluetooth is disabled", new Object[0]);
            if (callback != null) {
                callback.invoke(StartConnectionServiceResult.BLUETOOTH_OFF, null);
                return;
            }
            return;
        }
        final VehicleModel vehicleModel = associatedVehicleModel;
        Timber.INSTANCE.d("Bluetooth is enabled", new Object[0]);
        if (vehicleModel == null) {
            Timber.INSTANCE.d("Associated vehicle model is null", new Object[0]);
            return;
        }
        if (vehicleModel.getDashboardModel() == IVehicleModel.DashboardModel.PMP2 || vehicleModel.getDashboardModel() == IVehicleModel.DashboardModel.PMP4) {
            Timber.INSTANCE.d("Start connect PMP2 or PMP4 vehicle", new Object[0]);
            internalStartConnectionService(vehicleModel);
            if (callback != null) {
                callback.invoke(StartConnectionServiceResult.DONE, null);
                return;
            }
            return;
        }
        Context context3 = mContext;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
        } else {
            context2 = context3;
        }
        LocationUtilsKt.checkLocationSettings(context2, new Function2() { // from class: com.piaggio.bike.data.DataManager$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DataManager.startConnectionService$lambda$0(vehicleModel, callback, ((Boolean) obj).booleanValue(), (ResolvableApiException) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startConnectionService$lambda$0(VehicleModel vehicleModel, Function2 function2, boolean z, ResolvableApiException resolvableApiException) {
        if (z) {
            Timber.INSTANCE.d("Start connect PMP3 vehicle ", new Object[0]);
            INSTANCE.internalStartConnectionService(vehicleModel);
            if (function2 != null) {
                function2.invoke(StartConnectionServiceResult.DONE, null);
            }
        } else {
            Timber.INSTANCE.d("GPS is disabled", new Object[0]);
            if (function2 != null) {
                function2.invoke(StartConnectionServiceResult.GPS_OFF, resolvableApiException);
            }
        }
        return Unit.INSTANCE;
    }

    private final void internalStartConnectionService(VehicleModel vehicleModel) {
        String dbcFileName = vehicleModel.getDbcFileName();
        XRResourcesUtils xRResourcesUtils = XRResourcesUtils.INSTANCE;
        Context context = mContext;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        int rawResourceIdFromName = xRResourcesUtils.getRawResourceIdFromName(context, dbcFileName);
        Timber.INSTANCE.d("loading DBC with name: " + dbcFileName, new Object[0]);
        String str = associatedVehicleSerial;
        if (str != null) {
            Context context3 = mContext;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
            } else {
                context2 = context3;
            }
            context2.startService(getConnectionServiceIntent(rawResourceIdFromName, dbcFileName, str));
            return;
        }
        Timber.INSTANCE.e("invalid vehicle serial", new Object[0]);
    }

    public final void forceDisconnect() {
        Timber.INSTANCE.d("force disconnect", new Object[0]);
        IDashboardConnector iDashboardConnector = dashboardConnector;
        if (iDashboardConnector != null) {
            iDashboardConnector.disconnect();
        }
    }

    public final void onServiceDestroyed(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Timber.INSTANCE.d("[DM] Vehicle Service destroyed", new Object[0]);
        reconnectAfterBluetoothOff = false;
        IDashboardConnector iDashboardConnector = dashboardConnector;
        if (iDashboardConnector != null) {
            iDashboardConnector.disconnect();
        }
        BaseVehicleDataManager baseVehicleDataManager = vehicleDataManager;
        if (baseVehicleDataManager != null) {
            baseVehicleDataManager.onDestroy();
        }
        dashboardConnector = null;
        unregisterReceiver(context);
    }

    public final void setupConnectionLooper(Looper looper) {
        Intrinsics.checkNotNullParameter(looper, "looper");
        IDashboardConnector iDashboardConnector = dashboardConnector;
        if (iDashboardConnector != null) {
            iDashboardConnector.setConnectionLooper(looper);
        }
    }

    public final void registerReceiver(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Timber.INSTANCE.i("[DM] Registering Bluetooth State Receiver", new Object[0]);
            context.registerReceiver(mBluetoothStateReceiver, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
            Timber.INSTANCE.i("[DM] Registering Bluetooth Connection Receiver", new Object[0]);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
            intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
            context.registerReceiver(bluetoothConnectionReceiver, intentFilter);
        } catch (Exception e) {
            Timber.INSTANCE.e(e, "[DM] Registering Bluetooth State Receiver error! " + e.getLocalizedMessage(), new Object[0]);
        }
    }

    public final void unregisterReceiver(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Timber.INSTANCE.i("[DM] Unregistering Bluetooth State Receiver", new Object[0]);
            LocalBroadcastManager.getInstance(context).unregisterReceiver(mBluetoothStateReceiver);
            Timber.INSTANCE.i("[DM] Unregistering Bluetooth Connection Receiver", new Object[0]);
            LocalBroadcastManager.getInstance(context).unregisterReceiver(bluetoothConnectionReceiver);
        } catch (IllegalArgumentException e) {
            Timber.INSTANCE.e(e, "[DM] Unregistering Bluetooth State Receiver error! " + e.getLocalizedMessage(), new Object[0]);
        }
    }

    private final Intent getConnectionServiceIntent(int dbcResourceId, String dbcFilename, String vehicleSerial) {
        Context context = mContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        Intent intentPutExtra = new Intent(context, (Class<?>) VehicleService.class).putExtra(VehicleService.EXTRA_DBC_RESOURCE_ID, dbcResourceId).putExtra(VehicleService.EXTRA_DBC_FILENAME, dbcFilename).putExtra(VehicleService.EXTRA_VEHICLE_SERIAL, vehicleSerial);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        return intentPutExtra;
    }

    public final Locale getCurrentLocale() {
        Context context = mContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        Intrinsics.checkNotNull(locale);
        return locale;
    }

    public final List<VehicleModel> getVehicleModelList() {
        Object value = vehicleModelList.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (List) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List vehicleModelList_delegate$lambda$0() {
        Context context = mContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(R.raw.vehicle_models);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
        Reader inputStreamReader = new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            return (List) mMapper.fromJson(text, new TypeToken<List<? extends VehicleModel>>() { // from class: com.piaggio.bike.data.DataManager$vehicleModelList_delegate$lambda$0$$inlined$fromJson$1
            }.getType());
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }

    public final List<HomeWidget> getHomeWidgetList() {
        Object value = homeWidgetList.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (List) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List homeWidgetList_delegate$lambda$0() {
        Context context = mContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(R.raw.home_widgets);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
        Reader inputStreamReader = new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            return (List) mMapper.fromJson(text, new TypeToken<List<? extends HomeWidget>>() { // from class: com.piaggio.bike.data.DataManager$homeWidgetList_delegate$lambda$0$$inlined$fromJson$1
            }.getType());
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }

    public final LinkedList<HomeWidgetLink> getHomeWidgetLinkList() {
        Object value = homeWidgetLinkList.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinkedList) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinkedList homeWidgetLinkList_delegate$lambda$0() {
        Context context = mContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(R.raw.home_widget_link);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
        Reader inputStreamReader = new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            LinkedList linkedList = (LinkedList) mMapper.fromJson(text, new TypeToken<LinkedList<HomeWidgetLink>>() { // from class: com.piaggio.bike.data.DataManager$homeWidgetLinkList_delegate$lambda$0$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNull(linkedList);
            final Function2 function2 = new Function2() { // from class: com.piaggio.bike.data.DataManager$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Integer.valueOf(DataManager.homeWidgetLinkList_delegate$lambda$0$1((HomeWidgetLink) obj, (HomeWidgetLink) obj2));
                }
            };
            CollectionsKt.sortWith(linkedList, new Comparator() { // from class: com.piaggio.bike.data.DataManager$$ExternalSyntheticLambda1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DataManager.homeWidgetLinkList_delegate$lambda$0$2(function2, obj, obj2);
                }
            });
            return linkedList;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int homeWidgetLinkList_delegate$lambda$0$2(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int homeWidgetLinkList_delegate$lambda$0$1(HomeWidgetLink homeWidgetLink, HomeWidgetLink homeWidgetLink2) {
        return homeWidgetLink2.getPriority() - homeWidgetLink.getPriority();
    }

    public final Map<String, HomeWidgetLink> getHomeWidgetLinkMap() {
        return (Map) homeWidgetLinkMap.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HashMap homeWidgetLinkMap_delegate$lambda$0() {
        Context context = mContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(R.raw.home_widget_link);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
        Reader inputStreamReader = new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            List<HomeWidgetLink> list = (List) mMapper.fromJson(text, new TypeToken<List<? extends HomeWidgetLink>>() { // from class: com.piaggio.bike.data.DataManager$homeWidgetLinkMap_delegate$lambda$0$$inlined$fromJson$1
            }.getType());
            String countryCode = PersistentPreferences.INSTANCE.getCountryCode();
            HashMap map = new HashMap();
            for (HomeWidgetLink homeWidgetLink : list) {
                if (Intrinsics.areEqual(homeWidgetLink.getCountry(), countryCode)) {
                    map.put(String.valueOf(homeWidgetLink.getId()), homeWidgetLink);
                }
            }
            return map;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }

    public final List<HomeMenuItem> getHomeMenuItemList() {
        Context context = mContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(R.raw.home_menu);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
        Reader inputStreamReader = new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            ArrayList arrayList = (List) mMapper.fromJson(text, new TypeToken<List<? extends HomeMenuItem>>() { // from class: com.piaggio.bike.data.DataManager$getHomeMenuItemList$$inlined$fromJson$1
            }.getType());
            if (!hasFeaturesAvailableToPurchase()) {
                Intrinsics.checkNotNull(arrayList);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (!Intrinsics.areEqual(((HomeMenuItem) obj).getSectionName(), "vehicle_features")) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = arrayList2;
            }
            Intrinsics.checkNotNull(arrayList);
            return arrayList;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }

    public final List<Country> getSplashCountryList() {
        Context context = mContext;
        Object obj = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(R.raw.countries);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
        Reader inputStreamReader = new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            Object objFromJson = mMapper.fromJson(text, new TypeToken<List<? extends Country>>() { // from class: com.piaggio.bike.data.DataManager$getSplashCountryList$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            Iterable<Country> iterable = (Iterable) objFromJson;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            for (Country country : iterable) {
                String code = Intrinsics.areEqual(country.getCode(), "00") ? "other" : country.getCode();
                XRResourcesUtils xRResourcesUtils = XRResourcesUtils.INSTANCE;
                Context context2 = mContext;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContext");
                    context2 = null;
                }
                String stringResourceByName = xRResourcesUtils.getStringResourceByName(context2, code, "");
                if (StringsKt.isBlank(stringResourceByName)) {
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                    String upperCase = code.toUpperCase(locale);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    stringResourceByName = new Locale("", upperCase).getDisplayCountry();
                }
                Intrinsics.checkNotNullExpressionValue(stringResourceByName, "ifBlank(...)");
                arrayList.add(Country.copy$default(country, 0, null, stringResourceByName, null, null, null, null, 123, null));
            }
            List mutableList = CollectionsKt.toMutableList((Collection) CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.piaggio.bike.data.DataManager$getSplashCountryList$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((Country) t).getName(), ((Country) t2).getName());
                }
            }));
            List list = mutableList;
            for (Object obj2 : list) {
                if (Intrinsics.areEqual(((Country) obj2).getCode(), "00")) {
                    obj = obj2;
                    break;
                }
            }
            Country country2 = (Country) obj;
            TypeIntrinsics.asMutableCollection(mutableList).remove(country2);
            if (country2 != null) {
                mutableList.add(country2);
            }
            return CollectionsKt.toList(list);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }

    public final VehicleModel getVehicleModel(Vehicle vehicle) {
        Object obj;
        Object next;
        Iterator<T> it2 = getVehicleModelList().iterator();
        do {
            obj = null;
            if (it2.hasNext()) {
                next = it2.next();
            }
            return (VehicleModel) obj;
        } while (!Intrinsics.areEqual(((VehicleModel) next).getModelId(), vehicle != null ? vehicle.getModelId() : null));
        obj = next;
        return (VehicleModel) obj;
    }

    public final Contacts getContacts() {
        String code;
        Context context = mContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(R.raw.contacts);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
        Reader inputStreamReader = new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            JsonArray jsonArray = (JsonArray) mMapper.fromJson(text, JsonArray.class);
            Country country = getCountry();
            if (country == null || (code = country.getCode()) == null) {
                code = "gb";
            }
            Iterator<JsonElement> it2 = jsonArray.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                JsonElement next = it2.next();
                String asString = next.getAsJsonObject().get(UserDataStore.COUNTRY).getAsString();
                if (asString != null && asString.equals(code)) {
                    Object objFromJson = mMapper.fromJson(next, (Class<Object>) Contacts.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    return (Contacts) objFromJson;
                }
            }
            return new Contacts("", null, null, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }

    public final List<TutorialItem> getTutorialItemList() {
        Context context = mContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(R.raw.tutorial);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
        Reader inputStreamReader = new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            Object objFromJson = mMapper.fromJson(text, new TypeToken<List<? extends TutorialItem>>() { // from class: com.piaggio.bike.data.DataManager$getTutorialItemList$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (List) objFromJson;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }

    public final List<TutorialItem> getNavigationTutorialItemList() {
        Context context = mContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(R.raw.smart_range_tutorial);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
        Reader inputStreamReader = new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            Object objFromJson = mMapper.fromJson(text, new TypeToken<List<? extends TutorialItem>>() { // from class: com.piaggio.bike.data.DataManager$getNavigationTutorialItemList$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (List) objFromJson;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }

    public final List<TutorialItem> getTutorialVehicleItemList() {
        Context context = mContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(R.raw.vehicle_tutorial);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
        Reader inputStreamReader = new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            Object objFromJson = mMapper.fromJson(text, new TypeToken<List<? extends TutorialItem>>() { // from class: com.piaggio.bike.data.DataManager$getTutorialVehicleItemList$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (List) objFromJson;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }

    public final List<TutorialItem> getSosTutorialItemList() {
        Context context = mContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(R.raw.sos_tutorial);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
        Reader inputStreamReader = new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            Object objFromJson = mMapper.fromJson(text, new TypeToken<List<? extends TutorialItem>>() { // from class: com.piaggio.bike.data.DataManager$getSosTutorialItemList$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (List) objFromJson;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }

    private final Map<String, Language> getLanguageMap() {
        return (Map) languageMap.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HashMap languageMap_delegate$lambda$0() {
        Context context = mContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(R.raw.language);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
        Reader inputStreamReader = new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            JsonArray jsonArray = (JsonArray) mMapper.fromJson(text, JsonArray.class);
            HashMap map = new HashMap();
            Iterator<JsonElement> it2 = jsonArray.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Language language = (Language) mMapper.fromJson(it2.next(), Language.class);
                map.put(language.getLanguageCode(), language);
            }
            return map;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }

    public final Language getLanguage(String languageCode) {
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        return getLanguageMap().get(languageCode);
    }

    public final void setCountry(Country country) {
        Intrinsics.checkNotNullParameter(country, "country");
        PersistentPreferences.INSTANCE.setCountryCode(country.getCode());
    }

    public final Country getCountry() {
        String countryCode = PersistentPreferences.INSTANCE.getCountryCode();
        for (Country country : getSplashCountryList()) {
            if (Intrinsics.areEqual(country.getCode(), countryCode)) {
                return country;
            }
        }
        return null;
    }

    public final List<Country> getCountryListFromDevice() {
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"IC", "CQ", "EA", "DG"});
        String[] iSOCountries = Locale.getISOCountries();
        Intrinsics.checkNotNullExpressionValue(iSOCountries, "getISOCountries(...)");
        ArrayList<String> arrayList = new ArrayList();
        for (String str : iSOCountries) {
            String str2 = str;
            Iterator it2 = listListOf.iterator();
            do {
                if (!it2.hasNext()) {
                    arrayList.add(str);
                    break;
                }
            } while (!str2.equals((String) it2.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str3 : arrayList) {
            if (StringsKt.equals(str3, "SH", true)) {
                Intrinsics.checkNotNull(str3);
                arrayList2.add(new Country(0, str3, "Saint Helena", null, null, null, null));
                arrayList2.add(new Country(0, str3, "Ascension Island", null, null, null, null));
                arrayList2.add(new Country(0, str3, "Tristan da Cunha", null, null, null, null));
            } else {
                Intrinsics.checkNotNull(str3);
                XRLocaleUtils xRLocaleUtils = XRLocaleUtils.INSTANCE;
                Context context = mContext;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContext");
                    context = null;
                }
                arrayList2.add(new Country(0, str3, xRLocaleUtils.getCountryNameFromCountryCode(context, str3), null, null, null, null));
            }
        }
        Timber.INSTANCE.d("Found " + arrayList2.size() + " countries", new Object[0]);
        CollectionsKt.sortWith(arrayList2, new Comparator() { // from class: com.piaggio.bike.data.DataManager$getCountryListFromDevice$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((Country) t).getName(), ((Country) t2).getName());
            }
        });
        return arrayList2;
    }

    private final String getPopupInfoPacketLine1Message() {
        return (String) popupInfoPacketLine1Message.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String popupInfoPacketLine1Message_delegate$lambda$0() {
        Context context = mContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        String string = context.getString(R.string.navigator_dashboard_prepare_maneuver_message_line_1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    private final String getPopupInfoPacketLine2Message() {
        return (String) popupInfoPacketLine2Message.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String popupInfoPacketLine2Message_delegate$lambda$0() {
        Context context = mContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        String string = context.getString(R.string.navigator_dashboard_prepare_maneuver_message_line_2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    private final void sendNavigationData(NavigationData navigationData) {
        Timber.INSTANCE.d("sendNavigationData", new Object[0]);
        String[] strArr = NAVIGATION_DISTANCE_SWAP_MODELS;
        VehicleModel vehicleModel = associatedVehicleModel;
        NavigationData navigationDataCopyWithSwappedDistances = (!ArraysKt.contains(strArr, vehicleModel != null ? vehicleModel.getModelId() : null) || navigationData == null) ? navigationData : navigationData.copyWithSwappedDistances();
        BaseVehicleData vehicleData = vehicleDataManager.getVehicleData();
        if (vehicleData != null) {
            vehicleData.sendNavigatorDataToDashboard(navigationDataCopyWithSwappedDistances, mUpdateNavigationDataCounter <= 4, getPopupInfoPacketLine1Message(), getPopupInfoPacketLine2Message());
        }
        if (navigationData != null) {
            mUpdateNavigationDataCounter++;
        }
    }

    private final void sendRequest(BaseVehicleData.RequestType type) {
        BaseVehicleData vehicleData = vehicleDataManager.getVehicleData();
        if (vehicleData != null) {
            INSTANCE.setCanSendNaviData(false);
            Timber.INSTANCE.d("[DEBUG FU] Data Manager", new Object[0]);
            BaseVehicleData.sendRequestMessage$default(vehicleData, type, null, null, 6, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object requestFeatureUnlockWith(int i, Continuation<? super Boolean> continuation) {
        C03681 c03681;
        BaseVehicleData baseVehicleData;
        if (continuation instanceof C03681) {
            c03681 = (C03681) continuation;
            if ((c03681.label & Integer.MIN_VALUE) != 0) {
                c03681.label -= Integer.MIN_VALUE;
            } else {
                c03681 = new C03681(continuation);
            }
        } else {
            c03681 = new C03681(continuation);
        }
        Object obj = c03681.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03681.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c03681.I$0 = i;
            c03681.label = 1;
            if (DelayKt.delay(2000L, c03681) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            i = c03681.I$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = c03681.I$1;
            i = c03681.I$0;
            baseVehicleData = (BaseVehicleData) c03681.L$0;
            ResultKt.throwOnFailure(obj);
        }
        baseVehicleData.startRequestTimeoutTimer();
        baseVehicleData.requestSeed(i);
        return Boxing.boxBoolean(true);
        BaseVehicleData vehicleData = vehicleDataManager.getVehicleData();
        if (vehicleData != null) {
            INSTANCE.setCanSendNaviData(false);
            c03681.L$0 = vehicleData;
            c03681.I$0 = i;
            c03681.I$1 = 0;
            c03681.label = 2;
            if (DelayKt.delay(500L, c03681) != coroutine_suspended) {
                baseVehicleData = vehicleData;
                baseVehicleData.startRequestTimeoutTimer();
                baseVehicleData.requestSeed(i);
                return Boxing.boxBoolean(true);
            }
            return coroutine_suspended;
        }
        return Boxing.boxBoolean(false);
    }

    /* JADX INFO: renamed from: callEmergencyContact-CmtIpJM, reason: not valid java name */
    public final kotlin.Result<Unit> m954callEmergencyContactCmtIpJM(String phoneNumber) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        BaseVehicleData vehicleData = vehicleDataManager.getVehicleData();
        if (vehicleData == null) {
            return null;
        }
        byte[] bytes = phoneNumber.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return kotlin.Result.m1372boximpl(vehicleData.m1000triggerPhoneCallIoAF18A(bytes));
    }

    @Override // it.dtales.aprilia.navigator.navigation.TurnByTurnManager.NavigationDelegate
    public void onNavigationStarted(boolean isResume) {
        Timber.INSTANCE.d("[DEBUG]: on navigation start", new Object[0]);
        mUpdateNavigationDataCounter = 0;
        BaseVehicleData vehicleData = vehicleDataManager.getVehicleData();
        if (vehicleData != null) {
            vehicleData.onNavigationStart();
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.piaggio.bike.data.DataManager$onNavigationStopped$1$1] */
    @Override // it.dtales.aprilia.navigator.navigation.TurnByTurnManager.NavigationDelegate
    public void onNavigationStopped(boolean isFinished) {
        final BaseVehicleData vehicleData;
        Timber.INSTANCE.d("[DEBUG]: on navigation ended", new Object[0]);
        BaseVehicleData vehicleData2 = vehicleDataManager.getVehicleData();
        if (vehicleData2 != null) {
            vehicleData2.onNavigationStop();
        }
        if (isFinished || (vehicleData = vehicleDataManager.getVehicleData()) == null) {
            return;
        }
        new CountDownTimer() { // from class: com.piaggio.bike.data.DataManager$onNavigationStopped$1$1
            @Override // android.os.CountDownTimer
            public void onFinish() {
            }

            {
                super(1700L, 400L);
            }

            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
                vehicleData.sendStopNavigationInfo();
            }
        }.start();
    }

    @Override // it.dtales.aprilia.navigator.routing.SmartRangeManager.Listener
    public void onSmartRangeDataFiltering(boolean running, double value) {
        BaseVehicleData vehicleData = vehicleDataManager.getVehicleData();
        if (vehicleData != null) {
            vehicleData.onSmartRangeDataFiltering(running, value);
        }
    }

    /* JADX INFO: compiled from: DataManager.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/data/DataManager$CbcUIState;", "", "isCornerFeatureEnabled", "", "isLapTimerEnabled", "<init>", "(ZZ)V", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CbcUIState {
        private final boolean isCornerFeatureEnabled;
        private final boolean isLapTimerEnabled;

        public static /* synthetic */ CbcUIState copy$default(CbcUIState cbcUIState, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = cbcUIState.isCornerFeatureEnabled;
            }
            if ((i & 2) != 0) {
                z2 = cbcUIState.isLapTimerEnabled;
            }
            return cbcUIState.copy(z, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsCornerFeatureEnabled() {
            return this.isCornerFeatureEnabled;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsLapTimerEnabled() {
            return this.isLapTimerEnabled;
        }

        public final CbcUIState copy(boolean isCornerFeatureEnabled, boolean isLapTimerEnabled) {
            return new CbcUIState(isCornerFeatureEnabled, isLapTimerEnabled);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CbcUIState)) {
                return false;
            }
            CbcUIState cbcUIState = (CbcUIState) other;
            return this.isCornerFeatureEnabled == cbcUIState.isCornerFeatureEnabled && this.isLapTimerEnabled == cbcUIState.isLapTimerEnabled;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.isCornerFeatureEnabled) * 31) + Boolean.hashCode(this.isLapTimerEnabled);
        }

        public String toString() {
            return "CbcUIState(isCornerFeatureEnabled=" + this.isCornerFeatureEnabled + ", isLapTimerEnabled=" + this.isLapTimerEnabled + Constants.CLOSER;
        }

        public CbcUIState(boolean z, boolean z2) {
            this.isCornerFeatureEnabled = z;
            this.isLapTimerEnabled = z2;
        }

        public final boolean isCornerFeatureEnabled() {
            return this.isCornerFeatureEnabled;
        }

        public final boolean isLapTimerEnabled() {
            return this.isLapTimerEnabled;
        }
    }

    /* JADX INFO: compiled from: DataManager.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/data/DataManager$CbcSettingsState;", "", "isCbcEngine", "", "isCbcSuspension", "<init>", "(ZZ)V", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CbcSettingsState {
        private final boolean isCbcEngine;
        private final boolean isCbcSuspension;

        public static /* synthetic */ CbcSettingsState copy$default(CbcSettingsState cbcSettingsState, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = cbcSettingsState.isCbcEngine;
            }
            if ((i & 2) != 0) {
                z2 = cbcSettingsState.isCbcSuspension;
            }
            return cbcSettingsState.copy(z, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsCbcEngine() {
            return this.isCbcEngine;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsCbcSuspension() {
            return this.isCbcSuspension;
        }

        public final CbcSettingsState copy(boolean isCbcEngine, boolean isCbcSuspension) {
            return new CbcSettingsState(isCbcEngine, isCbcSuspension);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CbcSettingsState)) {
                return false;
            }
            CbcSettingsState cbcSettingsState = (CbcSettingsState) other;
            return this.isCbcEngine == cbcSettingsState.isCbcEngine && this.isCbcSuspension == cbcSettingsState.isCbcSuspension;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.isCbcEngine) * 31) + Boolean.hashCode(this.isCbcSuspension);
        }

        public String toString() {
            return "CbcSettingsState(isCbcEngine=" + this.isCbcEngine + ", isCbcSuspension=" + this.isCbcSuspension + Constants.CLOSER;
        }

        public CbcSettingsState(boolean z, boolean z2) {
            this.isCbcEngine = z;
            this.isCbcSuspension = z2;
        }

        public final boolean isCbcEngine() {
            return this.isCbcEngine;
        }

        public final boolean isCbcSuspension() {
            return this.isCbcSuspension;
        }
    }

    public final CbcUIState checkCornerByCornerUIState() {
        boolean z;
        Vehicle vehicle = associatedVehicle;
        boolean z2 = false;
        if (vehicle != null) {
            Integer idModelV = vehicle.getIdModelV();
            int iIntValue = idModelV != null ? idModelV.intValue() : 0;
            Integer dbs = vehicle.getDbs();
            int iIntValue2 = dbs != null ? dbs.intValue() : 0;
            Integer veicfg2 = vehicle.getVeicfg2();
            int iIntValue3 = veicfg2 != null ? veicfg2.intValue() : 0;
            Integer gpsPresent = vehicle.getGpsPresent();
            int iIntValue4 = gpsPresent != null ? gpsPresent.intValue() : 0;
            Boolean cbcFlag = vehicle.getCbcFlag();
            boolean zBooleanValue = cbcFlag != null ? cbcFlag.booleanValue() : false;
            boolean z3 = (iIntValue2 & 8) != 0;
            boolean z4 = (iIntValue3 & 16) != 0;
            boolean z5 = iIntValue4 == 1;
            boolean z6 = ((zBooleanValue || z3) && z5) || (iIntValue == 62 && z4);
            if (!zBooleanValue && !z3 && z5) {
                z2 = true;
            }
            z = z2;
            z2 = z6;
        } else {
            z = false;
        }
        return new CbcUIState(z2, z);
    }

    public final CbcSettingsState checkCbcSetting() {
        boolean z;
        Vehicle vehicle = associatedVehicle;
        boolean z2 = false;
        if (vehicle != null) {
            Integer idModelV = vehicle.getIdModelV();
            int iIntValue = idModelV != null ? idModelV.intValue() : 0;
            Integer dbs = vehicle.getDbs();
            int iIntValue2 = dbs != null ? dbs.intValue() : 0;
            Integer veicfg2 = vehicle.getVeicfg2();
            int iIntValue3 = veicfg2 != null ? veicfg2.intValue() : 0;
            Boolean cbcFlag = vehicle.getCbcFlag();
            boolean zBooleanValue = cbcFlag != null ? cbcFlag.booleanValue() : false;
            z = true;
            boolean z3 = (iIntValue2 & 8) != 0;
            boolean z4 = (iIntValue3 & 16) != 0;
            boolean z5 = !zBooleanValue && z3;
            if (zBooleanValue && !z3) {
                z5 = false;
                z2 = true;
            }
            if ((zBooleanValue && z3) || (iIntValue == 62 && z4)) {
                z2 = true;
            } else {
                z = z5;
            }
        } else {
            z = false;
        }
        return new CbcSettingsState(z2, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00a0, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6 != null ? r6.getModelId() : null, "rsv4_x_works_adc") != false) goto L62;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean hasAllFeaturesUnlocked() {
        Vehicle vehicle = associatedVehicle;
        if (vehicle != null) {
            Integer dbs = vehicle.getDbs();
            boolean z = false;
            int iIntValue = dbs != null ? dbs.intValue() : 0;
            Integer idModelV = vehicle.getIdModelV();
            int iIntValue2 = idModelV != null ? idModelV.intValue() : 0;
            Integer veicfg2 = vehicle.getVeicfg2();
            int iIntValue3 = veicfg2 != null ? veicfg2.intValue() : 0;
            Integer gpsPresent = vehicle.getGpsPresent();
            boolean z2 = gpsPresent != null && gpsPresent.intValue() == 1;
            Integer dbs2 = vehicle.getDbs();
            int iIntValue4 = dbs2 != null ? dbs2.intValue() : 0;
            Boolean cbcFlag = vehicle.getCbcFlag();
            boolean zBooleanValue = cbcFlag != null ? cbcFlag.booleanValue() : false;
            if (iIntValue2 == 62 || iIntValue2 == 63) {
                boolean z3 = (iIntValue3 & 16) != 0;
                if (iIntValue2 == 62) {
                    if (!z3) {
                        VehicleModel vehicleModel = associatedVehicleModel;
                        if (!Intrinsics.areEqual(vehicleModel != null ? vehicleModel.getModelId() : null, "rsv4_x_works")) {
                            VehicleModel vehicleModel2 = associatedVehicleModel;
                        }
                    }
                    return true;
                }
                if (iIntValue2 == 63 && z3 && z2) {
                    return hasAllFeaturesUnlocked$lambda$0$isBitSet(iIntValue, 3) && zBooleanValue;
                }
                if ((iIntValue2 == 63 || iIntValue2 == 62) && !z2 && !z3) {
                    return (hasAllFeaturesUnlocked$lambda$0$isBitSet(iIntValue, 1) && hasAllFeaturesUnlocked$lambda$0$isBitSet(iIntValue, 2)) && hasAllFeaturesUnlocked$lambda$0$isBitSet(iIntValue, 0);
                }
                if ((iIntValue2 == 63 || iIntValue2 == 62) && z2 && !z3) {
                    boolean z4 = hasAllFeaturesUnlocked$lambda$0$isBitSet(iIntValue, 1) && hasAllFeaturesUnlocked$lambda$0$isBitSet(iIntValue, 2);
                    boolean zHasAllFeaturesUnlocked$lambda$0$isBitSet = hasAllFeaturesUnlocked$lambda$0$isBitSet(iIntValue, 0);
                    if (z4 && zHasAllFeaturesUnlocked$lambda$0$isBitSet && zBooleanValue) {
                        return true;
                    }
                }
                return false;
            }
            VehicleModel vehicleModel3 = associatedVehicleModel;
            if (vehicleModel3 != null) {
                int featureBitmask = vehicleModel3.getFeatureBitmask();
                if ((iIntValue4 & featureBitmask) != featureBitmask) {
                    Vehicle vehicle2 = associatedVehicle;
                    if ((vehicle2 != null ? vehicle2.getRealVin() : null) != null) {
                        z = true;
                    }
                }
                return !z;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0060, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r0 != null ? r0.getModelId() : null, "rsv4_x_works_adc") != false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean hasFeaturesAvailableToPurchase() {
        Integer idModelV;
        Integer dbs;
        Integer veicfg2;
        String modelId;
        String realVin;
        String id;
        Integer veicfg3;
        Integer idModelV2;
        Vehicle vehicle = associatedVehicle;
        int iIntValue = 0;
        if (vehicle == null) {
            return false;
        }
        int iIntValue2 = (vehicle == null || (idModelV2 = vehicle.getIdModelV()) == null) ? 0 : idModelV2.intValue();
        Vehicle vehicle2 = associatedVehicle;
        boolean z = (((vehicle2 == null || (veicfg3 = vehicle2.getVeicfg2()) == null) ? 0 : veicfg3.intValue()) & 16) != 0;
        VehicleModel vehicleModel = associatedVehicleModel;
        if (vehicleModel == null || vehicleModel.getAdvancedFeatureEnabled()) {
            if (iIntValue2 == 62) {
                if (!z) {
                    VehicleModel vehicleModel2 = associatedVehicleModel;
                    if (!Intrinsics.areEqual(vehicleModel2 != null ? vehicleModel2.getModelId() : null, "rsv4_x_works")) {
                        VehicleModel vehicleModel3 = associatedVehicleModel;
                    }
                }
            }
            Context context = mContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            }
            UnlockFeatureManager unlockFeatureManager = ((DataManagerDependencyInterface) EntryPoints.get(context, DataManagerDependencyInterface.class)).getUnlockFeatureManager();
            User currentUser = getCurrentUser();
            String str = (currentUser == null || (id = currentUser.getId()) == null) ? "" : id;
            Vehicle vehicle3 = associatedVehicle;
            String str2 = (vehicle3 == null || (realVin = vehicle3.getRealVin()) == null) ? "" : realVin;
            VehicleModel vehicleModel4 = associatedVehicleModel;
            String str3 = (vehicleModel4 == null || (modelId = vehicleModel4.getModelId()) == null) ? "" : modelId;
            Vehicle vehicle4 = associatedVehicle;
            int iIntValue3 = (vehicle4 == null || (veicfg2 = vehicle4.getVeicfg2()) == null) ? 0 : veicfg2.intValue();
            Vehicle vehicle5 = associatedVehicle;
            int iIntValue4 = (vehicle5 == null || (dbs = vehicle5.getDbs()) == null) ? 0 : dbs.intValue();
            Vehicle vehicle6 = associatedVehicle;
            Integer gpsPresent = vehicle6 != null ? vehicle6.getGpsPresent() : null;
            List listListOf = (gpsPresent != null && gpsPresent.intValue() == 1) ? CollectionsKt.listOf(CheckDashboardStatusRequest.GPS) : null;
            Vehicle vehicle7 = associatedVehicle;
            if (vehicle7 != null && (idModelV = vehicle7.getIdModelV()) != null) {
                iIntValue = idModelV.intValue();
            }
            return ((Boolean) BuildersKt__BuildersKt.runBlocking$default(null, new AnonymousClass1(unlockFeatureManager, str, str2, str3, iIntValue3, iIntValue4, listListOf, iIntValue, null), 1, null)).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.DataManager$hasFeaturesAvailableToPurchase$1, reason: invalid class name */
    /* JADX INFO: compiled from: DataManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.DataManager$hasFeaturesAvailableToPurchase$1", f = "DataManager.kt", i = {}, l = {1845}, m = "invokeSuspend", n = {}, nl = {1846}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ UnlockFeatureManager $featureManager;
        final /* synthetic */ int $idmodelv;
        final /* synthetic */ List<String> $installedHardware;
        final /* synthetic */ String $model;
        final /* synthetic */ int $status;
        final /* synthetic */ int $submodel;
        final /* synthetic */ String $userId;
        final /* synthetic */ String $vin;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(UnlockFeatureManager unlockFeatureManager, String str, String str2, String str3, int i, int i2, List<String> list, int i3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$featureManager = unlockFeatureManager;
            this.$userId = str;
            this.$vin = str2;
            this.$model = str3;
            this.$submodel = i;
            this.$status = i2;
            this.$installedHardware = list;
            this.$idmodelv = i3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$featureManager, this.$userId, this.$vin, this.$model, this.$submodel, this.$status, this.$installedHardware, this.$idmodelv, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x004f  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = FlowKt.single(this.$featureManager.checkDashboardStatus(this.$userId, this.$vin, this.$model, Boxing.boxInt(this.$submodel), this.$status, this.$installedHardware, Boxing.boxInt(this.$idmodelv)), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Object value = ((kotlin.Result) obj).getValue();
            if (!kotlin.Result.m1379isFailureimpl(value)) {
                if (kotlin.Result.m1379isFailureimpl(value)) {
                    value = null;
                }
                CheckDashboardStatusResponse checkDashboardStatusResponse = (CheckDashboardStatusResponse) value;
                List<AdvancedFeatureStatus> featureStatus = checkDashboardStatusResponse != null ? checkDashboardStatusResponse.getFeatureStatus() : null;
                z = (featureStatus == null || featureStatus.isEmpty()) ? false : true;
            }
            return Boxing.boxBoolean(z);
        }
    }

    public final boolean hasGPSModule() {
        Integer gpsPresent;
        Vehicle vehicle = associatedVehicle;
        return (vehicle == null || (gpsPresent = vehicle.getGpsPresent()) == null || gpsPresent.intValue() != 1) ? false : true;
    }

    /* JADX INFO: compiled from: DataManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0010\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000ej\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/data/DataManager$AppStatus;", "", "statusId", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStatusId", "()Ljava/lang/String;", "GUEST", "AUTHENTICATED", "VEHICLE_ASSOCIATED", "VEHICLE_CONNECTED", "isGuestState", "", "()Z", "isAuthenticatedState", "isVehicleAssociatedState", "isVehicleConnectedState", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum AppStatus {
        GUEST("GUEST"),
        AUTHENTICATED("AUTHENTICATED"),
        VEHICLE_ASSOCIATED("VEHICLE_ASSOCIATED"),
        VEHICLE_CONNECTED("VEHICLE_CONNECTED");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String statusId;

        public static EnumEntries<AppStatus> getEntries() {
            return $ENTRIES;
        }

        AppStatus(String str) {
            this.statusId = str;
        }

        public final String getStatusId() {
            return this.statusId;
        }

        public final boolean isGuestState() {
            return this == GUEST;
        }

        public final boolean isAuthenticatedState() {
            return this == AUTHENTICATED;
        }

        public final boolean isVehicleAssociatedState() {
            return this == VEHICLE_ASSOCIATED;
        }

        public final boolean isVehicleConnectedState() {
            return this == VEHICLE_CONNECTED;
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.piaggio.bike.data.DataManager$bluetoothConnectionReceiver$1] */
    static {
        DataManager dataManager = new DataManager();
        INSTANCE = dataManager;
        NAVIGATION_DISTANCE_SWAP_MODELS = new String[]{"gts_supertech_310", "gts_supertech_primavera_125"};
        Delegates delegates = Delegates.INSTANCE;
        final AppStatus appStatus2 = AppStatus.GUEST;
        appStatus = new ObservableProperty<AppStatus>(appStatus2) { // from class: com.piaggio.bike.data.DataManager$special$$inlined$observable$1
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(KProperty<?> property, DataManager.AppStatus oldValue, DataManager.AppStatus newValue) {
                Intrinsics.checkNotNullParameter(property, "property");
                DataManager.AppStatus appStatus3 = newValue;
                DataManager.AppStatus appStatus4 = oldValue;
                Timber.INSTANCE.d("updateAppStatus from " + appStatus4 + " to " + appStatus3, new Object[0]);
                if (appStatus4 != appStatus3) {
                    EventBus.getDefault().post(new AppStatusEvent(appStatus3));
                }
                if (appStatus4 == DataManager.AppStatus.VEHICLE_ASSOCIATED && appStatus3 == DataManager.AppStatus.AUTHENTICATED) {
                    EventBus.getDefault().post(ChangeAppThemeEvent.INSTANCE);
                } else if (appStatus4 == DataManager.AppStatus.AUTHENTICATED && appStatus3 == DataManager.AppStatus.VEHICLE_ASSOCIATED) {
                    EventBus.getDefault().post(ChangeAppThemeEvent.INSTANCE);
                }
            }
        };
        counterNaviStart = 8;
        canSendNaviData = true;
        mBluetoothStateReceiver = new BroadcastReceiver() { // from class: com.piaggio.bike.data.DataManager$mBluetoothStateReceiver$1
            /* JADX WARN: Code duplicated, block: B:25:0x008c  */
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                boolean z;
                Intrinsics.checkNotNullParameter(intent, "intent");
                if (Intrinsics.areEqual(intent.getAction(), "android.bluetooth.adapter.action.STATE_CHANGED")) {
                    switch (intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE)) {
                        case 10:
                            Timber.INSTANCE.d("Bluetooth off", new Object[0]);
                            DataManager dataManager2 = DataManager.INSTANCE;
                            IDashboardConnector dashboardConnector2 = DataManager.INSTANCE.getDashboardConnector();
                            if (dashboardConnector2 == null || !dashboardConnector2.getIsConnected()) {
                                VehicleModel associatedVehicleModel2 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                z = associatedVehicleModel2 != null ? Intrinsics.areEqual((Object) associatedVehicleModel2.isPMP4(), (Object) true) : false ? false : true;
                            }
                            DataManager.reconnectAfterBluetoothOff = z;
                            VehicleModel associatedVehicleModel3 = DataManager.INSTANCE.getAssociatedVehicleModel();
                            if ((associatedVehicleModel3 != null ? associatedVehicleModel3.getDashboardModel() : null) != IVehicleModel.DashboardModel.PMP4) {
                                DataManager.INSTANCE.forceDisconnect();
                            } else if (DataManager.INSTANCE.getDashboardConnector() instanceof PMP4DashboardConnector) {
                                IDashboardConnector dashboardConnector3 = DataManager.INSTANCE.getDashboardConnector();
                                Intrinsics.checkNotNull(dashboardConnector3, "null cannot be cast to non-null type com.piaggio.bike.data.vehicle.PMP4DashboardConnector");
                                ((PMP4DashboardConnector) dashboardConnector3).onBluetoothOff();
                            }
                            break;
                        case 11:
                            Timber.INSTANCE.d("Turning Bluetooth on...", new Object[0]);
                            break;
                        case 12:
                            Timber.INSTANCE.d("Bluetooth on; reconnectAfterBluetoothOff " + DataManager.reconnectAfterBluetoothOff, new Object[0]);
                            if (DataManager.reconnectAfterBluetoothOff) {
                                DataManager.INSTANCE.startConnectionService(null);
                            }
                            break;
                        case 13:
                            Timber.INSTANCE.d("Turning Bluetooth off...", new Object[0]);
                            break;
                    }
                }
            }
        };
        bluetoothConnectionReceiver = new BroadcastReceiver() { // from class: com.piaggio.bike.data.DataManager$bluetoothConnectionReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                String action = intent.getAction();
                BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                Timber.INSTANCE.d("[DM] PMP: Bluetooth device action: " + (Intrinsics.areEqual(action, "android.bluetooth.device.action.ACL_CONNECTED") ? "CONNECTED" : "DISCONNECTED") + Edm.DELIMITER, new Object[0]);
                Timber.Companion companion = Timber.INSTANCE;
                String address = bluetoothDevice != null ? bluetoothDevice.getAddress() : null;
                companion.d("[DM] PMP: device address: " + address + " saved address: " + PersistentPreferences.INSTANCE.getPmp3PairedDeviceId(), new Object[0]);
                Timber.INSTANCE.d("[DM] PMP: device name: " + (bluetoothDevice != null ? bluetoothDevice.getName() : null), new Object[0]);
                if (bluetoothDevice != null && bluetoothDevice.getName() != null) {
                    String name = bluetoothDevice.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt.contains((CharSequence) name, (CharSequence) "pmp3", true)) {
                        if (Intrinsics.areEqual(action, "android.bluetooth.device.action.ACL_CONNECTED")) {
                            if (DataManager.INSTANCE.getDashboardConnector() instanceof PMP3DashboardConnector) {
                                Timber.INSTANCE.d("[DM] PMP3 classic device is connected, try reconnect BLE device", new Object[0]);
                                IDashboardConnector dashboardConnector2 = DataManager.INSTANCE.getDashboardConnector();
                                Intrinsics.checkNotNull(dashboardConnector2, "null cannot be cast to non-null type com.piaggio.bike.data.vehicle.PMP3DashboardConnector");
                                ((PMP3DashboardConnector) dashboardConnector2).reconnect();
                            }
                        } else if (Intrinsics.areEqual(action, "android.bluetooth.device.action.ACL_DISCONNECTED")) {
                            CountDownTimer countDownTimer = DataManager.bleReconnectTimer;
                            if (countDownTimer != null) {
                                countDownTimer.cancel();
                            }
                            DataManager dataManager2 = DataManager.INSTANCE;
                            DataManager.bleReconnectTimer = null;
                        }
                    }
                }
                if (bluetoothDevice == null || bluetoothDevice.getName() == null) {
                    return;
                }
                String name2 = bluetoothDevice.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                if (StringsKt.contains((CharSequence) name2, (CharSequence) "nopair", true)) {
                    if (Intrinsics.areEqual(action, "android.bluetooth.device.action.ACL_DISCONNECTED")) {
                        DataManager dataManager3 = DataManager.INSTANCE;
                        DataManager.bleReconnectTimer = DataManager.INSTANCE.newBleReconnectTimer();
                        CountDownTimer countDownTimer2 = DataManager.bleReconnectTimer;
                        if (countDownTimer2 != null) {
                            countDownTimer2.start();
                        }
                    }
                    if (Intrinsics.areEqual(action, "android.bluetooth.device.action.ACL_CONNECTED")) {
                        CountDownTimer countDownTimer3 = DataManager.bleReconnectTimer;
                        if (countDownTimer3 != null) {
                            countDownTimer3.cancel();
                        }
                        DataManager dataManager4 = DataManager.INSTANCE;
                        DataManager.bleReconnectTimer = null;
                    }
                }
            }
        };
        Gson gsonCreate = new GsonBuilder().create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "run(...)");
        mMapper = gsonCreate;
        vehicleDataManager = new VehicleDataManager();
        NavigatorMap.INSTANCE.addNavigationDelegate(dataManager);
        pairedVehicleObserver = new Observer() { // from class: com.piaggio.bike.data.DataManager$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DataManager.pairedVehicleObserver$lambda$0((Vehicle) obj);
            }
        };
        vehicleModelList = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.data.DataManager$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DataManager.vehicleModelList_delegate$lambda$0();
            }
        });
        homeWidgetList = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.data.DataManager$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DataManager.homeWidgetList_delegate$lambda$0();
            }
        });
        homeWidgetLinkList = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.data.DataManager$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DataManager.homeWidgetLinkList_delegate$lambda$0();
            }
        });
        homeWidgetLinkMap = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.data.DataManager$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DataManager.homeWidgetLinkMap_delegate$lambda$0();
            }
        });
        languageMap = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.data.DataManager$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DataManager.languageMap_delegate$lambda$0();
            }
        });
        popupInfoPacketLine1Message = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.data.DataManager$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DataManager.popupInfoPacketLine1Message_delegate$lambda$0();
            }
        });
        popupInfoPacketLine2Message = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.data.DataManager$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DataManager.popupInfoPacketLine2Message_delegate$lambda$0();
            }
        });
    }
}

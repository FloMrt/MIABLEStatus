package com.piaggio.bike.data.vehicle;

import android.location.Location;
import android.os.CountDownTimer;
import android.os.Looper;
import androidx.core.content.ContextCompat;
import com.appdoit.utils.file.CSVUtils;
import com.dquid.dquidpmp2.core.PMP2;
import com.dquid.sdk.core.DQData;
import com.dquid.sdk.core.DQProperty;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.onesignal.location.internal.common.LocationConstants;
import com.piaggio.bike.PiaggioApplication;
import com.piaggio.bike.connection.pmp4.PMP4Data;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.backupdata.backuper.TripsBackuper;
import com.piaggio.bike.data.events.AppNotificationEvent;
import com.piaggio.bike.data.events.VehicleManagerEvent;
import com.piaggio.bike.data.notification.AppAlarmManager;
import com.piaggio.bike.data.notification.AppAlertManager;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.data.vehicle.trip.TripCoordinate;
import com.piaggio.bike.data.vehicle.trip.TripData;
import com.piaggio.bike.data.vehicle.trip.TripLiveSampling;
import com.piaggio.bike.data.vehicle.trip.TripPoint;
import com.piaggio.bike.database.AppDatabase;
import com.piaggio.bike.database.dao.ActivityDao;
import com.piaggio.bike.database.dao.VehicleDao;
import com.piaggio.bike.database.entities.Activity;
import com.piaggio.bike.database.entities.Vehicle;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.eventbus.EventBus;
import timber.log.Timber;

/* JADX INFO: compiled from: BaseVehicleDataManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000´\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0002¡\u0001\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010T\u001a\u00020U2\b\u0010V\u001a\u0004\u0018\u00010W2\u0006\u0010X\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0010¢\u0006\u0002\bYJ?\u0010Z\u001a\u00020U2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0018\u0010[\u001a\u0014\u0012\u0004\u0012\u00020]\u0012\n\u0012\b\u0012\u0004\u0012\u00020_0^0\\H\u0010¢\u0006\u0002\b`J'\u0010Z\u001a\u00020U2\u0006\u0010X\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010a\u001a\u00020bH\u0010¢\u0006\u0004\bc\u0010dJ%\u0010Z\u001a\u00020U2\u0006\u0010X\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010a\u001a\u00020eH\u0010¢\u0006\u0002\b`J'\u0010f\u001a\u00020U2\u0006\u0010X\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010a\u001a\u00020bH\u0010¢\u0006\u0004\bg\u0010dJ \u0010Z\u001a\u00020U2\u0006\u0010X\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0015\u0010h\u001a\u00020U2\u0006\u0010X\u001a\u00020\nH\u0010¢\u0006\u0002\biJ\"\u0010j\u001a\u00020\u00052\u0006\u0010X\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010V\u001a\u0004\u0018\u00010WH$J\u0010\u0010k\u001a\u00020\u00192\u0006\u0010X\u001a\u00020\nH$J*\u0010l\u001a\u00020U2\b\u0010m\u001a\u0004\u0018\u00010\u00192\u0006\u0010X\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020n2\u0006\u0010\u0006\u001a\u00020\u0005H$J$\u0010o\u001a\u00020U2\u0006\u0010X\u001a\u00020\n2\b\u0010m\u001a\u0004\u0018\u00010\u00192\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H$J\u000e\u0010p\u001a\u00020q2\u0006\u0010\u0004\u001a\u00020qJ\u000e\u0010r\u001a\u00020q2\u0006\u0010\u0004\u001a\u00020qJ\u000e\u0010s\u001a\u00020q2\u0006\u0010\u0004\u001a\u00020qJ\u000e\u0010t\u001a\u00020q2\u0006\u0010\u0004\u001a\u00020qJ\u000e\u0010u\u001a\u00020q2\u0006\u0010\u0004\u001a\u00020qJ\u000e\u0010v\u001a\u00020q2\u0006\u0010\u0004\u001a\u00020qJ\u001d\u0010w\u001a\u0004\u0018\u00010q2\u0006\u0010X\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020n¢\u0006\u0002\u0010xJ#\u0010\u0080\u0001\u001a\u00020U2\u0006\u0010X\u001a\u00020\n2\u0007\u0010\u0081\u0001\u001a\u00020\u00152\u0007\u0010\u0082\u0001\u001a\u00020\u0015H\u0014J\u0010\u0010\u0086\u0001\u001a\u00020U2\u0007\u0010\u0087\u0001\u001a\u00020\u0015J\u0017\u0010\u008b\u0001\u001a\u00020U2\u0006\u0010X\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020nJ\u0019\u0010\u008c\u0001\u001a\u00020q2\u0006\u0010X\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020nH\u0002J\u0019\u0010«\u0001\u001a\u00020U2\u0006\u0010X\u001a\u00020\n2\u0006\u0010m\u001a\u00020\u0019H\u0002J\t\u0010¬\u0001\u001a\u00020UH\u0002J\u001d\u0010\u00ad\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u0091\u00010\u0090\u0001j\n\u0012\u0005\u0012\u00030\u0091\u0001`\u0092\u0001H$J\u001d\u0010®\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u0091\u00010\u0090\u0001j\n\u0012\u0005\u0012\u00030\u0091\u0001`\u0092\u0001H$J\u0019\u0010¯\u0001\u001a\u00030°\u00012\r\u0010a\u001a\t\u0012\u0005\u0012\u00030\u0091\u00010^H$J\t\u0010±\u0001\u001a\u00020UH\u0002J\t\u0010²\u0001\u001a\u00020UH\u0002J\t\u0010³\u0001\u001a\u00020UH\u0002J\t\u0010´\u0001\u001a\u00020UH\u0002J\u0012\u0010µ\u0001\u001a\u00030\u0095\u00012\u0006\u0010m\u001a\u00020\u0019H\u0002J\u0010\u0010¶\u0001\u001a\u00030\u0095\u00012\u0006\u0010m\u001a\u00020\u0019J\u0010\u0010·\u0001\u001a\u00030¸\u00012\u0006\u0010m\u001a\u00020\u0019J\u000f\u0010¹\u0001\u001a\u00020U2\u0006\u0010m\u001a\u00020\u0019J\u001e\u0010·\u0001\u001a\u00030¸\u00012\b\u0010º\u0001\u001a\u00030»\u00012\b\u0010¼\u0001\u001a\u00030»\u0001H\u0002JD\u0010½\u0001\u001a\u0018\u0012\u0005\u0012\u00030¿\u0001\u0012\u0005\u0012\u00030¿\u0001\u0012\u0005\u0012\u00030¨\u00010¾\u00012\u000e\u0010À\u0001\u001a\t\u0012\u0005\u0012\u00030¿\u00010^2\n\b\u0002\u0010Á\u0001\u001a\u00030¨\u00012\u0007\u0010Â\u0001\u001a\u00020qH\u0002J'\u0010Ã\u0001\u001a\u00030¿\u00012\b\u0010Ä\u0001\u001a\u00030¿\u00012\b\u0010Å\u0001\u001a\u00030¿\u00012\u0007\u0010Â\u0001\u001a\u00020qH\u0002J\u0013\u0010Æ\u0001\u001a\u00020\u00152\b\u0010Ç\u0001\u001a\u00030\u0091\u0001H\u0002J\t\u0010È\u0001\u001a\u00020UH\u0016J\u0007\u0010É\u0001\u001a\u00020UR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0011@BX\u0084\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0004\u001a\u00020\u001a@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0004\u001a\u00020\u001e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001e\u0010#\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\"@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001e\u0010'\u001a\u00020&2\u0006\u0010\u0004\u001a\u00020&@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001e\u0010+\u001a\u00020*2\u0006\u0010\u0004\u001a\u00020*@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u001e\u0010/\u001a\u00020.2\u0006\u0010\u0004\u001a\u00020.@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u001e\u00103\u001a\u0002022\u0006\u0010\u0004\u001a\u000202@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u00106\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u0017R\u001e\u00108\u001a\u0002072\u0006\u0010\u0004\u001a\u000207@BX\u0084\u000e¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R*\u0010;\u001a\u0004\u0018\u00010\u00152\b\u0010\u0004\u001a\u0004\u0018\u00010\u0015@FX\u0086\u000e¢\u0006\u0010\n\u0002\u0010@\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R*\u0010A\u001a\u0004\u0018\u00010\u00152\b\u0010\u0004\u001a\u0004\u0018\u00010\u0015@FX\u0086\u000e¢\u0006\u0010\n\u0002\u0010@\u001a\u0004\bB\u0010=\"\u0004\bC\u0010?R\u001a\u0010D\u001a\u00020EX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001a\u0010J\u001a\u00020KX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u000e\u0010P\u001a\u00020QX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020SX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010y\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010\u0017\"\u0004\b{\u0010|R\u001a\u0010}\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u0010\u0017\"\u0004\b\u007f\u0010|R\u001d\u0010\u0083\u0001\u001a\u00020\u0015X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0001\u0010\u0017\"\u0005\b\u0085\u0001\u0010|R\u001d\u0010\u0088\u0001\u001a\u00020\u0015X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0089\u0001\u0010\u0017\"\u0005\b\u008a\u0001\u0010|R\u0012\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008e\u0001X\u0082\u000e¢\u0006\u0002\n\u0000RI\u0010\u008f\u0001\u001a<\u0012\u0018\u0012\u0016\u0012\u0005\u0012\u00030\u0091\u00010\u0090\u0001j\n\u0012\u0005\u0012\u00030\u0091\u0001`\u0092\u00010\u0090\u0001j\u001d\u0012\u0018\u0012\u0016\u0012\u0005\u0012\u00030\u0091\u00010\u0090\u0001j\n\u0012\u0005\u0012\u00030\u0091\u0001`\u0092\u0001`\u0092\u0001X\u0082\u0004¢\u0006\u0002\n\u0000RI\u0010\u0093\u0001\u001a<\u0012\u0018\u0012\u0016\u0012\u0005\u0012\u00030\u0091\u00010\u0090\u0001j\n\u0012\u0005\u0012\u00030\u0091\u0001`\u0092\u00010\u0090\u0001j\u001d\u0012\u0018\u0012\u0016\u0012\u0005\u0012\u00030\u0091\u00010\u0090\u0001j\n\u0012\u0005\u0012\u00030\u0091\u0001`\u0092\u0001`\u0092\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0094\u0001\u001a\u00030\u0095\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0012\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0095\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u0095\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u009c\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u0091\u00010\u0090\u0001j\n\u0012\u0005\u0012\u00030\u0091\u0001`\u0092\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u009d\u0001\u001a\u00030\u009e\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u009f\u0001\u001a\u00030\u009e\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010 \u0001\u001a\u00030¡\u0001X\u0082\u0004¢\u0006\u0005\n\u0003\u0010¢\u0001R\u000f\u0010£\u0001\u001a\u00020\u0011X\u0082D¢\u0006\u0002\n\u0000R\u000f\u0010¤\u0001\u001a\u00020\u0011X\u0082D¢\u0006\u0002\n\u0000R\u000f\u0010¥\u0001\u001a\u00020\u0011X\u0082D¢\u0006\u0002\n\u0000R\u000f\u0010¦\u0001\u001a\u00020\u0011X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010§\u0001\u001a\u00030¨\u0001X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010©\u0001\u001a\u00030ª\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Ê\u0001"}, d2 = {"Lcom/piaggio/bike/data/vehicle/BaseVehicleDataManager;", "", "<init>", "()V", "value", "Lcom/piaggio/bike/data/vehicle/BaseVehicleData;", "vehicleData", "getVehicleData", "()Lcom/piaggio/bike/data/vehicle/BaseVehicleData;", "connectedVehicle", "Lcom/piaggio/bike/database/entities/Vehicle;", "vehicleModel", "Lcom/piaggio/bike/data/vehicle/VehicleModel;", "getVehicleModel", "()Lcom/piaggio/bike/data/vehicle/VehicleModel;", "setVehicleModel", "(Lcom/piaggio/bike/data/vehicle/VehicleModel;)V", "", "mDataReceivedCounter", "getMDataReceivedCounter", "()J", "", "isConnected", "()Z", "mCurrentTripActivity", "Lcom/piaggio/bike/database/entities/Activity;", "Lcom/piaggio/bike/data/vehicle/DistanceUnit;", "distanceUnit", "getDistanceUnit", "()Lcom/piaggio/bike/data/vehicle/DistanceUnit;", "Lcom/piaggio/bike/data/vehicle/FuelConsumptionUnit;", "fuelConsumptionUnit", "getFuelConsumptionUnit", "()Lcom/piaggio/bike/data/vehicle/FuelConsumptionUnit;", "Lcom/piaggio/bike/data/vehicle/VolumeUnit;", "volumeUnit", "getVolumeUnit", "()Lcom/piaggio/bike/data/vehicle/VolumeUnit;", "Lcom/piaggio/bike/data/vehicle/EnergyConsumptionUnit;", "energyConsumptionUnit", "getEnergyConsumptionUnit", "()Lcom/piaggio/bike/data/vehicle/EnergyConsumptionUnit;", "Lcom/piaggio/bike/data/vehicle/AltitudeUnit;", "altitudeUnit", "getAltitudeUnit", "()Lcom/piaggio/bike/data/vehicle/AltitudeUnit;", "Lcom/piaggio/bike/data/vehicle/SpeedUnit;", "speedUnit", "getSpeedUnit", "()Lcom/piaggio/bike/data/vehicle/SpeedUnit;", "Lcom/piaggio/bike/data/vehicle/TemperatureUnit;", "temperatureUnit", "getTemperatureUnit", "()Lcom/piaggio/bike/data/vehicle/TemperatureUnit;", "isUSCountry", "Ljava/util/Locale;", "currentLocale", "getCurrentLocale", "()Ljava/util/Locale;", "forceMetricUnit", "getForceMetricUnit", "()Ljava/lang/Boolean;", "setForceMetricUnit", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "forceCelsiusUnit", "getForceCelsiusUnit", "setForceCelsiusUnit", "mVehicleDao", "Lcom/piaggio/bike/database/dao/VehicleDao;", "getMVehicleDao", "()Lcom/piaggio/bike/database/dao/VehicleDao;", "setMVehicleDao", "(Lcom/piaggio/bike/database/dao/VehicleDao;)V", "mActivityDao", "Lcom/piaggio/bike/database/dao/ActivityDao;", "getMActivityDao", "()Lcom/piaggio/bike/database/dao/ActivityDao;", "setMActivityDao", "(Lcom/piaggio/bike/database/dao/ActivityDao;)V", "mFusedLocationProviderClient", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "dashboardCommandData", "Lcom/piaggio/bike/data/vehicle/BaseVehicleData$DashboardCommandData;", "onConnected", "", "pmp2", "Lcom/dquid/dquidpmp2/core/PMP2;", "vehicle", "onConnected$app_motoguzziRelease", "onDataReceived", "properties", "", "Lcom/dquid/sdk/core/DQProperty;", "", "Lcom/dquid/sdk/core/DQData;", "onDataReceived$app_motoguzziRelease", "data", "Lkotlin/UByteArray;", "onDataReceived-7tiRaYo$app_motoguzziRelease", "(Lcom/piaggio/bike/database/entities/Vehicle;Lcom/piaggio/bike/data/vehicle/VehicleModel;[B)V", "Lcom/piaggio/bike/connection/pmp4/PMP4Data;", "onCustomDataReceived", "onCustomDataReceived-7tiRaYo$app_motoguzziRelease", "onDisconnected", "onDisconnected$app_motoguzziRelease", "createVehicleData", "startTrip", "updateTrip", "activity", "Lcom/piaggio/bike/data/vehicle/IVehicleModel;", "finishTrip", "distanceFromMetricToCurrentUnit", "", "volumeFromMetricToCurrentUnit", "fuelConsumptionFromMetricToCurrentUnit", "energyConsumptionFromMetricToCurrentUnit", "speedFromMetricToCurrentUnit", "temperatureFromCelsiusToCurrentUnit", "getKilometersToNextService", "(Lcom/piaggio/bike/database/entities/Vehicle;Lcom/piaggio/bike/data/vehicle/IVehicleModel;)Ljava/lang/Double;", "batteryKoShown", "getBatteryKoShown", "setBatteryKoShown", "(Z)V", "engineCheckShown", "getEngineCheckShown", "setEngineCheckShown", "updateAlerts", "engineAlarm", "batteryLevelAlarm", "lowExternalTempShown", "getLowExternalTempShown", "setLowExternalTempShown", "checkExternalTemperatureAlarm", "isLowTemperature", "serviceCheckShown", "getServiceCheckShown", "setServiceCheckShown", "checkServiceAlert", "calculateNextServiceKilometers", "collectDataTimer", "Landroid/os/CountDownTimer;", "collectedData", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "collectedLocations", "vehicleTripDir", "Ljava/io/File;", "getVehicleTripDir", "()Ljava/io/File;", "vehicleTripDir$delegate", "Lkotlin/Lazy;", "currentTripDataFile", "currentTripLocationsFile", "collectingLocationsHeader", "gpsFormatter", "Ljava/text/DecimalFormat;", "altitudeFormatter", "locationCallback", "com/piaggio/bike/data/vehicle/BaseVehicleDataManager$locationCallback$1", "Lcom/piaggio/bike/data/vehicle/BaseVehicleDataManager$locationCallback$1;", "DATA_COLLECTION_RATE", "LOCATION_INTERVAL", "LOCATION_FASTEST_INTERVAL", "LOCATION_MAX_WAIT_TIME", "DATA_BUFFER_SIZE", "", "locationRequest", "Lcom/google/android/gms/location/LocationRequest;", "startTripRecording", "stopTripRecording", "collectData", "getCollectingDataHeader", "readData", "Lcom/piaggio/bike/data/vehicle/trip/TripLiveSampling;", "tryToWriteDataToFile", "tryToWriteLocationsToFile", "writeDataToFile", "writeLocationsToFile", "getLocationsFile", "getDataFile", "loadTripDetail", "Lcom/piaggio/bike/data/vehicle/trip/TripData;", "deleteTripDetail", "dataInputStream", "Ljava/io/InputStream;", "gpsInputStream", "findNearestLocations", "Lkotlin/Triple;", "Lcom/piaggio/bike/data/vehicle/trip/TripCoordinate;", "locationArray", "startingIndex", "timestamp", "interpolateGPSLocations", "loc1", "loc2", "isPermissionGranted", "permission", "cancelScope", "onDestroy", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseVehicleDataManager {
    private final int DATA_BUFFER_SIZE;
    private final long DATA_COLLECTION_RATE;
    private final long LOCATION_FASTEST_INTERVAL;
    private final long LOCATION_INTERVAL;
    private final long LOCATION_MAX_WAIT_TIME;
    private final DecimalFormat altitudeFormatter;
    private AltitudeUnit altitudeUnit;
    private boolean batteryKoShown;
    private CountDownTimer collectDataTimer;
    private final ArrayList<ArrayList<String>> collectedData;
    private final ArrayList<ArrayList<String>> collectedLocations;
    private final ArrayList<String> collectingLocationsHeader;
    private Vehicle connectedVehicle;
    private Locale currentLocale;
    private File currentTripDataFile;
    private File currentTripLocationsFile;
    private BaseVehicleData.DashboardCommandData dashboardCommandData;
    private DistanceUnit distanceUnit;
    private EnergyConsumptionUnit energyConsumptionUnit;
    private boolean engineCheckShown;
    private Boolean forceCelsiusUnit;
    private Boolean forceMetricUnit;
    private FuelConsumptionUnit fuelConsumptionUnit;
    private final DecimalFormat gpsFormatter;
    private boolean isConnected;
    private final boolean isUSCountry;
    private final BaseVehicleDataManager$locationCallback$1 locationCallback;
    private final LocationRequest locationRequest;
    private boolean lowExternalTempShown;
    private ActivityDao mActivityDao;
    private Activity mCurrentTripActivity;
    private long mDataReceivedCounter;
    private FusedLocationProviderClient mFusedLocationProviderClient;
    private VehicleDao mVehicleDao;
    private boolean serviceCheckShown;
    private SpeedUnit speedUnit;
    private TemperatureUnit temperatureUnit;
    private BaseVehicleData vehicleData;
    private VehicleModel vehicleModel;

    /* JADX INFO: renamed from: vehicleTripDir$delegate, reason: from kotlin metadata */
    private final Lazy vehicleTripDir;
    private VolumeUnit volumeUnit;

    public void cancelScope() {
    }

    protected abstract ArrayList<String> collectData();

    protected abstract BaseVehicleData createVehicleData(Vehicle vehicle, VehicleModel vehicleModel, PMP2 pmp2);

    protected abstract void finishTrip(Vehicle vehicle, Activity activity, BaseVehicleData vehicleData);

    protected abstract ArrayList<String> getCollectingDataHeader();

    protected abstract TripLiveSampling readData(List<String> data);

    protected abstract Activity startTrip(Vehicle vehicle);

    protected abstract void updateTrip(Activity activity, Vehicle vehicle, IVehicleModel vehicleModel, BaseVehicleData vehicleData);

    /* JADX WARN: Type inference failed for: r0v37, types: [com.piaggio.bike.data.vehicle.BaseVehicleDataManager$locationCallback$1] */
    public BaseVehicleDataManager() {
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        this.currentLocale = locale;
        this.isUSCountry = Intrinsics.areEqual("US", locale.getCountry());
        this.distanceUnit = PersistentPreferences.INSTANCE.getDistanceUnit();
        this.volumeUnit = PersistentPreferences.INSTANCE.getVolumeUnit();
        this.fuelConsumptionUnit = PersistentPreferences.INSTANCE.getFuelConsumptionUnit();
        this.energyConsumptionUnit = PersistentPreferences.INSTANCE.getEnergyConsumptionUnit();
        this.altitudeUnit = PersistentPreferences.INSTANCE.getAltitudeUnit();
        this.speedUnit = PersistentPreferences.INSTANCE.getSpeedUnit();
        this.temperatureUnit = PersistentPreferences.INSTANCE.getTemperatureUnit();
        this.mVehicleDao = AppDatabase.INSTANCE.getINSTANCE().vehicle();
        this.mActivityDao = AppDatabase.INSTANCE.getINSTANCE().activity();
        FusedLocationProviderClient fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(PiaggioApplication.INSTANCE.getInstance());
        Intrinsics.checkNotNullExpressionValue(fusedLocationProviderClient, "getFusedLocationProviderClient(...)");
        this.mFusedLocationProviderClient = fusedLocationProviderClient;
        this.dashboardCommandData = new BaseVehicleData.DashboardCommandData();
        this.collectedData = new ArrayList<>();
        this.collectedLocations = new ArrayList<>();
        this.vehicleTripDir = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.data.vehicle.BaseVehicleDataManager$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseVehicleDataManager.vehicleTripDir_delegate$lambda$0();
            }
        });
        this.collectingLocationsHeader = CollectionsKt.arrayListOf("ts", "lat", "lng", "alt");
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols();
        decimalFormatSymbols.setDecimalSeparator('.');
        Unit unit = Unit.INSTANCE;
        this.gpsFormatter = new DecimalFormat("#.########", decimalFormatSymbols);
        DecimalFormatSymbols decimalFormatSymbols2 = new DecimalFormatSymbols();
        decimalFormatSymbols2.setDecimalSeparator('.');
        Unit unit2 = Unit.INSTANCE;
        this.altitudeFormatter = new DecimalFormat("#.#", decimalFormatSymbols2);
        this.locationCallback = new LocationCallback() { // from class: com.piaggio.bike.data.vehicle.BaseVehicleDataManager$locationCallback$1
            @Override // com.google.android.gms.location.LocationCallback
            public void onLocationAvailability(LocationAvailability locationAvailability) {
                Intrinsics.checkNotNullParameter(locationAvailability, "locationAvailability");
                Timber.INSTANCE.d("onLocationAvailability: " + locationAvailability, new Object[0]);
            }

            @Override // com.google.android.gms.location.LocationCallback
            public void onLocationResult(LocationResult locationResult) {
                Intrinsics.checkNotNullParameter(locationResult, "locationResult");
                Location lastLocation = locationResult.getLastLocation();
                if (lastLocation != null) {
                    BaseVehicleDataManager baseVehicleDataManager = this.this$0;
                    Timber.INSTANCE.d("onLocationResult: " + lastLocation, new Object[0]);
                    ArrayList arrayList = baseVehicleDataManager.collectedLocations;
                    String strValueOf = String.valueOf(System.currentTimeMillis());
                    String str = baseVehicleDataManager.gpsFormatter.format(lastLocation.getLatitude());
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    String str2 = baseVehicleDataManager.gpsFormatter.format(lastLocation.getLongitude());
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    String str3 = baseVehicleDataManager.altitudeFormatter.format(lastLocation.getAltitude());
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    arrayList.add(CollectionsKt.arrayListOf(strValueOf, str, str2, str3));
                    baseVehicleDataManager.tryToWriteLocationsToFile();
                }
            }
        };
        this.DATA_COLLECTION_RATE = 1000L;
        this.LOCATION_INTERVAL = 1000L;
        this.LOCATION_FASTEST_INTERVAL = 1000L;
        this.LOCATION_MAX_WAIT_TIME = 5000L;
        this.DATA_BUFFER_SIZE = 20;
        LocationRequest locationRequestBuild = new LocationRequest.Builder(100, 1000L).setWaitForAccurateLocation(false).setMinUpdateIntervalMillis(1000L).setMaxUpdateDelayMillis(5000L).build();
        Intrinsics.checkNotNullExpressionValue(locationRequestBuild, "build(...)");
        this.locationRequest = locationRequestBuild;
    }

    public final BaseVehicleData getVehicleData() {
        return this.vehicleData;
    }

    public VehicleModel getVehicleModel() {
        return this.vehicleModel;
    }

    public void setVehicleModel(VehicleModel vehicleModel) {
        this.vehicleModel = vehicleModel;
    }

    protected final long getMDataReceivedCounter() {
        return this.mDataReceivedCounter;
    }

    /* JADX INFO: renamed from: isConnected, reason: from getter */
    public final boolean getIsConnected() {
        return this.isConnected;
    }

    public final DistanceUnit getDistanceUnit() {
        return this.distanceUnit;
    }

    public final FuelConsumptionUnit getFuelConsumptionUnit() {
        return this.fuelConsumptionUnit;
    }

    public final VolumeUnit getVolumeUnit() {
        return this.volumeUnit;
    }

    public final EnergyConsumptionUnit getEnergyConsumptionUnit() {
        return this.energyConsumptionUnit;
    }

    public final AltitudeUnit getAltitudeUnit() {
        return this.altitudeUnit;
    }

    public final SpeedUnit getSpeedUnit() {
        return this.speedUnit;
    }

    public final TemperatureUnit getTemperatureUnit() {
        return this.temperatureUnit;
    }

    /* JADX INFO: renamed from: isUSCountry, reason: from getter */
    public final boolean getIsUSCountry() {
        return this.isUSCountry;
    }

    protected final Locale getCurrentLocale() {
        return this.currentLocale;
    }

    public final Boolean getForceMetricUnit() {
        return this.forceMetricUnit;
    }

    public final void setForceMetricUnit(Boolean bool) {
        this.forceMetricUnit = bool;
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            this.distanceUnit = DistanceUnit.METRIC;
            this.volumeUnit = VolumeUnit.METRIC;
            this.fuelConsumptionUnit = FuelConsumptionUnit.METRIC;
            this.energyConsumptionUnit = EnergyConsumptionUnit.METRIC;
            this.speedUnit = SpeedUnit.METRIC;
            this.altitudeUnit = AltitudeUnit.METRIC;
            return;
        }
        this.distanceUnit = DistanceUnit.IMPERIAL;
        this.volumeUnit = VolumeUnit.IMPERIAL;
        this.fuelConsumptionUnit = FuelConsumptionUnit.IMPERIAL;
        this.energyConsumptionUnit = EnergyConsumptionUnit.IMPERIAL;
        this.speedUnit = SpeedUnit.IMPERIAL;
        this.altitudeUnit = AltitudeUnit.IMPERIAL;
    }

    public final Boolean getForceCelsiusUnit() {
        return this.forceCelsiusUnit;
    }

    public final void setForceCelsiusUnit(Boolean bool) {
        this.forceCelsiusUnit = bool;
        if (bool == null) {
            return;
        }
        this.temperatureUnit = bool.booleanValue() ? TemperatureUnit.CELSIUS : TemperatureUnit.FAHRENHEIT;
    }

    protected final VehicleDao getMVehicleDao() {
        return this.mVehicleDao;
    }

    protected final void setMVehicleDao(VehicleDao vehicleDao) {
        Intrinsics.checkNotNullParameter(vehicleDao, "<set-?>");
        this.mVehicleDao = vehicleDao;
    }

    protected final ActivityDao getMActivityDao() {
        return this.mActivityDao;
    }

    protected final void setMActivityDao(ActivityDao activityDao) {
        Intrinsics.checkNotNullParameter(activityDao, "<set-?>");
        this.mActivityDao = activityDao;
    }

    public void onConnected$app_motoguzziRelease(PMP2 pmp2, Vehicle vehicle, VehicleModel vehicleModel) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(vehicleModel, "vehicleModel");
        Timber.INSTANCE.d("onConnect", new Object[0]);
        this.isConnected = true;
        this.connectedVehicle = vehicle;
        this.mDataReceivedCounter = 0L;
        if (this.vehicleData == null) {
            BaseVehicleData baseVehicleDataCreateVehicleData = createVehicleData(vehicle, vehicleModel, pmp2);
            baseVehicleDataCreateVehicleData.setOnLowLatencyDataListener$app_motoguzziRelease(new BaseVehicleData.OnLowLatencyData() { // from class: com.piaggio.bike.data.vehicle.BaseVehicleDataManager$onConnected$1$1
                @Override // com.piaggio.bike.data.vehicle.BaseVehicleData.OnLowLatencyData
                public void onDataReady(BaseVehicleData baseVehicleData) {
                    Intrinsics.checkNotNullParameter(baseVehicleData, "baseVehicleData");
                    EventBus.getDefault().post(new VehicleManagerEvent.OnLowLatencyDataUpdated(baseVehicleData));
                }
            });
            baseVehicleDataCreateVehicleData.setDashBoardCommandData(this.dashboardCommandData);
            this.vehicleData = baseVehicleDataCreateVehicleData;
        }
        if (this.mCurrentTripActivity == null) {
            Activity activityStartTrip = startTrip(vehicle);
            startTripRecording(vehicle, activityStartTrip);
            this.mCurrentTripActivity = activityStartTrip;
        }
    }

    public void onDataReceived$app_motoguzziRelease(PMP2 pmp2, Vehicle vehicle, VehicleModel vehicleModel, Map<DQProperty, ? extends List<? extends DQData>> properties) {
        Intrinsics.checkNotNullParameter(pmp2, "pmp2");
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(vehicleModel, "vehicleModel");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Timber.INSTANCE.d("onDataReceived", new Object[0]);
        this.isConnected = true;
        BaseVehicleData baseVehicleData = this.vehicleData;
        if (baseVehicleData != null) {
            baseVehicleData.updateData(properties);
            onDataReceived(vehicle, vehicleModel, baseVehicleData);
        }
        this.mDataReceivedCounter++;
    }

    /* JADX INFO: renamed from: onDataReceived-7tiRaYo$app_motoguzziRelease, reason: not valid java name */
    public void m1005onDataReceived7tiRaYo$app_motoguzziRelease(Vehicle vehicle, VehicleModel vehicleModel, byte[] data) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(vehicleModel, "vehicleModel");
        Intrinsics.checkNotNullParameter(data, "data");
        Timber.INSTANCE.d("onDataReceived", new Object[0]);
        this.isConnected = true;
        BaseVehicleData baseVehicleData = this.vehicleData;
        if (baseVehicleData != null) {
            baseVehicleData.mo962updateDataGBYM_sE(data);
            onDataReceived(vehicle, vehicleModel, baseVehicleData);
        }
        this.mDataReceivedCounter++;
    }

    public void onDataReceived$app_motoguzziRelease(Vehicle vehicle, VehicleModel vehicleModel, PMP4Data data) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(vehicleModel, "vehicleModel");
        Intrinsics.checkNotNullParameter(data, "data");
        Timber.INSTANCE.d("onDataReceived", new Object[0]);
        this.isConnected = true;
        BaseVehicleData baseVehicleData = this.vehicleData;
        if (baseVehicleData != null) {
            baseVehicleData.updateData(data);
            onDataReceived(vehicle, vehicleModel, baseVehicleData);
        }
        this.mDataReceivedCounter++;
    }

    /* JADX INFO: renamed from: onCustomDataReceived-7tiRaYo$app_motoguzziRelease, reason: not valid java name */
    public void m1004onCustomDataReceived7tiRaYo$app_motoguzziRelease(Vehicle vehicle, VehicleModel vehicleModel, byte[] data) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(vehicleModel, "vehicleModel");
        Intrinsics.checkNotNullParameter(data, "data");
        Timber.INSTANCE.v("onCustomDataReceived", new Object[0]);
        this.isConnected = true;
        BaseVehicleData baseVehicleData = this.vehicleData;
        if (baseVehicleData != null) {
            baseVehicleData.m999handleCustomInDataGBYM_sE(data);
        }
        this.mDataReceivedCounter++;
    }

    private final void onDataReceived(Vehicle vehicle, VehicleModel vehicleModel, BaseVehicleData vehicleData) {
        EventBus.getDefault().post(new VehicleManagerEvent.OnDataUpdated(vehicleData));
        if (this.mDataReceivedCounter == 5) {
            AppAlarmManager.INSTANCE.tryToScheduleAutoReminders(PiaggioApplication.INSTANCE.getInstance(), DataManager.INSTANCE.getAssociatedVehicle(), DataManager.INSTANCE.getCountry());
        }
        long j = this.mDataReceivedCounter;
        if (j > 0 && j % ((long) 10) == 0) {
            updateTrip(this.mCurrentTripActivity, vehicle, vehicleModel, vehicleData);
        }
        if (this.forceMetricUnit == null) {
            if (vehicleData.getIsMetricMeasure()) {
                this.distanceUnit = DistanceUnit.METRIC;
                this.volumeUnit = VolumeUnit.METRIC;
                this.fuelConsumptionUnit = FuelConsumptionUnit.METRIC;
                this.energyConsumptionUnit = EnergyConsumptionUnit.METRIC;
                this.altitudeUnit = AltitudeUnit.METRIC;
                this.speedUnit = SpeedUnit.METRIC;
            } else {
                this.distanceUnit = DistanceUnit.IMPERIAL;
                this.volumeUnit = VolumeUnit.IMPERIAL;
                this.fuelConsumptionUnit = FuelConsumptionUnit.IMPERIAL;
                this.energyConsumptionUnit = EnergyConsumptionUnit.IMPERIAL;
                this.altitudeUnit = AltitudeUnit.IMPERIAL;
                this.speedUnit = SpeedUnit.IMPERIAL;
            }
        }
        if (this.forceCelsiusUnit == null) {
            this.temperatureUnit = vehicleData.getIsCelsiusTemp() ? TemperatureUnit.CELSIUS : TemperatureUnit.FAHRENHEIT;
        }
    }

    public void onDisconnected$app_motoguzziRelease(Vehicle vehicle) {
        BaseVehicleData.DashboardCommandData dashboardCommandData;
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Timber.INSTANCE.d("onDisconnected", new Object[0]);
        finishTrip(vehicle, this.mCurrentTripActivity, this.vehicleData);
        BaseVehicleData baseVehicleData = this.vehicleData;
        if (baseVehicleData != null) {
            if (baseVehicleData == null || (dashboardCommandData = baseVehicleData.getDashBoardCommandData()) == null) {
                dashboardCommandData = new BaseVehicleData.DashboardCommandData();
            }
            this.dashboardCommandData = dashboardCommandData;
        }
        BaseVehicleData baseVehicleData2 = this.vehicleData;
        if (baseVehicleData2 != null) {
            baseVehicleData2.destroy();
        }
        this.vehicleData = null;
        this.mCurrentTripActivity = null;
        PersistentPreferences.INSTANCE.setDistanceUnit(this.distanceUnit);
        PersistentPreferences.INSTANCE.setFuelConsumptionUnit(this.fuelConsumptionUnit);
        PersistentPreferences.INSTANCE.setVolumeUnit(this.volumeUnit);
        PersistentPreferences.INSTANCE.setEnergyConsumptionUnit(this.energyConsumptionUnit);
        PersistentPreferences.INSTANCE.setSpeedUnit(this.speedUnit);
        PersistentPreferences.INSTANCE.setAltitudeUnit(this.altitudeUnit);
        PersistentPreferences.INSTANCE.setTemperatureUnit(this.temperatureUnit);
        this.isConnected = false;
        this.connectedVehicle = null;
        stopTripRecording();
    }

    public final double distanceFromMetricToCurrentUnit(double value) {
        return this.distanceUnit == DistanceUnit.METRIC ? value : DistanceUnit.INSTANCE.fromMetricToImperial(value);
    }

    public final double volumeFromMetricToCurrentUnit(double value) {
        if (this.volumeUnit == VolumeUnit.METRIC) {
            return value;
        }
        if (this.isUSCountry) {
            return VolumeUnit.INSTANCE.fromMetricToImperialUS(value);
        }
        return VolumeUnit.INSTANCE.fromMetricToImperialUK(value);
    }

    public final double fuelConsumptionFromMetricToCurrentUnit(double value) {
        if (this.fuelConsumptionUnit == FuelConsumptionUnit.METRIC) {
            return value;
        }
        if (this.isUSCountry) {
            return FuelConsumptionUnit.INSTANCE.fromMetricToImperialUS(value);
        }
        return FuelConsumptionUnit.INSTANCE.fromMetricToImperialUK(value);
    }

    public final double energyConsumptionFromMetricToCurrentUnit(double value) {
        return this.energyConsumptionUnit == EnergyConsumptionUnit.METRIC ? value : EnergyConsumptionUnit.INSTANCE.fromMetricToImperial(value);
    }

    public final double speedFromMetricToCurrentUnit(double value) {
        return this.speedUnit == SpeedUnit.METRIC ? value : SpeedUnit.INSTANCE.fromMetricToImperial(value);
    }

    public final double temperatureFromCelsiusToCurrentUnit(double value) {
        return this.temperatureUnit == TemperatureUnit.CELSIUS ? value : TemperatureUnit.INSTANCE.fromCelsiusToFahrenheit(value);
    }

    public final Double getKilometersToNextService(Vehicle vehicle, IVehicleModel vehicleModel) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(vehicleModel, "vehicleModel");
        Double totalMileage = vehicle.getTotalMileage();
        if (totalMileage == null) {
            return null;
        }
        return Double.valueOf(calculateNextServiceKilometers(vehicle, vehicleModel) - totalMileage.doubleValue());
    }

    public final boolean getBatteryKoShown() {
        return this.batteryKoShown;
    }

    public final void setBatteryKoShown(boolean z) {
        this.batteryKoShown = z;
    }

    public final boolean getEngineCheckShown() {
        return this.engineCheckShown;
    }

    public final void setEngineCheckShown(boolean z) {
        this.engineCheckShown = z;
    }

    protected void updateAlerts(Vehicle vehicle, boolean engineAlarm, boolean batteryLevelAlarm) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        if (!this.batteryKoShown && batteryLevelAlarm) {
            this.mActivityDao.insert(new Activity(System.currentTimeMillis() + "_" + Activity.Type.BATTERY_KO.getCode(), vehicle.getSerial(), vehicle.getUserId(), Activity.Type.BATTERY_KO));
            this.batteryKoShown = true;
            EventBus.getDefault().post(new AppNotificationEvent.Event(AppAlertManager.NotificationType.BATTERY_ISSUE));
        }
        if (!engineAlarm || this.engineCheckShown) {
            return;
        }
        this.mActivityDao.insert(new Activity(System.currentTimeMillis() + "_" + Activity.Type.ENGINE_CHECK.getCode(), vehicle.getSerial(), vehicle.getUserId(), Activity.Type.ENGINE_CHECK));
        this.engineCheckShown = true;
        EventBus.getDefault().post(new AppNotificationEvent.Event(AppAlertManager.NotificationType.ENGINE_ISSUE));
    }

    public final boolean getLowExternalTempShown() {
        return this.lowExternalTempShown;
    }

    public final void setLowExternalTempShown(boolean z) {
        this.lowExternalTempShown = z;
    }

    public final void checkExternalTemperatureAlarm(boolean isLowTemperature) {
        if (!isLowTemperature || this.lowExternalTempShown) {
            return;
        }
        this.lowExternalTempShown = true;
        EventBus.getDefault().post(new AppNotificationEvent.Event(AppAlertManager.NotificationType.LOW_EXTERNAL_TEMP));
    }

    public final boolean getServiceCheckShown() {
        return this.serviceCheckShown;
    }

    public final void setServiceCheckShown(boolean z) {
        this.serviceCheckShown = z;
    }

    public final void checkServiceAlert(Vehicle vehicle, IVehicleModel vehicleModel) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(vehicleModel, "vehicleModel");
        if (this.serviceCheckShown) {
            return;
        }
        double dCalculateNextServiceKilometers = calculateNextServiceKilometers(vehicle, vehicleModel);
        Double totalMileage = vehicle.getTotalMileage();
        if (totalMileage == null || totalMileage.doubleValue() <= dCalculateNextServiceKilometers) {
            return;
        }
        this.serviceCheckShown = true;
        EventBus.getDefault().post(new AppNotificationEvent.Event(AppAlertManager.NotificationType.SERVICE_CHECK));
    }

    private final double calculateNextServiceKilometers(Vehicle vehicle, IVehicleModel vehicleModel) {
        Double lastServiceKm = vehicle.getLastServiceKm();
        double firstServiceKm = vehicleModel.getFirstServiceKm();
        double otherServiceKm = vehicleModel.getOtherServiceKm();
        return (lastServiceKm == null || lastServiceKm.doubleValue() < firstServiceKm) ? firstServiceKm : (((double) ((int) (lastServiceKm.doubleValue() / otherServiceKm))) * otherServiceKm) + otherServiceKm;
    }

    private final File getVehicleTripDir() {
        return (File) this.vehicleTripDir.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File vehicleTripDir_delegate$lambda$0() {
        File file = new File(PiaggioApplication.INSTANCE.getInstance().getFilesDir(), TripsBackuper.KEY_TRIPS);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.piaggio.bike.data.vehicle.BaseVehicleDataManager$startTripRecording$1] */
    private final void startTripRecording(Vehicle vehicle, Activity activity) {
        if (PersistentPreferences.INSTANCE.isTripRecordingEnabled() && isPermissionGranted(LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING)) {
            Timber.INSTANCE.d("startTripRecording", new Object[0]);
            this.currentTripDataFile = getDataFile(activity);
            CSVUtils.INSTANCE.createCSVFileWithHeader(getCollectingDataHeader(), this.currentTripDataFile);
            this.currentTripLocationsFile = getLocationsFile(activity);
            CSVUtils.INSTANCE.createCSVFileWithHeader(this.collectingLocationsHeader, this.currentTripLocationsFile);
            this.collectDataTimer = new CountDownTimer(this.DATA_COLLECTION_RATE) { // from class: com.piaggio.bike.data.vehicle.BaseVehicleDataManager.startTripRecording.1
                @Override // android.os.CountDownTimer
                public void onFinish() {
                }

                @Override // android.os.CountDownTimer
                public void onTick(long millisUntilFinished) {
                    BaseVehicleDataManager.this.collectedData.add(BaseVehicleDataManager.this.collectData());
                    BaseVehicleDataManager.this.tryToWriteDataToFile();
                }
            }.start();
            try {
                Intrinsics.checkNotNull(this.mFusedLocationProviderClient.requestLocationUpdates(this.locationRequest, this.locationCallback, (Looper) null));
            } catch (SecurityException e) {
                Timber.INSTANCE.e(String.valueOf(e.getMessage()), new Object[0]);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    private final void stopTripRecording() {
        if (PersistentPreferences.INSTANCE.isTripRecordingEnabled() && isPermissionGranted(LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING)) {
            Timber.INSTANCE.d("stopTripRecording", new Object[0]);
            CountDownTimer countDownTimer = this.collectDataTimer;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.collectDataTimer = null;
            this.mFusedLocationProviderClient.removeLocationUpdates(this.locationCallback);
            writeDataToFile();
            writeLocationsToFile();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tryToWriteDataToFile() {
        if (this.collectedData.size() > this.DATA_BUFFER_SIZE) {
            writeDataToFile();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tryToWriteLocationsToFile() {
        if (this.collectedLocations.size() > this.DATA_BUFFER_SIZE) {
            writeLocationsToFile();
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.vehicle.BaseVehicleDataManager$writeDataToFile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BaseVehicleDataManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.vehicle.BaseVehicleDataManager$writeDataToFile$1", f = "BaseVehicleDataManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C04501(Continuation<? super C04501> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BaseVehicleDataManager.this.new C04501(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04501) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Timber.INSTANCE.d("writeDataToFile", new Object[0]);
            CSVUtils.INSTANCE.appendDataToCSVFile(BaseVehicleDataManager.this.collectedData, BaseVehicleDataManager.this.currentTripDataFile);
            BaseVehicleDataManager.this.collectedData.clear();
            return Unit.INSTANCE;
        }
    }

    private final void writeDataToFile() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), Dispatchers.getIO(), null, new C04501(null), 2, null);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.vehicle.BaseVehicleDataManager$writeLocationsToFile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BaseVehicleDataManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.vehicle.BaseVehicleDataManager$writeLocationsToFile$1", f = "BaseVehicleDataManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04511 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C04511(Continuation<? super C04511> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BaseVehicleDataManager.this.new C04511(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04511) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Timber.INSTANCE.d("writeLocationsToFile", new Object[0]);
            CSVUtils.INSTANCE.appendDataToCSVFile(BaseVehicleDataManager.this.collectedLocations, BaseVehicleDataManager.this.currentTripLocationsFile);
            BaseVehicleDataManager.this.collectedLocations.clear();
            return Unit.INSTANCE;
        }
    }

    private final void writeLocationsToFile() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), Dispatchers.getIO(), null, new C04511(null), 2, null);
    }

    private final File getLocationsFile(Activity activity) {
        return new File(getVehicleTripDir(), activity.getId() + "_locations.csv");
    }

    public final File getDataFile(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new File(getVehicleTripDir(), activity.getId() + "_data.csv");
    }

    public final TripData loadTripDetail(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        File dataFile = getDataFile(activity);
        File locationsFile = getLocationsFile(activity);
        Timber.INSTANCE.d("loadTripDetail for activity: " + activity.getId() + " -> data file: " + dataFile + " | locations file: " + locationsFile, new Object[0]);
        if (!dataFile.exists() || !locationsFile.exists()) {
            Timber.INSTANCE.w("loadTripDetail -> files do not exist!", new Object[0]);
            VehicleModel vehicleModel = getVehicleModel();
            Intrinsics.checkNotNull(vehicleModel);
            return new TripData(vehicleModel);
        }
        return loadTripDetail(new FileInputStream(dataFile), new FileInputStream(locationsFile));
    }

    public final void deleteTripDetail(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            File dataFile = getDataFile(activity);
            File locationsFile = getLocationsFile(activity);
            Timber.INSTANCE.d("deleteTripDetail -> data file: " + dataFile + " | locations file: " + locationsFile, new Object[0]);
            dataFile.delete();
            locationsFile.delete();
            this.mActivityDao.delete(activity);
        } catch (Exception e) {
            Timber.INSTANCE.e(e);
        }
    }

    private final TripData loadTripDetail(InputStream dataInputStream, InputStream gpsInputStream) {
        final ArrayList arrayList = new ArrayList();
        CSVUtils.INSTANCE.readCSVFile(gpsInputStream, ";", new Function2() { // from class: com.piaggio.bike.data.vehicle.BaseVehicleDataManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BaseVehicleDataManager.loadTripDetail$lambda$0(arrayList, (List) obj, (List) obj2);
            }
        });
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        final Ref.DoubleRef doubleRef = new Ref.DoubleRef();
        CSVUtils.INSTANCE.readCSVFile(dataInputStream, ";", new Function2() { // from class: com.piaggio.bike.data.vehicle.BaseVehicleDataManager$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BaseVehicleDataManager.loadTripDetail$lambda$1(intRef2, doubleRef, this, arrayList, intRef, linkedHashMap, (List) obj, (List) obj2);
            }
        });
        Timber.INSTANCE.d("There are " + linkedHashMap.size() + " interpolated points and " + intRef2.element + " data entries", new Object[0]);
        VehicleModel vehicleModel = getVehicleModel();
        Intrinsics.checkNotNull(vehicleModel);
        TripData tripData = new TripData(vehicleModel);
        tripData.setStartingTimestamp(doubleRef.element);
        tripData.setTripPoints(linkedHashMap);
        tripData.setOriginalPositionSamplingList(arrayList);
        return tripData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadTripDetail$lambda$0(ArrayList arrayList, List header, List data) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(data, "data");
        arrayList.add(new TripCoordinate(Double.parseDouble((String) data.get(0)), Double.parseDouble((String) data.get(1)), Double.parseDouble((String) data.get(2)), Double.parseDouble((String) data.get(3))));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadTripDetail$lambda$1(Ref.IntRef intRef, Ref.DoubleRef doubleRef, BaseVehicleDataManager baseVehicleDataManager, ArrayList arrayList, Ref.IntRef intRef2, Map map, List header, List data) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(data, "data");
        double d = Double.parseDouble((String) data.get(0));
        if (intRef.element == 0) {
            doubleRef.element = d;
        }
        try {
            Triple<TripCoordinate, TripCoordinate, Integer> tripleFindNearestLocations = baseVehicleDataManager.findNearestLocations(arrayList, intRef2.element, d);
            map.put(Double.valueOf(d), new TripPoint(baseVehicleDataManager.readData(data), baseVehicleDataManager.interpolateGPSLocations(tripleFindNearestLocations.getFirst(), tripleFindNearestLocations.getSecond(), d)));
            intRef2.element = tripleFindNearestLocations.getThird().intValue();
        } catch (RuntimeException e) {
            e.printStackTrace();
        }
        intRef.element++;
        return Unit.INSTANCE;
    }

    static /* synthetic */ Triple findNearestLocations$default(BaseVehicleDataManager baseVehicleDataManager, List list, int i, double d, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findNearestLocations");
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return baseVehicleDataManager.findNearestLocations(list, i, d);
    }

    private final Triple<TripCoordinate, TripCoordinate, Integer> findNearestLocations(List<TripCoordinate> locationArray, int startingIndex, double timestamp) {
        Timber.INSTANCE.d("findNearestLocations: startingIndex: " + startingIndex + ", timestamp: " + timestamp, new Object[0]);
        int size = locationArray.size();
        while (startingIndex < size) {
            TripCoordinate tripCoordinate = locationArray.get(startingIndex);
            if (startingIndex == 0 && tripCoordinate.getTimestamp() >= timestamp) {
                return new Triple<>(tripCoordinate, tripCoordinate, 0);
            }
            if (startingIndex == locationArray.size() - 1) {
                return new Triple<>(tripCoordinate, tripCoordinate, Integer.valueOf(locationArray.size() - 1));
            }
            int i = startingIndex + 1;
            TripCoordinate tripCoordinate2 = locationArray.get(i);
            if (tripCoordinate.getTimestamp() <= timestamp && tripCoordinate2.getTimestamp() >= timestamp) {
                return new Triple<>(tripCoordinate, tripCoordinate2, Integer.valueOf(startingIndex));
            }
            startingIndex = i;
        }
        throw new RuntimeException("out");
    }

    private final TripCoordinate interpolateGPSLocations(TripCoordinate loc1, TripCoordinate loc2, double timestamp) {
        double timestamp2 = loc2.getTimestamp() - loc1.getTimestamp();
        double timestamp3 = timestamp2 != 0.0d ? (timestamp - loc1.getTimestamp()) / timestamp2 : 0.0d;
        return new TripCoordinate(timestamp, loc1.getLatitude() + ((loc2.getLatitude() - loc1.getLatitude()) * timestamp3), loc1.getLongitude() + ((loc2.getLongitude() - loc1.getLongitude()) * timestamp3), loc1.getAltitude() + ((loc2.getAltitude() - loc1.getAltitude()) * timestamp3));
    }

    private final boolean isPermissionGranted(String permission) {
        return ContextCompat.checkSelfPermission(PiaggioApplication.INSTANCE.getInstance(), permission) == 0;
    }

    public final void onDestroy() {
        stopTripRecording();
        cancelScope();
    }
}

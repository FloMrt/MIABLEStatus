package com.piaggio.bike.connection.pmp4;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.ktx.FirebaseCrashlyticsKt;
import com.google.firebase.ktx.Firebase;
import com.hella.pmp3lib.BLE;
import com.piaggio.bike.data.service.VehicleService;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.core.ep.util.FormatXml;
import timber.log.Timber;

/* JADX INFO: compiled from: Pmp4Manager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008f\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001R\u0018\u0000 ²\u00012\u00020\u0001:\u0004²\u0001³\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010C\u001a\u00020@H\u0002J\u0010\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020(H\u0002J\u0010\u0010G\u001a\u00020E2\u0006\u0010F\u001a\u00020(H\u0002J\b\u0010H\u001a\u00020EH\u0002J\b\u0010K\u001a\u00020<H\u0002J\u0010\u0010L\u001a\u00020E2\u0006\u0010M\u001a\u00020\u0019H\u0002J\u0010\u0010N\u001a\u00020E2\u0006\u0010O\u001a\u00020\u0005H\u0002J\u0006\u0010P\u001a\u00020\u0005J\u0010\u0010T\u001a\u00020E2\u0006\u0010U\u001a\u000208H\u0002J\n\u0010V\u001a\u0004\u0018\u000108H\u0002J\u0010\u0010W\u001a\u00020\u00052\u0006\u0010U\u001a\u000208H\u0002J\b\u0010X\u001a\u00020EH\u0002J\u0018\u0010Y\u001a\u00020E2\u0006\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020\u0019H\u0002J\u0006\u0010]\u001a\u00020EJ\b\u0010^\u001a\u00020_H\u0003J\u0010\u0010-\u001a\u00020\u00052\u0006\u0010`\u001a\u00020aH\u0002J\u001e\u0010b\u001a\u00020E2\u0006\u0010c\u001a\u00020\u00192\u0006\u0010d\u001a\u00020%2\u0006\u0010e\u001a\u00020\u0019J\b\u0010f\u001a\u00020EH\u0002J\u0018\u0010g\u001a\u00020E2\u0006\u0010h\u001a\u00020\u00192\u0006\u0010i\u001a\u00020\tH\u0003J\u001e\u0010j\u001a\u00020E2\u0006\u0010h\u001a\u00020\u00192\u0006\u0010i\u001a\u00020\tH\u0083@¢\u0006\u0002\u0010kJ\u0006\u0010l\u001a\u00020EJ\u0006\u0010m\u001a\u00020EJ\u0006\u0010n\u001a\u00020EJ\u000e\u0010o\u001a\u00020EH\u0082@¢\u0006\u0002\u0010pJ\b\u0010q\u001a\u00020EH\u0002J\b\u0010r\u001a\u00020EH\u0002J\b\u0010s\u001a\u00020EH\u0002J\b\u0010t\u001a\u00020EH\u0002J\b\u0010u\u001a\u00020EH\u0002Ju\u0010v\u001a\u00020E2\u0006\u0010w\u001a\u00020x2\n\b\u0002\u0010y\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010z\u001a\u0004\u0018\u0001052\b\b\u0002\u0010{\u001a\u00020\u00052C\b\u0002\u0010|\u001a=\u0012\u0013\u0012\u00110[¢\u0006\f\b~\u0012\b\b\u007f\u0012\u0004\b\b(Z\u0012\u0015\u0012\u0013\u0018\u00010\u0019¢\u0006\f\b~\u0012\b\b\u007f\u0012\u0004\b\b(\\\u0012\u0004\u0012\u00020E\u0018\u00010}j\u0005\u0018\u0001`\u0080\u0001J\t\u0010\u0081\u0001\u001a\u00020EH\u0002J\u0019\u0010\u0082\u0001\u001a\u00020E2\u0007\u0010\u0083\u0001\u001a\u000208H\u0082@¢\u0006\u0003\u0010\u0084\u0001J)\u0010\u0085\u0001\u001a\u00020E2\u0007\u0010\u0083\u0001\u001a\u0002082\u0006\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020\u0019H\u0082@¢\u0006\u0003\u0010\u0086\u0001J\u000f\u0010\u0087\u0001\u001a\u00020EH\u0082@¢\u0006\u0002\u0010pJL\u0010\u0088\u0001\u001a\u00020E2C\b\u0002\u0010|\u001a=\u0012\u0013\u0012\u00110[¢\u0006\f\b~\u0012\b\b\u007f\u0012\u0004\b\b(Z\u0012\u0015\u0012\u0013\u0018\u00010\u0019¢\u0006\f\b~\u0012\b\b\u007f\u0012\u0004\b\b(\\\u0012\u0004\u0012\u00020E\u0018\u00010}j\u0005\u0018\u0001`\u0080\u0001JL\u0010\u0089\u0001\u001a\u00020E2C\b\u0002\u0010|\u001a=\u0012\u0013\u0012\u00110[¢\u0006\f\b~\u0012\b\b\u007f\u0012\u0004\b\b(Z\u0012\u0015\u0012\u0013\u0018\u00010\u0019¢\u0006\f\b~\u0012\b\b\u007f\u0012\u0004\b\b(\\\u0012\u0004\u0012\u00020E\u0018\u00010}j\u0005\u0018\u0001`\u0080\u0001J\u0007\u0010\u008a\u0001\u001a\u00020EJ\t\u0010\u008b\u0001\u001a\u00020EH\u0002J\t\u0010\u008c\u0001\u001a\u00020EH\u0002J\u001b\u0010\u008d\u0001\u001a\u0002052\u0007\u0010\u008e\u0001\u001a\u0002052\u0007\u0010\u008f\u0001\u001a\u000205H\u0002J\u000f\u0010\u0090\u0001\u001a\u00020EH\u0082@¢\u0006\u0002\u0010pJh\u0010\u0091\u0001\u001a\u00020E2\u0007\u0010\u0092\u0001\u001a\u00020\u00192\u0007\u0010\u0093\u0001\u001a\u0002052\b\b\u0002\u0010{\u001a\u00020\u00052C\b\u0002\u0010|\u001a=\u0012\u0013\u0012\u00110[¢\u0006\f\b~\u0012\b\b\u007f\u0012\u0004\b\b(Z\u0012\u0015\u0012\u0013\u0018\u00010\u0019¢\u0006\f\b~\u0012\b\b\u007f\u0012\u0004\b\b(\\\u0012\u0004\u0012\u00020E\u0018\u00010}j\u0005\u0018\u0001`\u0080\u0001JL\u0010\u0094\u0001\u001a\u00020E2C\b\u0002\u0010|\u001a=\u0012\u0013\u0012\u00110[¢\u0006\f\b~\u0012\b\b\u007f\u0012\u0004\b\b(Z\u0012\u0015\u0012\u0013\u0018\u00010\u0019¢\u0006\f\b~\u0012\b\b\u007f\u0012\u0004\b\b(\\\u0012\u0004\u0012\u00020E\u0018\u00010}j\u0005\u0018\u0001`\u0080\u0001JW\u0010\u0095\u0001\u001a\u00020E2\u000e\u0010\u0096\u0001\u001a\t\u0012\u0004\u0012\u00020\u00190\u0097\u00012>\u0010|\u001a:\u0012\u0013\u0012\u00110[¢\u0006\f\b~\u0012\b\b\u007f\u0012\u0004\b\b(Z\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u00190\u0097\u0001¢\u0006\r\b~\u0012\t\b\u007f\u0012\u0005\b\b(\u0098\u0001\u0012\u0004\u0012\u00020E0}JU\u0010\u0099\u0001\u001a\u00020E2\u0007\u0010\u0092\u0001\u001a\u00020\u00192C\b\u0002\u0010|\u001a=\u0012\u0013\u0012\u00110[¢\u0006\f\b~\u0012\b\b\u007f\u0012\u0004\b\b(Z\u0012\u0015\u0012\u0013\u0018\u00010\u0019¢\u0006\f\b~\u0012\b\b\u007f\u0012\u0004\b\b(\\\u0012\u0004\u0012\u00020E\u0018\u00010}j\u0005\u0018\u0001`\u0080\u0001J`\u0010\u009a\u0001\u001a\u00020E2\u0007\u0010\u0092\u0001\u001a\u00020\u00192\t\b\u0002\u0010\u009b\u0001\u001a\u00020\u00052C\b\u0002\u0010|\u001a=\u0012\u0013\u0012\u00110[¢\u0006\f\b~\u0012\b\b\u007f\u0012\u0004\b\b(Z\u0012\u0015\u0012\u0013\u0018\u00010\u0019¢\u0006\f\b~\u0012\b\b\u007f\u0012\u0004\b\b(\\\u0012\u0004\u0012\u00020E\u0018\u00010}j\u0005\u0018\u0001`\u0080\u0001JO\u0010\u009c\u0001\u001a\u00020E2\u0007\u0010\u0092\u0001\u001a\u00020\u00192;\b\u0002\u0010|\u001a5\u0012\u0013\u0012\u00110[¢\u0006\f\b~\u0012\b\b\u007f\u0012\u0004\b\b(Z\u0012\u0014\u0012\u00120\u0019¢\u0006\r\b~\u0012\t\b\u007f\u0012\u0005\b\b(\u009d\u0001\u0012\u0004\u0012\u00020E\u0018\u00010}H\u0002Jº\u0001\u0010\u009e\u0001\u001a\u00020E2\u000e\u0010\u0098\u0001\u001a\t\u0012\u0004\u0012\u00020\u00190\u0097\u00012W\u0010\u009f\u0001\u001aR\u0012\u0014\u0012\u00120%¢\u0006\r\b~\u0012\t\b\u007f\u0012\u0005\b\b(¡\u0001\u0012\u0014\u0012\u00120%¢\u0006\r\b~\u0012\t\b\u007f\u0012\u0005\b\b(¢\u0001\u0012\u0016\u0012\u0014\u0018\u00010\u0019¢\u0006\r\b~\u0012\t\b\u007f\u0012\u0005\b\b(\u0092\u0001\u0012\u0004\u0012\u00020E0 \u0001j\u0003`£\u00012H\u0010¤\u0001\u001aC\u0012\u0015\u0012\u0013\u0018\u00010[¢\u0006\f\b~\u0012\b\b\u007f\u0012\u0004\b\b(Z\u0012\u001d\u0012\u001b\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0097\u0001¢\u0006\r\b~\u0012\t\b\u007f\u0012\u0005\b\b(¥\u0001\u0012\u0004\u0012\u00020E0}j\u0003`¦\u0001J\t\u0010§\u0001\u001a\u00020EH\u0002J3\u0010¨\u0001\u001a\u00020E2\u0006\u0010z\u001a\u0002052\u0007\u0010©\u0001\u001a\u00020%2\u0019\b\u0002\u0010|\u001a\u0013\u0012\u0006\u0012\u0004\u0018\u00010[\u0012\u0004\u0012\u00020E\u0018\u00010ª\u0001J\\\u0010«\u0001\u001a\u00020E2\u0006\u0010w\u001a\u00020x2\b\u0010z\u001a\u0004\u0018\u0001052A\u0010|\u001a=\u0012\u0013\u0012\u00110[¢\u0006\f\b~\u0012\b\b\u007f\u0012\u0004\b\b(Z\u0012\u0015\u0012\u0013\u0018\u00010\u0019¢\u0006\f\b~\u0012\b\b\u007f\u0012\u0004\b\b(\\\u0012\u0004\u0012\u00020E\u0018\u00010}j\u0005\u0018\u0001`\u0080\u0001J\t\u0010¬\u0001\u001a\u00020\u0005H\u0002J\u0010\u0010\u00ad\u0001\u001a\u00030®\u0001H\u0086@¢\u0006\u0002\u0010pJ\u0010\u0010¯\u0001\u001a\u00030®\u0001H\u0086@¢\u0006\u0002\u0010pJ#\u0010°\u0001\u001a\u00030®\u00012\u0007\u0010\u0092\u0001\u001a\u00020\u00192\u0007\u0010\u009b\u0001\u001a\u00020\u0005H\u0086@¢\u0006\u0003\u0010±\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010&\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010(0(0'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010*\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u001a\u0010-\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00106\u001a\b\u0012\u0004\u0012\u00020807X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020<X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020>X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020@X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000RN\u0010I\u001aB\u0012\f\u0012\n )*\u0004\u0018\u00010\u00190\u0019\u0012\f\u0012\n )*\u0004\u0018\u00010\u00050\u0005 )* \u0012\f\u0012\n )*\u0004\u0018\u00010\u00190\u0019\u0012\f\u0012\n )*\u0004\u0018\u00010\u00050\u0005\u0018\u00010J0JX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010Q\u001a\u00020R8\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010S¨\u0006´\u0001"}, d2 = {"Lcom/piaggio/bike/connection/pmp4/PMP4Manager;", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "simulated", "", "<init>", "(Landroid/content/Context;Z)V", "bluetoothAdapter", "Landroid/bluetooth/BluetoothAdapter;", "dbcParser", "Lcom/piaggio/bike/connection/pmp4/DBCParser;", "canParser", "Lcom/piaggio/bike/connection/pmp4/CANParser;", "getCanParser", "()Lcom/piaggio/bike/connection/pmp4/CANParser;", "setCanParser", "(Lcom/piaggio/bike/connection/pmp4/CANParser;)V", "bluetoothSocket", "Landroid/bluetooth/BluetoothSocket;", "outStream", "Ljava/io/OutputStream;", "inStream", "Ljava/io/InputStream;", "deviceAddress", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/piaggio/bike/connection/pmp4/PMP4Listener;", "getListener", "()Lcom/piaggio/bike/connection/pmp4/PMP4Listener;", "setListener", "(Lcom/piaggio/bike/connection/pmp4/PMP4Listener;)V", "ftpManager", "Lcom/piaggio/bike/connection/pmp4/FTPManager;", "isConnecting", "Ljava/util/concurrent/atomic/AtomicBoolean;", "connectAttempts", "", "serviceMode", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/piaggio/bike/connection/pmp4/PMP4Manager$ServiceMode;", "kotlin.jvm.PlatformType", "liveTrackingOn", "getLiveTrackingOn", "()Ljava/lang/Boolean;", "isConnected", "()Z", "setConnected", "(Z)V", "liveTrackingMonitorJob", "Lkotlinx/coroutines/Job;", "currentRetrievingJob", "pendingNaviPayload", "", "commandQueue", "", "Lcom/piaggio/bike/connection/pmp4/PMP4CommandEntry;", "isProcessing", "noDataReceivedCounter", "singleThreadDispatcher", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "coroutineExceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "released", "receiverRegistered", "newManagerScope", "enterServiceMode", "", "mode", "exitServiceMode", "serviceModeUnknown", "reportedThreadingViolations", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "newCommandDispatcher", "assertOnDispatcher", "field", "setProcessing", "value", "getLiveTrackingState", "bluetoothConnectionReceiver", "com/piaggio/bike/connection/pmp4/PMP4Manager$bluetoothConnectionReceiver$1", "Lcom/piaggio/bike/connection/pmp4/PMP4Manager$bluetoothConnectionReceiver$1;", "enqueueCommand", FormatXml.ATOM_ENTRY, "peekCommand", "dequeueIfHead", "clearCommandQueue", "failAllPendingCommands", "error", "Lcom/piaggio/bike/connection/pmp4/PMP4Error;", "response", "searchDevice", "checkPairedDevices", "Lcom/piaggio/bike/connection/pmp4/PMP4DiscoveryResult;", DeviceRequestsHelper.DEVICE_INFO_DEVICE, "Landroid/bluetooth/BluetoothDevice;", "connect", "macAddress", VehicleService.EXTRA_DBC_RESOURCE_ID, "dbcFileName", "internalConnect", "attemptBluetoothConnectionAsync", "address", "adapter", "connectSocketWithRetries", "(Ljava/lang/String;Landroid/bluetooth/BluetoothAdapter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disconnect", "reconnect", "reset", "internalDisconnect", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closeSocketAndStreams", "release", "ensureScopeActive", "registerConnectionReceiver", "unregisterConnectionReceiver", "sendCommand", BLE.MusicManagement.NAME, "Lcom/piaggio/bike/connection/pmp4/PMP4Command;", "extra", "payload", "processNext", "callback", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "Lcom/piaggio/bike/connection/pmp4/PMP4Callback;", "processNextCommand", "processNextCommandInternal", "commandEntry", "(Lcom/piaggio/bike/connection/pmp4/PMP4CommandEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCommandResponse", "(Lcom/piaggio/bike/connection/pmp4/PMP4CommandEntry;Lcom/piaggio/bike/connection/pmp4/PMP4Error;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "completePendingRealOff", "readVehicleInfo", "setBikeTime", "startLiveTracking", "startLiveTrackingMonitoring", "stopLiveTrackingMonitoring", "removeUnwantedSequence", "data", "unwantedSequence", "monitorLiveTrackingLoop", "storeFile", "fileName", "fileContent", "getFileList", "listTelemetryFiles", "circuitNames", "", "fileNames", "deleteFile", "retrieveFile", "expectsBinaryResponse", "retrieveAndConvertMF4File", "filePath", "retrieveAndConvertMultipleFiles", "onProgress", "Lkotlin/Function3;", "current", "total", "Lcom/piaggio/bike/connection/pmp4/PMP4FileRetrievingProgressCallback;", "onComplete", "paths", "Lcom/piaggio/bike/connection/pmp4/PMP4FileRetrievingCompletionCallback;", "cancelRetrievingJob", "sendNaviData", "size", "Lkotlin/Function1;", "sendIAPCommand", "hasBluetoothPermissionsForConnection", "awaitReadVehicleInfo", "Lcom/piaggio/bike/connection/pmp4/PMP4Manager$Companion$PMP4CommandResponse;", "awaitGetFileList", "awaitRetrieveFile", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "ServiceMode", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PMP4Manager {
    private static final int BUFFER_SIZE = 1024;
    private static final String DEVICE_NAME_PREFIX = "PMP_";
    private static final String DISPATCHER_THREAD_NAME = "PMP4-command";
    private static final long REAL_OFF_ACK_TIMEOUT_MS = 22000;
    private BluetoothAdapter bluetoothAdapter;
    private final PMP4Manager$bluetoothConnectionReceiver$1 bluetoothConnectionReceiver;
    private volatile BluetoothSocket bluetoothSocket;
    private CANParser canParser;
    private final List<PMP4CommandEntry> commandQueue;
    private int connectAttempts;
    private final Context context;
    private final CoroutineExceptionHandler coroutineExceptionHandler;
    private Job currentRetrievingJob;
    private DBCParser dbcParser;
    private String deviceAddress;
    private FTPManager ftpManager;
    private volatile InputStream inStream;
    private volatile boolean isConnected;
    private final AtomicBoolean isConnecting;
    private volatile boolean isProcessing;
    private PMP4Listener listener;
    private Job liveTrackingMonitorJob;
    private int noDataReceivedCounter;
    private volatile OutputStream outStream;
    private final AtomicReference<byte[]> pendingNaviPayload;
    private volatile boolean receiverRegistered;
    private volatile boolean released;
    private final ConcurrentHashMap.KeySetView<String, Boolean> reportedThreadingViolations;
    private CoroutineScope scope;
    private final AtomicReference<ServiceMode> serviceMode;
    private final boolean simulated;
    private ExecutorCoroutineDispatcher singleThreadDispatcher;
    private static final UUID UUID_SPP = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB");

    /* JADX INFO: compiled from: Pmp4Manager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/piaggio/bike/connection/pmp4/PMP4Manager$ServiceMode;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "NONE", "LIVE_TRACKING", "FTP", "IAP", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private enum ServiceMode {
        UNKNOWN,
        NONE,
        LIVE_TRACKING,
        FTP,
        IAP;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ServiceMode> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Pmp4Manager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ServiceMode.values().length];
            try {
                iArr[ServiceMode.LIVE_TRACKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ServiceMode.UNKNOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PMP4Command.values().length];
            try {
                iArr2[PMP4Command.FTP.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PMP4Command.QUIT_FTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[PMP4Command.IAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PMP4Command.QUIT_IAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PMP4Command.REAL_ON.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[PMP4Command.REAL_OFF.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.connection.pmp4.PMP4Manager$connectSocketWithRetries$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Pmp4Manager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.connection.pmp4.PMP4Manager", f = "Pmp4Manager.kt", i = {0, 0, 0, 1, 1, 1}, l = {934, 935}, m = "connectSocketWithRetries", n = {"address", "adapter", "e", "address", "adapter", "e"}, nl = {935, 936}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 2)
    static final class C03581 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C03581(Continuation<? super C03581> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PMP4Manager.this.connectSocketWithRetries(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.connection.pmp4.PMP4Manager$monitorLiveTrackingLoop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Pmp4Manager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.connection.pmp4.PMP4Manager", f = "Pmp4Manager.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6}, l = {1689, 1713, 1738, 1752, 1767, 1776, 1789}, m = "monitorLiveTrackingLoop", n = {"buffer", "inputBuffer", "unwantedSequences", "data", "pendingRealOff", "dataAsText", "messageSize", "completedByRealOffAck", "realOffPendingSinceMs", "bytesRead", "okIndex", "koIndex", "ackIndex", "isAckOk", "buffer", "inputBuffer", "unwantedSequences", "data", "pendingRealOff", "dataAsText", "messageSize", "completedByRealOffAck", "realOffPendingSinceMs", "bytesRead", "okIndex", "koIndex", "ackIndex", "pendingForMs", "buffer", "inputBuffer", "unwantedSequences", "data", "pendingRealOff", "message", "liveData", "messageSize", "completedByRealOffAck", "realOffPendingSinceMs", "bytesRead", TypedValues.CycleType.S_WAVE_OFFSET, "buffer", "inputBuffer", "unwantedSequences", "messageSize", "completedByRealOffAck", "realOffPendingSinceMs", "bytesRead", "buffer", "inputBuffer", "unwantedSequences", "messageSize", "completedByRealOffAck", "realOffPendingSinceMs", "buffer", "inputBuffer", "unwantedSequences", "messageSize", "completedByRealOffAck", "realOffPendingSinceMs", "strayBytes", "buffer", "inputBuffer", "unwantedSequences", "messageSize", "completedByRealOffAck", "realOffPendingSinceMs"}, nl = {1694, 1718, 1745, 1753, 1768, 1777, 1792}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "J$0", "I$2", "I$3", "I$4", "I$5", "I$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "J$0", "I$2", "I$3", "I$4", "I$5", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "J$0", "I$2", "I$3", "L$0", "L$1", "L$2", "I$0", "I$1", "J$0", "I$2", "L$0", "L$1", "L$2", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "I$0", "I$1", "J$0", "I$2", "L$0", "L$1", "L$2", "I$0", "I$1", "J$0"}, v = 2)
    static final class C03601 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C03601(Continuation<? super C03601> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PMP4Manager.this.monitorLiveTrackingLoop(this);
        }
    }

    /* JADX WARN: Type inference failed for: r2v13, types: [com.piaggio.bike.connection.pmp4.PMP4Manager$bluetoothConnectionReceiver$1] */
    public PMP4Manager(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.simulated = z;
        this.bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        this.dbcParser = new DBCParser();
        this.canParser = new CANParser();
        this.isConnecting = new AtomicBoolean(false);
        this.serviceMode = new AtomicReference<>(ServiceMode.UNKNOWN);
        this.pendingNaviPayload = new AtomicReference<>(null);
        this.commandQueue = new ArrayList();
        this.singleThreadDispatcher = newCommandDispatcher();
        this.coroutineExceptionHandler = new PMP4Manager$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.INSTANCE);
        this.scope = newManagerScope();
        this.reportedThreadingViolations = ConcurrentHashMap.newKeySet();
        this.bluetoothConnectionReceiver = new BroadcastReceiver() { // from class: com.piaggio.bike.connection.pmp4.PMP4Manager$bluetoothConnectionReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                String action = intent.getAction();
                BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                Timber.INSTANCE.d("PMP4: Bluetooth device action: " + (Intrinsics.areEqual(action, "android.bluetooth.device.action.ACL_CONNECTED") ? "CONNECTED" : "DISCONNECTED") + Edm.DELIMITER, new Object[0]);
                if (bluetoothDevice == null || !Intrinsics.areEqual(bluetoothDevice.getAddress(), this.this$0.deviceAddress)) {
                    return;
                }
                if (Intrinsics.areEqual(action, "android.bluetooth.device.action.ACL_DISCONNECTED")) {
                    Timber.INSTANCE.d("PMP4 device disconnected.", new Object[0]);
                    PMP4Listener listener = this.this$0.getListener();
                    if (listener != null) {
                        listener.onDeviceDisconnected();
                    }
                    this.this$0.closeSocketAndStreams();
                    this.this$0.ensureScopeActive();
                    BuildersKt__Builders_commonKt.launch$default(this.this$0.scope, null, null, new PMP4Manager$bluetoothConnectionReceiver$1$onReceive$1(this.this$0, null), 3, null);
                    return;
                }
                if (Intrinsics.areEqual(action, "android.bluetooth.device.action.ACL_CONNECTED")) {
                    Timber.INSTANCE.d("PMP4 device connected.", new Object[0]);
                    this.this$0.ensureScopeActive();
                    BuildersKt__Builders_commonKt.launch$default(this.this$0.scope, null, null, new PMP4Manager$bluetoothConnectionReceiver$1$onReceive$2(this.this$0, null), 3, null);
                }
            }
        };
        registerConnectionReceiver();
    }

    public /* synthetic */ PMP4Manager(Context context, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? false : z);
    }

    public final CANParser getCanParser() {
        return this.canParser;
    }

    public final void setCanParser(CANParser cANParser) {
        Intrinsics.checkNotNullParameter(cANParser, "<set-?>");
        this.canParser = cANParser;
    }

    public final PMP4Listener getListener() {
        return this.listener;
    }

    public final void setListener(PMP4Listener pMP4Listener) {
        this.listener = pMP4Listener;
    }

    public final Boolean getLiveTrackingOn() {
        ServiceMode serviceMode = this.serviceMode.get();
        int i = serviceMode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[serviceMode.ordinal()];
        if (i != 1) {
            return i != 2 ? false : null;
        }
        return true;
    }

    /* JADX INFO: renamed from: isConnected, reason: from getter */
    public final boolean getIsConnected() {
        return this.isConnected;
    }

    public final void setConnected(boolean z) {
        this.isConnected = z;
    }

    private final CoroutineScope newManagerScope() {
        return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(this.singleThreadDispatcher).plus(this.coroutineExceptionHandler));
    }

    private final void enterServiceMode(ServiceMode mode) {
        ServiceMode andSet = this.serviceMode.getAndSet(mode);
        if (andSet != mode) {
            Timber.INSTANCE.d("[PMP4 Mode] " + andSet + " -> " + mode, new Object[0]);
        }
        if (mode == ServiceMode.LIVE_TRACKING) {
            startLiveTrackingMonitoring();
        }
    }

    private final void exitServiceMode(ServiceMode mode) {
        if (PMP4Manager$$ExternalSyntheticBackportWithForwarding0.m(this.serviceMode, mode, ServiceMode.NONE)) {
            Timber.INSTANCE.d("[PMP4 Mode] " + mode + " -> " + ServiceMode.NONE, new Object[0]);
        }
    }

    private final void serviceModeUnknown() {
        ServiceMode andSet = this.serviceMode.getAndSet(ServiceMode.UNKNOWN);
        if (andSet != ServiceMode.UNKNOWN) {
            Timber.INSTANCE.d("[PMP4 Mode] " + andSet + " -> " + ServiceMode.UNKNOWN + " (mode command failed)", new Object[0]);
        }
    }

    private final ExecutorCoroutineDispatcher newCommandDispatcher() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.piaggio.bike.connection.pmp4.PMP4Manager$$ExternalSyntheticLambda6
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return PMP4Manager.newCommandDispatcher$lambda$0(runnable);
            }
        });
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        return ExecutorsKt.from(executorServiceNewSingleThreadExecutor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread newCommandDispatcher$lambda$0(Runnable runnable) {
        return new Thread(runnable, DISPATCHER_THREAD_NAME);
    }

    private final void assertOnDispatcher(String field) {
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (!StringsKt.startsWith$default(name, DISPATCHER_THREAD_NAME, false, 2, (Object) null) && this.reportedThreadingViolations.add(field)) {
            String str = "[PMP4] '" + field + "' was written on " + threadCurrentThread.getName() + ", but PMP4 command state must only be written on PMP4-command. The skip guards in processNextCommandInternal assume this and are not otherwise synchronized.";
            IllegalStateException illegalStateException = new IllegalStateException(str);
            Timber.INSTANCE.e(illegalStateException, str, new Object[0]);
            FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).recordException(illegalStateException);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setProcessing(boolean value) {
        assertOnDispatcher("isProcessing");
        this.isProcessing = value;
    }

    public final boolean getLiveTrackingState() {
        Boolean liveTrackingOn = getLiveTrackingOn();
        if (liveTrackingOn != null) {
            return liveTrackingOn.booleanValue();
        }
        return false;
    }

    private final void enqueueCommand(PMP4CommandEntry entry) {
        synchronized (this.commandQueue) {
            this.commandQueue.add(entry);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PMP4CommandEntry peekCommand() {
        PMP4CommandEntry pMP4CommandEntry;
        synchronized (this.commandQueue) {
            pMP4CommandEntry = (PMP4CommandEntry) CollectionsKt.firstOrNull((List) this.commandQueue);
        }
        return pMP4CommandEntry;
    }

    private final boolean dequeueIfHead(PMP4CommandEntry entry) {
        boolean z;
        synchronized (this.commandQueue) {
            z = false;
            if (CollectionsKt.firstOrNull((List) this.commandQueue) == entry) {
                this.commandQueue.remove(0);
                z = true;
            }
        }
        return z;
    }

    private final void clearCommandQueue() {
        synchronized (this.commandQueue) {
            this.commandQueue.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void failAllPendingCommands(PMP4Error error, String response) {
        synchronized (this.commandQueue) {
            if (this.commandQueue.isEmpty()) {
                return;
            }
            List<PMP4CommandEntry> list = CollectionsKt.toList(this.commandQueue);
            this.commandQueue.clear();
            Timber.INSTANCE.w("[PMP4 process] Failing " + list.size() + " pending command(s) (" + error.getDescription() + "): " + response, new Object[0]);
            for (PMP4CommandEntry pMP4CommandEntry : list) {
                try {
                    Function2<PMP4Error, String, Unit> callback = pMP4CommandEntry.getCallback();
                    if (callback != null) {
                        callback.invoke(error, response);
                    }
                } catch (Exception e) {
                    Timber.INSTANCE.e(e, "[PMP4 process] Callback for " + pMP4CommandEntry.getCommand() + " threw while failing pending commands", new Object[0]);
                }
            }
        }
    }

    public final void searchDevice() {
        PMP4DiscoveryResult pMP4DiscoveryResultCheckPairedDevices = checkPairedDevices();
        if (pMP4DiscoveryResultCheckPairedDevices instanceof PMP4DiscoveryResult.Success) {
            PMP4DiscoveryResult.Success success = (PMP4DiscoveryResult.Success) pMP4DiscoveryResultCheckPairedDevices;
            this.deviceAddress = success.getDeviceAddress();
            PMP4Listener pMP4Listener = this.listener;
            if (pMP4Listener != null) {
                pMP4Listener.onDeviceFound(success.getDeviceAddress(), PMP4Error.NO_ERROR);
                return;
            }
            return;
        }
        if (!(pMP4DiscoveryResultCheckPairedDevices instanceof PMP4DiscoveryResult.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        PMP4Listener pMP4Listener2 = this.listener;
        if (pMP4Listener2 != null) {
            pMP4Listener2.onDeviceFound(null, ((PMP4DiscoveryResult.Error) pMP4DiscoveryResultCheckPairedDevices).getErrorType());
        }
    }

    private final PMP4DiscoveryResult checkPairedDevices() {
        Set<BluetoothDevice> bondedDevices;
        BluetoothAdapter bluetoothAdapter = this.bluetoothAdapter;
        if (bluetoothAdapter == null || (bluetoothAdapter != null && !bluetoothAdapter.isEnabled())) {
            Timber.INSTANCE.e("Bluetooth is disabled.", new Object[0]);
            return new PMP4DiscoveryResult.Error(PMP4Error.BLUETOOTH_DISABLED);
        }
        if (!hasBluetoothPermissionsForConnection()) {
            Timber.INSTANCE.e("Missing Bluetooth permissions for accessing paired devices", new Object[0]);
            return new PMP4DiscoveryResult.Error(PMP4Error.MISSING_PERMISSION);
        }
        try {
            BluetoothAdapter bluetoothAdapter2 = this.bluetoothAdapter;
            BluetoothDevice bluetoothDevice = null;
            Object obj = null;
            bluetoothDevice = null;
            if (bluetoothAdapter2 != null && (bondedDevices = bluetoothAdapter2.getBondedDevices()) != null) {
                for (Object obj2 : bondedDevices) {
                    BluetoothDevice bluetoothDevice2 = (BluetoothDevice) obj2;
                    String name = bluetoothDevice2.getName();
                    if (name != null && StringsKt.startsWith$default(name, DEVICE_NAME_PREFIX, false, 2, (Object) null)) {
                        Intrinsics.checkNotNull(bluetoothDevice2);
                        if (isConnected(bluetoothDevice2)) {
                            obj = obj2;
                            break;
                        }
                    }
                }
                bluetoothDevice = (BluetoothDevice) obj;
            }
            if (bluetoothDevice != null) {
                Timber.INSTANCE.d("Paired PMP4 device found: " + bluetoothDevice.getName() + " " + bluetoothDevice.getAddress() + Edm.DELIMITER, new Object[0]);
                String address = bluetoothDevice.getAddress();
                Intrinsics.checkNotNullExpressionValue(address, "getAddress(...)");
                return new PMP4DiscoveryResult.Success(address);
            }
            Timber.INSTANCE.d("No paired PMP4 devices found with name PMP_", new Object[0]);
            return new PMP4DiscoveryResult.Error(PMP4Error.DEVICE_NOT_PAIRED);
        } catch (SecurityException e) {
            Timber.INSTANCE.e("Permission denied for accessing paired devices: " + e.getMessage(), new Object[0]);
            return new PMP4DiscoveryResult.Error(PMP4Error.SECURITY_EXCEPTION);
        }
    }

    private final boolean isConnected(BluetoothDevice device) {
        try {
            Method method = device.getClass().getMethod("isConnected", null);
            Intrinsics.checkNotNullExpressionValue(method, "getMethod(...)");
            Object objInvoke = method.invoke(device, null);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            return ((Boolean) objInvoke).booleanValue();
        } catch (Exception e) {
            Timber.INSTANCE.e("Error trying to check if PMP4 paired device is connected\n" + e.getMessage(), new Object[0]);
            return false;
        }
    }

    public final void connect(String macAddress, int dbcResourceId, String dbcFileName) {
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        Intrinsics.checkNotNullParameter(dbcFileName, "dbcFileName");
        if (this.isConnecting.get() || this.isConnected) {
            Timber.INSTANCE.d("[Conn] Connection already in progress or established. Skipping connect.", new Object[0]);
        } else {
            ensureScopeActive();
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C03571(dbcResourceId, dbcFileName, macAddress, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.connection.pmp4.PMP4Manager$connect$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Pmp4Manager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.connection.pmp4.PMP4Manager$connect$1", f = "Pmp4Manager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C03571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $dbcFileName;
        final /* synthetic */ int $dbcResourceId;
        final /* synthetic */ String $macAddress;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03571(int i, String str, String str2, Continuation<? super C03571> continuation) {
            super(2, continuation);
            this.$dbcResourceId = i;
            this.$dbcFileName = str;
            this.$macAddress = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PMP4Manager.this.new C03571(this.$dbcResourceId, this.$dbcFileName, this.$macAddress, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C03571) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    InputStream inputStreamOpenRawResource = PMP4Manager.this.context.getResources().openRawResource(this.$dbcResourceId);
                    Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
                    Reader inputStreamReader = new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8);
                    BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                    try {
                        String text = TextStreamsKt.readText(bufferedReader);
                        CloseableKt.closeFinally(bufferedReader, null);
                        Timber.INSTANCE.d("[PMP4] Successfully read DBC file: " + this.$dbcFileName, new Object[0]);
                        PMP4Manager.this.getCanParser().registerMessages(PMP4Manager.this.dbcParser.parseDBC(text));
                        Handler handler = new Handler(Looper.getMainLooper());
                        final PMP4Manager pMP4Manager = PMP4Manager.this;
                        final String str = this.$macAddress;
                        handler.post(new Runnable() { // from class: com.piaggio.bike.connection.pmp4.PMP4Manager$connect$1$$ExternalSyntheticLambda2
                            @Override // java.lang.Runnable
                            public final void run() {
                                PMP4Manager.C03571.invokeSuspend$lambda$3(pMP4Manager, str);
                            }
                        });
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(bufferedReader, th);
                            throw th2;
                        }
                    }
                } catch (Resources.NotFoundException unused) {
                    Timber.INSTANCE.e("[PMP4] DBC resource with ID " + this.$dbcResourceId + " not found.", new Object[0]);
                    Handler handler2 = new Handler(Looper.getMainLooper());
                    final PMP4Manager pMP4Manager2 = PMP4Manager.this;
                    handler2.post(new Runnable() { // from class: com.piaggio.bike.connection.pmp4.PMP4Manager$connect$1$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            PMP4Manager.C03571.invokeSuspend$lambda$1(pMP4Manager2);
                        }
                    });
                    return Unit.INSTANCE;
                } catch (IOException e) {
                    Timber.INSTANCE.e("[PMP4] Error reading DBC file: " + this.$dbcFileName + ". " + e.getLocalizedMessage(), new Object[0]);
                    Handler handler3 = new Handler(Looper.getMainLooper());
                    final PMP4Manager pMP4Manager3 = PMP4Manager.this;
                    handler3.post(new Runnable() { // from class: com.piaggio.bike.connection.pmp4.PMP4Manager$connect$1$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            PMP4Manager.C03571.invokeSuspend$lambda$2(pMP4Manager3);
                        }
                    });
                    return Unit.INSTANCE;
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(PMP4Manager pMP4Manager) {
            PMP4Listener listener = pMP4Manager.getListener();
            if (listener != null) {
                listener.onConnectionFailed(PMP4Error.INVALID_DBC_FILE);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$2(PMP4Manager pMP4Manager) {
            PMP4Listener listener = pMP4Manager.getListener();
            if (listener != null) {
                listener.onConnectionFailed(PMP4Error.INVALID_DBC_FILE);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$3(PMP4Manager pMP4Manager, String str) {
            pMP4Manager.deviceAddress = str;
            pMP4Manager.internalConnect();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void internalConnect() {
        if (this.isConnecting.get() || this.isConnected) {
            Timber.INSTANCE.d("PMP4 Connection already in progress or established. Skipping connect.", new Object[0]);
            return;
        }
        BluetoothAdapter bluetoothAdapter = this.bluetoothAdapter;
        if (bluetoothAdapter != null) {
            String str = this.deviceAddress;
            if (str != null) {
                attemptBluetoothConnectionAsync(str, bluetoothAdapter);
                return;
            }
            return;
        }
        if (this.deviceAddress == null) {
            Timber.INSTANCE.e("PMP4 Device address not set", new Object[0]);
            PMP4Listener pMP4Listener = this.listener;
            if (pMP4Listener != null) {
                pMP4Listener.onConnectionFailed(PMP4Error.DEVICE_NOT_PAIRED);
                return;
            }
            return;
        }
        Timber.INSTANCE.e("Bluetooth adapter is null", new Object[0]);
        PMP4Listener pMP4Listener2 = this.listener;
        if (pMP4Listener2 != null) {
            pMP4Listener2.onConnectionFailed(PMP4Error.BLUETOOTH_DISABLED);
        }
    }

    private final void attemptBluetoothConnectionAsync(String address, BluetoothAdapter adapter) {
        if (this.isConnecting.get() || this.isConnected) {
            Timber.INSTANCE.d("[Conn] Connection already in progress or established. Skipping connect.", new Object[0]);
            return;
        }
        if (!hasBluetoothPermissionsForConnection()) {
            Timber.INSTANCE.w("Missing Bluetooth permissions for connecting", new Object[0]);
            PMP4Listener pMP4Listener = this.listener;
            if (pMP4Listener != null) {
                pMP4Listener.onConnectionFailed(PMP4Error.MISSING_PERMISSION);
                return;
            }
            return;
        }
        if (!adapter.isEnabled()) {
            PMP4Listener pMP4Listener2 = this.listener;
            if (pMP4Listener2 != null) {
                pMP4Listener2.onConnectionFailed(PMP4Error.BLUETOOTH_DISABLED);
                return;
            }
            return;
        }
        if (this.simulated) {
            PMP4Listener pMP4Listener3 = this.listener;
            if (pMP4Listener3 != null) {
                pMP4Listener3.onDeviceConnected(address);
                return;
            }
            return;
        }
        ensureScopeActive();
        if (!this.isConnecting.compareAndSet(false, true)) {
            Timber.INSTANCE.d("[Conn] Another connection attempt claimed the slot first. Skipping connect.", new Object[0]);
        } else if (!this.isConnected) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(address, adapter, null), 3, null);
        } else {
            this.isConnecting.set(false);
            Timber.INSTANCE.d("[Conn] Already connected. Releasing claim and skipping connect.", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.connection.pmp4.PMP4Manager$attemptBluetoothConnectionAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: Pmp4Manager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.connection.pmp4.PMP4Manager$attemptBluetoothConnectionAsync$1", f = "Pmp4Manager.kt", i = {}, l = {874}, m = "invokeSuspend", n = {}, nl = {877}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BluetoothAdapter $adapter;
        final /* synthetic */ String $address;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, BluetoothAdapter bluetoothAdapter, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$address = str;
            this.$adapter = bluetoothAdapter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PMP4Manager.this.new AnonymousClass1(this.$address, this.$adapter, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object, kotlin.Unit] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Timber.INSTANCE.d("[Conn] connect slot claimed", new Object[0]);
                    this.label = 1;
                    if (PMP4Manager.this.connectSocketWithRetries(this.$address, this.$adapter, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Timber.INSTANCE.d("[Conn] releasing connect slot", new Object[0]);
                PMP4Manager.this.isConnecting.set(false);
                this = Unit.INSTANCE;
                return this;
            } catch (Throwable th) {
                Timber.INSTANCE.d("[Conn] releasing connect slot", new Object[0]);
                PMP4Manager.this.isConnecting.set(false);
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x011f, code lost:
    
        if (connectSocketWithRetries(r12, r13, r14) == r1) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object connectSocketWithRetries(final String str, BluetoothAdapter bluetoothAdapter, Continuation<? super Unit> continuation) {
        C03581 c03581;
        Exception exc;
        if (continuation instanceof C03581) {
            c03581 = (C03581) continuation;
            if ((c03581.label & Integer.MIN_VALUE) != 0) {
                c03581.label -= Integer.MIN_VALUE;
            } else {
                c03581 = new C03581(continuation);
            }
        } else {
            c03581 = new C03581(continuation);
        }
        C03581 c03582 = c03581;
        Object obj = c03582.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03582.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                BluetoothDevice remoteDevice = bluetoothAdapter.getRemoteDevice(str);
                Intrinsics.checkNotNullExpressionValue(remoteDevice, "getRemoteDevice(...)");
                BluetoothSocket bluetoothSocketCreateRfcommSocketToServiceRecord = remoteDevice.createRfcommSocketToServiceRecord(UUID_SPP);
                this.bluetoothSocket = bluetoothSocketCreateRfcommSocketToServiceRecord;
                bluetoothSocketCreateRfcommSocketToServiceRecord.connect();
                InputStream inputStream = bluetoothSocketCreateRfcommSocketToServiceRecord.getInputStream();
                OutputStream outputStream = bluetoothSocketCreateRfcommSocketToServiceRecord.getOutputStream();
                this.inStream = inputStream;
                this.outStream = outputStream;
                this.isConnected = true;
                Timber.INSTANCE.d("[Conn] connected set to true", new Object[0]);
                this.connectAttempts = 0;
                Intrinsics.checkNotNull(outputStream);
                Intrinsics.checkNotNull(inputStream);
                this.ftpManager = new FTPManager(outputStream, inputStream, false, 4, null);
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.piaggio.bike.connection.pmp4.PMP4Manager$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        PMP4Manager.connectSocketWithRetries$lambda$0(this.f$0, str);
                    }
                });
            } catch (Exception e) {
                exc = e;
                Timber.INSTANCE.e("PMP4 Connection failed: " + exc.getMessage(), new Object[0]);
                try {
                    BluetoothSocket bluetoothSocket = this.bluetoothSocket;
                    if (bluetoothSocket != null) {
                        bluetoothSocket.close();
                    }
                } catch (Exception e2) {
                    Timber.INSTANCE.e("Failed to close socket after connection failure: " + e2.getMessage(), new Object[0]);
                }
                this.bluetoothSocket = null;
                int i2 = this.connectAttempts;
                if (i2 < 3) {
                    this.connectAttempts = i2 + 1;
                    c03582.L$0 = str;
                    c03582.L$1 = bluetoothAdapter;
                    c03582.L$2 = SpillingKt.nullOutSpilledVariable(exc);
                    c03582.label = 1;
                    if (DelayKt.delay(2000L, c03582) != coroutine_suspended) {
                        c03582.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        c03582.L$1 = SpillingKt.nullOutSpilledVariable(bluetoothAdapter);
                        c03582.L$2 = SpillingKt.nullOutSpilledVariable(exc);
                        c03582.label = 2;
                    }
                    return coroutine_suspended;
                }
                this.connectAttempts = 0;
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.piaggio.bike.connection.pmp4.PMP4Manager$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        PMP4Manager.connectSocketWithRetries$lambda$1(this.f$0);
                    }
                });
            }
            return Unit.INSTANCE;
        }
        if (i == 1) {
            Exception exc2 = (Exception) c03582.L$2;
            bluetoothAdapter = (BluetoothAdapter) c03582.L$1;
            String str2 = (String) c03582.L$0;
            ResultKt.throwOnFailure(obj);
            exc = exc2;
            str = str2;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        c03582.L$0 = SpillingKt.nullOutSpilledVariable(str);
        c03582.L$1 = SpillingKt.nullOutSpilledVariable(bluetoothAdapter);
        c03582.L$2 = SpillingKt.nullOutSpilledVariable(exc);
        c03582.label = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void connectSocketWithRetries$lambda$0(PMP4Manager pMP4Manager, String str) {
        PMP4Listener pMP4Listener = pMP4Manager.listener;
        if (pMP4Listener != null) {
            pMP4Listener.onDeviceConnected(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void connectSocketWithRetries$lambda$1(PMP4Manager pMP4Manager) {
        PMP4Listener pMP4Listener = pMP4Manager.listener;
        if (pMP4Listener != null) {
            pMP4Listener.onConnectionFailed(PMP4Error.CONNECTION_FAILED);
        }
    }

    public final void disconnect() {
        PMP4Listener pMP4Listener;
        if (this.isConnected && (pMP4Listener = this.listener) != null) {
            pMP4Listener.onDeviceDisconnected();
        }
        closeSocketAndStreams();
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C03591(null), 3, null);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.connection.pmp4.PMP4Manager$disconnect$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Pmp4Manager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.connection.pmp4.PMP4Manager$disconnect$1", f = "Pmp4Manager.kt", i = {}, l = {966}, m = "invokeSuspend", n = {}, nl = {967}, s = {}, v = 2)
    static final class C03591 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C03591(Continuation<? super C03591> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PMP4Manager.this.new C03591(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C03591) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (PMP4Manager.this.internalDisconnect(this) == coroutine_suspended) {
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

    public final void reconnect() {
        internalConnect();
    }

    public final void reset() {
        release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object internalDisconnect(Continuation<? super Unit> continuation) {
        try {
            closeSocketAndStreams();
            setProcessing(false);
            failAllPendingCommands(PMP4Error.CONNECTION_FAILED, "Disconnected.");
            serviceModeUnknown();
            stopLiveTrackingMonitoring();
            cancelRetrievingJob();
            Timber.INSTANCE.d("[Conn] disconnect", new Object[0]);
            Timber.INSTANCE.d("[PMP4] Disconnected and resources cleaned up", new Object[0]);
        } catch (IOException e) {
            Timber.INSTANCE.e("[PMP4] Failed to disconnect: " + e.getMessage(), new Object[0]);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void closeSocketAndStreams() {
        try {
            try {
                BluetoothSocket bluetoothSocket = this.bluetoothSocket;
                if (bluetoothSocket != null) {
                    bluetoothSocket.close();
                }
                InputStream inputStream = this.inStream;
                if (inputStream != null) {
                    inputStream.close();
                }
                OutputStream outputStream = this.outStream;
                if (outputStream != null) {
                    outputStream.close();
                }
            } catch (IOException e) {
                Timber.INSTANCE.e("[PMP4] Failed to close socket/streams: " + e.getMessage(), new Object[0]);
            }
        } finally {
            this.bluetoothSocket = null;
            this.inStream = null;
            this.outStream = null;
            this.isConnected = false;
        }
    }

    private final void release() {
        if (this.released) {
            Timber.INSTANCE.d("[PMP4] release() ignored - manager already released", new Object[0]);
            return;
        }
        try {
            disconnect();
            failAllPendingCommands(PMP4Error.CONNECTION_FAILED, "Disconnected.");
            this.ftpManager = null;
            unregisterConnectionReceiver();
            CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
            this.singleThreadDispatcher.close();
            Timber.INSTANCE.d("Resources and receivers unregistered in PMP4DashboardConnector", new Object[0]);
        } catch (IOException e) {
            Timber.INSTANCE.e("PMP4 Error closing streams or socket: " + e.getMessage(), new Object[0]);
        } catch (IllegalArgumentException e2) {
            Timber.INSTANCE.e("PMP4 Receiver not registered or already unregistered: " + e2.getMessage(), new Object[0]);
        } finally {
            this.released = true;
            this.isConnecting.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ensureScopeActive() {
        if (this.released) {
            Timber.INSTANCE.d("[PMP4] Reviving manager after release: new dispatcher + scope", new Object[0]);
            this.singleThreadDispatcher = newCommandDispatcher();
            this.scope = newManagerScope();
            registerConnectionReceiver();
            this.released = false;
            return;
        }
        if (CoroutineScopeKt.isActive(this.scope)) {
            return;
        }
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        this.scope = newManagerScope();
    }

    private final void registerConnectionReceiver() {
        if (this.receiverRegistered) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
        this.context.registerReceiver(this.bluetoothConnectionReceiver, intentFilter);
        this.receiverRegistered = true;
    }

    private final void unregisterConnectionReceiver() {
        if (this.receiverRegistered) {
            try {
                this.context.unregisterReceiver(this.bluetoothConnectionReceiver);
            } catch (IllegalArgumentException e) {
                Timber.INSTANCE.e("Receiver not registered: " + e.getMessage(), new Object[0]);
            } finally {
                this.receiverRegistered = false;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendCommand$default(PMP4Manager pMP4Manager, PMP4Command pMP4Command, String str, byte[] bArr, boolean z, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            bArr = null;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            function2 = null;
        }
        pMP4Manager.sendCommand(pMP4Command, str, bArr, z, function2);
    }

    public final void sendCommand(PMP4Command command, String extra, byte[] payload, boolean processNext, Function2<? super PMP4Error, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(command, "command");
        enqueueCommand(new PMP4CommandEntry(command, extra, payload, callback));
        if (processNext) {
            processNextCommand();
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.connection.pmp4.PMP4Manager$processNextCommand$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Pmp4Manager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.connection.pmp4.PMP4Manager$processNextCommand$1", f = "Pmp4Manager.kt", i = {0}, l = {1243}, m = "invokeSuspend", n = {"commandEntry"}, nl = {1244}, s = {"L$0"}, v = 2)
    static final class C03611 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C03611(Continuation<? super C03611> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PMP4Manager.this.new C03611(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C03611) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PMP4CommandEntry pMP4CommandEntryPeekCommand = PMP4Manager.this.peekCommand();
                if (PMP4Manager.this.isProcessing) {
                    if (pMP4CommandEntryPeekCommand != null) {
                        Timber.INSTANCE.d("[PMP4 process] " + pMP4CommandEntryPeekCommand.getCommand() + " is in processing, wait...", new Object[0]);
                    } else {
                        Timber.INSTANCE.w("[PMP4 process] no command in queue, stop processing.", new Object[0]);
                        PMP4Manager.this.setProcessing(false);
                    }
                    return Unit.INSTANCE;
                }
                if (pMP4CommandEntryPeekCommand == null) {
                    Timber.INSTANCE.d("[PMP4 process] no command in queue, do nothing", new Object[0]);
                    return Unit.INSTANCE;
                }
                Timber.INSTANCE.d("[PMP4 Process] processNextCommandInternal from processNextCommand", new Object[0]);
                this.L$0 = SpillingKt.nullOutSpilledVariable(pMP4CommandEntryPeekCommand);
                this.label = 1;
                if (PMP4Manager.this.processNextCommandInternal(pMP4CommandEntryPeekCommand, this) == coroutine_suspended) {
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

    private final void processNextCommand() {
        ensureScopeActive();
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C03611(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:84:0x016d  */
    public final Object processNextCommandInternal(PMP4CommandEntry pMP4CommandEntry, Continuation<? super Unit> continuation) {
        String command;
        Timber.INSTANCE.d("[PMP4 Process] processNextCommandInternal " + pMP4CommandEntry.getCommand(), new Object[0]);
        ServiceMode serviceMode = this.serviceMode.get();
        if (serviceMode == ServiceMode.LIVE_TRACKING && pMP4CommandEntry.getCommand() == PMP4Command.REAL_ON) {
            Object objOnCommandResponse = onCommandResponse(pMP4CommandEntry, PMP4Error.NO_ERROR, "Live tracking is already on", continuation);
            return objOnCommandResponse == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnCommandResponse : Unit.INSTANCE;
        }
        if (serviceMode != ServiceMode.LIVE_TRACKING && serviceMode != ServiceMode.UNKNOWN && pMP4CommandEntry.getCommand() == PMP4Command.REAL_OFF) {
            Object objOnCommandResponse2 = onCommandResponse(pMP4CommandEntry, PMP4Error.NO_ERROR, "Live tracking is already off", continuation);
            return objOnCommandResponse2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnCommandResponse2 : Unit.INSTANCE;
        }
        if (serviceMode == ServiceMode.FTP && pMP4CommandEntry.getCommand() == PMP4Command.FTP) {
            Object objOnCommandResponse3 = onCommandResponse(pMP4CommandEntry, PMP4Error.NO_ERROR, "FTP is already on", continuation);
            return objOnCommandResponse3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnCommandResponse3 : Unit.INSTANCE;
        }
        if (serviceMode != ServiceMode.FTP && serviceMode != ServiceMode.UNKNOWN && pMP4CommandEntry.getCommand() == PMP4Command.QUIT_FTP) {
            Object objOnCommandResponse4 = onCommandResponse(pMP4CommandEntry, PMP4Error.NO_ERROR, "FTP is already off", continuation);
            return objOnCommandResponse4 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnCommandResponse4 : Unit.INSTANCE;
        }
        if (serviceMode == ServiceMode.IAP && pMP4CommandEntry.getCommand() == PMP4Command.IAP) {
            Object objOnCommandResponse5 = onCommandResponse(pMP4CommandEntry, PMP4Error.NO_ERROR, "IAP is already on", continuation);
            return objOnCommandResponse5 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnCommandResponse5 : Unit.INSTANCE;
        }
        if (serviceMode != ServiceMode.IAP && serviceMode != ServiceMode.UNKNOWN && pMP4CommandEntry.getCommand() == PMP4Command.QUIT_IAP) {
            Object objOnCommandResponse6 = onCommandResponse(pMP4CommandEntry, PMP4Error.NO_ERROR, "IAP is already off", continuation);
            return objOnCommandResponse6 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnCommandResponse6 : Unit.INSTANCE;
        }
        if (pMP4CommandEntry.getCommand().getIsIapCommand() && serviceMode != ServiceMode.IAP) {
            Object objOnCommandResponse7 = onCommandResponse(pMP4CommandEntry, PMP4Error.UNEXPECTED_ERROR, "IAP service is unavailable", continuation);
            return objOnCommandResponse7 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnCommandResponse7 : Unit.INSTANCE;
        }
        if (pMP4CommandEntry.getCommand().getIsFtpCommand() && serviceMode != ServiceMode.FTP) {
            Object objOnCommandResponse8 = onCommandResponse(pMP4CommandEntry, PMP4Error.UNEXPECTED_ERROR, "FTP service is unavailable", continuation);
            return objOnCommandResponse8 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnCommandResponse8 : Unit.INSTANCE;
        }
        setProcessing(true);
        Timber.INSTANCE.d("[PMP4 Process] processNextCommand: " + pMP4CommandEntry.getCommand(), new Object[0]);
        PMP4Command command2 = pMP4CommandEntry.getCommand();
        String extraString = pMP4CommandEntry.getExtraString();
        if (extraString != null) {
            command = pMP4CommandEntry.getCommand().getCommand() + " " + extraString;
            if (command == null) {
                command = command2.getCommand();
            }
        } else {
            command = command2.getCommand();
        }
        String str = command;
        if (command2 == PMP4Command.STORE_CONTENT) {
            FTPManager fTPManager = this.ftpManager;
            if (fTPManager != null) {
                byte[] data = pMP4CommandEntry.getData();
                if (data == null) {
                    data = new byte[0];
                }
                Pair<PMP4Error, String> pairSendFileContent = fTPManager.sendFileContent(str, data);
                PMP4Error pMP4ErrorComponent1 = pairSendFileContent.component1();
                String strComponent2 = pairSendFileContent.component2();
                if (pMP4ErrorComponent1 != PMP4Error.NO_ERROR) {
                    Timber.INSTANCE.e("[PMP4 Process] STOR did not receive 250 (" + pMP4ErrorComponent1.getDescription() + "). Clearing queue and disconnecting to avoid corrupting the device state.", new Object[0]);
                    if (dequeueIfHead(pMP4CommandEntry)) {
                        Function2<PMP4Error, String, Unit> callback = pMP4CommandEntry.getCallback();
                        if (callback != null) {
                            callback.invoke(pMP4ErrorComponent1, strComponent2);
                        }
                    } else {
                        Timber.INSTANCE.w("[PMP4 Process] STOR failed but its entry is no longer queued; it was already completed elsewhere", new Object[0]);
                    }
                    failAllPendingCommands(pMP4ErrorComponent1, strComponent2);
                    setProcessing(false);
                    disconnect();
                    return Unit.INSTANCE;
                }
                Object objOnCommandResponse9 = onCommandResponse(pMP4CommandEntry, pMP4ErrorComponent1, strComponent2, continuation);
                return objOnCommandResponse9 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnCommandResponse9 : Unit.INSTANCE;
            }
            Object objOnCommandResponse10 = onCommandResponse(pMP4CommandEntry, PMP4Error.UNEXPECTED_ERROR, "FTP Manager not available", continuation);
            return objOnCommandResponse10 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnCommandResponse10 : Unit.INSTANCE;
        }
        if (command2 == PMP4Command.RETRIEVE) {
            FTPManager fTPManager2 = this.ftpManager;
            if (fTPManager2 != null) {
                Pair pairExecuteCommand$default = FTPManager.executeCommand$default(fTPManager2, PMP4Command.RETRIEVE, pMP4CommandEntry.getExtraString(), null, 4, null);
                Object objOnCommandResponse11 = onCommandResponse(pMP4CommandEntry, (PMP4Error) pairExecuteCommand$default.component1(), (String) pairExecuteCommand$default.component2(), continuation);
                return objOnCommandResponse11 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnCommandResponse11 : Unit.INSTANCE;
            }
            Object objOnCommandResponse12 = onCommandResponse(pMP4CommandEntry, PMP4Error.UNEXPECTED_ERROR, "FTP Manager not available", continuation);
            return objOnCommandResponse12 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnCommandResponse12 : Unit.INSTANCE;
        }
        if (command2 == PMP4Command.REAL_OFF && Intrinsics.areEqual(getLiveTrackingOn(), Boxing.boxBoolean(true))) {
            Timber.INSTANCE.d("[PMP4 Process] processNextCommandInternal REAL OFF " + pMP4CommandEntry.getCommand(), new Object[0]);
            PMP4Utils.INSTANCE.sendCommand(command2.getCommand(), this.outStream, null);
            return Unit.INSTANCE;
        }
        Pair<PMP4Error, String> pairSendCommandSync = PMP4Utils.INSTANCE.sendCommandSync(str, command2.getSuccessMessage(), this.outStream, this.inStream, command2.getIsMultiResponseCommand(), command2.getBufferSize(), command2.getExpectsBinaryResponse(), pMP4CommandEntry.getData(), command2 == PMP4Command.STORE ? 300 : 1500);
        Object objOnCommandResponse13 = onCommandResponse(pMP4CommandEntry, pairSendCommandSync.component1(), pairSendCommandSync.component2(), continuation);
        return objOnCommandResponse13 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnCommandResponse13 : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object onCommandResponse(PMP4CommandEntry pMP4CommandEntry, PMP4Error pMP4Error, String str, Continuation<? super Unit> continuation) {
        if (!dequeueIfHead(pMP4CommandEntry)) {
            Timber.INSTANCE.w("[PMP4 Process] Dropping stale completion for " + pMP4CommandEntry.getCommand() + " (" + pMP4Error.getDescription() + ") - it is no longer at the head of the queue", new Object[0]);
            setProcessing(false);
            processNextCommand();
            return Unit.INSTANCE;
        }
        if (pMP4Error == PMP4Error.NO_ERROR) {
            Timber.INSTANCE.d("[PMP4 Process] onCommandResponse: " + pMP4CommandEntry.getCommand() + ", " + pMP4Error.getDescription() + ", " + str, new Object[0]);
            switch (WhenMappings.$EnumSwitchMapping$1[pMP4CommandEntry.getCommand().ordinal()]) {
                case 1:
                    enterServiceMode(ServiceMode.FTP);
                    break;
                case 2:
                    exitServiceMode(ServiceMode.FTP);
                    break;
                case 3:
                    enterServiceMode(ServiceMode.IAP);
                    break;
                case 4:
                    exitServiceMode(ServiceMode.IAP);
                    break;
                case 5:
                    enterServiceMode(ServiceMode.LIVE_TRACKING);
                    break;
                case 6:
                    exitServiceMode(ServiceMode.LIVE_TRACKING);
                    break;
            }
        } else {
            Timber.INSTANCE.w("[PMP4 Process] onCommandResponse: " + pMP4CommandEntry.getCommand() + ", " + pMP4Error.getDescription() + ", " + str, new Object[0]);
            switch (WhenMappings.$EnumSwitchMapping$1[pMP4CommandEntry.getCommand().ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    serviceModeUnknown();
                    break;
            }
        }
        Function2<PMP4Error, String, Unit> callback = pMP4CommandEntry.getCallback();
        if (callback != null) {
            callback.invoke(pMP4Error, str);
        }
        setProcessing(false);
        processNextCommand();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object completePendingRealOff(Continuation<? super Unit> continuation) {
        PMP4CommandEntry pMP4CommandEntryPeekCommand = peekCommand();
        if (pMP4CommandEntryPeekCommand != null) {
            if (pMP4CommandEntryPeekCommand.getCommand() != PMP4Command.REAL_OFF) {
                pMP4CommandEntryPeekCommand = null;
            }
            if (pMP4CommandEntryPeekCommand != null) {
                Timber.INSTANCE.d("PMP4: Completing pending REAL_OFF after live tracking monitor exit", new Object[0]);
                Object objOnCommandResponse = onCommandResponse(pMP4CommandEntryPeekCommand, PMP4Error.NO_ERROR, "Live tracking data has stopped.", continuation);
                return objOnCommandResponse == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnCommandResponse : Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void readVehicleInfo$default(PMP4Manager pMP4Manager, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            function2 = null;
        }
        pMP4Manager.readVehicleInfo(function2);
    }

    public final void readVehicleInfo(Function2<? super PMP4Error, ? super String, Unit> callback) {
        sendCommand(PMP4Command.VEHICLE, null, null, true, callback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setBikeTime$default(PMP4Manager pMP4Manager, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            function2 = null;
        }
        pMP4Manager.setBikeTime(function2);
    }

    public final void setBikeTime(Function2<? super PMP4Error, ? super String, Unit> callback) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd-HH-mm-ss", Locale.getDefault());
        Timber.INSTANCE.d("Time set to " + simpleDateFormat.format(new Date()), new Object[0]);
        String str = simpleDateFormat.format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        sendCommand(PMP4Command.TIMESET, null, bytes, false, callback);
    }

    public final void startLiveTracking() {
        sendCommand$default(this, PMP4Command.QUIT_FTP, null, null, false, null, 30, null);
        sendCommand$default(this, PMP4Command.QUIT_IAP, null, null, false, null, 30, null);
        sendCommand$default(this, PMP4Command.REAL_ON, null, null, true, null, 16, null);
    }

    private final void startLiveTrackingMonitoring() {
        Job job = this.liveTrackingMonitorJob;
        if (job == null || !job.isActive()) {
            this.liveTrackingMonitorJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C03641(null), 3, null);
        } else {
            Timber.INSTANCE.d("PMP4: Live tracking monitoring is already active.", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.connection.pmp4.PMP4Manager$startLiveTrackingMonitoring$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Pmp4Manager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.connection.pmp4.PMP4Manager$startLiveTrackingMonitoring$1", f = "Pmp4Manager.kt", i = {}, l = {1545}, m = "invokeSuspend", n = {}, nl = {1546}, s = {}, v = 2)
    static final class C03641 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C03641(Continuation<? super C03641> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PMP4Manager.this.new C03641(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C03641) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Timber.INSTANCE.d("PMP4: Live tracking monitoring job started.", new Object[0]);
                this.label = 1;
                if (PMP4Manager.this.monitorLiveTrackingLoop(this) == coroutine_suspended) {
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

    private final void stopLiveTrackingMonitoring() {
        Job job = this.liveTrackingMonitorJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.liveTrackingMonitorJob = null;
        Timber.INSTANCE.d("PMP4: Live tracking stopped and monitoring job cancelled.", new Object[0]);
    }

    private final byte[] removeUnwantedSequence(byte[] data, byte[] unwantedSequence) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int length = 0;
        while (length <= data.length - unwantedSequence.length) {
            if (Arrays.equals(ArraysKt.copyOfRange(data, length, unwantedSequence.length + length), unwantedSequence)) {
                Timber.INSTANCE.d("Unwanted sequence 'NAVI ok' found at index " + length + ". Removing it.", new Object[0]);
                length += unwantedSequence.length;
            } else {
                byteArrayOutputStream.write(data[length]);
                length++;
            }
        }
        byteArrayOutputStream.write(data, length, data.length - length);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:238:0x067c -> B:15:0x005a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 18001. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object monitorLiveTrackingLoop(kotlin.coroutines.Continuation<? super kotlin.Unit> r39) {
        /*
            Method dump skipped, instruction units count: 1800
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.piaggio.bike.connection.pmp4.PMP4Manager.monitorLiveTrackingLoop(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.piaggio.bike.connection.pmp4.PMP4Manager$monitorLiveTrackingLoop$2, reason: invalid class name */
    /* JADX INFO: compiled from: Pmp4Manager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.connection.pmp4.PMP4Manager$monitorLiveTrackingLoop$2", f = "Pmp4Manager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ byte[] $liveData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(byte[] bArr, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$liveData = bArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PMP4Manager.this.new AnonymousClass2(this.$liveData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PMP4Data pMP4Data = PMP4Manager.this.getCanParser().parse(this.$liveData);
            PMP4Listener listener = PMP4Manager.this.getListener();
            if (listener == null) {
                return null;
            }
            listener.onLiveDataReceived(pMP4Data);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void storeFile$default(PMP4Manager pMP4Manager, String str, byte[] bArr, boolean z, Function2 function2, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            function2 = null;
        }
        pMP4Manager.storeFile(str, bArr, z, function2);
    }

    public final void storeFile(String fileName, byte[] fileContent, boolean processNext, Function2<? super PMP4Error, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(fileContent, "fileContent");
        sendCommand$default(this, PMP4Command.REAL_OFF, null, null, false, null, 30, null);
        sendCommand$default(this, PMP4Command.QUIT_IAP, null, null, false, null, 30, null);
        sendCommand$default(this, PMP4Command.FTP, null, null, false, null, 30, null);
        sendCommand$default(this, PMP4Command.STORE, fileName, null, false, null, 28, null);
        sendCommand(PMP4Command.STORE_CONTENT, null, fileContent, processNext, callback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void getFileList$default(PMP4Manager pMP4Manager, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            function2 = null;
        }
        pMP4Manager.getFileList(function2);
    }

    public final void getFileList(Function2<? super PMP4Error, ? super String, Unit> callback) {
        sendCommand$default(this, PMP4Command.REAL_OFF, null, null, false, null, 30, null);
        sendCommand$default(this, PMP4Command.QUIT_IAP, null, null, false, null, 30, null);
        sendCommand$default(this, PMP4Command.FTP, null, null, false, null, 30, null);
        sendCommand(PMP4Command.LIST, null, null, true, callback);
    }

    public final void listTelemetryFiles(final List<String> circuitNames, final Function2<? super PMP4Error, ? super List<String>, Unit> callback) {
        Intrinsics.checkNotNullParameter(circuitNames, "circuitNames");
        Intrinsics.checkNotNullParameter(callback, "callback");
        getFileList(new Function2() { // from class: com.piaggio.bike.connection.pmp4.PMP4Manager$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PMP4Manager.listTelemetryFiles$lambda$0(callback, circuitNames, (PMP4Error) obj, (String) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit listTelemetryFiles$lambda$0(Function2 function2, List list, PMP4Error error, String str) {
        String str2;
        int i;
        boolean z;
        int i2;
        Intrinsics.checkNotNullParameter(error, "error");
        if (error == PMP4Error.NO_ERROR && (str2 = str) != null && str2.length() != 0) {
            List<String> listLines = StringsKt.lines(str2);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listLines, 10));
            Iterator<T> it2 = listLines.iterator();
            while (true) {
                i = 2;
                if (!it2.hasNext()) {
                    break;
                }
                arrayList.add(StringsKt.substringAfter$default((String) it2.next(), " ", (String) null, 2, (Object) null));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                String str3 = (String) obj;
                Timber.Companion companion = Timber.INSTANCE;
                List list2 = list;
                boolean z2 = list2 instanceof Collection;
                if (!z2 || !list2.isEmpty()) {
                    Iterator it3 = list2.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            z = false;
                            break;
                        }
                        if (StringsKt.contains$default((CharSequence) str3, (CharSequence) it3.next(), false, i, (Object) null)) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                }
                companion.d("[FTP] Contains " + list + " " + z, new Object[0]);
                Timber.INSTANCE.d("[FTP] Ends with .mf4 " + StringsKt.endsWith$default(str3, ".mf4", false, i, (Object) null), new Object[0]);
                if (!z2 || !list2.isEmpty()) {
                    Iterator it4 = list2.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            i2 = 2;
                            break;
                        }
                        i2 = 2;
                        if (StringsKt.contains$default((CharSequence) str3, (CharSequence) it4.next(), false, 2, (Object) null)) {
                            if (!StringsKt.endsWith$default(str3, ".mf4", false, 2, (Object) null)) {
                                break;
                            }
                            arrayList2.add(obj);
                            break;
                        }
                    }
                } else {
                    i2 = 2;
                    break;
                    break;
                }
                i = i2;
            }
            function2.invoke(PMP4Error.NO_ERROR, arrayList2);
        } else {
            function2.invoke(error, CollectionsKt.emptyList());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void deleteFile$default(PMP4Manager pMP4Manager, String str, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            function2 = null;
        }
        pMP4Manager.deleteFile(str, function2);
    }

    public final void deleteFile(String fileName, Function2<? super PMP4Error, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        sendCommand$default(this, PMP4Command.REAL_OFF, null, null, false, null, 30, null);
        sendCommand$default(this, PMP4Command.QUIT_IAP, null, null, false, null, 30, null);
        sendCommand$default(this, PMP4Command.FTP, null, null, false, null, 30, null);
        sendCommand(PMP4Command.DELETE, fileName, null, true, callback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void retrieveFile$default(PMP4Manager pMP4Manager, String str, boolean z, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            function2 = null;
        }
        pMP4Manager.retrieveFile(str, z, function2);
    }

    public final void retrieveFile(String fileName, boolean expectsBinaryResponse, Function2<? super PMP4Error, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        sendCommand$default(this, PMP4Command.REAL_OFF, null, null, false, null, 30, null);
        sendCommand$default(this, PMP4Command.QUIT_IAP, null, null, false, null, 30, null);
        sendCommand$default(this, PMP4Command.FTP, null, null, false, null, 30, null);
        if (expectsBinaryResponse) {
            sendCommand(PMP4Command.RETRIEVE, fileName, null, true, callback);
        } else {
            sendCommand(PMP4Command.RETRIEVE_TEXT, fileName, null, true, callback);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void retrieveAndConvertMF4File$default(PMP4Manager pMP4Manager, String str, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            function2 = null;
        }
        pMP4Manager.retrieveAndConvertMF4File(str, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retrieveAndConvertMF4File(final String fileName, final Function2<? super PMP4Error, ? super String, Unit> callback) {
        sendCommand$default(this, PMP4Command.REAL_OFF, null, null, false, null, 30, null);
        sendCommand$default(this, PMP4Command.QUIT_IAP, null, null, false, null, 30, null);
        sendCommand$default(this, PMP4Command.FTP, null, null, false, null, 30, null);
        sendCommand(PMP4Command.RETRIEVE, fileName, null, true, new Function2() { // from class: com.piaggio.bike.connection.pmp4.PMP4Manager$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PMP4Manager.retrieveAndConvertMF4File$lambda$0(fileName, this, callback, (PMP4Error) obj, (String) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit retrieveAndConvertMF4File$lambda$0(String str, PMP4Manager pMP4Manager, Function2 function2, PMP4Error error, String str2) {
        String str3;
        Intrinsics.checkNotNullParameter(error, "error");
        if (error == PMP4Error.NO_ERROR && (str3 = str2) != null && str3.length() != 0) {
            String strConvertMF4ToVBO = pMP4Manager.canParser.convertMF4ToVBO(PMP4Utils.INSTANCE.decodeBase64ToByteArray(str2), StringsKt.removeSuffix(str, (CharSequence) ".mf4"));
            if (strConvertMF4ToVBO == null) {
                if (function2 != null) {
                    function2.invoke(PMP4Error.VBO_CONVERSION_ERROR, "Failed to convert MF4 to VBO");
                }
            } else if (function2 != null) {
                function2.invoke(PMP4Error.NO_ERROR, strConvertMF4ToVBO);
            }
        } else if (function2 != null) {
            function2.invoke(error, "Failed to retrieve " + str);
        }
        return Unit.INSTANCE;
    }

    public final void retrieveAndConvertMultipleFiles(List<String> fileNames, Function3<? super Integer, ? super Integer, ? super String, Unit> onProgress, Function2<? super PMP4Error, ? super List<String>, Unit> onComplete) {
        Intrinsics.checkNotNullParameter(fileNames, "fileNames");
        Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        sendCommand$default(this, PMP4Command.REAL_OFF, null, null, false, null, 30, null);
        sendCommand$default(this, PMP4Command.QUIT_IAP, null, null, false, null, 30, null);
        sendCommand$default(this, PMP4Command.FTP, null, null, false, null, 30, null);
        this.currentRetrievingJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C03621(fileNames, onProgress, this, onComplete, null), 3, null);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.connection.pmp4.PMP4Manager$retrieveAndConvertMultipleFiles$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Pmp4Manager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.connection.pmp4.PMP4Manager$retrieveAndConvertMultipleFiles$1", f = "Pmp4Manager.kt", i = {0, 0, 0, 0, 0}, l = {1998}, m = "invokeSuspend", n = {"convertedPaths", "fileName", "result", "totalFiles", FirebaseAnalytics.Param.INDEX}, nl = {2000}, s = {"L$0", "L$2", "L$3", "I$0", "I$2"}, v = 2)
    static final class C03621 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $fileNames;
        final /* synthetic */ Function2<PMP4Error, List<String>, Unit> $onComplete;
        final /* synthetic */ Function3<Integer, Integer, String, Unit> $onProgress;
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ PMP4Manager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C03621(List<String> list, Function3<? super Integer, ? super Integer, ? super String, Unit> function3, PMP4Manager pMP4Manager, Function2<? super PMP4Error, ? super List<String>, Unit> function2, Continuation<? super C03621> continuation) {
            super(2, continuation);
            this.$fileNames = list;
            this.$onProgress = function3;
            this.this$0 = pMP4Manager;
            this.$onComplete = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C03621(this.$fileNames, this.$onProgress, this.this$0, this.$onComplete, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C03621) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x004f A[Catch: all -> 0x00c9, Exception -> 0x00cb, Merged into TryCatch #1 {all -> 0x00c9, Exception -> 0x00cb, blocks: (B:6:0x0021, B:17:0x0090, B:19:0x00a2, B:23:0x00b5, B:12:0x0049, B:14:0x004f, B:25:0x00be, B:30:0x00cc, B:11:0x0030), top: B:36:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:16:0x008f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:22:0x00b3 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:23:0x00b5 A[Catch: all -> 0x00c9, Exception -> 0x00cb, Merged into TryCatch #1 {all -> 0x00c9, Exception -> 0x00cb, blocks: (B:6:0x0021, B:17:0x0090, B:19:0x00a2, B:23:0x00b5, B:12:0x0049, B:14:0x004f, B:25:0x00be, B:30:0x00cc, B:11:0x0030), top: B:36:0x0009 }, TRY_ENTER] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x008d -> B:17:0x0090). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 253
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.piaggio.bike.connection.pmp4.PMP4Manager.C03621.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(CompletableDeferred completableDeferred, PMP4Error pMP4Error, String str) {
            completableDeferred.complete(TuplesKt.to(pMP4Error, str));
            return Unit.INSTANCE;
        }
    }

    private final void cancelRetrievingJob() {
        Job job = this.currentRetrievingJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.currentRetrievingJob = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendNaviData$default(PMP4Manager pMP4Manager, byte[] bArr, int i, Function1 function1, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            function1 = null;
        }
        pMP4Manager.sendNaviData(bArr, i, function1);
    }

    public final void sendNaviData(byte[] payload, int size, Function1<? super PMP4Error, Unit> callback) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (Intrinsics.areEqual((Object) getLiveTrackingOn(), (Object) true)) {
            byte[] bytes = (PMP4Command.NAV.getCommand() + " ").getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bArrPlus = ArraysKt.plus(ArraysKt.plus(bytes, payload), new byte[]{0});
            Timber.INSTANCE.d("[PMP4] send navi payload: " + payload.length + " bytes, data: " + ArraysKt.joinToString$default(payload, (CharSequence) ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.piaggio.bike.connection.pmp4.PMP4Manager$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PMP4Manager.sendNaviData$lambda$0(((Byte) obj).byteValue());
                }
            }, 30, (Object) null), new Object[0]);
            if (this.pendingNaviPayload.getAndSet(bArrPlus) != null) {
                Timber.INSTANCE.d("[PMP4] Superseded an unsent navi payload with a newer one", new Object[0]);
            } else {
                ensureScopeActive();
                BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C03632(size, callback, null), 3, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence sendNaviData$lambda$0(byte b) {
        return String.valueOf((int) b);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.connection.pmp4.PMP4Manager$sendNaviData$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Pmp4Manager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.connection.pmp4.PMP4Manager$sendNaviData$2", f = "Pmp4Manager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C03632 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<PMP4Error, Unit> $callback;
        final /* synthetic */ int $size;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C03632(int i, Function1<? super PMP4Error, Unit> function1, Continuation<? super C03632> continuation) {
            super(2, continuation);
            this.$size = i;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PMP4Manager.this.new C03632(this.$size, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C03632) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                byte[] bArr = (byte[]) PMP4Manager.this.pendingNaviPayload.getAndSet(null);
                if (bArr == null) {
                    return Unit.INSTANCE;
                }
                if (Intrinsics.areEqual(PMP4Manager.this.getLiveTrackingOn(), Boxing.boxBoolean(true))) {
                    try {
                        OutputStream outputStream = PMP4Manager.this.outStream;
                        if (outputStream != null) {
                            outputStream.write(bArr);
                        }
                        OutputStream outputStream2 = PMP4Manager.this.outStream;
                        if (outputStream2 != null) {
                            outputStream2.flush();
                        }
                    } catch (Exception e) {
                        Timber.INSTANCE.e("PMP4: Error occurred when sending navigation data with size " + this.$size + ". Error: " + e.getMessage(), new Object[0]);
                        Function1<PMP4Error, Unit> function1 = this.$callback;
                        if (function1 != null) {
                            function1.invoke(PMP4Error.COMMAND_ERROR);
                        }
                    }
                    return Unit.INSTANCE;
                }
                Timber.INSTANCE.d("[PMP4] Dropping navi payload - live tracking stopped before it could be sent", new Object[0]);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void sendIAPCommand(PMP4Command command, byte[] payload, Function2<? super PMP4Error, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(command, "command");
        sendCommand$default(this, PMP4Command.REAL_OFF, null, null, false, null, 30, null);
        sendCommand$default(this, PMP4Command.QUIT_FTP, null, null, false, null, 30, null);
        sendCommand$default(this, PMP4Command.IAP, null, null, false, null, 30, null);
        sendCommand(command, null, payload, true, callback);
    }

    private final boolean hasBluetoothPermissionsForConnection() {
        return Build.VERSION.SDK_INT < 31 || ContextCompat.checkSelfPermission(this.context, "android.permission.BLUETOOTH_CONNECT") == 0;
    }

    public final Object awaitReadVehicleInfo(Continuation<? super Companion.PMP4CommandResponse> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        readVehicleInfo(new Function2<PMP4Error, String, Unit>() { // from class: com.piaggio.bike.connection.pmp4.PMP4Manager$awaitReadVehicleInfo$2$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(PMP4Error pMP4Error, String str) {
                invoke2(pMP4Error, str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(PMP4Error error, String str) {
                Intrinsics.checkNotNullParameter(error, "error");
                if (cancellableContinuationImpl2.isActive()) {
                    CancellableContinuation<PMP4Manager.Companion.PMP4CommandResponse> cancellableContinuation = cancellableContinuationImpl2;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m1373constructorimpl(new PMP4Manager.Companion.PMP4CommandResponse(error, str)));
                    return;
                }
                Timber.INSTANCE.w("[PMP4] VEHICLE response arrived after its caller was cancelled/resumed; dropping", new Object[0]);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final Object awaitGetFileList(Continuation<? super Companion.PMP4CommandResponse> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        getFileList(new Function2<PMP4Error, String, Unit>() { // from class: com.piaggio.bike.connection.pmp4.PMP4Manager$awaitGetFileList$2$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(PMP4Error pMP4Error, String str) {
                invoke2(pMP4Error, str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(PMP4Error error, String str) {
                Intrinsics.checkNotNullParameter(error, "error");
                if (cancellableContinuationImpl2.isActive()) {
                    CancellableContinuation<PMP4Manager.Companion.PMP4CommandResponse> cancellableContinuation = cancellableContinuationImpl2;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m1373constructorimpl(new PMP4Manager.Companion.PMP4CommandResponse(error, str)));
                    return;
                }
                Timber.INSTANCE.w("[PMP4] LIST response arrived after its caller was cancelled/resumed; dropping", new Object[0]);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final Object awaitRetrieveFile(String str, boolean z, Continuation<? super Companion.PMP4CommandResponse> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        retrieveFile(str, z, new Function2<PMP4Error, String, Unit>() { // from class: com.piaggio.bike.connection.pmp4.PMP4Manager$awaitRetrieveFile$2$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(PMP4Error pMP4Error, String str2) {
                invoke2(pMP4Error, str2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(PMP4Error error, String str2) {
                Intrinsics.checkNotNullParameter(error, "error");
                if (cancellableContinuationImpl2.isActive()) {
                    CancellableContinuation<PMP4Manager.Companion.PMP4CommandResponse> cancellableContinuation = cancellableContinuationImpl2;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m1373constructorimpl(new PMP4Manager.Companion.PMP4CommandResponse(error, str2)));
                    return;
                }
                Timber.INSTANCE.w("[PMP4] RETR response arrived after its caller was cancelled/resumed; dropping", new Object[0]);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}

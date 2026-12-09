package com.piaggio.bike.data.synchronization;

import android.content.Context;
import android.util.Log;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.gigya.android.sdk.network.GigyaError;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.authentication.GigyaManager;
import com.piaggio.bike.data.common.network.WSResult;
import com.piaggio.bike.database.AppDatabase;
import com.piaggio.bike.database.dao.ActivityDao;
import com.piaggio.bike.database.dao.ReminderDao;
import com.piaggio.bike.database.dao.VehicleDao;
import com.piaggio.bike.database.entities.Activity;
import com.piaggio.bike.database.entities.Reminder;
import com.piaggio.bike.database.entities.Synchronizable;
import com.piaggio.bike.database.entities.Vehicle;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import org.apache.olingo.odata2.core.debug.ODataDebugResponseWrapper;

/* JADX INFO: compiled from: SyncManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001MB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J!\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0012\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u0017\"\u00020\u0018¢\u0006\u0002\u0010\u0019J!\u0010\u001a\u001a\u0004\u0018\u00010\u00152\u0012\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u0017\"\u00020\u0018¢\u0006\u0002\u0010\u0019J\u0006\u0010\u001b\u001a\u00020\u0011J,\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001e0\u001dj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001e`\u001f2\u0006\u0010 \u001a\u00020\nH\u0002J\u001e\u0010!\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\n2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001e0#H\u0002J\u0010\u0010$\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\nH\u0002J \u0010%\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)H\u0002J\u001c\u0010*\u001a\u00020\b2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020,0#H\u0082@¢\u0006\u0002\u0010-J\u001c\u0010.\u001a\u00020\b2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020/0#H\u0082@¢\u0006\u0002\u0010-J\u0018\u00100\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u0005H\u0002J\u001a\u00102\u001a\u00020\u00112\u0006\u00103\u001a\u00020\u00052\b\u00104\u001a\u0004\u0018\u00010\u0005H\u0002J\u001a\u00105\u001a\u00020\u00112\u0006\u00103\u001a\u00020\u00052\b\u00104\u001a\u0004\u0018\u00010\u0005H\u0002J\u001a\u00106\u001a\u00020\u00112\u0006\u00103\u001a\u00020\u00052\b\u00104\u001a\u0004\u0018\u00010\u0005H\u0002J\u0016\u00107\u001a\u00020\u00112\u0006\u00103\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u00108J\u0010\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<H\u0002J4\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)2\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010@H\u0002J\u0010\u0010A\u001a\u00020:2\u0006\u0010B\u001a\u00020CH\u0002JD\u0010D\u001a\u00020C2\u0006\u0010>\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u00052\u0006\u0010E\u001a\u00020\u00052\u0006\u0010F\u001a\u00020G2\u0006\u0010(\u001a\u00020)2\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010@H\u0002J\u0010\u0010H\u001a\u00020:2\u0006\u0010I\u001a\u00020JH\u0002JD\u0010K\u001a\u00020J2\u0006\u0010>\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u00052\u0006\u0010E\u001a\u00020\u00052\u0006\u0010F\u001a\u00020L2\u0006\u0010(\u001a\u00020)2\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010@H\u0002R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lcom/piaggio/bike/data/synchronization/SyncManager;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "ENABLED", "", "mJournalAddFile", "Ljava/io/File;", "mJournalDeleteFile", "wsClient", "Lcom/piaggio/bike/data/synchronization/SyncWSClient;", "mMapper", "Lcom/google/gson/Gson;", "init", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "addToSync", "Lkotlinx/coroutines/Job;", "objArray", "", "Lcom/piaggio/bike/database/entities/Synchronizable;", "([Lcom/piaggio/bike/database/entities/Synchronizable;)Lkotlinx/coroutines/Job;", "removeFromSync", "startSync", "loadJournal", "Ljava/util/HashMap;", "Lcom/piaggio/bike/data/synchronization/SyncManager$JournalEntry;", "Lkotlin/collections/HashMap;", "journalFile", "appendToJournal", "entryList", "", "cleanJournal", "synchronize", SDKConstants.PARAM_USER_ID, "signature", "timestamp", "", "executePushRequests", "requestList", "Lcom/piaggio/bike/data/synchronization/SyncWSClient$PostRequest;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeDeleteRequests", "Lcom/piaggio/bike/data/synchronization/SyncWSClient$DeleteRequest;", "executeFetchRequestAndImport", "token", "importVehicles", "userId", ODataDebugResponseWrapper.ODATA_DEBUG_JSON, "importActivities", "importReminders", "writeAllEntitiesToJournalAddFile", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "vehicleToJSON", "Lcom/google/gson/JsonObject;", "vehicle", "Lcom/piaggio/bike/database/entities/Vehicle;", "vehicleFromJSON", "id", "obj", "", "activityToJSON", "activity", "Lcom/piaggio/bike/database/entities/Activity;", "activityFromJSON", "vehicleId", "type", "Lcom/piaggio/bike/database/entities/Activity$Type;", "reminderToJSON", "reminder", "Lcom/piaggio/bike/database/entities/Reminder;", "reminderFromJSON", "Lcom/piaggio/bike/database/entities/Reminder$Type;", "JournalEntry", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SyncManager {
    private static final boolean ENABLED = false;
    public static final SyncManager INSTANCE = new SyncManager();
    private static final String TAG = "SyncManager";
    private static File mJournalAddFile;
    private static File mJournalDeleteFile;
    private static final Gson mMapper;
    private static SyncWSClient wsClient;

    /* JADX INFO: renamed from: com.piaggio.bike.data.synchronization.SyncManager$writeAllEntitiesToJournalAddFile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SyncManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.synchronization.SyncManager", f = "SyncManager.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 2}, l = {667, 670, 673}, m = "writeAllEntitiesToJournalAddFile", n = {"userId", "allVehicleList", "userId", "allVehicleList", "allActivityList", "userId", "allVehicleList", "allActivityList", "allReminderList"}, nl = {669, 672, 674}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class C04481 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C04481(Continuation<? super C04481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SyncManager.this.writeAllEntitiesToJournalAddFile(null, this);
        }
    }

    private SyncManager() {
    }

    static {
        Gson gsonCreate = new GsonBuilder().create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "run(...)");
        mMapper = gsonCreate;
    }

    /* JADX INFO: compiled from: SyncManager.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\n\u0010\u0010\u001a\u00020\u0003H\u0096\u0080\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/data/synchronization/SyncManager$JournalEntry;", "Lcom/piaggio/bike/database/entities/Synchronizable;", "syncId", "", "syncTimestampSec", "", "syncType", "Lcom/piaggio/bike/database/entities/Synchronizable$Type;", "<init>", "(Ljava/lang/String;JLcom/piaggio/bike/database/entities/Synchronizable$Type;)V", "getSyncId", "()Ljava/lang/String;", "getSyncTimestampSec", "()J", "getSyncType", "()Lcom/piaggio/bike/database/entities/Synchronizable$Type;", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final class JournalEntry implements Synchronizable {
        private final String syncId;
        private final long syncTimestampSec;
        private final Synchronizable.Type syncType;

        public JournalEntry(String syncId, long j, Synchronizable.Type syncType) {
            Intrinsics.checkNotNullParameter(syncId, "syncId");
            Intrinsics.checkNotNullParameter(syncType, "syncType");
            this.syncId = syncId;
            this.syncTimestampSec = j;
            this.syncType = syncType;
        }

        @Override // com.piaggio.bike.database.entities.Synchronizable
        public String getSyncId() {
            return this.syncId;
        }

        @Override // com.piaggio.bike.database.entities.Synchronizable
        public long getSyncTimestampSec() {
            return this.syncTimestampSec;
        }

        @Override // com.piaggio.bike.database.entities.Synchronizable
        public Synchronizable.Type getSyncType() {
            return this.syncType;
        }

        public String toString() {
            return getSyncId() + ", " + getSyncTimestampSec() + ", " + getSyncType();
        }
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        wsClient = new SyncWSClient(context, "");
        mJournalAddFile = new File(context.getExternalFilesDir(null), "journalPutSync");
        mJournalDeleteFile = new File(context.getExternalFilesDir(null), "journalDeleteSync");
    }

    public final Job addToSync(Synchronizable... objArray) {
        Intrinsics.checkNotNullParameter(objArray, "objArray");
        if (ENABLED) {
            return BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), Dispatchers.getIO(), null, new AnonymousClass1(objArray, null), 2, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.synchronization.SyncManager$addToSync$1, reason: invalid class name */
    /* JADX INFO: compiled from: SyncManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.synchronization.SyncManager$addToSync$1", f = "SyncManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Synchronizable[] $objArray;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Synchronizable[] synchronizableArr, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$objArray = synchronizableArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$objArray, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            for (Synchronizable synchronizable : this.$objArray) {
                JournalEntry journalEntry = new JournalEntry(synchronizable.getSyncId(), synchronizable.getSyncTimestampSec(), synchronizable.getSyncType());
                Log.d(SyncManager.TAG, "addToSync " + journalEntry);
                arrayList.add(journalEntry);
            }
            SyncManager syncManager = SyncManager.INSTANCE;
            File file = SyncManager.mJournalAddFile;
            if (file == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mJournalAddFile");
                file = null;
            }
            syncManager.appendToJournal(file, arrayList);
            return Unit.INSTANCE;
        }
    }

    public final Job removeFromSync(Synchronizable... objArray) {
        Intrinsics.checkNotNullParameter(objArray, "objArray");
        if (ENABLED) {
            return BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), Dispatchers.getIO(), null, new C04451(objArray, null), 2, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.synchronization.SyncManager$removeFromSync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SyncManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.synchronization.SyncManager$removeFromSync$1", f = "SyncManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Synchronizable[] $objArray;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04451(Synchronizable[] synchronizableArr, Continuation<? super C04451> continuation) {
            super(2, continuation);
            this.$objArray = synchronizableArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C04451(this.$objArray, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04451) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            for (Synchronizable synchronizable : this.$objArray) {
                JournalEntry journalEntry = new JournalEntry(synchronizable.getSyncId(), synchronizable.getSyncTimestampSec(), synchronizable.getSyncType());
                Log.d(SyncManager.TAG, "removeFromSync " + journalEntry);
                arrayList.add(journalEntry);
            }
            SyncManager syncManager = SyncManager.INSTANCE;
            File file = SyncManager.mJournalDeleteFile;
            if (file == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mJournalDeleteFile");
                file = null;
            }
            syncManager.appendToJournal(file, arrayList);
            return Unit.INSTANCE;
        }
    }

    public final void startSync() {
        if (ENABLED) {
            GigyaManager.INSTANCE.getUserAccountDetails(new GigyaManager.OnUserAccountInfoResult() { // from class: com.piaggio.bike.data.synchronization.SyncManager.startSync.1
                @Override // com.piaggio.bike.data.authentication.GigyaManager.OnUserAccountInfoResult
                public void onError(GigyaError response) {
                }

                @Override // com.piaggio.bike.data.authentication.GigyaManager.OnUserAccountInfoResult
                public void onNoValidSessionFound() {
                }

                @Override // com.piaggio.bike.data.authentication.GigyaManager.OnUserAccountInfoResult
                public void onSuccess(GigyaManager.PiaggioGigyaAccount response) {
                    if (response != null) {
                        String uid = response.getUID();
                        String uIDSignature = response.getUIDSignature();
                        Long signatureTimestamp = response.getSignatureTimestamp();
                        if (uid == null || uIDSignature == null || signatureTimestamp == null) {
                            return;
                        }
                        SyncManager.INSTANCE.synchronize(uid, uIDSignature, signatureTimestamp.longValue());
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HashMap<String, JournalEntry> loadJournal(File journalFile) {
        final HashMap<String, JournalEntry> map = new HashMap<>();
        if (!journalFile.exists()) {
            return map;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.LongRef longRef = new Ref.LongRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        String str = TAG;
        Log.d(str, "loadJournal START: " + journalFile.getAbsolutePath());
        Reader inputStreamReader = new InputStreamReader(new FileInputStream(journalFile), Charsets.UTF_8);
        TextStreamsKt.forEachLine(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192), new Function1() { // from class: com.piaggio.bike.data.synchronization.SyncManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncManager.loadJournal$lambda$0(objectRef, objectRef2, longRef, objectRef3, map, (String) obj);
            }
        });
        Log.d(str, "loadJournal END. There are " + map.size() + " entry");
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v5, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v5, types: [T, com.piaggio.bike.database.entities.Synchronizable$Type, java.lang.Object] */
    public static final Unit loadJournal$lambda$0(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.LongRef longRef, Ref.ObjectRef objectRef3, HashMap map, String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        objectRef.element = StringsKt.split$default((CharSequence) line, new String[]{","}, false, 0, 6, (Object) null);
        objectRef2.element = ((List) objectRef.element).get(0);
        longRef.element = Long.parseLong((String) ((List) objectRef.element).get(1));
        ?? type = Synchronizable.Type.INSTANCE.toType((String) ((List) objectRef.element).get(2));
        Intrinsics.checkNotNull(type);
        objectRef3.element = type;
        map.put(objectRef2.element, new JournalEntry((String) objectRef2.element, longRef.element, (Synchronizable.Type) objectRef3.element));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void appendToJournal(File journalFile, List<JournalEntry> entryList) {
        synchronized (journalFile) {
            Log.d(TAG, "appendToJournal " + entryList.size() + " entries: START");
            Writer outputStreamWriter = new OutputStreamWriter(new FileOutputStream(journalFile, true), Charsets.UTF_8);
            BufferedWriter bufferedWriter = outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192);
            try {
                BufferedWriter bufferedWriter2 = bufferedWriter;
                for (JournalEntry journalEntry : entryList) {
                    bufferedWriter2.write(journalEntry.getSyncId() + "," + journalEntry.getSyncTimestampSec() + "," + journalEntry.getSyncType().getType() + "\n");
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedWriter, null);
                Log.d(TAG, "appendToJournal END");
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedWriter, th);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cleanJournal(File journalFile) {
        synchronized (journalFile) {
            Log.d(TAG, "cleanFile " + journalFile);
            Writer outputStreamWriter = new OutputStreamWriter(new FileOutputStream(journalFile, false), Charsets.UTF_8);
            BufferedWriter bufferedWriter = outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192);
            try {
                bufferedWriter.write("");
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedWriter, null);
                Unit unit2 = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedWriter, th);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.synchronization.SyncManager$synchronize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SyncManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.synchronization.SyncManager$synchronize$1", f = "SyncManager.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {187, 263, 285}, m = "invokeSuspend", n = {"authenticationObj", "authResp", "it", "$i$a$-let-SyncManager$synchronize$1$1", "authenticationObj", "authResp", "it", "deleteHashMap", "addHashMap", "vehicleToPushIdList", "activityToPushIdList", "reminderToPushIdList", "pushRequestList", "vehicleToPushList", "activityToPushList", "reminderToPushList", "$i$a$-let-SyncManager$synchronize$1$1", "authenticationObj", "authResp", "it", "deleteHashMap", "addHashMap", "vehicleToPushIdList", "activityToPushIdList", "reminderToPushIdList", "pushRequestList", "vehicleToPushList", "activityToPushList", "reminderToPushList", "deleteRequestList", "$i$a$-let-SyncManager$synchronize$1$1", "pushRequestsSuccess"}, nl = {FacebookRequestErrorClassification.EC_INVALID_TOKEN, 264, 286}, s = {"L$0", "L$1", "L$3", "I$0", "L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "Z$0"}, v = 2)
    static final class C04471 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $signature;
        final /* synthetic */ long $timestamp;
        final /* synthetic */ String $userID;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        int label;

        /* JADX INFO: renamed from: com.piaggio.bike.data.synchronization.SyncManager$synchronize$1$WhenMappings */
        /* JADX INFO: compiled from: SyncManager.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Synchronizable.Type.values().length];
                try {
                    iArr[Synchronizable.Type.VEHICLES.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Synchronizable.Type.ACTIVITIES.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Synchronizable.Type.REMINDERS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04471(String str, String str2, long j, Continuation<? super C04471> continuation) {
            super(2, continuation);
            this.$userID = str;
            this.$signature = str2;
            this.$timestamp = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C04471(this.$userID, this.$signature, this.$timestamp, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04471) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:65:0x03b5  */
        /* JADX WARN: Code duplicated, block: B:67:0x03c1  */
        /* JADX WARN: Code duplicated, block: B:70:0x03d8 A[LOOP:0: B:68:0x03d2->B:70:0x03d8, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:74:0x0479  */
        /* JADX WARN: Code duplicated, block: B:77:0x0482  */
        /* JADX WARN: Code duplicated, block: B:79:0x048e  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SyncWSClient.AuthenticationResponseObj authenticationResponseObj;
            SyncWSClient.AuthenticationRequestObj authenticationRequestObj;
            WSResult wSResult;
            SyncWSClient.AuthenticationResponseObj authenticationResponseObj2;
            String str;
            int i;
            ArrayList arrayList;
            List<Activity> list;
            List<Reminder> list2;
            Object objExecutePushRequests;
            int i2;
            String str2;
            ArrayList arrayList2;
            HashMap map;
            List<Vehicle> list3;
            HashMap map2;
            ArrayList arrayList3;
            ArrayList arrayList4;
            boolean zBooleanValue;
            ArrayList arrayList5;
            Object objExecuteDeleteRequests;
            SyncWSClient.AuthenticationResponseObj authenticationResponseObj3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            File file = null;
            int i4 = 1;
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                SyncWSClient.AuthenticationRequestObj authenticationRequestObj2 = new SyncWSClient.AuthenticationRequestObj(this.$userID, new SyncWSClient.AuthenticationRequestObj.Claim(this.$signature, this.$timestamp));
                SyncWSClient syncWSClient = SyncManager.wsClient;
                if (syncWSClient == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("wsClient");
                    syncWSClient = null;
                }
                WSResult wSResultExecuteSync = syncWSClient.executeSync(new SyncWSClient.AuthenticationRequest(SyncManager.mMapper, authenticationRequestObj2));
                if (wSResultExecuteSync.getSuccess() && (authenticationResponseObj = (SyncWSClient.AuthenticationResponseObj) wSResultExecuteSync.getData()) != null) {
                    String str3 = this.$userID;
                    SyncManager syncManager = SyncManager.INSTANCE;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(authenticationRequestObj2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(wSResultExecuteSync);
                    this.L$2 = str3;
                    this.L$3 = authenticationResponseObj;
                    this.I$0 = 0;
                    this.label = 1;
                    if (syncManager.writeAllEntitiesToJournalAddFile(str3, this) != coroutine_suspended) {
                        authenticationRequestObj = authenticationRequestObj2;
                        wSResult = wSResultExecuteSync;
                        authenticationResponseObj2 = authenticationResponseObj;
                        str = str3;
                        i = 0;
                    }
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            if (i3 == 1) {
                i = this.I$0;
                authenticationResponseObj2 = (SyncWSClient.AuthenticationResponseObj) this.L$3;
                str = (String) this.L$2;
                WSResult wSResult2 = (WSResult) this.L$1;
                authenticationRequestObj = (SyncWSClient.AuthenticationRequestObj) this.L$0;
                ResultKt.throwOnFailure(obj);
                wSResult = wSResult2;
            } else {
                if (i3 == 2) {
                    int i5 = this.I$0;
                    List<Reminder> list4 = (List) this.L$12;
                    List<Activity> list5 = (List) this.L$11;
                    list3 = (List) this.L$10;
                    arrayList2 = (ArrayList) this.L$9;
                    arrayList = (ArrayList) this.L$8;
                    ArrayList arrayList6 = (ArrayList) this.L$7;
                    ArrayList arrayList7 = (ArrayList) this.L$6;
                    HashMap map3 = (HashMap) this.L$5;
                    HashMap map4 = (HashMap) this.L$4;
                    SyncWSClient.AuthenticationResponseObj authenticationResponseObj4 = (SyncWSClient.AuthenticationResponseObj) this.L$3;
                    String str4 = (String) this.L$2;
                    wSResult = (WSResult) this.L$1;
                    SyncWSClient.AuthenticationRequestObj authenticationRequestObj3 = (SyncWSClient.AuthenticationRequestObj) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    authenticationRequestObj = authenticationRequestObj3;
                    authenticationResponseObj2 = authenticationResponseObj4;
                    map = map4;
                    map2 = map3;
                    arrayList3 = arrayList7;
                    arrayList4 = arrayList6;
                    list2 = list4;
                    list = list5;
                    objExecutePushRequests = obj;
                    i2 = i5;
                    str2 = str4;
                    zBooleanValue = ((Boolean) objExecutePushRequests).booleanValue();
                    if (!zBooleanValue) {
                        Log.e(SyncManager.TAG, "executePushRequests returns with failure");
                        return Unit.INSTANCE;
                    }
                    arrayList5 = new ArrayList();
                    for (Map.Entry entry : map.entrySet()) {
                        JournalEntry journalEntry = (JournalEntry) entry.getValue();
                        arrayList5.add(new SyncWSClient.DeleteRequest(new SyncWSClient.DeleteRequestObj(authenticationResponseObj2.getToken(), journalEntry.getSyncTimestampSec(), journalEntry.getSyncId(), journalEntry.getSyncType().getType())));
                        list3 = list3;
                        arrayList2 = arrayList2;
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(authenticationRequestObj);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(wSResult);
                    this.L$2 = str2;
                    this.L$3 = authenticationResponseObj2;
                    this.L$4 = SpillingKt.nullOutSpilledVariable(map);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(map2);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(arrayList3);
                    this.L$7 = SpillingKt.nullOutSpilledVariable(arrayList4);
                    this.L$8 = SpillingKt.nullOutSpilledVariable(arrayList);
                    this.L$9 = SpillingKt.nullOutSpilledVariable(arrayList2);
                    this.L$10 = SpillingKt.nullOutSpilledVariable(list3);
                    this.L$11 = SpillingKt.nullOutSpilledVariable(list);
                    this.L$12 = SpillingKt.nullOutSpilledVariable(list2);
                    this.L$13 = SpillingKt.nullOutSpilledVariable(arrayList5);
                    this.I$0 = i2;
                    this.Z$0 = zBooleanValue;
                    this.label = 3;
                    objExecuteDeleteRequests = SyncManager.INSTANCE.executeDeleteRequests(arrayList5, this);
                    if (objExecuteDeleteRequests != coroutine_suspended) {
                        authenticationResponseObj3 = authenticationResponseObj2;
                    }
                    return coroutine_suspended;
                }
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                authenticationResponseObj3 = (SyncWSClient.AuthenticationResponseObj) this.L$3;
                str2 = (String) this.L$2;
                ResultKt.throwOnFailure(obj);
                objExecuteDeleteRequests = obj;
            }
            if (!((Boolean) objExecuteDeleteRequests).booleanValue()) {
                Log.e(SyncManager.TAG, "executeDeleteRequests returns with failure");
                return Unit.INSTANCE;
            }
            SyncManager.INSTANCE.executeFetchRequestAndImport(str2, authenticationResponseObj3.getToken());
            return Unit.INSTANCE;
            SyncManager syncManager2 = SyncManager.INSTANCE;
            File file2 = SyncManager.mJournalAddFile;
            if (file2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mJournalAddFile");
                file2 = null;
            }
            HashMap mapLoadJournal = syncManager2.loadJournal(file2);
            SyncManager syncManager3 = SyncManager.INSTANCE;
            File file3 = SyncManager.mJournalDeleteFile;
            if (file3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mJournalDeleteFile");
            } else {
                file = file3;
            }
            HashMap mapLoadJournal2 = syncManager3.loadJournal(file);
            ArrayList arrayList8 = new ArrayList();
            ArrayList arrayList9 = new ArrayList();
            arrayList = new ArrayList();
            for (Map.Entry entry2 : mapLoadJournal.entrySet()) {
                String str5 = (String) entry2.getKey();
                JournalEntry journalEntry2 = (JournalEntry) entry2.getValue();
                if (mapLoadJournal2.get(str5) == null) {
                    int i6 = WhenMappings.$EnumSwitchMapping$0[journalEntry2.getSyncType().ordinal()];
                    if (i6 == i4) {
                        Boxing.boxBoolean(arrayList8.add(str5));
                    } else if (i6 == 2) {
                        Boxing.boxBoolean(arrayList9.add(str5));
                    } else if (i6 != 3) {
                        Unit unit = Unit.INSTANCE;
                    } else {
                        Boxing.boxBoolean(arrayList.add(str5));
                    }
                } else {
                    mapLoadJournal2.remove(str5);
                }
                i4 = 1;
            }
            ArrayList arrayList10 = new ArrayList();
            Log.d(SyncManager.TAG, "vehicleToPushIdList: " + arrayList8.size());
            List<Vehicle> allByIds = AppDatabase.INSTANCE.getINSTANCE().vehicle().getAllByIds(str, arrayList8);
            Log.d(SyncManager.TAG, "vehicleToPushList: " + allByIds.size());
            for (Iterator<Vehicle> it2 = allByIds.iterator(); it2.hasNext(); it2 = it2) {
                Vehicle next = it2.next();
                arrayList10.add(new SyncWSClient.PostRequest(SyncManager.mMapper, new SyncWSClient.PostRequestObj(authenticationResponseObj2.getToken(), next.getSyncTimestampSec(), next.getSyncId(), SyncWSClient.INSTANCE.getCOLLECTION_VEHICLES(), SyncManager.INSTANCE.vehicleToJSON(next))));
            }
            Log.d(SyncManager.TAG, "activityToPushIdList: " + arrayList9.size());
            List<Activity> allByIds2 = AppDatabase.INSTANCE.getINSTANCE().activity().getAllByIds(str, arrayList9);
            list = allByIds2;
            Log.d(SyncManager.TAG, "activityToPushList: " + allByIds2.size());
            for (Iterator<Activity> it3 = list.iterator(); it3.hasNext(); it3 = it3) {
                Activity next2 = it3.next();
                arrayList10.add(new SyncWSClient.PostRequest(SyncManager.mMapper, new SyncWSClient.PostRequestObj(authenticationResponseObj2.getToken(), next2.getSyncTimestampSec(), next2.getSyncId(), SyncWSClient.INSTANCE.getCOLLECTION_ACTIVITIES(), SyncManager.INSTANCE.activityToJSON(next2))));
            }
            Log.d(SyncManager.TAG, "reminderToPushIdList: " + arrayList.size());
            List<Reminder> allByIds3 = AppDatabase.INSTANCE.getINSTANCE().reminder().getAllByIds(str, arrayList);
            list2 = allByIds3;
            Log.d(SyncManager.TAG, "reminderToPushList: " + allByIds3.size());
            for (Iterator<Reminder> it4 = list2.iterator(); it4.hasNext(); it4 = it4) {
                Reminder next3 = it4.next();
                arrayList10.add(new SyncWSClient.PostRequest(SyncManager.mMapper, new SyncWSClient.PostRequestObj(authenticationResponseObj2.getToken(), next3.getSyncTimestampSec(), next3.getSyncId(), SyncWSClient.INSTANCE.getCOLLECTION_REMINDERS(), SyncManager.INSTANCE.reminderToJSON(next3))));
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(authenticationRequestObj);
            this.L$1 = SpillingKt.nullOutSpilledVariable(wSResult);
            this.L$2 = str;
            this.L$3 = authenticationResponseObj2;
            this.L$4 = mapLoadJournal2;
            this.L$5 = SpillingKt.nullOutSpilledVariable(mapLoadJournal);
            this.L$6 = SpillingKt.nullOutSpilledVariable(arrayList8);
            this.L$7 = SpillingKt.nullOutSpilledVariable(arrayList9);
            this.L$8 = SpillingKt.nullOutSpilledVariable(arrayList);
            this.L$9 = SpillingKt.nullOutSpilledVariable(arrayList10);
            this.L$10 = SpillingKt.nullOutSpilledVariable(allByIds);
            this.L$11 = SpillingKt.nullOutSpilledVariable(list);
            this.L$12 = SpillingKt.nullOutSpilledVariable(list2);
            this.I$0 = i;
            this.label = 2;
            objExecutePushRequests = SyncManager.INSTANCE.executePushRequests(arrayList10, this);
            if (objExecutePushRequests != coroutine_suspended) {
                i2 = i;
                str2 = str;
                arrayList2 = arrayList10;
                map = mapLoadJournal2;
                list3 = allByIds;
                map2 = mapLoadJournal;
                arrayList3 = arrayList8;
                arrayList4 = arrayList9;
                zBooleanValue = ((Boolean) objExecutePushRequests).booleanValue();
                if (!zBooleanValue) {
                    Log.e(SyncManager.TAG, "executePushRequests returns with failure");
                    return Unit.INSTANCE;
                }
                arrayList5 = new ArrayList();
                while (r16.hasNext()) {
                    JournalEntry journalEntry3 = (JournalEntry) entry.getValue();
                    arrayList5.add(new SyncWSClient.DeleteRequest(new SyncWSClient.DeleteRequestObj(authenticationResponseObj2.getToken(), journalEntry3.getSyncTimestampSec(), journalEntry3.getSyncId(), journalEntry3.getSyncType().getType())));
                    list3 = list3;
                    arrayList2 = arrayList2;
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(authenticationRequestObj);
                this.L$1 = SpillingKt.nullOutSpilledVariable(wSResult);
                this.L$2 = str2;
                this.L$3 = authenticationResponseObj2;
                this.L$4 = SpillingKt.nullOutSpilledVariable(map);
                this.L$5 = SpillingKt.nullOutSpilledVariable(map2);
                this.L$6 = SpillingKt.nullOutSpilledVariable(arrayList3);
                this.L$7 = SpillingKt.nullOutSpilledVariable(arrayList4);
                this.L$8 = SpillingKt.nullOutSpilledVariable(arrayList);
                this.L$9 = SpillingKt.nullOutSpilledVariable(arrayList2);
                this.L$10 = SpillingKt.nullOutSpilledVariable(list3);
                this.L$11 = SpillingKt.nullOutSpilledVariable(list);
                this.L$12 = SpillingKt.nullOutSpilledVariable(list2);
                this.L$13 = SpillingKt.nullOutSpilledVariable(arrayList5);
                this.I$0 = i2;
                this.Z$0 = zBooleanValue;
                this.label = 3;
                objExecuteDeleteRequests = SyncManager.INSTANCE.executeDeleteRequests(arrayList5, this);
                if (objExecuteDeleteRequests != coroutine_suspended) {
                    authenticationResponseObj3 = authenticationResponseObj2;
                    if (!((Boolean) objExecuteDeleteRequests).booleanValue()) {
                        Log.e(SyncManager.TAG, "executeDeleteRequests returns with failure");
                        return Unit.INSTANCE;
                    }
                    SyncManager.INSTANCE.executeFetchRequestAndImport(str2, authenticationResponseObj3.getToken());
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void synchronize(String userID, String signature, long timestamp) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), Dispatchers.getIO(), null, new C04471(userID, signature, timestamp, null), 2, null);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.synchronization.SyncManager$executePushRequests$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SyncManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.synchronization.SyncManager$executePushRequests$2", f = "SyncManager.kt", i = {0, 0, 0, 0}, l = {343}, m = "invokeSuspend", n = {"$this$coroutineScope", "bundleProducer", "deferredList", "consumerWorkers"}, nl = {344}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 2)
    static final class C04442 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ List<SyncWSClient.PostRequest> $requestList;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04442(List<SyncWSClient.PostRequest> list, Continuation<? super C04442> continuation) {
            super(2, continuation);
            this.$requestList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04442 c04442 = new C04442(this.$requestList, continuation);
            c04442.L$0 = obj;
            return c04442;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C04442) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = false;
            File file = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Log.d(SyncManager.TAG, "executePushRequests: there are " + this.$requestList.size() + " requests to launch");
                if (this.$requestList.isEmpty()) {
                    return Boxing.boxBoolean(true);
                }
                ReceiveChannel receiveChannelProduce$default = ProduceKt.produce$default(coroutineScope, null, 4, new SyncManager$executePushRequests$2$bundleProducer$1(this.$requestList, null), 1, null);
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < 2; i2++) {
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new SyncManager$executePushRequests$2$1$1(receiveChannelProduce$default, i2, null), 3, null));
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(receiveChannelProduce$default);
                this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList);
                this.I$0 = 2;
                this.label = 1;
                obj = AwaitKt.awaitAll(arrayList, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List<SyncWSClient.PostRequest> listFlatten = CollectionsKt.flatten((List) obj);
            Log.d(SyncManager.TAG, "There are " + listFlatten.size() + " failed requests");
            SyncManager syncManager = SyncManager.INSTANCE;
            File file2 = SyncManager.mJournalAddFile;
            if (file2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mJournalAddFile");
                file2 = null;
            }
            syncManager.cleanJournal(file2);
            if (listFlatten.isEmpty()) {
                z = true;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (SyncWSClient.PostRequest postRequest : listFlatten) {
                    String documentId = postRequest.getPostRequestObj().getDocumentId();
                    long timestampSec = postRequest.getPostRequestObj().getTimestampSec();
                    Synchronizable.Type type = Synchronizable.Type.INSTANCE.toType(postRequest.getPostRequestObj().getDocumentCollection());
                    Intrinsics.checkNotNull(type);
                    arrayList2.add(new JournalEntry(documentId, timestampSec, type));
                }
                SyncManager syncManager2 = SyncManager.INSTANCE;
                File file3 = SyncManager.mJournalAddFile;
                if (file3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mJournalAddFile");
                } else {
                    file = file3;
                }
                syncManager2.appendToJournal(file, arrayList2);
            }
            Log.d(SyncManager.TAG, "executePushRequests finished: " + z);
            return Boxing.boxBoolean(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object executePushRequests(List<SyncWSClient.PostRequest> list, Continuation<? super Boolean> continuation) {
        return CoroutineScopeKt.coroutineScope(new C04442(list, null), continuation);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.synchronization.SyncManager$executeDeleteRequests$2, reason: invalid class name */
    /* JADX INFO: compiled from: SyncManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.synchronization.SyncManager$executeDeleteRequests$2", f = "SyncManager.kt", i = {0, 0, 0, 0}, l = {417}, m = "invokeSuspend", n = {"$this$coroutineScope", "bundleProducer", "deferredList", "consumerWorkers"}, nl = {418}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ List<SyncWSClient.DeleteRequest> $requestList;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<SyncWSClient.DeleteRequest> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$requestList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$requestList, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            File file = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Log.d(SyncManager.TAG, "executeDeleteRequests: there are " + this.$requestList.size() + " requests to launch");
                if (this.$requestList.isEmpty()) {
                    return Boxing.boxBoolean(true);
                }
                ReceiveChannel receiveChannelProduce$default = ProduceKt.produce$default(coroutineScope, null, 4, new SyncManager$executeDeleteRequests$2$bundleProducer$1(this.$requestList, null), 1, null);
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < 2; i2++) {
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new SyncManager$executeDeleteRequests$2$1$1(receiveChannelProduce$default, i2, null), 3, null));
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(receiveChannelProduce$default);
                this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList);
                this.I$0 = 2;
                this.label = 1;
                obj = AwaitKt.awaitAll(arrayList, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List listFlatten = CollectionsKt.flatten((List) obj);
            Log.d(SyncManager.TAG, "There are " + listFlatten.size() + " failed requests");
            SyncManager syncManager = SyncManager.INSTANCE;
            File file2 = SyncManager.mJournalDeleteFile;
            if (file2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mJournalDeleteFile");
            } else {
                file = file2;
            }
            syncManager.cleanJournal(file);
            Log.d(SyncManager.TAG, "executeDeleteRequests finished: true");
            return Boxing.boxBoolean(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object executeDeleteRequests(List<SyncWSClient.DeleteRequest> list, Continuation<? super Boolean> continuation) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(list, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void executeFetchRequestAndImport(String userID, String token) {
        SyncWSClient.FetchRequestObj fetchRequestObj = new SyncWSClient.FetchRequestObj(token, SyncWSClient.INSTANCE.getCOLLECTION_VEHICLES());
        SyncWSClient syncWSClient = wsClient;
        if (syncWSClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wsClient");
            syncWSClient = null;
        }
        WSResult wSResultExecuteSync = syncWSClient.executeSync(new SyncWSClient.FetchRequest(fetchRequestObj));
        if (wSResultExecuteSync.getSuccess()) {
            SyncWSClient.FetchResponseObj fetchResponseObj = (SyncWSClient.FetchResponseObj) wSResultExecuteSync.getData();
            importVehicles(userID, fetchResponseObj != null ? fetchResponseObj.getRawJSON() : null);
        } else {
            Log.e(TAG, "Error importing vehicles - get response code: " + wSResultExecuteSync.getCode());
        }
        SyncWSClient.FetchRequestObj fetchRequestObj2 = new SyncWSClient.FetchRequestObj(token, SyncWSClient.INSTANCE.getCOLLECTION_ACTIVITIES());
        SyncWSClient syncWSClient2 = wsClient;
        if (syncWSClient2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wsClient");
            syncWSClient2 = null;
        }
        WSResult wSResultExecuteSync2 = syncWSClient2.executeSync(new SyncWSClient.FetchRequest(fetchRequestObj2));
        if (wSResultExecuteSync2.getSuccess()) {
            SyncWSClient.FetchResponseObj fetchResponseObj2 = (SyncWSClient.FetchResponseObj) wSResultExecuteSync2.getData();
            importActivities(userID, fetchResponseObj2 != null ? fetchResponseObj2.getRawJSON() : null);
        } else {
            Log.e(TAG, "Error importing activities - get response code: " + wSResultExecuteSync2.getCode());
        }
        SyncWSClient.FetchRequestObj fetchRequestObj3 = new SyncWSClient.FetchRequestObj(token, SyncWSClient.INSTANCE.getCOLLECTION_REMINDERS());
        SyncWSClient syncWSClient3 = wsClient;
        if (syncWSClient3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wsClient");
            syncWSClient3 = null;
        }
        WSResult wSResultExecuteSync3 = syncWSClient3.executeSync(new SyncWSClient.FetchRequest(fetchRequestObj3));
        if (wSResultExecuteSync3.getSuccess()) {
            SyncWSClient.FetchResponseObj fetchResponseObj3 = (SyncWSClient.FetchResponseObj) wSResultExecuteSync3.getData();
            importReminders(userID, fetchResponseObj3 != null ? fetchResponseObj3.getRawJSON() : null);
        } else {
            Log.e(TAG, "Error importing reminders - get response code: " + wSResultExecuteSync3.getCode());
        }
        DataManager.INSTANCE.updateAppStatus();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00fa  */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x00fa, please report this as an issue */
    private final void importVehicles(String userId, String json) {
        Map<String, ? extends Object>[] mapArr = (Map[]) mMapper.fromJson(json, new TypeToken<Map<String, ? extends Object>[]>() { // from class: com.piaggio.bike.data.synchronization.SyncManager$importVehicles$map$1
        }.getType());
        Log.d(TAG, "There are " + mapArr.length + " vehicles to import");
        ArrayList arrayList = new ArrayList();
        List<Vehicle> all = AppDatabase.INSTANCE.getINSTANCE().vehicle().getAll(userId);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(all, 10)), 16));
        for (Vehicle vehicle : all) {
            Pair pair = new Pair(vehicle.getSerial(), vehicle);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        Map mutableMap = MapsKt.toMutableMap(linkedHashMap);
        Intrinsics.checkNotNull(mapArr);
        for (Map<String, ? extends Object> map : mapArr) {
            Object obj = map.get("ID");
            String str = obj instanceof String ? (String) obj : null;
            Object obj2 = map.get("TIMESTAMP");
            Double d = obj2 instanceof Double ? (Double) obj2 : null;
            Long lValueOf = d != null ? Long.valueOf(((long) d.doubleValue()) * ((long) 1000)) : null;
            if (str == null || lValueOf == null) {
                Integer.valueOf(Log.e(TAG, "Invalid vehicle: id " + str + ", timestamp: " + lValueOf));
            } else if (mutableMap.get(str) != null) {
                Object obj3 = mutableMap.get(str);
                Intrinsics.checkNotNull(obj3);
                long j = 1000;
                if (((Vehicle) obj3).getUpdateTimestamp() / j <= lValueOf.longValue() / j) {
                    Log.d(TAG, "Vehicle " + str + " already inserted and updated, skip");
                    mutableMap.remove(str);
                } else {
                    Vehicle vehicleVehicleFromJSON = vehicleFromJSON(str, userId, lValueOf.longValue(), map);
                    Log.d(TAG, "Inserting vehicle " + vehicleVehicleFromJSON + " (ID: " + str + ", TIMESTAMP: " + lValueOf + Constants.CLOSER);
                    arrayList.add(vehicleVehicleFromJSON);
                }
            } else {
                Vehicle vehicleVehicleFromJSON2 = vehicleFromJSON(str, userId, lValueOf.longValue(), map);
                Log.d(TAG, "Inserting vehicle " + vehicleVehicleFromJSON2 + " (ID: " + str + ", TIMESTAMP: " + lValueOf + Constants.CLOSER);
                arrayList.add(vehicleVehicleFromJSON2);
            }
        }
        String str2 = TAG;
        Log.d(str2, "InsertOrUpdate " + arrayList.size() + " vehicles");
        VehicleDao vehicleDaoVehicle = AppDatabase.INSTANCE.getINSTANCE().vehicle();
        Vehicle[] vehicleArr = (Vehicle[]) arrayList.toArray(new Vehicle[0]);
        vehicleDaoVehicle.insertOrUpdate(Arrays.copyOf(vehicleArr, vehicleArr.length));
        if (mutableMap.size() != 0) {
            Log.d(str2, "Delete " + mutableMap.size() + " vehicles");
            AppDatabase.INSTANCE.getINSTANCE().vehicle().deleteByIds(userId, CollectionsKt.toList(mutableMap.keySet()));
            return;
        }
        Log.d(str2, "No vehicles to delete");
    }

    private final void importActivities(String userId, String json) {
        String str = userId;
        Map<String, ? extends Object>[] mapArr = (Map[]) mMapper.fromJson(json, new TypeToken<Map<String, ? extends Object>[]>() { // from class: com.piaggio.bike.data.synchronization.SyncManager$importActivities$map$1
        }.getType());
        Log.d(TAG, "There are " + mapArr.length + " activities to import");
        Activity.TypeConv typeConv = new Activity.TypeConv();
        ArrayList arrayList = new ArrayList();
        List<Activity> all = AppDatabase.INSTANCE.getINSTANCE().activity().getAll(str);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(all, 10)), 16));
        for (Activity activity : all) {
            Pair pair = new Pair(activity.getId(), activity);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        Map mutableMap = MapsKt.toMutableMap(linkedHashMap);
        Intrinsics.checkNotNull(mapArr);
        for (Map<String, ? extends Object> map : mapArr) {
            Object obj = map.get("ID");
            String str2 = obj instanceof String ? (String) obj : null;
            Object obj2 = map.get("TIMESTAMP");
            Double d = obj2 instanceof Double ? (Double) obj2 : null;
            Long lValueOf = d != null ? Long.valueOf(((long) d.doubleValue()) * ((long) 1000)) : null;
            Object obj3 = map.get("vehicle_id");
            String str3 = obj3 instanceof String ? (String) obj3 : null;
            Object obj4 = map.get("type");
            String str4 = obj4 instanceof String ? (String) obj4 : null;
            if (str4 == null) {
                str4 = "";
            }
            Activity.Type type = typeConv.toType(str4);
            if (str2 == null || lValueOf == null || str3 == null || type == null) {
                Integer.valueOf(Log.e(TAG, "invalid activity: id " + str2 + ", timestamp: " + lValueOf));
            } else {
                if (mutableMap.get(str2) != null) {
                    Object obj5 = mutableMap.get(str2);
                    Intrinsics.checkNotNull(obj5);
                    long j = 1000;
                    if (((Activity) obj5).getUpdateTimestamp() / j <= lValueOf.longValue() / j) {
                        Log.d(TAG, "Activity " + str2 + " already inserted and updated, skip");
                        mutableMap.remove(str2);
                        str = userId;
                    }
                }
                str = userId;
                Activity activityActivityFromJSON = activityFromJSON(str2, str, str3, type, lValueOf.longValue(), map);
                Log.d(TAG, "Inserting activity " + activityActivityFromJSON + " (ID: " + str2 + ", TIMESTAMP: " + lValueOf + Constants.CLOSER);
                arrayList.add(activityActivityFromJSON);
            }
        }
        String str5 = TAG;
        Log.d(str5, "InsertOrUpdate " + arrayList.size() + " activities");
        ActivityDao activityDaoActivity = AppDatabase.INSTANCE.getINSTANCE().activity();
        Activity[] activityArr = (Activity[]) arrayList.toArray(new Activity[0]);
        activityDaoActivity.insertOrUpdate(Arrays.copyOf(activityArr, activityArr.length));
        if (mutableMap.size() != 0) {
            Log.d(str5, "Delete " + mutableMap.size() + " activities");
            AppDatabase.INSTANCE.getINSTANCE().activity().deleteByIds(str, CollectionsKt.toList(mutableMap.keySet()));
            return;
        }
        Log.d(str5, "No activities to delete");
    }

    private final void importReminders(String userId, String json) {
        String str = userId;
        Map<String, ? extends Object>[] mapArr = (Map[]) mMapper.fromJson(json, new TypeToken<Map<String, ? extends Object>[]>() { // from class: com.piaggio.bike.data.synchronization.SyncManager$importReminders$map$1
        }.getType());
        Log.d(TAG, "There are " + mapArr.length + " reminders to import");
        Reminder.TypeConv typeConv = new Reminder.TypeConv();
        ArrayList arrayList = new ArrayList();
        List<Reminder> all = AppDatabase.INSTANCE.getINSTANCE().reminder().getAll(str);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(all, 10)), 16));
        for (Reminder reminder : all) {
            Pair pair = new Pair(reminder.getId(), reminder);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        Map mutableMap = MapsKt.toMutableMap(linkedHashMap);
        Intrinsics.checkNotNull(mapArr);
        for (Map<String, ? extends Object> map : mapArr) {
            Object obj = map.get("ID");
            String str2 = obj instanceof String ? (String) obj : null;
            Object obj2 = map.get("TIMESTAMP");
            Double d = obj2 instanceof Double ? (Double) obj2 : null;
            Long lValueOf = d != null ? Long.valueOf(((long) d.doubleValue()) * ((long) 1000)) : null;
            Object obj3 = map.get("vehicle_id");
            String str3 = obj3 instanceof String ? (String) obj3 : null;
            Object obj4 = map.get("type");
            String str4 = obj4 instanceof String ? (String) obj4 : null;
            if (str4 == null) {
                str4 = "";
            }
            Reminder.Type type = typeConv.toType(str4);
            if (str2 == null || lValueOf == null || str3 == null || type == null) {
                Integer.valueOf(Log.e(TAG, "Invalid reminder: id " + str2 + ", timestamp: " + lValueOf));
            } else {
                if (mutableMap.get(str2) != null) {
                    Object obj5 = mutableMap.get(str2);
                    Intrinsics.checkNotNull(obj5);
                    long j = 1000;
                    if (((Reminder) obj5).getUpdateTimestamp() / j <= lValueOf.longValue() / j) {
                        Log.d(TAG, "Reminder " + str2 + " already inserted and updated, skip");
                        mutableMap.remove(str2);
                        str = userId;
                    }
                }
                str = userId;
                Reminder reminderReminderFromJSON = reminderFromJSON(str2, str, str3, type, lValueOf.longValue(), map);
                Log.d(TAG, "Reminder to insertOrUpdate: " + reminderReminderFromJSON + " (ID: " + str2 + ", TIMESTAMP: " + lValueOf + ", type: " + type + Constants.CLOSER);
                arrayList.add(reminderReminderFromJSON);
            }
        }
        String str5 = TAG;
        Log.d(str5, "InsertOrUpdate " + arrayList.size() + " reminders");
        ReminderDao reminderDaoReminder = AppDatabase.INSTANCE.getINSTANCE().reminder();
        Reminder[] reminderArr = (Reminder[]) arrayList.toArray(new Reminder[0]);
        reminderDaoReminder.insertOrUpdate(Arrays.copyOf(reminderArr, reminderArr.length));
        if (mutableMap.size() != 0) {
            Log.d(str5, "Delete " + mutableMap.size() + " reminders");
            AppDatabase.INSTANCE.getINSTANCE().reminder().deleteByIds(str, CollectionsKt.toList(mutableMap.keySet()));
            return;
        }
        Log.d(str5, "No reminders to delete");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x0139  */
    /* JADX WARN: Code duplicated, block: B:48:0x015d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0157, code lost:
    
        if (r9.join(r0) == r1) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object writeAllEntitiesToJournalAddFile(String str, Continuation<? super Unit> continuation) throws IOException {
        C04481 c04481;
        List<Vehicle> all;
        List<Vehicle> list;
        List<Activity> all2;
        String str2;
        List<Activity> list2;
        List<Reminder> all3;
        Job jobAddToSync;
        if (continuation instanceof C04481) {
            c04481 = (C04481) continuation;
            if ((c04481.label & Integer.MIN_VALUE) != 0) {
                c04481.label -= Integer.MIN_VALUE;
            } else {
                c04481 = new C04481(continuation);
            }
        } else {
            c04481 = new C04481(continuation);
        }
        Object obj = c04481.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c04481.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str3 = TAG;
            Log.d(str3, "writeAllEntitiesToJournalAddFile");
            File file = mJournalAddFile;
            File file2 = null;
            if (file == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mJournalAddFile");
                file = null;
            }
            if (file.exists()) {
                Log.w(str3, "no entities to write!");
                return Unit.INSTANCE;
            }
            File file3 = mJournalAddFile;
            if (file3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mJournalAddFile");
            } else {
                file2 = file3;
            }
            file2.createNewFile();
            all = AppDatabase.INSTANCE.getINSTANCE().vehicle().getAll(str);
            Vehicle[] vehicleArr = (Vehicle[]) all.toArray(new Vehicle[0]);
            Job jobAddToSync2 = addToSync((Synchronizable[]) Arrays.copyOf(vehicleArr, vehicleArr.length));
            if (jobAddToSync2 != null) {
                c04481.L$0 = str;
                c04481.L$1 = SpillingKt.nullOutSpilledVariable(all);
                c04481.label = 1;
                if (jobAddToSync2.join(c04481) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            List<Vehicle> list3 = (List) c04481.L$1;
            String str4 = (String) c04481.L$0;
            ResultKt.throwOnFailure(obj);
            all = list3;
            str = str4;
        } else if (i == 2) {
            list2 = (List) c04481.L$2;
            list = (List) c04481.L$1;
            str2 = (String) c04481.L$0;
            ResultKt.throwOnFailure(obj);
            all2 = list2;
            str = str2;
            all3 = AppDatabase.INSTANCE.getINSTANCE().reminder().getAll(str);
            Reminder[] reminderArr = (Reminder[]) all3.toArray(new Reminder[0]);
            jobAddToSync = addToSync((Synchronizable[]) Arrays.copyOf(reminderArr, reminderArr.length));
            if (jobAddToSync == null) {
                return Unit.INSTANCE;
            }
            c04481.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c04481.L$1 = SpillingKt.nullOutSpilledVariable(list);
            c04481.L$2 = SpillingKt.nullOutSpilledVariable(all2);
            c04481.L$3 = SpillingKt.nullOutSpilledVariable(all3);
            c04481.label = 3;
        } else {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        list = all;
        all2 = AppDatabase.INSTANCE.getINSTANCE().activity().getAll(str);
        Activity[] activityArr = (Activity[]) all2.toArray(new Activity[0]);
        Job jobAddToSync3 = addToSync((Synchronizable[]) Arrays.copyOf(activityArr, activityArr.length));
        if (jobAddToSync3 != null) {
            c04481.L$0 = str;
            c04481.L$1 = SpillingKt.nullOutSpilledVariable(list);
            c04481.L$2 = SpillingKt.nullOutSpilledVariable(all2);
            c04481.label = 2;
            if (jobAddToSync3.join(c04481) != coroutine_suspended) {
                str2 = str;
                list2 = all2;
                all2 = list2;
                str = str2;
                all3 = AppDatabase.INSTANCE.getINSTANCE().reminder().getAll(str);
                Reminder[] reminderArr2 = (Reminder[]) all3.toArray(new Reminder[0]);
                jobAddToSync = addToSync((Synchronizable[]) Arrays.copyOf(reminderArr2, reminderArr2.length));
                if (jobAddToSync == null) {
                    return Unit.INSTANCE;
                }
                c04481.L$0 = SpillingKt.nullOutSpilledVariable(str);
                c04481.L$1 = SpillingKt.nullOutSpilledVariable(list);
                c04481.L$2 = SpillingKt.nullOutSpilledVariable(all2);
                c04481.L$3 = SpillingKt.nullOutSpilledVariable(all3);
                c04481.label = 3;
            }
        } else {
            all3 = AppDatabase.INSTANCE.getINSTANCE().reminder().getAll(str);
            Reminder[] reminderArr3 = (Reminder[]) all3.toArray(new Reminder[0]);
            jobAddToSync = addToSync((Synchronizable[]) Arrays.copyOf(reminderArr3, reminderArr3.length));
            if (jobAddToSync == null) {
                return Unit.INSTANCE;
            }
            c04481.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c04481.L$1 = SpillingKt.nullOutSpilledVariable(list);
            c04481.L$2 = SpillingKt.nullOutSpilledVariable(all2);
            c04481.L$3 = SpillingKt.nullOutSpilledVariable(all3);
            c04481.label = 3;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JsonObject vehicleToJSON(Vehicle vehicle) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("ID", vehicle.getSyncId());
        jsonObject.addProperty("TIMESTAMP", Long.valueOf(vehicle.getSyncTimestampSec()));
        jsonObject.addProperty("name", vehicle.getName());
        jsonObject.addProperty(DeviceRequestsHelper.DEVICE_INFO_MODEL, vehicle.getModel());
        jsonObject.addProperty("model_id", vehicle.getModelId());
        jsonObject.addProperty("model_year", vehicle.getModelYear());
        jsonObject.addProperty("engine", vehicle.getEngine());
        jsonObject.addProperty("total_mileage", vehicle.getTotalMileage());
        jsonObject.addProperty("is_associated", Boolean.valueOf(vehicle.getIsBTPaired()));
        Long lastServiceDate = vehicle.getLastServiceDate();
        jsonObject.addProperty("last_service_date", lastServiceDate != null ? Long.valueOf(lastServiceDate.longValue() / ((long) 1000)) : null);
        jsonObject.addProperty("last_date_for_charge", vehicle.getLastDateForCharge());
        jsonObject.addProperty("imperial_distance", Boolean.valueOf(vehicle.getIsImperialDistance()));
        jsonObject.addProperty("imperial_temperature", Boolean.valueOf(vehicle.getIsImperialTemperature()));
        jsonObject.addProperty("vin", vehicle.getVin());
        return jsonObject;
    }

    private final Vehicle vehicleFromJSON(String id, String userId, long timestamp, Map<String, ? extends Object> obj) {
        Vehicle vehicle = new Vehicle(id, userId);
        vehicle.setUpdateTimestamp(timestamp);
        Object obj2 = obj.get("name");
        vehicle.setName(obj2 instanceof String ? (String) obj2 : null);
        Object obj3 = obj.get(DeviceRequestsHelper.DEVICE_INFO_MODEL);
        vehicle.setModel(obj3 instanceof String ? (String) obj3 : null);
        Object obj4 = obj.get("model_id");
        vehicle.setModelId(obj4 instanceof String ? (String) obj4 : null);
        Object obj5 = obj.get("model_year");
        vehicle.setModelYear(obj5 instanceof String ? (String) obj5 : null);
        Object obj6 = obj.get("engine");
        vehicle.setEngine(obj6 instanceof String ? (String) obj6 : null);
        Object obj7 = obj.get("total_mileage");
        vehicle.setTotalMileage(obj7 instanceof Double ? (Double) obj7 : null);
        Object obj8 = obj.get("is_associated");
        Boolean bool = obj8 instanceof Boolean ? (Boolean) obj8 : null;
        vehicle.setBTPaired(bool != null ? bool.booleanValue() : false);
        Object obj9 = obj.get("last_service_date");
        Double d = obj9 instanceof Double ? (Double) obj9 : null;
        vehicle.setLastServiceDate(d != null ? Long.valueOf(((long) d.doubleValue()) * ((long) 1000)) : null);
        Object obj10 = obj.get("last_date_for_charge");
        vehicle.setLastDateForCharge(obj10 instanceof Double ? (Double) obj10 : null);
        Object obj11 = obj.get("imperial_distance");
        Boolean bool2 = obj11 instanceof Boolean ? (Boolean) obj11 : null;
        vehicle.setImperialDistance(bool2 != null ? bool2.booleanValue() : false);
        Object obj12 = obj.get("imperial_temperature");
        Boolean bool3 = obj12 instanceof Boolean ? (Boolean) obj12 : null;
        vehicle.setImperialTemperature(bool3 != null ? bool3.booleanValue() : false);
        Object obj13 = obj.get("vin");
        vehicle.setVin(obj13 instanceof String ? (String) obj13 : null);
        return vehicle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JsonObject activityToJSON(Activity activity) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("ID", activity.getSyncId());
        jsonObject.addProperty("TIMESTAMP", Long.valueOf(activity.getSyncTimestampSec()));
        jsonObject.addProperty("type", activity.getType().getCode());
        jsonObject.addProperty("vehicle_id", activity.getVehicleId());
        long j = 1000;
        jsonObject.addProperty("start_timestamp", Long.valueOf(activity.getTimestamp() / j));
        Long endTimestamp = activity.getEndTimestamp();
        jsonObject.addProperty("end_timestamp", Long.valueOf((endTimestamp != null ? endTimestamp.longValue() : activity.getUpdateTimestamp()) / j));
        jsonObject.addProperty("distance", Double.valueOf(activity.getUpdatedValue()));
        jsonObject.addProperty("average_trip_fuel_consumption", Double.valueOf(activity.getAvgTripFuelConsumption()));
        jsonObject.addProperty("average_trip_energy_consumption", Double.valueOf(activity.getAvgTripEnergyConsumption()));
        jsonObject.addProperty("trip_energy_consumption", Double.valueOf(activity.getTripEnergyCons()));
        jsonObject.addProperty("trip_earned_km", Double.valueOf(activity.getTripEarnedKm()));
        jsonObject.addProperty("trip_recovered_energy", Double.valueOf(activity.getTripRecoveredEnergy()));
        jsonObject.addProperty("eco_level_trip", Double.valueOf(activity.getEcoLevelTrip()));
        jsonObject.addProperty("delta_soc", Double.valueOf(activity.getSoc()));
        return jsonObject;
    }

    private final Activity activityFromJSON(String id, String userId, String vehicleId, Activity.Type type, long timestamp, Map<String, ? extends Object> obj) {
        Activity activity = new Activity(id, vehicleId, userId, type);
        Object obj2 = obj.get("start_timestamp");
        Long l = obj2 instanceof Long ? (Long) obj2 : null;
        long j = 1000;
        activity.setTimestamp(Long.valueOf((l != null ? l.longValue() : 0L) * j).longValue());
        activity.setUpdateTimestamp(timestamp);
        Object obj3 = obj.get("end_timestamp");
        Long l2 = obj3 instanceof Long ? (Long) obj3 : null;
        activity.setEndTimestamp(Long.valueOf((l2 != null ? l2.longValue() : 0L) * j));
        Object obj4 = obj.get("distance");
        Double d = obj4 instanceof Double ? (Double) obj4 : null;
        activity.setUpdatedValue(d != null ? d.doubleValue() : 0.0d);
        Object obj5 = obj.get("trip_energy_consumption");
        Double d2 = obj5 instanceof Double ? (Double) obj5 : null;
        activity.setTripEnergyCons(d2 != null ? d2.doubleValue() : 0.0d);
        Object obj6 = obj.get("trip_earned_km");
        Double d3 = obj6 instanceof Double ? (Double) obj6 : null;
        activity.setTripEarnedKm(d3 != null ? d3.doubleValue() : 0.0d);
        Object obj7 = obj.get("trip_recovered_energy");
        Double d4 = obj7 instanceof Double ? (Double) obj7 : null;
        activity.setTripRecoveredEnergy(d4 != null ? d4.doubleValue() : 0.0d);
        Object obj8 = obj.get("delta_soc");
        Double d5 = obj8 instanceof Double ? (Double) obj8 : null;
        activity.setSoc(d5 != null ? d5.doubleValue() : 0.0d);
        Object obj9 = obj.get("average_trip_energy_consumption");
        Double d6 = obj9 instanceof Double ? (Double) obj9 : null;
        activity.setAvgTripEnergyConsumption(d6 != null ? d6.doubleValue() : 0.0d);
        Object obj10 = obj.get("average_trip_fuel_consumption");
        Double d7 = obj10 instanceof Double ? (Double) obj10 : null;
        activity.setAvgTripFuelConsumption(d7 != null ? d7.doubleValue() : 0.0d);
        Object obj11 = obj.get("eco_level_trip");
        Double d8 = obj11 instanceof Double ? (Double) obj11 : null;
        activity.setEcoLevelTrip(d8 != null ? d8.doubleValue() : 0.0d);
        return activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JsonObject reminderToJSON(Reminder reminder) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("ID", reminder.getSyncId());
        jsonObject.addProperty("TIMESTAMP", Long.valueOf(reminder.getSyncTimestampSec()));
        jsonObject.addProperty("vehicle_id", reminder.getVehicleId());
        jsonObject.addProperty("type", reminder.getType().getCode());
        jsonObject.addProperty("name", reminder.getName());
        Long dueDate = reminder.getDueDate();
        jsonObject.addProperty("due_date", dueDate != null ? Long.valueOf(dueDate.longValue() / ((long) 1000)) : null);
        jsonObject.addProperty("done", Boolean.valueOf(reminder.getDone()));
        return jsonObject;
    }

    private final Reminder reminderFromJSON(String id, String userId, String vehicleId, Reminder.Type type, long timestamp, Map<String, ? extends Object> obj) {
        Reminder reminder = new Reminder(id, vehicleId, userId, type);
        reminder.setTimestamp(timestamp);
        reminder.setUpdateTimestamp(timestamp);
        Object obj2 = obj.get("name");
        reminder.setName(obj2 instanceof String ? (String) obj2 : null);
        Object obj3 = obj.get("due_date");
        Long l = obj3 instanceof Long ? (Long) obj3 : null;
        reminder.setDueDate(l != null ? Long.valueOf(l.longValue() * ((long) 1000)) : null);
        Object obj4 = obj.get("done");
        Boolean bool = obj4 instanceof Boolean ? (Boolean) obj4 : null;
        reminder.setDone(bool != null ? bool.booleanValue() : false);
        return reminder;
    }
}

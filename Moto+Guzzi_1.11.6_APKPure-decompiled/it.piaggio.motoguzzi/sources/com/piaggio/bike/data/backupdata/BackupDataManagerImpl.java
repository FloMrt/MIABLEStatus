package com.piaggio.bike.data.backupdata;

import android.content.Context;
import android.net.Uri;
import androidx.appcompat.app.AppCompatDelegate;
import com.here.posclient.analytics.TrackerEvent;
import com.piaggio.bike.R;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.backupdata.backuper.ActivityBackuper;
import com.piaggio.bike.data.backupdata.backuper.Backuper;
import com.piaggio.bike.data.backupdata.backuper.CXCCircuitLapTimeBackuper;
import com.piaggio.bike.data.backupdata.backuper.CXCCircuitSettingsBackuper;
import com.piaggio.bike.data.backupdata.backuper.HeaderBackuper;
import com.piaggio.bike.data.backupdata.backuper.NotificationSettingsBackuper;
import com.piaggio.bike.data.backupdata.backuper.ReminderBackuper;
import com.piaggio.bike.data.backupdata.backuper.SosConnectionBackuper;
import com.piaggio.bike.data.backupdata.backuper.TripsBackuper;
import com.piaggio.bike.data.backupdata.backuper.UserInfoBackuper;
import com.piaggio.bike.data.backupdata.backuper.UserSettingsBackuper;
import com.piaggio.bike.data.backupdata.backuper.VehicleBackuper;
import com.piaggio.bike.data.backupdata.backuper.VersionInfoBackuper;
import com.piaggio.bike.data.backupdata.exception.BackupDataException;
import com.piaggio.bike.data.backupdata.exception.RestoreDataException;
import com.piaggio.bike.data.backupdata.model.BackupStrategy;
import com.piaggio.bike.data.manager.CornerByCornerManager;
import com.piaggio.bike.database.dao.ActivityDao;
import com.piaggio.bike.database.dao.ReminderDao;
import com.piaggio.bike.database.dao.SosConnectionDao;
import com.piaggio.bike.database.dao.VehicleDao;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.utils.manager.FileManager;
import dagger.hilt.android.qualifiers.ApplicationContext;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import org.json.JSONObject;
import timber.log.Timber;

/* JADX INFO: compiled from: BackupDataManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 12\u00020\u0001:\u00011B;\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010\u001cJ6\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0082@¢\u0006\u0002\u0010#J\b\u0010$\u001a\u00020\u0015H\u0002J\u0016\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020'H\u0096@¢\u0006\u0002\u0010(J\u0018\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020+2\u0006\u0010\"\u001a\u00020\u0015H\u0002J\u001e\u0010,\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u0015H\u0082@¢\u0006\u0002\u0010.J\u0018\u0010/\u001a\u00020+2\u0006\u00100\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/piaggio/bike/data/backupdata/BackupDataManagerImpl;", "Lcom/piaggio/bike/data/backupdata/BackupDataManager;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "vehicleDao", "Lcom/piaggio/bike/database/dao/VehicleDao;", "reminderDao", "Lcom/piaggio/bike/database/dao/ReminderDao;", "activityDao", "Lcom/piaggio/bike/database/dao/ActivityDao;", "sosConnectionDao", "Lcom/piaggio/bike/database/dao/SosConnectionDao;", "cornerByCornerManager", "Lcom/piaggio/bike/data/manager/CornerByCornerManager;", "<init>", "(Landroid/content/Context;Lcom/piaggio/bike/database/dao/VehicleDao;Lcom/piaggio/bike/database/dao/ReminderDao;Lcom/piaggio/bike/database/dao/ActivityDao;Lcom/piaggio/bike/database/dao/SosConnectionDao;Lcom/piaggio/bike/data/manager/CornerByCornerManager;)V", "payloadBackupers", "Ljava/util/ArrayList;", "Lcom/piaggio/bike/data/backupdata/backuper/Backuper;", "Lkotlin/collections/ArrayList;", "brand", "", "backupData", "Ljava/io/File;", "encryptionEnabled", "", "backupStrategy", "Lcom/piaggio/bike/data/backupdata/model/BackupStrategy;", "(ZLcom/piaggio/bike/data/backupdata/model/BackupStrategy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "backupPayload", "", "filePath", "fileManager", "Lcom/piaggio/bike/utils/manager/FileManager;", "userId", "(Ljava/lang/String;Lcom/piaggio/bike/utils/manager/FileManager;Ljava/lang/String;Lcom/piaggio/bike/data/backupdata/model/BackupStrategy;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBackupFileName", "restoreData", "uri", "Landroid/net/Uri;", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateHeader", "headerJsonObject", "Lorg/json/JSONObject;", "restoreDataInternal", "payloadRawData", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPayloadJsonObject", "text", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BackupDataManagerImpl implements BackupDataManager {
    public static final String KEY_HEADER = "header";
    public static final String KEY_PAYLOAD = "payload";
    private final String brand;
    private final Context context;
    private final ArrayList<Backuper> payloadBackupers;

    /* JADX INFO: renamed from: com.piaggio.bike.data.backupdata.BackupDataManagerImpl$backupData$1, reason: invalid class name */
    /* JADX INFO: compiled from: BackupDataManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.backupdata.BackupDataManagerImpl", f = "BackupDataManager.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5}, l = {92, 95, 98, 101, 104, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY}, m = "backupData", n = {"backupStrategy", "userId", "fileManager", "fileDir", "tempFileName", "tempFilePath", "encryptionEnabled", "backupStrategy", "userId", "fileManager", "fileDir", "tempFileName", "tempFilePath", "encryptionEnabled", "backupStrategy", "userId", "fileManager", "fileDir", "tempFileName", "tempFilePath", "encryptionEnabled", "backupStrategy", "userId", "fileManager", "fileDir", "tempFileName", "tempFilePath", "encryptionEnabled", "backupStrategy", "userId", "fileManager", "fileDir", "tempFileName", "tempFilePath", "encryptionEnabled", "backupStrategy", "userId", "fileManager", "fileDir", "tempFileName", "tempFilePath", "data", "encodedBase64", "fileName", "encryptionEnabled"}, nl = {95, 98, 101, 104, 105, 111}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BackupDataManagerImpl.this.backupData(false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.backupdata.BackupDataManagerImpl$backupPayload$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupDataManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.backupdata.BackupDataManagerImpl", f = "BackupDataManager.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6}, l = {125, 130, 133, 135, 137, 142, 145}, m = "backupPayload", n = {"filePath", "fileManager", "userId", "backupStrategy", "fileDir", "rawFileName", "rawFilePath", "encryptionEnabled", "filePath", "fileManager", "userId", "backupStrategy", "fileDir", "rawFileName", "rawFilePath", "$this$onEach$iv", "$this$onEach_u24lambda_u240$iv", "element$iv", "it", "encryptionEnabled", "$i$f$onEach", "$i$a$-apply-CollectionsKt___CollectionsKt$onEach$1$iv", "$i$a$-onEach-BackupDataManagerImpl$backupPayload$3", "filePath", "fileManager", "userId", "backupStrategy", "fileDir", "rawFileName", "rawFilePath", "encryptionEnabled", "filePath", "fileManager", "userId", "backupStrategy", "fileDir", "rawFileName", "rawFilePath", "encryptionEnabled", "filePath", "fileManager", "userId", "backupStrategy", "fileDir", "rawFileName", "rawFilePath", "encryptionEnabled", "filePath", "fileManager", "userId", "backupStrategy", "fileDir", "rawFileName", "rawFilePath", "backupFileContent", "encryptionEnabled", "filePath", "fileManager", "userId", "backupStrategy", "fileDir", "rawFileName", "rawFilePath", "backupFileContent", "encryptionEnabled"}, nl = {127, TrackerEvent.PositioningOfflineOutdoor, 135, 137, 138, 147, 147}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$11", "L$12", "Z$0", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0"}, v = 2)
    static final class C03831 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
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
        /* synthetic */ Object result;

        C03831(Continuation<? super C03831> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BackupDataManagerImpl.this.backupPayload(null, null, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.backupdata.BackupDataManagerImpl$restoreData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupDataManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.backupdata.BackupDataManagerImpl", f = "BackupDataManager.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {162, 171}, m = "restoreData", n = {"uri", "userId", "fileManager", "uri", "userId", "fileManager", "textFromFile", "decodedBase64Value", "jsonObject", "headerJsonObject", "payloadJsonObject"}, nl = {163, 172}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"}, v = 2)
    static final class C03841 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C03841(Continuation<? super C03841> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BackupDataManagerImpl.this.restoreData(null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.backupdata.BackupDataManagerImpl$restoreDataInternal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupDataManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.backupdata.BackupDataManagerImpl", f = "BackupDataManager.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {198}, m = "restoreDataInternal", n = {"payloadRawData", "userId", "payloadJsonObject", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", "it", "$i$f$map", "$i$f$mapTo", "$i$a$-map-BackupDataManagerImpl$restoreDataInternal$2"}, nl = {199}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$8", "I$0", "I$1", "I$2"}, v = 2)
    static final class C03851 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C03851(Continuation<? super C03851> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BackupDataManagerImpl.this.restoreDataInternal(null, null, this);
        }
    }

    @Inject
    public BackupDataManagerImpl(@ApplicationContext Context context, VehicleDao vehicleDao, ReminderDao reminderDao, ActivityDao activityDao, SosConnectionDao sosConnectionDao, CornerByCornerManager cornerByCornerManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vehicleDao, "vehicleDao");
        Intrinsics.checkNotNullParameter(reminderDao, "reminderDao");
        Intrinsics.checkNotNullParameter(activityDao, "activityDao");
        Intrinsics.checkNotNullParameter(sosConnectionDao, "sosConnectionDao");
        Intrinsics.checkNotNullParameter(cornerByCornerManager, "cornerByCornerManager");
        this.context = context;
        this.payloadBackupers = CollectionsKt.arrayListOf(new UserInfoBackuper(context), new UserSettingsBackuper(), new NotificationSettingsBackuper(), new VehicleBackuper(context, vehicleDao), new ReminderBackuper(reminderDao), new ActivityBackuper(activityDao), new TripsBackuper(activityDao), new SosConnectionBackuper(sosConnectionDao), new CXCCircuitSettingsBackuper(cornerByCornerManager), new CXCCircuitLapTimeBackuper(cornerByCornerManager), new VersionInfoBackuper(context));
        String string = context.getString(R.string.brand);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.brand = string;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00dd A[PHI: r1 r2 r3 r4 r5 r12 r13
      0x00dd: PHI (r1v6 java.lang.String) = (r1v3 java.lang.String), (r1v9 java.lang.String) binds: [B:28:0x017d, B:16:0x00c0] A[DONT_GENERATE, DONT_INLINE]
      0x00dd: PHI (r2v7 java.lang.String) = (r2v4 java.lang.String), (r2v11 java.lang.String) binds: [B:28:0x017d, B:16:0x00c0] A[DONT_GENERATE, DONT_INLINE]
      0x00dd: PHI (r3v6 com.piaggio.bike.utils.manager.FileManager) = (r3v3 com.piaggio.bike.utils.manager.FileManager), (r3v8 com.piaggio.bike.utils.manager.FileManager) binds: [B:28:0x017d, B:16:0x00c0] A[DONT_GENERATE, DONT_INLINE]
      0x00dd: PHI (r4v6 java.lang.String) = (r4v3 java.lang.String), (r4v8 java.lang.String) binds: [B:28:0x017d, B:16:0x00c0] A[DONT_GENERATE, DONT_INLINE]
      0x00dd: PHI (r5v8 com.piaggio.bike.data.backupdata.model.BackupStrategy) = 
      (r5v5 com.piaggio.bike.data.backupdata.model.BackupStrategy)
      (r5v10 com.piaggio.bike.data.backupdata.model.BackupStrategy)
     binds: [B:28:0x017d, B:16:0x00c0] A[DONT_GENERATE, DONT_INLINE]
      0x00dd: PHI (r12v4 boolean) = (r12v2 boolean), (r12v7 boolean) binds: [B:28:0x017d, B:16:0x00c0] A[DONT_GENERATE, DONT_INLINE]
      0x00dd: PHI (r13v5 java.lang.String) = (r13v2 java.lang.String), (r13v9 java.lang.String) binds: [B:28:0x017d, B:16:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:37:0x01d4 A[PHI: r1 r2 r3 r4 r5 r11 r12 r13
      0x01d4: PHI (r1v14 com.piaggio.bike.data.backupdata.BackupDataManagerImpl) = 
      (r1v10 com.piaggio.bike.data.backupdata.BackupDataManagerImpl)
      (r1v17 com.piaggio.bike.data.backupdata.BackupDataManagerImpl)
     binds: [B:35:0x01d0, B:14:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x01d4: PHI (r2v15 java.lang.String) = (r2v12 java.lang.String), (r2v18 java.lang.String) binds: [B:35:0x01d0, B:14:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x01d4: PHI (r3v12 com.piaggio.bike.utils.manager.FileManager) = (r3v9 com.piaggio.bike.utils.manager.FileManager), (r3v14 com.piaggio.bike.utils.manager.FileManager) binds: [B:35:0x01d0, B:14:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x01d4: PHI (r4v12 java.lang.String) = (r4v9 java.lang.String), (r4v14 java.lang.String) binds: [B:35:0x01d0, B:14:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x01d4: PHI (r5v14 com.piaggio.bike.data.backupdata.model.BackupStrategy) = 
      (r5v11 com.piaggio.bike.data.backupdata.model.BackupStrategy)
      (r5v16 com.piaggio.bike.data.backupdata.model.BackupStrategy)
     binds: [B:35:0x01d0, B:14:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x01d4: PHI (r11v7 java.lang.String) = (r11v5 java.lang.String), (r11v9 java.lang.String) binds: [B:35:0x01d0, B:14:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x01d4: PHI (r12v10 boolean) = (r12v8 boolean), (r12v12 boolean) binds: [B:35:0x01d0, B:14:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x01d4: PHI (r13v13 java.lang.String) = (r13v10 java.lang.String), (r13v15 java.lang.String) binds: [B:35:0x01d0, B:14:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:43:0x0217  */
    /* JADX WARN: Code duplicated, block: B:46:0x0255  */
    /* JADX WARN: Code duplicated, block: B:49:0x0270  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.piaggio.bike.data.backupdata.BackupDataManager
    public Object backupData(boolean z, BackupStrategy backupStrategy, Continuation<? super File> continuation) throws BackupDataException {
        AnonymousClass1 anonymousClass1;
        String id;
        String absolutePath;
        BackupStrategy backupStrategy2;
        String str;
        FileManager fileManager;
        String str2;
        String str3;
        HeaderBackuper headerBackuper;
        String str4;
        String str5;
        boolean z2;
        String str6;
        BackupDataManagerImpl backupDataManagerImpl;
        String str7;
        String str8;
        String str9;
        boolean z3;
        String str10;
        boolean z4;
        String str11;
        String str12;
        String strEncodeToString;
        String backupFileName;
        String str13;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object file = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure(file);
                User currentUser = DataManager.INSTANCE.getCurrentUser();
                if (currentUser == null || (id = currentUser.getId()) == null) {
                    throw new BackupDataException("Missing userId");
                }
                FileManager fileManager2 = new FileManager(this.context);
                absolutePath = this.context.getCacheDir().getAbsolutePath();
                String str14 = absolutePath + "/temp_backup.json";
                anonymousClass2.L$0 = backupStrategy;
                anonymousClass2.L$1 = id;
                anonymousClass2.L$2 = fileManager2;
                anonymousClass2.L$3 = absolutePath;
                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable("temp_backup.json");
                anonymousClass2.L$5 = str14;
                anonymousClass2.Z$0 = z;
                anonymousClass2.label = 1;
                if (fileManager2.saveFile(absolutePath, "temp_backup.json", "{", anonymousClass2) != coroutine_suspended) {
                    backupStrategy2 = backupStrategy;
                    str = str14;
                    fileManager = fileManager2;
                    str2 = "temp_backup.json";
                    str3 = id;
                    headerBackuper = new HeaderBackuper(this.context);
                    anonymousClass2.L$0 = backupStrategy2;
                    anonymousClass2.L$1 = str3;
                    anonymousClass2.L$2 = fileManager;
                    anonymousClass2.L$3 = absolutePath;
                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(str2);
                    anonymousClass2.L$5 = str;
                    anonymousClass2.Z$0 = z;
                    anonymousClass2.label = 2;
                    if (headerBackuper.backup(str, fileManager, anonymousClass2) != coroutine_suspended) {
                        str4 = absolutePath;
                        str5 = str;
                        z2 = z;
                        str6 = str2;
                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(backupStrategy2);
                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                        anonymousClass2.L$2 = fileManager;
                        anonymousClass2.L$3 = str4;
                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                        anonymousClass2.L$5 = str5;
                        anonymousClass2.Z$0 = z2;
                        anonymousClass2.label = 3;
                        backupDataManagerImpl = this;
                        if (backupDataManagerImpl.backupPayload(str5, fileManager, str3, backupStrategy2, z2, anonymousClass2) != coroutine_suspended) {
                            str7 = str4;
                            str8 = str5;
                            str9 = str6;
                            z3 = z2;
                            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(backupStrategy2);
                            anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                            anonymousClass2.L$2 = fileManager;
                            anonymousClass2.L$3 = str7;
                            anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(str9);
                            anonymousClass2.L$5 = str8;
                            anonymousClass2.Z$0 = z3;
                            anonymousClass2.label = 4;
                            if (fileManager.appendDataToFile(str8, "}", anonymousClass2) != coroutine_suspended) {
                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(backupStrategy2);
                                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                anonymousClass2.L$2 = fileManager;
                                anonymousClass2.L$3 = str7;
                                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(str9);
                                anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(str8);
                                anonymousClass2.Z$0 = z3;
                                anonymousClass2.label = 5;
                                file = fileManager.readFile(str8, anonymousClass2);
                                if (file != coroutine_suspended) {
                                    String str15 = str7;
                                    str10 = str9;
                                    z4 = z3;
                                    str11 = str15;
                                    str12 = (String) file;
                                    Base64.Encoder encoder = Base64.getEncoder();
                                    byte[] bytes = str12.getBytes(Charsets.UTF_8);
                                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                    strEncodeToString = encoder.encodeToString(bytes);
                                    if (strEncodeToString != null) {
                                        throw new BackupDataException("Encode Base64 failed");
                                    }
                                    backupFileName = backupDataManagerImpl.getBackupFileName();
                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(backupStrategy2);
                                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(fileManager);
                                    anonymousClass2.L$3 = str11;
                                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(str10);
                                    anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(str8);
                                    anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                                    anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(strEncodeToString);
                                    anonymousClass2.L$8 = backupFileName;
                                    anonymousClass2.Z$0 = z4;
                                    anonymousClass2.label = 6;
                                    if (fileManager.saveFile(str11, backupFileName, strEncodeToString, anonymousClass2) != coroutine_suspended) {
                                        str13 = backupFileName;
                                        return new File(str11 + "/" + str13);
                                    }
                                }
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                z = anonymousClass2.Z$0;
                str = (String) anonymousClass2.L$5;
                str2 = (String) anonymousClass2.L$4;
                absolutePath = (String) anonymousClass2.L$3;
                fileManager = (FileManager) anonymousClass2.L$2;
                str3 = (String) anonymousClass2.L$1;
                backupStrategy2 = (BackupStrategy) anonymousClass2.L$0;
                ResultKt.throwOnFailure(file);
                headerBackuper = new HeaderBackuper(this.context);
                anonymousClass2.L$0 = backupStrategy2;
                anonymousClass2.L$1 = str3;
                anonymousClass2.L$2 = fileManager;
                anonymousClass2.L$3 = absolutePath;
                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(str2);
                anonymousClass2.L$5 = str;
                anonymousClass2.Z$0 = z;
                anonymousClass2.label = 2;
                if (headerBackuper.backup(str, fileManager, anonymousClass2) != coroutine_suspended) {
                    str4 = absolutePath;
                    str5 = str;
                    z2 = z;
                    str6 = str2;
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(backupStrategy2);
                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                    anonymousClass2.L$2 = fileManager;
                    anonymousClass2.L$3 = str4;
                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                    anonymousClass2.L$5 = str5;
                    anonymousClass2.Z$0 = z2;
                    anonymousClass2.label = 3;
                    backupDataManagerImpl = this;
                    if (backupDataManagerImpl.backupPayload(str5, fileManager, str3, backupStrategy2, z2, anonymousClass2) != coroutine_suspended) {
                        str7 = str4;
                        str8 = str5;
                        str9 = str6;
                        z3 = z2;
                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(backupStrategy2);
                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                        anonymousClass2.L$2 = fileManager;
                        anonymousClass2.L$3 = str7;
                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(str9);
                        anonymousClass2.L$5 = str8;
                        anonymousClass2.Z$0 = z3;
                        anonymousClass2.label = 4;
                        if (fileManager.appendDataToFile(str8, "}", anonymousClass2) != coroutine_suspended) {
                            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(backupStrategy2);
                            anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                            anonymousClass2.L$2 = fileManager;
                            anonymousClass2.L$3 = str7;
                            anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(str9);
                            anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(str8);
                            anonymousClass2.Z$0 = z3;
                            anonymousClass2.label = 5;
                            file = fileManager.readFile(str8, anonymousClass2);
                            if (file != coroutine_suspended) {
                                String str16 = str7;
                                str10 = str9;
                                z4 = z3;
                                str11 = str16;
                                str12 = (String) file;
                                Base64.Encoder encoder2 = Base64.getEncoder();
                                byte[] bytes2 = str12.getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                                strEncodeToString = encoder2.encodeToString(bytes2);
                                if (strEncodeToString != null) {
                                    throw new BackupDataException("Encode Base64 failed");
                                }
                                backupFileName = backupDataManagerImpl.getBackupFileName();
                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(backupStrategy2);
                                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(fileManager);
                                anonymousClass2.L$3 = str11;
                                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(str10);
                                anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(str8);
                                anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                                anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(strEncodeToString);
                                anonymousClass2.L$8 = backupFileName;
                                anonymousClass2.Z$0 = z4;
                                anonymousClass2.label = 6;
                                if (fileManager.saveFile(str11, backupFileName, strEncodeToString, anonymousClass2) != coroutine_suspended) {
                                    str13 = backupFileName;
                                    return new File(str11 + "/" + str13);
                                }
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 2:
                z = anonymousClass2.Z$0;
                str = (String) anonymousClass2.L$5;
                str2 = (String) anonymousClass2.L$4;
                absolutePath = (String) anonymousClass2.L$3;
                fileManager = (FileManager) anonymousClass2.L$2;
                str3 = (String) anonymousClass2.L$1;
                backupStrategy2 = (BackupStrategy) anonymousClass2.L$0;
                ResultKt.throwOnFailure(file);
                str4 = absolutePath;
                str5 = str;
                z2 = z;
                str6 = str2;
                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(backupStrategy2);
                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                anonymousClass2.L$2 = fileManager;
                anonymousClass2.L$3 = str4;
                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                anonymousClass2.L$5 = str5;
                anonymousClass2.Z$0 = z2;
                anonymousClass2.label = 3;
                backupDataManagerImpl = this;
                if (backupDataManagerImpl.backupPayload(str5, fileManager, str3, backupStrategy2, z2, anonymousClass2) != coroutine_suspended) {
                    str7 = str4;
                    str8 = str5;
                    str9 = str6;
                    z3 = z2;
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(backupStrategy2);
                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                    anonymousClass2.L$2 = fileManager;
                    anonymousClass2.L$3 = str7;
                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(str9);
                    anonymousClass2.L$5 = str8;
                    anonymousClass2.Z$0 = z3;
                    anonymousClass2.label = 4;
                    if (fileManager.appendDataToFile(str8, "}", anonymousClass2) != coroutine_suspended) {
                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(backupStrategy2);
                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                        anonymousClass2.L$2 = fileManager;
                        anonymousClass2.L$3 = str7;
                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(str9);
                        anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(str8);
                        anonymousClass2.Z$0 = z3;
                        anonymousClass2.label = 5;
                        file = fileManager.readFile(str8, anonymousClass2);
                        if (file != coroutine_suspended) {
                            String str17 = str7;
                            str10 = str9;
                            z4 = z3;
                            str11 = str17;
                            str12 = (String) file;
                            Base64.Encoder encoder3 = Base64.getEncoder();
                            byte[] bytes3 = str12.getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                            strEncodeToString = encoder3.encodeToString(bytes3);
                            if (strEncodeToString != null) {
                                throw new BackupDataException("Encode Base64 failed");
                            }
                            backupFileName = backupDataManagerImpl.getBackupFileName();
                            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(backupStrategy2);
                            anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(fileManager);
                            anonymousClass2.L$3 = str11;
                            anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(str10);
                            anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(str8);
                            anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                            anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(strEncodeToString);
                            anonymousClass2.L$8 = backupFileName;
                            anonymousClass2.Z$0 = z4;
                            anonymousClass2.label = 6;
                            if (fileManager.saveFile(str11, backupFileName, strEncodeToString, anonymousClass2) != coroutine_suspended) {
                                str13 = backupFileName;
                                return new File(str11 + "/" + str13);
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 3:
                z3 = anonymousClass2.Z$0;
                str8 = (String) anonymousClass2.L$5;
                String str18 = (String) anonymousClass2.L$4;
                str7 = (String) anonymousClass2.L$3;
                fileManager = (FileManager) anonymousClass2.L$2;
                str3 = (String) anonymousClass2.L$1;
                backupStrategy2 = (BackupStrategy) anonymousClass2.L$0;
                ResultKt.throwOnFailure(file);
                backupDataManagerImpl = this;
                str9 = str18;
                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(backupStrategy2);
                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                anonymousClass2.L$2 = fileManager;
                anonymousClass2.L$3 = str7;
                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(str9);
                anonymousClass2.L$5 = str8;
                anonymousClass2.Z$0 = z3;
                anonymousClass2.label = 4;
                if (fileManager.appendDataToFile(str8, "}", anonymousClass2) != coroutine_suspended) {
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(backupStrategy2);
                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                    anonymousClass2.L$2 = fileManager;
                    anonymousClass2.L$3 = str7;
                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(str9);
                    anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(str8);
                    anonymousClass2.Z$0 = z3;
                    anonymousClass2.label = 5;
                    file = fileManager.readFile(str8, anonymousClass2);
                    if (file != coroutine_suspended) {
                        String str19 = str7;
                        str10 = str9;
                        z4 = z3;
                        str11 = str19;
                        str12 = (String) file;
                        Base64.Encoder encoder4 = Base64.getEncoder();
                        byte[] bytes4 = str12.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
                        strEncodeToString = encoder4.encodeToString(bytes4);
                        if (strEncodeToString != null) {
                            throw new BackupDataException("Encode Base64 failed");
                        }
                        backupFileName = backupDataManagerImpl.getBackupFileName();
                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(backupStrategy2);
                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(fileManager);
                        anonymousClass2.L$3 = str11;
                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(str10);
                        anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(str8);
                        anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                        anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(strEncodeToString);
                        anonymousClass2.L$8 = backupFileName;
                        anonymousClass2.Z$0 = z4;
                        anonymousClass2.label = 6;
                        if (fileManager.saveFile(str11, backupFileName, strEncodeToString, anonymousClass2) != coroutine_suspended) {
                            str13 = backupFileName;
                            return new File(str11 + "/" + str13);
                        }
                    }
                }
                return coroutine_suspended;
            case 4:
                z3 = anonymousClass2.Z$0;
                str8 = (String) anonymousClass2.L$5;
                String str20 = (String) anonymousClass2.L$4;
                str7 = (String) anonymousClass2.L$3;
                fileManager = (FileManager) anonymousClass2.L$2;
                str3 = (String) anonymousClass2.L$1;
                backupStrategy2 = (BackupStrategy) anonymousClass2.L$0;
                ResultKt.throwOnFailure(file);
                backupDataManagerImpl = this;
                str9 = str20;
                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(backupStrategy2);
                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                anonymousClass2.L$2 = fileManager;
                anonymousClass2.L$3 = str7;
                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(str9);
                anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(str8);
                anonymousClass2.Z$0 = z3;
                anonymousClass2.label = 5;
                file = fileManager.readFile(str8, anonymousClass2);
                if (file != coroutine_suspended) {
                    String str110 = str7;
                    str10 = str9;
                    z4 = z3;
                    str11 = str110;
                    str12 = (String) file;
                    Base64.Encoder encoder5 = Base64.getEncoder();
                    byte[] bytes5 = str12.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes5, "getBytes(...)");
                    strEncodeToString = encoder5.encodeToString(bytes5);
                    if (strEncodeToString != null) {
                        throw new BackupDataException("Encode Base64 failed");
                    }
                    backupFileName = backupDataManagerImpl.getBackupFileName();
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(backupStrategy2);
                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(fileManager);
                    anonymousClass2.L$3 = str11;
                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(str10);
                    anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(str8);
                    anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                    anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(strEncodeToString);
                    anonymousClass2.L$8 = backupFileName;
                    anonymousClass2.Z$0 = z4;
                    anonymousClass2.label = 6;
                    if (fileManager.saveFile(str11, backupFileName, strEncodeToString, anonymousClass2) != coroutine_suspended) {
                        str13 = backupFileName;
                        return new File(str11 + "/" + str13);
                    }
                }
                return coroutine_suspended;
            case 5:
                boolean z5 = anonymousClass2.Z$0;
                str8 = (String) anonymousClass2.L$5;
                String str21 = (String) anonymousClass2.L$4;
                String str22 = (String) anonymousClass2.L$3;
                fileManager = (FileManager) anonymousClass2.L$2;
                str3 = (String) anonymousClass2.L$1;
                backupStrategy2 = (BackupStrategy) anonymousClass2.L$0;
                ResultKt.throwOnFailure(file);
                backupDataManagerImpl = this;
                z4 = z5;
                str11 = str22;
                str10 = str21;
                str12 = (String) file;
                Base64.Encoder encoder6 = Base64.getEncoder();
                byte[] bytes6 = str12.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes6, "getBytes(...)");
                strEncodeToString = encoder6.encodeToString(bytes6);
                if (strEncodeToString != null) {
                    throw new BackupDataException("Encode Base64 failed");
                }
                backupFileName = backupDataManagerImpl.getBackupFileName();
                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(backupStrategy2);
                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(fileManager);
                anonymousClass2.L$3 = str11;
                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(str10);
                anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(str8);
                anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(strEncodeToString);
                anonymousClass2.L$8 = backupFileName;
                anonymousClass2.Z$0 = z4;
                anonymousClass2.label = 6;
                if (fileManager.saveFile(str11, backupFileName, strEncodeToString, anonymousClass2) != coroutine_suspended) {
                    str13 = backupFileName;
                    return new File(str11 + "/" + str13);
                }
                return coroutine_suspended;
            case 6:
                boolean z6 = anonymousClass2.Z$0;
                str13 = (String) anonymousClass2.L$8;
                str11 = (String) anonymousClass2.L$3;
                ResultKt.throwOnFailure(file);
                return new File(str11 + "/" + str13);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:32:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:35:0x0248 A[LOOP:0: B:30:0x01ec->B:35:0x0248, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x0288  */
    /* JADX WARN: Code duplicated, block: B:43:0x02ba A[PHI: r0 r1 r5 r6 r7 r8 r9 r10
      0x02ba: PHI (r0v14 boolean) = (r0v12 boolean), (r0v15 boolean) binds: [B:41:0x02b6, B:15:0x00a3] A[DONT_GENERATE, DONT_INLINE]
      0x02ba: PHI (r1v19 java.lang.String) = (r1v16 java.lang.String), (r1v21 java.lang.String) binds: [B:41:0x02b6, B:15:0x00a3] A[DONT_GENERATE, DONT_INLINE]
      0x02ba: PHI (r5v13 java.lang.String) = (r5v10 java.lang.String), (r5v15 java.lang.String) binds: [B:41:0x02b6, B:15:0x00a3] A[DONT_GENERATE, DONT_INLINE]
      0x02ba: PHI (r6v18 java.lang.String) = (r6v15 java.lang.String), (r6v20 java.lang.String) binds: [B:41:0x02b6, B:15:0x00a3] A[DONT_GENERATE, DONT_INLINE]
      0x02ba: PHI (r7v26 com.piaggio.bike.data.backupdata.model.BackupStrategy) = 
      (r7v23 com.piaggio.bike.data.backupdata.model.BackupStrategy)
      (r7v28 com.piaggio.bike.data.backupdata.model.BackupStrategy)
     binds: [B:41:0x02b6, B:15:0x00a3] A[DONT_GENERATE, DONT_INLINE]
      0x02ba: PHI (r8v13 java.lang.String) = (r8v10 java.lang.String), (r8v15 java.lang.String) binds: [B:41:0x02b6, B:15:0x00a3] A[DONT_GENERATE, DONT_INLINE]
      0x02ba: PHI (r9v15 com.piaggio.bike.utils.manager.FileManager) = (r9v12 com.piaggio.bike.utils.manager.FileManager), (r9v17 com.piaggio.bike.utils.manager.FileManager) binds: [B:41:0x02b6, B:15:0x00a3] A[DONT_GENERATE, DONT_INLINE]
      0x02ba: PHI (r10v15 java.lang.String) = (r10v12 java.lang.String), (r10v17 java.lang.String) binds: [B:41:0x02b6, B:15:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x02e5 A[PHI: r0 r1 r2 r5 r6 r7 r8 r9 r10
      0x02e5: PHI (r0v16 boolean) = (r0v14 boolean), (r0v22 boolean) binds: [B:44:0x02e1, B:14:0x0080] A[DONT_GENERATE, DONT_INLINE]
      0x02e5: PHI (r1v22 java.lang.String) = (r1v19 java.lang.String), (r1v29 java.lang.String) binds: [B:44:0x02e1, B:14:0x0080] A[DONT_GENERATE, DONT_INLINE]
      0x02e5: PHI (r2v28 java.lang.Object) = (r2v27 java.lang.Object), (r2v1 java.lang.Object) binds: [B:44:0x02e1, B:14:0x0080] A[DONT_GENERATE, DONT_INLINE]
      0x02e5: PHI (r5v16 java.lang.String) = (r5v13 java.lang.String), (r5v20 java.lang.String) binds: [B:44:0x02e1, B:14:0x0080] A[DONT_GENERATE, DONT_INLINE]
      0x02e5: PHI (r6v21 java.lang.String) = (r6v18 java.lang.String), (r6v25 java.lang.String) binds: [B:44:0x02e1, B:14:0x0080] A[DONT_GENERATE, DONT_INLINE]
      0x02e5: PHI (r7v29 com.piaggio.bike.data.backupdata.model.BackupStrategy) = 
      (r7v26 com.piaggio.bike.data.backupdata.model.BackupStrategy)
      (r7v33 com.piaggio.bike.data.backupdata.model.BackupStrategy)
     binds: [B:44:0x02e1, B:14:0x0080] A[DONT_GENERATE, DONT_INLINE]
      0x02e5: PHI (r8v16 java.lang.String) = (r8v13 java.lang.String), (r8v20 java.lang.String) binds: [B:44:0x02e1, B:14:0x0080] A[DONT_GENERATE, DONT_INLINE]
      0x02e5: PHI (r9v18 com.piaggio.bike.utils.manager.FileManager) = (r9v15 com.piaggio.bike.utils.manager.FileManager), (r9v20 com.piaggio.bike.utils.manager.FileManager) binds: [B:44:0x02e1, B:14:0x0080] A[DONT_GENERATE, DONT_INLINE]
      0x02e5: PHI (r10v18 java.lang.String) = (r10v15 java.lang.String), (r10v20 java.lang.String) binds: [B:44:0x02e1, B:14:0x0080] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:50:0x0303  */
    /* JADX WARN: Code duplicated, block: B:55:0x0353  */
    /* JADX WARN: Code duplicated, block: B:57:0x035b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0396 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x01d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x034d, code lost:
    
        if (r9.appendDataToFile(r10, r11, r3) == r4) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0394, code lost:
    
        if (r9.appendDataToFile(r10, r2, r3) == r4) goto L59;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x0303, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object backupPayload(String str, FileManager fileManager, String str2, BackupStrategy backupStrategy, boolean z, Continuation<? super Unit> continuation) throws BackupDataException {
        C03831 c03831;
        String absolutePath;
        String str3;
        BackupStrategy backupStrategy2;
        FileManager fileManager2;
        boolean z2;
        String str4;
        String str5;
        String str6;
        ArrayList arrayList;
        Iterable iterable;
        Iterable iterable2;
        FileManager fileManager3;
        String str7;
        Iterable iterable3;
        String str8;
        int i;
        BackupStrategy backupStrategy3;
        Iterator it2;
        boolean z3;
        int i2;
        String str9;
        String str10;
        String str11;
        String str12;
        BackupStrategy backupStrategy4;
        String str13;
        FileManager fileManager4;
        String str14;
        String str15;
        String str16;
        Backuper backuper;
        String str17;
        String str18;
        String strEncryptSymmetric$default;
        if (continuation instanceof C03831) {
            c03831 = (C03831) continuation;
            if ((c03831.label & Integer.MIN_VALUE) != 0) {
                c03831.label -= Integer.MIN_VALUE;
            } else {
                c03831 = new C03831(continuation);
            }
        } else {
            c03831 = new C03831(continuation);
        }
        Object file = c03831.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c03831.label) {
            case 0:
                ResultKt.throwOnFailure(file);
                absolutePath = this.context.getCacheDir().getAbsolutePath();
                str3 = absolutePath + "/raw_payload.json";
                c03831.L$0 = str;
                c03831.L$1 = fileManager;
                c03831.L$2 = str2;
                backupStrategy2 = backupStrategy;
                c03831.L$3 = backupStrategy2;
                c03831.L$4 = SpillingKt.nullOutSpilledVariable(absolutePath);
                c03831.L$5 = SpillingKt.nullOutSpilledVariable("raw_payload.json");
                c03831.L$6 = str3;
                c03831.Z$0 = z;
                c03831.label = 1;
                if (fileManager.saveFile(absolutePath, "raw_payload.json", "{", c03831) != coroutine_suspended) {
                    fileManager2 = fileManager;
                    z2 = z;
                    str4 = str2;
                    str5 = "raw_payload.json";
                    str6 = str;
                    ArrayList<Backuper> arrayList2 = this.payloadBackupers;
                    arrayList = new ArrayList();
                    for (Object obj : arrayList2) {
                        if (((Backuper) obj).isValidateToBackup(backupStrategy2)) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList3 = arrayList;
                    Iterator it3 = arrayList3.iterator();
                    iterable = arrayList3;
                    iterable2 = iterable;
                    fileManager3 = fileManager2;
                    str7 = str6;
                    iterable3 = iterable2;
                    str8 = str4;
                    i = 0;
                    backupStrategy3 = backupStrategy2;
                    it2 = it3;
                    z3 = z2;
                    i2 = 0;
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        str16 = str5;
                        backuper = (Backuper) next;
                        c03831.L$0 = str7;
                        c03831.L$1 = fileManager3;
                        c03831.L$2 = str8;
                        str17 = absolutePath;
                        c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy3);
                        c03831.L$4 = SpillingKt.nullOutSpilledVariable(str17);
                        c03831.L$5 = SpillingKt.nullOutSpilledVariable(str16);
                        c03831.L$6 = str3;
                        c03831.L$7 = SpillingKt.nullOutSpilledVariable(iterable2);
                        c03831.L$8 = iterable;
                        c03831.L$9 = SpillingKt.nullOutSpilledVariable(iterable3);
                        c03831.L$10 = it2;
                        c03831.L$11 = SpillingKt.nullOutSpilledVariable(next);
                        c03831.L$12 = SpillingKt.nullOutSpilledVariable(backuper);
                        c03831.Z$0 = z3;
                        c03831.I$0 = i;
                        c03831.I$1 = i2;
                        c03831.I$2 = 0;
                        c03831.label = 2;
                        if (backuper.backup(str3, fileManager3, c03831) != coroutine_suspended) {
                            str5 = str16;
                            absolutePath = str17;
                        }
                    }
                    str9 = str5;
                    str10 = absolutePath;
                    c03831.L$0 = str7;
                    c03831.L$1 = fileManager3;
                    c03831.L$2 = str8;
                    c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy3);
                    c03831.L$4 = SpillingKt.nullOutSpilledVariable(str10);
                    c03831.L$5 = SpillingKt.nullOutSpilledVariable(str9);
                    c03831.L$6 = str3;
                    c03831.L$7 = null;
                    c03831.L$8 = null;
                    c03831.L$9 = null;
                    c03831.L$10 = null;
                    c03831.L$11 = null;
                    c03831.L$12 = null;
                    c03831.Z$0 = z3;
                    c03831.label = 3;
                    if (fileManager3.appendDataToFile(str3, "}", c03831) != coroutine_suspended) {
                        str11 = str10;
                        str12 = str3;
                        backupStrategy4 = backupStrategy3;
                        str13 = str8;
                        fileManager4 = fileManager3;
                        str14 = str7;
                        str15 = str9;
                        c03831.L$0 = str14;
                        c03831.L$1 = fileManager4;
                        c03831.L$2 = str13;
                        c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy4);
                        c03831.L$4 = SpillingKt.nullOutSpilledVariable(str11);
                        c03831.L$5 = SpillingKt.nullOutSpilledVariable(str15);
                        c03831.L$6 = str12;
                        c03831.Z$0 = z3;
                        c03831.label = 4;
                        if (fileManager4.appendDataToFile(str14, "\"payload\":", c03831) != coroutine_suspended) {
                            c03831.L$0 = str14;
                            c03831.L$1 = fileManager4;
                            c03831.L$2 = str13;
                            c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy4);
                            c03831.L$4 = SpillingKt.nullOutSpilledVariable(str11);
                            c03831.L$5 = SpillingKt.nullOutSpilledVariable(str15);
                            c03831.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                            c03831.Z$0 = z3;
                            c03831.label = 5;
                            file = fileManager4.readFile(str12, c03831);
                            if (file != coroutine_suspended) {
                                str18 = (String) file;
                                if (z3) {
                                    strEncryptSymmetric$default = CryptoHelper.encryptSymmetric$default(CryptoHelper.INSTANCE, str18, str13, null, null, 6, null);
                                    if (strEncryptSymmetric$default != null) {
                                        throw new BackupDataException("Encryption failed");
                                    }
                                    String str19 = "\"" + strEncryptSymmetric$default + "\"";
                                    c03831.L$0 = SpillingKt.nullOutSpilledVariable(str14);
                                    c03831.L$1 = SpillingKt.nullOutSpilledVariable(fileManager4);
                                    c03831.L$2 = SpillingKt.nullOutSpilledVariable(str13);
                                    c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy4);
                                    c03831.L$4 = SpillingKt.nullOutSpilledVariable(str11);
                                    c03831.L$5 = SpillingKt.nullOutSpilledVariable(str15);
                                    c03831.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                                    c03831.L$7 = SpillingKt.nullOutSpilledVariable(strEncryptSymmetric$default);
                                    c03831.Z$0 = z3;
                                    c03831.label = 6;
                                } else {
                                    c03831.L$0 = SpillingKt.nullOutSpilledVariable(str14);
                                    c03831.L$1 = SpillingKt.nullOutSpilledVariable(fileManager4);
                                    c03831.L$2 = SpillingKt.nullOutSpilledVariable(str13);
                                    c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy4);
                                    c03831.L$4 = SpillingKt.nullOutSpilledVariable(str11);
                                    c03831.L$5 = SpillingKt.nullOutSpilledVariable(str15);
                                    c03831.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                                    c03831.L$7 = SpillingKt.nullOutSpilledVariable(str18);
                                    c03831.Z$0 = z3;
                                    c03831.label = 7;
                                }
                            }
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 1:
                z2 = c03831.Z$0;
                str3 = (String) c03831.L$6;
                str5 = (String) c03831.L$5;
                absolutePath = (String) c03831.L$4;
                backupStrategy2 = (BackupStrategy) c03831.L$3;
                str4 = (String) c03831.L$2;
                fileManager2 = (FileManager) c03831.L$1;
                str6 = (String) c03831.L$0;
                ResultKt.throwOnFailure(file);
                ArrayList<Backuper> arrayList4 = this.payloadBackupers;
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (((Backuper) obj).isValidateToBackup(backupStrategy2)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList5 = arrayList;
                Iterator it4 = arrayList5.iterator();
                iterable = arrayList5;
                iterable2 = iterable;
                fileManager3 = fileManager2;
                str7 = str6;
                iterable3 = iterable2;
                str8 = str4;
                i = 0;
                backupStrategy3 = backupStrategy2;
                it2 = it4;
                z3 = z2;
                i2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    str16 = str5;
                    backuper = (Backuper) next2;
                    c03831.L$0 = str7;
                    c03831.L$1 = fileManager3;
                    c03831.L$2 = str8;
                    str17 = absolutePath;
                    c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy3);
                    c03831.L$4 = SpillingKt.nullOutSpilledVariable(str17);
                    c03831.L$5 = SpillingKt.nullOutSpilledVariable(str16);
                    c03831.L$6 = str3;
                    c03831.L$7 = SpillingKt.nullOutSpilledVariable(iterable2);
                    c03831.L$8 = iterable;
                    c03831.L$9 = SpillingKt.nullOutSpilledVariable(iterable3);
                    c03831.L$10 = it2;
                    c03831.L$11 = SpillingKt.nullOutSpilledVariable(next2);
                    c03831.L$12 = SpillingKt.nullOutSpilledVariable(backuper);
                    c03831.Z$0 = z3;
                    c03831.I$0 = i;
                    c03831.I$1 = i2;
                    c03831.I$2 = 0;
                    c03831.label = 2;
                    if (backuper.backup(str3, fileManager3, c03831) != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str5 = str16;
                    absolutePath = str17;
                }
                str9 = str5;
                str10 = absolutePath;
                c03831.L$0 = str7;
                c03831.L$1 = fileManager3;
                c03831.L$2 = str8;
                c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy3);
                c03831.L$4 = SpillingKt.nullOutSpilledVariable(str10);
                c03831.L$5 = SpillingKt.nullOutSpilledVariable(str9);
                c03831.L$6 = str3;
                c03831.L$7 = null;
                c03831.L$8 = null;
                c03831.L$9 = null;
                c03831.L$10 = null;
                c03831.L$11 = null;
                c03831.L$12 = null;
                c03831.Z$0 = z3;
                c03831.label = 3;
                if (fileManager3.appendDataToFile(str3, "}", c03831) != coroutine_suspended) {
                    str11 = str10;
                    str12 = str3;
                    backupStrategy4 = backupStrategy3;
                    str13 = str8;
                    fileManager4 = fileManager3;
                    str14 = str7;
                    str15 = str9;
                    c03831.L$0 = str14;
                    c03831.L$1 = fileManager4;
                    c03831.L$2 = str13;
                    c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy4);
                    c03831.L$4 = SpillingKt.nullOutSpilledVariable(str11);
                    c03831.L$5 = SpillingKt.nullOutSpilledVariable(str15);
                    c03831.L$6 = str12;
                    c03831.Z$0 = z3;
                    c03831.label = 4;
                    if (fileManager4.appendDataToFile(str14, "\"payload\":", c03831) != coroutine_suspended) {
                        c03831.L$0 = str14;
                        c03831.L$1 = fileManager4;
                        c03831.L$2 = str13;
                        c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy4);
                        c03831.L$4 = SpillingKt.nullOutSpilledVariable(str11);
                        c03831.L$5 = SpillingKt.nullOutSpilledVariable(str15);
                        c03831.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                        c03831.Z$0 = z3;
                        c03831.label = 5;
                        file = fileManager4.readFile(str12, c03831);
                        if (file != coroutine_suspended) {
                            str18 = (String) file;
                            if (z3) {
                                strEncryptSymmetric$default = CryptoHelper.encryptSymmetric$default(CryptoHelper.INSTANCE, str18, str13, null, null, 6, null);
                                if (strEncryptSymmetric$default != null) {
                                    throw new BackupDataException("Encryption failed");
                                }
                                String str110 = "\"" + strEncryptSymmetric$default + "\"";
                                c03831.L$0 = SpillingKt.nullOutSpilledVariable(str14);
                                c03831.L$1 = SpillingKt.nullOutSpilledVariable(fileManager4);
                                c03831.L$2 = SpillingKt.nullOutSpilledVariable(str13);
                                c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy4);
                                c03831.L$4 = SpillingKt.nullOutSpilledVariable(str11);
                                c03831.L$5 = SpillingKt.nullOutSpilledVariable(str15);
                                c03831.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                                c03831.L$7 = SpillingKt.nullOutSpilledVariable(strEncryptSymmetric$default);
                                c03831.Z$0 = z3;
                                c03831.label = 6;
                            } else {
                                c03831.L$0 = SpillingKt.nullOutSpilledVariable(str14);
                                c03831.L$1 = SpillingKt.nullOutSpilledVariable(fileManager4);
                                c03831.L$2 = SpillingKt.nullOutSpilledVariable(str13);
                                c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy4);
                                c03831.L$4 = SpillingKt.nullOutSpilledVariable(str11);
                                c03831.L$5 = SpillingKt.nullOutSpilledVariable(str15);
                                c03831.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                                c03831.L$7 = SpillingKt.nullOutSpilledVariable(str18);
                                c03831.Z$0 = z3;
                                c03831.label = 7;
                            }
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 2:
                int i3 = c03831.I$2;
                int i4 = c03831.I$1;
                int i5 = c03831.I$0;
                boolean z4 = c03831.Z$0;
                Object obj2 = c03831.L$11;
                Iterator it5 = (Iterator) c03831.L$10;
                Iterable iterable4 = (Iterable) c03831.L$9;
                Iterable iterable5 = (Iterable) c03831.L$8;
                Iterable iterable6 = (Iterable) c03831.L$7;
                String str20 = (String) c03831.L$6;
                String str21 = (String) c03831.L$5;
                String str22 = (String) c03831.L$4;
                BackupStrategy backupStrategy5 = (BackupStrategy) c03831.L$3;
                String str23 = (String) c03831.L$2;
                FileManager fileManager5 = (FileManager) c03831.L$1;
                String str24 = (String) c03831.L$0;
                ResultKt.throwOnFailure(file);
                str7 = str24;
                z3 = z4;
                str3 = str20;
                iterable3 = iterable4;
                it2 = it5;
                absolutePath = str22;
                iterable = iterable5;
                backupStrategy3 = backupStrategy5;
                fileManager3 = fileManager5;
                str5 = str21;
                iterable2 = iterable6;
                str8 = str23;
                i = i5;
                i2 = i4;
                while (it2.hasNext()) {
                    Object next3 = it2.next();
                    str16 = str5;
                    backuper = (Backuper) next3;
                    c03831.L$0 = str7;
                    c03831.L$1 = fileManager3;
                    c03831.L$2 = str8;
                    str17 = absolutePath;
                    c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy3);
                    c03831.L$4 = SpillingKt.nullOutSpilledVariable(str17);
                    c03831.L$5 = SpillingKt.nullOutSpilledVariable(str16);
                    c03831.L$6 = str3;
                    c03831.L$7 = SpillingKt.nullOutSpilledVariable(iterable2);
                    c03831.L$8 = iterable;
                    c03831.L$9 = SpillingKt.nullOutSpilledVariable(iterable3);
                    c03831.L$10 = it2;
                    c03831.L$11 = SpillingKt.nullOutSpilledVariable(next3);
                    c03831.L$12 = SpillingKt.nullOutSpilledVariable(backuper);
                    c03831.Z$0 = z3;
                    c03831.I$0 = i;
                    c03831.I$1 = i2;
                    c03831.I$2 = 0;
                    c03831.label = 2;
                    if (backuper.backup(str3, fileManager3, c03831) != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str5 = str16;
                    absolutePath = str17;
                }
                str9 = str5;
                str10 = absolutePath;
                c03831.L$0 = str7;
                c03831.L$1 = fileManager3;
                c03831.L$2 = str8;
                c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy3);
                c03831.L$4 = SpillingKt.nullOutSpilledVariable(str10);
                c03831.L$5 = SpillingKt.nullOutSpilledVariable(str9);
                c03831.L$6 = str3;
                c03831.L$7 = null;
                c03831.L$8 = null;
                c03831.L$9 = null;
                c03831.L$10 = null;
                c03831.L$11 = null;
                c03831.L$12 = null;
                c03831.Z$0 = z3;
                c03831.label = 3;
                if (fileManager3.appendDataToFile(str3, "}", c03831) != coroutine_suspended) {
                    str11 = str10;
                    str12 = str3;
                    backupStrategy4 = backupStrategy3;
                    str13 = str8;
                    fileManager4 = fileManager3;
                    str14 = str7;
                    str15 = str9;
                    c03831.L$0 = str14;
                    c03831.L$1 = fileManager4;
                    c03831.L$2 = str13;
                    c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy4);
                    c03831.L$4 = SpillingKt.nullOutSpilledVariable(str11);
                    c03831.L$5 = SpillingKt.nullOutSpilledVariable(str15);
                    c03831.L$6 = str12;
                    c03831.Z$0 = z3;
                    c03831.label = 4;
                    if (fileManager4.appendDataToFile(str14, "\"payload\":", c03831) != coroutine_suspended) {
                        c03831.L$0 = str14;
                        c03831.L$1 = fileManager4;
                        c03831.L$2 = str13;
                        c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy4);
                        c03831.L$4 = SpillingKt.nullOutSpilledVariable(str11);
                        c03831.L$5 = SpillingKt.nullOutSpilledVariable(str15);
                        c03831.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                        c03831.Z$0 = z3;
                        c03831.label = 5;
                        file = fileManager4.readFile(str12, c03831);
                        if (file != coroutine_suspended) {
                            str18 = (String) file;
                            if (z3) {
                                strEncryptSymmetric$default = CryptoHelper.encryptSymmetric$default(CryptoHelper.INSTANCE, str18, str13, null, null, 6, null);
                                if (strEncryptSymmetric$default != null) {
                                    throw new BackupDataException("Encryption failed");
                                }
                                String str111 = "\"" + strEncryptSymmetric$default + "\"";
                                c03831.L$0 = SpillingKt.nullOutSpilledVariable(str14);
                                c03831.L$1 = SpillingKt.nullOutSpilledVariable(fileManager4);
                                c03831.L$2 = SpillingKt.nullOutSpilledVariable(str13);
                                c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy4);
                                c03831.L$4 = SpillingKt.nullOutSpilledVariable(str11);
                                c03831.L$5 = SpillingKt.nullOutSpilledVariable(str15);
                                c03831.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                                c03831.L$7 = SpillingKt.nullOutSpilledVariable(strEncryptSymmetric$default);
                                c03831.Z$0 = z3;
                                c03831.label = 6;
                            } else {
                                c03831.L$0 = SpillingKt.nullOutSpilledVariable(str14);
                                c03831.L$1 = SpillingKt.nullOutSpilledVariable(fileManager4);
                                c03831.L$2 = SpillingKt.nullOutSpilledVariable(str13);
                                c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy4);
                                c03831.L$4 = SpillingKt.nullOutSpilledVariable(str11);
                                c03831.L$5 = SpillingKt.nullOutSpilledVariable(str15);
                                c03831.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                                c03831.L$7 = SpillingKt.nullOutSpilledVariable(str18);
                                c03831.Z$0 = z3;
                                c03831.label = 7;
                            }
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 3:
                z3 = c03831.Z$0;
                str12 = (String) c03831.L$6;
                str15 = (String) c03831.L$5;
                str11 = (String) c03831.L$4;
                backupStrategy4 = (BackupStrategy) c03831.L$3;
                str13 = (String) c03831.L$2;
                fileManager4 = (FileManager) c03831.L$1;
                str14 = (String) c03831.L$0;
                ResultKt.throwOnFailure(file);
                c03831.L$0 = str14;
                c03831.L$1 = fileManager4;
                c03831.L$2 = str13;
                c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy4);
                c03831.L$4 = SpillingKt.nullOutSpilledVariable(str11);
                c03831.L$5 = SpillingKt.nullOutSpilledVariable(str15);
                c03831.L$6 = str12;
                c03831.Z$0 = z3;
                c03831.label = 4;
                if (fileManager4.appendDataToFile(str14, "\"payload\":", c03831) != coroutine_suspended) {
                    c03831.L$0 = str14;
                    c03831.L$1 = fileManager4;
                    c03831.L$2 = str13;
                    c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy4);
                    c03831.L$4 = SpillingKt.nullOutSpilledVariable(str11);
                    c03831.L$5 = SpillingKt.nullOutSpilledVariable(str15);
                    c03831.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                    c03831.Z$0 = z3;
                    c03831.label = 5;
                    file = fileManager4.readFile(str12, c03831);
                    if (file != coroutine_suspended) {
                        str18 = (String) file;
                        if (z3) {
                            strEncryptSymmetric$default = CryptoHelper.encryptSymmetric$default(CryptoHelper.INSTANCE, str18, str13, null, null, 6, null);
                            if (strEncryptSymmetric$default != null) {
                                throw new BackupDataException("Encryption failed");
                            }
                            String str112 = "\"" + strEncryptSymmetric$default + "\"";
                            c03831.L$0 = SpillingKt.nullOutSpilledVariable(str14);
                            c03831.L$1 = SpillingKt.nullOutSpilledVariable(fileManager4);
                            c03831.L$2 = SpillingKt.nullOutSpilledVariable(str13);
                            c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy4);
                            c03831.L$4 = SpillingKt.nullOutSpilledVariable(str11);
                            c03831.L$5 = SpillingKt.nullOutSpilledVariable(str15);
                            c03831.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                            c03831.L$7 = SpillingKt.nullOutSpilledVariable(strEncryptSymmetric$default);
                            c03831.Z$0 = z3;
                            c03831.label = 6;
                        } else {
                            c03831.L$0 = SpillingKt.nullOutSpilledVariable(str14);
                            c03831.L$1 = SpillingKt.nullOutSpilledVariable(fileManager4);
                            c03831.L$2 = SpillingKt.nullOutSpilledVariable(str13);
                            c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy4);
                            c03831.L$4 = SpillingKt.nullOutSpilledVariable(str11);
                            c03831.L$5 = SpillingKt.nullOutSpilledVariable(str15);
                            c03831.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                            c03831.L$7 = SpillingKt.nullOutSpilledVariable(str18);
                            c03831.Z$0 = z3;
                            c03831.label = 7;
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 4:
                z3 = c03831.Z$0;
                str12 = (String) c03831.L$6;
                str15 = (String) c03831.L$5;
                str11 = (String) c03831.L$4;
                backupStrategy4 = (BackupStrategy) c03831.L$3;
                str13 = (String) c03831.L$2;
                fileManager4 = (FileManager) c03831.L$1;
                str14 = (String) c03831.L$0;
                ResultKt.throwOnFailure(file);
                c03831.L$0 = str14;
                c03831.L$1 = fileManager4;
                c03831.L$2 = str13;
                c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy4);
                c03831.L$4 = SpillingKt.nullOutSpilledVariable(str11);
                c03831.L$5 = SpillingKt.nullOutSpilledVariable(str15);
                c03831.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                c03831.Z$0 = z3;
                c03831.label = 5;
                file = fileManager4.readFile(str12, c03831);
                if (file != coroutine_suspended) {
                    str18 = (String) file;
                    if (z3) {
                        strEncryptSymmetric$default = CryptoHelper.encryptSymmetric$default(CryptoHelper.INSTANCE, str18, str13, null, null, 6, null);
                        if (strEncryptSymmetric$default != null) {
                            throw new BackupDataException("Encryption failed");
                        }
                        String str113 = "\"" + strEncryptSymmetric$default + "\"";
                        c03831.L$0 = SpillingKt.nullOutSpilledVariable(str14);
                        c03831.L$1 = SpillingKt.nullOutSpilledVariable(fileManager4);
                        c03831.L$2 = SpillingKt.nullOutSpilledVariable(str13);
                        c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy4);
                        c03831.L$4 = SpillingKt.nullOutSpilledVariable(str11);
                        c03831.L$5 = SpillingKt.nullOutSpilledVariable(str15);
                        c03831.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                        c03831.L$7 = SpillingKt.nullOutSpilledVariable(strEncryptSymmetric$default);
                        c03831.Z$0 = z3;
                        c03831.label = 6;
                    } else {
                        c03831.L$0 = SpillingKt.nullOutSpilledVariable(str14);
                        c03831.L$1 = SpillingKt.nullOutSpilledVariable(fileManager4);
                        c03831.L$2 = SpillingKt.nullOutSpilledVariable(str13);
                        c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy4);
                        c03831.L$4 = SpillingKt.nullOutSpilledVariable(str11);
                        c03831.L$5 = SpillingKt.nullOutSpilledVariable(str15);
                        c03831.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                        c03831.L$7 = SpillingKt.nullOutSpilledVariable(str18);
                        c03831.Z$0 = z3;
                        c03831.label = 7;
                    }
                    break;
                }
                return coroutine_suspended;
            case 5:
                z3 = c03831.Z$0;
                str12 = (String) c03831.L$6;
                str15 = (String) c03831.L$5;
                str11 = (String) c03831.L$4;
                backupStrategy4 = (BackupStrategy) c03831.L$3;
                str13 = (String) c03831.L$2;
                fileManager4 = (FileManager) c03831.L$1;
                str14 = (String) c03831.L$0;
                ResultKt.throwOnFailure(file);
                str18 = (String) file;
                if (z3) {
                    strEncryptSymmetric$default = CryptoHelper.encryptSymmetric$default(CryptoHelper.INSTANCE, str18, str13, null, null, 6, null);
                    if (strEncryptSymmetric$default != null) {
                        throw new BackupDataException("Encryption failed");
                    }
                    String str114 = "\"" + strEncryptSymmetric$default + "\"";
                    c03831.L$0 = SpillingKt.nullOutSpilledVariable(str14);
                    c03831.L$1 = SpillingKt.nullOutSpilledVariable(fileManager4);
                    c03831.L$2 = SpillingKt.nullOutSpilledVariable(str13);
                    c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy4);
                    c03831.L$4 = SpillingKt.nullOutSpilledVariable(str11);
                    c03831.L$5 = SpillingKt.nullOutSpilledVariable(str15);
                    c03831.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                    c03831.L$7 = SpillingKt.nullOutSpilledVariable(strEncryptSymmetric$default);
                    c03831.Z$0 = z3;
                    c03831.label = 6;
                    break;
                } else {
                    c03831.L$0 = SpillingKt.nullOutSpilledVariable(str14);
                    c03831.L$1 = SpillingKt.nullOutSpilledVariable(fileManager4);
                    c03831.L$2 = SpillingKt.nullOutSpilledVariable(str13);
                    c03831.L$3 = SpillingKt.nullOutSpilledVariable(backupStrategy4);
                    c03831.L$4 = SpillingKt.nullOutSpilledVariable(str11);
                    c03831.L$5 = SpillingKt.nullOutSpilledVariable(str15);
                    c03831.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                    c03831.L$7 = SpillingKt.nullOutSpilledVariable(str18);
                    c03831.Z$0 = z3;
                    c03831.label = 7;
                    break;
                }
                return coroutine_suspended;
            case 6:
                boolean z5 = c03831.Z$0;
                ResultKt.throwOnFailure(file);
                return Unit.INSTANCE;
            case 7:
                boolean z6 = c03831.Z$0;
                ResultKt.throwOnFailure(file);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final String getBackupFileName() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyMMddHHmm", Locale.getDefault());
        return this.brand + "_" + simpleDateFormat.format(new Date()) + ".json";
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00f8, code lost:
    
        if (restoreDataInternal(r8, r2, r0) == r1) goto L30;
     */
    @Override // com.piaggio.bike.data.backupdata.BackupDataManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object restoreData(Uri uri, Continuation<? super Unit> continuation) throws RestoreDataException {
        C03841 c03841;
        String id;
        FileManager fileManager;
        Object file;
        if (continuation instanceof C03841) {
            c03841 = (C03841) continuation;
            if ((c03841.label & Integer.MIN_VALUE) != 0) {
                c03841.label -= Integer.MIN_VALUE;
            } else {
                c03841 = new C03841(continuation);
            }
        } else {
            c03841 = new C03841(continuation);
        }
        Object obj = c03841.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03841.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                User currentUser = DataManager.INSTANCE.getCurrentUser();
                id = currentUser != null ? currentUser.getId() : null;
                Intrinsics.checkNotNull(id);
                fileManager = new FileManager(this.context);
                c03841.L$0 = SpillingKt.nullOutSpilledVariable(uri);
                c03841.L$1 = id;
                c03841.L$2 = SpillingKt.nullOutSpilledVariable(fileManager);
                c03841.label = 1;
                file = fileManager.readFile(uri, c03841);
                if (file == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                FileManager fileManager2 = (FileManager) c03841.L$2;
                id = (String) c03841.L$1;
                Uri uri2 = (Uri) c03841.L$0;
                ResultKt.throwOnFailure(obj);
                fileManager = fileManager2;
                uri = uri2;
                file = obj;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            String str = (String) file;
            String strDecodeBase64 = CryptoHelper.INSTANCE.decodeBase64(str);
            Intrinsics.checkNotNull(strDecodeBase64);
            JSONObject jSONObject = new JSONObject(strDecodeBase64);
            JSONObject jSONObject2 = jSONObject.getJSONObject(KEY_HEADER);
            Intrinsics.checkNotNull(jSONObject2);
            validateHeader(jSONObject2, id);
            String string = jSONObject.getString("payload");
            Intrinsics.checkNotNull(string);
            c03841.L$0 = SpillingKt.nullOutSpilledVariable(uri);
            c03841.L$1 = SpillingKt.nullOutSpilledVariable(id);
            c03841.L$2 = SpillingKt.nullOutSpilledVariable(fileManager);
            c03841.L$3 = SpillingKt.nullOutSpilledVariable(str);
            c03841.L$4 = SpillingKt.nullOutSpilledVariable(strDecodeBase64);
            c03841.L$5 = SpillingKt.nullOutSpilledVariable(jSONObject);
            c03841.L$6 = SpillingKt.nullOutSpilledVariable(jSONObject2);
            c03841.L$7 = SpillingKt.nullOutSpilledVariable(string);
            c03841.label = 2;
        } catch (RestoreDataException e) {
            throw e;
        } catch (Exception e2) {
            Timber.INSTANCE.e(e2);
            throw new RestoreDataException(R.string.settings_restore_error_invalid_file);
        }
    }

    private final void validateHeader(JSONObject headerJsonObject, String userId) throws RestoreDataException {
        if (!HeaderBackuper.INSTANCE.isValidPlatform(headerJsonObject)) {
            throw new RestoreDataException(R.string.settings_restore_error_invalid_platform);
        }
        if (!HeaderBackuper.INSTANCE.isValidBrand(headerJsonObject, this.brand)) {
            throw new RestoreDataException(R.string.settings_restore_error_invalid_brand);
        }
        if (!HeaderBackuper.INSTANCE.isValidUser(headerJsonObject, userId)) {
            throw new RestoreDataException(R.string.settings_restore_error_invalid_user_id);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x008d  */
    /* JADX WARN: Code duplicated, block: B:19:0x00ce A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00cf -> B:21:0x00d2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object restoreDataInternal(java.lang.String r13, java.lang.String r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.piaggio.bike.data.backupdata.BackupDataManagerImpl.restoreDataInternal(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final JSONObject getPayloadJsonObject(String text, String userId) throws RestoreDataException {
        try {
            if (StringsKt.endsWith$default(text, "}", false, 2, (Object) null)) {
                return new JSONObject(text);
            }
            String strDecryptSymmetric$default = CryptoHelper.decryptSymmetric$default(CryptoHelper.INSTANCE, text, userId, null, null, 6, null);
            Intrinsics.checkNotNull(strDecryptSymmetric$default);
            return new JSONObject(strDecryptSymmetric$default);
        } catch (Exception e) {
            Timber.INSTANCE.e(e);
            throw new RestoreDataException(R.string.settings_restore_error_invalid_file);
        }
    }
}

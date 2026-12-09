package com.piaggio.bike.data.backupdata.backuper;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.PiaggioApplication;
import com.piaggio.bike.data.backupdata.model.BackupStrategy;
import com.piaggio.bike.database.dao.ActivityDao;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.apache.commons.codec.binary.BaseNCodec;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import timber.log.Timber;

/* JADX INFO: compiled from: TripsBackuper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/piaggio/bike/data/backupdata/backuper/TripsBackuper;", "Lcom/piaggio/bike/data/backupdata/backuper/Backuper;", "activityDao", "Lcom/piaggio/bike/database/dao/ActivityDao;", "<init>", "(Lcom/piaggio/bike/database/dao/ActivityDao;)V", "vehicleTripDir", "Ljava/io/File;", "getVehicleTripDir", "()Ljava/io/File;", "vehicleTripDir$delegate", "Lkotlin/Lazy;", "isValidateToBackup", "", "backupStrategy", "Lcom/piaggio/bike/data/backupdata/model/BackupStrategy;", "backup", "", "filePath", "", "fileManager", "Lcom/piaggio/bike/utils/manager/FileManager;", "(Ljava/lang/String;Lcom/piaggio/bike/utils/manager/FileManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restore", "restoredJsonObject", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TripsBackuper implements Backuper {
    public static final String KEY_TRIPS = "trips";
    public static final String KEY_TRIP_DATA = "tripData";
    public static final String KEY_TRIP_GPS = "tripGPS";
    public static final String KEY_TRIP_ID = "id";
    private final ActivityDao activityDao;

    /* JADX INFO: renamed from: vehicleTripDir$delegate, reason: from kotlin metadata */
    private final Lazy vehicleTripDir;

    /* JADX INFO: renamed from: com.piaggio.bike.data.backupdata.backuper.TripsBackuper$backup$1, reason: invalid class name */
    /* JADX INFO: compiled from: TripsBackuper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.backupdata.backuper.TripsBackuper", f = "TripsBackuper.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3}, l = {41, 49, BaseNCodec.MIME_CHUNK_SIZE, 80}, m = "backup", n = {"filePath", "fileManager", "userId", "filePath", "fileManager", "userId", ActivityBackuper.KEY_ACTIVITY, "filePath", "fileManager", "userId", ActivityBackuper.KEY_ACTIVITY, "$this$onEachIndexed$iv", "$this$onEachIndexed_u24lambda_u240$iv", "$this$forEachIndexed$iv$iv", "item$iv$iv", "tripJsonObject", "data", "$i$f$onEachIndexed", "$i$a$-apply-CollectionsKt___CollectionsKt$onEachIndexed$1$iv", "$i$f$forEachIndexed", "index$iv$iv", FirebaseAnalytics.Param.INDEX, "$i$a$-onEachIndexed-TripsBackuper$backup$4", "filePath", "fileManager", "userId", ActivityBackuper.KEY_ACTIVITY}, nl = {43, 51, 77, 82}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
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

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TripsBackuper.this.backup(null, null, this);
        }
    }

    public TripsBackuper(ActivityDao activityDao) {
        Intrinsics.checkNotNullParameter(activityDao, "activityDao");
        this.activityDao = activityDao;
        this.vehicleTripDir = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.data.backupdata.backuper.TripsBackuper$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TripsBackuper.vehicleTripDir_delegate$lambda$0();
            }
        });
    }

    private final File getVehicleTripDir() {
        return (File) this.vehicleTripDir.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File vehicleTripDir_delegate$lambda$0() {
        File file = new File(PiaggioApplication.INSTANCE.getInstance().getFilesDir(), KEY_TRIPS);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @Override // com.piaggio.bike.data.backupdata.backuper.Backuper
    public boolean isValidateToBackup(BackupStrategy backupStrategy) {
        Intrinsics.checkNotNullParameter(backupStrategy, "backupStrategy");
        return Intrinsics.areEqual(backupStrategy, BackupStrategy.All.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x024b  */
    /* JADX WARN: Code duplicated, block: B:83:0x0255  */
    /* JADX WARN: Code duplicated, block: B:86:0x0270  */
    /* JADX WARN: Code duplicated, block: B:90:0x02cc  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x02cc -> B:91:0x02d1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.piaggio.bike.data.backupdata.backuper.Backuper
    public java.lang.Object backup(java.lang.String r19, com.piaggio.bike.utils.manager.FileManager r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            Method dump skipped, instruction units count: 790
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.piaggio.bike.data.backupdata.backuper.TripsBackuper.backup(java.lang.String, com.piaggio.bike.utils.manager.FileManager, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.piaggio.bike.data.backupdata.backuper.Backuper
    public Object restore(JSONObject jSONObject, Continuation<? super Unit> continuation) throws JSONException {
        JSONArray jSONArray;
        try {
            jSONArray = jSONObject.getJSONArray(KEY_TRIPS);
        } catch (JSONException e) {
            Timber.INSTANCE.e(e, "Restore Trips fail!", new Object[0]);
            jSONArray = null;
        }
        if (jSONArray == null || jSONArray.length() == 0) {
            Timber.INSTANCE.d("There is no trips to restore", new Object[0]);
            return Unit.INSTANCE;
        }
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            String string = jSONObject2.getString("id");
            Writer outputStreamWriter = new OutputStreamWriter(new FileOutputStream(new File(getVehicleTripDir(), string + "_data.csv")), Charsets.UTF_8);
            BufferedWriter bufferedWriter = outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192);
            try {
                bufferedWriter.write(jSONObject2.getString(KEY_TRIP_DATA));
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedWriter, null);
                Writer outputStreamWriter2 = new OutputStreamWriter(new FileOutputStream(new File(getVehicleTripDir(), string + "_locations.csv")), Charsets.UTF_8);
                BufferedWriter bufferedWriter2 = outputStreamWriter2 instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter2 : new BufferedWriter(outputStreamWriter2, 8192);
                try {
                    bufferedWriter2.write(jSONObject2.getString(KEY_TRIP_GPS));
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(bufferedWriter2, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedWriter2, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(bufferedWriter, th3);
                    throw th4;
                }
            }
        }
        return Unit.INSTANCE;
    }
}

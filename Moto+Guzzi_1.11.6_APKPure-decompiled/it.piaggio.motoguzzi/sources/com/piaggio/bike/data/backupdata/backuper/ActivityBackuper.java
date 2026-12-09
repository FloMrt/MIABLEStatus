package com.piaggio.bike.data.backupdata.backuper;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.backupdata.exception.BackupDataException;
import com.piaggio.bike.data.backupdata.model.BackupStrategy;
import com.piaggio.bike.database.dao.ActivityDao;
import com.piaggio.bike.database.entities.Activity;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.utils.extension.JsonExtensionKt;
import com.piaggio.bike.utils.manager.FileManager;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import timber.log.Timber;

/* JADX INFO: compiled from: ActivityBackuper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\f\u0010\u0015\u001a\u00020\u0013*\u00020\u0016H\u0002J\f\u0010\u0017\u001a\u00020\u0016*\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/piaggio/bike/data/backupdata/backuper/ActivityBackuper;", "Lcom/piaggio/bike/data/backupdata/backuper/Backuper;", "activityDao", "Lcom/piaggio/bike/database/dao/ActivityDao;", "<init>", "(Lcom/piaggio/bike/database/dao/ActivityDao;)V", "isValidateToBackup", "", "backupStrategy", "Lcom/piaggio/bike/data/backupdata/model/BackupStrategy;", "backup", "", "filePath", "", "fileManager", "Lcom/piaggio/bike/utils/manager/FileManager;", "(Ljava/lang/String;Lcom/piaggio/bike/utils/manager/FileManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restore", "restoredJsonObject", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toJson", "Lcom/piaggio/bike/database/entities/Activity;", "toActivity", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ActivityBackuper implements Backuper {
    public static final String KEY_ACTIVITY = "activities";
    private final ActivityDao activityDao;

    /* JADX INFO: renamed from: com.piaggio.bike.data.backupdata.backuper.ActivityBackuper$backup$1, reason: invalid class name */
    /* JADX INFO: compiled from: ActivityBackuper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.backupdata.backuper.ActivityBackuper", f = "ActivityBackuper.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {29, 41}, m = "backup", n = {"filePath", "fileManager", "userId", "filePath", "fileManager", "userId", ActivityBackuper.KEY_ACTIVITY, "$this$backup_u24lambda_u240", "data", "$i$a$-apply-ActivityBackuper$backup$2"}, nl = {30, 42}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActivityBackuper.this.backup(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.backupdata.backuper.ActivityBackuper$restore$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ActivityBackuper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.backupdata.backuper.ActivityBackuper", f = "ActivityBackuper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {64}, m = "restore", n = {"restoredJsonObject", "jsonArrayActivities", ActivityBackuper.KEY_ACTIVITY, "$this$forEach$iv", "element$iv", "it", "$i$f$forEach", "$i$a$-forEach-ActivityBackuper$restore$2"}, nl = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1"}, v = 2)
    static final class C03861 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C03861(Continuation<? super C03861> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActivityBackuper.this.restore(null, this);
        }
    }

    public ActivityBackuper(ActivityDao activityDao) {
        Intrinsics.checkNotNullParameter(activityDao, "activityDao");
        this.activityDao = activityDao;
    }

    @Override // com.piaggio.bike.data.backupdata.backuper.Backuper
    public boolean isValidateToBackup(BackupStrategy backupStrategy) {
        Intrinsics.checkNotNullParameter(backupStrategy, "backupStrategy");
        return Intrinsics.areEqual(backupStrategy, BackupStrategy.All.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0105, code lost:
    
        if (r11.appendDataToFile(r10, r9, r0) == r1) goto L33;
     */
    @Override // com.piaggio.bike.data.backupdata.backuper.Backuper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object backup(String str, FileManager fileManager, Continuation<? super Unit> continuation) throws BackupDataException {
        AnonymousClass1 anonymousClass1;
        String id;
        Object allAsync;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            User currentUser = DataManager.INSTANCE.getCurrentUser();
            if (currentUser == null || (id = currentUser.getId()) == null) {
                throw new BackupDataException("Missing userId");
            }
            ActivityDao activityDao = this.activityDao;
            anonymousClass1.L$0 = str;
            anonymousClass1.L$1 = fileManager;
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(id);
            anonymousClass1.label = 1;
            allAsync = activityDao.getAllAsync(id, anonymousClass1);
            if (allAsync != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            String str2 = (String) anonymousClass1.L$2;
            fileManager = (FileManager) anonymousClass1.L$1;
            String str3 = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            id = str2;
            str = str3;
            allAsync = obj;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = anonymousClass1.I$0;
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        List list = (List) allAsync;
        if (list.isEmpty()) {
            Timber.INSTANCE.d("There is no activities to backup", new Object[0]);
            return Unit.INSTANCE;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            jSONArray.put(toJson((Activity) it2.next()));
        }
        String str4 = "\"activities\":" + jSONArray + ",";
        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(fileManager);
        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(id);
        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(list);
        anonymousClass1.L$4 = jSONArray;
        anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(jSONArray);
        anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(str4);
        anonymousClass1.I$0 = 0;
        anonymousClass1.label = 2;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00f1 -> B:46:0x010a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.piaggio.bike.data.backupdata.backuper.Backuper
    public java.lang.Object restore(org.json.JSONObject r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.piaggio.bike.data.backupdata.backuper.ActivityBackuper.restore(org.json.JSONObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final JSONObject toJson(Activity activity) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", activity.getId());
        jSONObject.put("vehicleId", activity.getVehicleId());
        jSONObject.put("userId", activity.getUserId());
        jSONObject.put("type", activity.getType().getCode());
        jSONObject.put("startTimestamp", activity.getTimestamp());
        jSONObject.put("endTimestamp", activity.getEndTimestamp());
        jSONObject.put("isAlarmOn", activity.getIsAlarmOn());
        jSONObject.put("fuelBars", activity.getFuelLevel());
        jSONObject.put("startingValue", activity.getStartingValue());
        jSONObject.put("updatedValue", activity.getUpdatedValue());
        jSONObject.put("avgTripFuelConsumption", activity.getAvgTripFuelConsumption());
        jSONObject.put("avgTripEnergyConsumption", activity.getAvgTripEnergyConsumption());
        jSONObject.put("SOC", activity.getSoc());
        jSONObject.put("ecoLevelTrip", activity.getEcoLevelTrip());
        jSONObject.put("tripEnergyCons", activity.getTripEnergyCons());
        jSONObject.put("tripEarnedKm", activity.getTripEarnedKm());
        jSONObject.put("tripRecoveredEnergy", activity.getTripRecoveredEnergy());
        jSONObject.put("tractionControlCounter", activity.getTractionControlCounter());
        jSONObject.put("updateTimestamp", activity.getUpdateTimestamp());
        return jSONObject;
    }

    private final Activity toActivity(JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString("id");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = jSONObject.getString("vehicleId");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = jSONObject.getString("userId");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        Activity.TypeConv typeConv = new Activity.TypeConv();
        String string4 = jSONObject.getString("type");
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        Activity.Type type = typeConv.toType(string4);
        Intrinsics.checkNotNull(type);
        Activity activity = new Activity(string, string2, string3, type);
        Long l = JsonExtensionKt.getLong(jSONObject, "startTimestamp", 0L);
        activity.setTimestamp(l != null ? l.longValue() : 0L);
        activity.setEndTimestamp(JsonExtensionKt.getLong(jSONObject, "endTimestamp", null));
        Boolean bool = JsonExtensionKt.getBoolean(jSONObject, "isAlarmOn", false);
        activity.setAlarmOn(bool != null ? bool.booleanValue() : false);
        Integer num = JsonExtensionKt.getInt(jSONObject, "fuelBars", 0);
        activity.setFuelLevel(num != null ? num.intValue() : 0);
        Double d = JsonExtensionKt.getDouble(jSONObject, "startingValue", Double.valueOf(0.0d));
        activity.setStartingValue(d != null ? d.doubleValue() : 0.0d);
        Double d2 = JsonExtensionKt.getDouble(jSONObject, "updatedValue", Double.valueOf(0.0d));
        activity.setUpdatedValue(d2 != null ? d2.doubleValue() : 0.0d);
        Double d3 = JsonExtensionKt.getDouble(jSONObject, "avgTripFuelConsumption", Double.valueOf(0.0d));
        activity.setAvgTripFuelConsumption(d3 != null ? d3.doubleValue() : 0.0d);
        Double d4 = JsonExtensionKt.getDouble(jSONObject, "avgTripEnergyConsumption", Double.valueOf(0.0d));
        activity.setAvgTripEnergyConsumption(d4 != null ? d4.doubleValue() : 0.0d);
        Double d5 = JsonExtensionKt.getDouble(jSONObject, "SOC", Double.valueOf(0.0d));
        activity.setSoc(d5 != null ? d5.doubleValue() : 0.0d);
        Double d6 = JsonExtensionKt.getDouble(jSONObject, "ecoLevelTrip", Double.valueOf(0.0d));
        activity.setEcoLevelTrip(d6 != null ? d6.doubleValue() : 0.0d);
        Double d7 = JsonExtensionKt.getDouble(jSONObject, "tripEnergyCons", Double.valueOf(0.0d));
        activity.setTripEnergyCons(d7 != null ? d7.doubleValue() : 0.0d);
        Double d8 = JsonExtensionKt.getDouble(jSONObject, "tripEarnedKm", Double.valueOf(0.0d));
        activity.setTripEarnedKm(d8 != null ? d8.doubleValue() : 0.0d);
        Double d9 = JsonExtensionKt.getDouble(jSONObject, "tripRecoveredEnergy", Double.valueOf(0.0d));
        activity.setTripRecoveredEnergy(d9 != null ? d9.doubleValue() : 0.0d);
        activity.setTractionControlCounter(JsonExtensionKt.getInt(jSONObject, "tractionControlCounter", null));
        Long l2 = JsonExtensionKt.getLong(jSONObject, "updateTimestamp", 0L);
        activity.setUpdateTimestamp(l2 != null ? l2.longValue() : 0L);
        return activity;
    }
}

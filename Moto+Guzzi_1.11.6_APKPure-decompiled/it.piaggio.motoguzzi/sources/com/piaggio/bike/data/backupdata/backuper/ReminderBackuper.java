package com.piaggio.bike.data.backupdata.backuper;

import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.backupdata.exception.BackupDataException;
import com.piaggio.bike.data.backupdata.model.BackupStrategy;
import com.piaggio.bike.database.dao.ReminderDao;
import com.piaggio.bike.database.entities.Reminder;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.utils.extension.JsonExtensionKt;
import com.piaggio.bike.utils.manager.FileManager;
import com.yalantis.ucrop.UCrop;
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

/* JADX INFO: compiled from: ReminderBackuper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\f\u0010\u0015\u001a\u00020\u0013*\u00020\u0016H\u0002J\f\u0010\u0017\u001a\u00020\u0016*\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/piaggio/bike/data/backupdata/backuper/ReminderBackuper;", "Lcom/piaggio/bike/data/backupdata/backuper/Backuper;", "reminderDao", "Lcom/piaggio/bike/database/dao/ReminderDao;", "<init>", "(Lcom/piaggio/bike/database/dao/ReminderDao;)V", "isValidateToBackup", "", "backupStrategy", "Lcom/piaggio/bike/data/backupdata/model/BackupStrategy;", "backup", "", "filePath", "", "fileManager", "Lcom/piaggio/bike/utils/manager/FileManager;", "(Ljava/lang/String;Lcom/piaggio/bike/utils/manager/FileManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restore", "restoredJsonObject", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toJson", "Lcom/piaggio/bike/database/entities/Reminder;", "toReminder", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReminderBackuper implements Backuper {
    public static final String KEY_REMINDERS = "reminders";
    private final ReminderDao reminderDao;

    /* JADX INFO: renamed from: com.piaggio.bike.data.backupdata.backuper.ReminderBackuper$backup$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReminderBackuper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.backupdata.backuper.ReminderBackuper", f = "ReminderBackuper.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {33, 45}, m = "backup", n = {"filePath", "fileManager", "userId", "filePath", "fileManager", "userId", "reminderList", "$this$backup_u24lambda_u240", "data", "$i$a$-apply-ReminderBackuper$backup$2"}, nl = {34, 46}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0"}, v = 2)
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
            return ReminderBackuper.this.backup(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.backupdata.backuper.ReminderBackuper$restore$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReminderBackuper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.backupdata.backuper.ReminderBackuper", f = "ReminderBackuper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {68}, m = "restore", n = {"restoredJsonObject", "jsonArrayReminders", "reminders", "$this$forEach$iv", "element$iv", "it", "$i$f$forEach", "$i$a$-forEach-ReminderBackuper$restore$3"}, nl = {UCrop.REQUEST_CROP}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1"}, v = 2)
    static final class C03881 extends ContinuationImpl {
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

        C03881(Continuation<? super C03881> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReminderBackuper.this.restore(null, this);
        }
    }

    public ReminderBackuper(ReminderDao reminderDao) {
        Intrinsics.checkNotNullParameter(reminderDao, "reminderDao");
        this.reminderDao = reminderDao;
    }

    @Override // com.piaggio.bike.data.backupdata.backuper.Backuper
    public boolean isValidateToBackup(BackupStrategy backupStrategy) {
        Intrinsics.checkNotNullParameter(backupStrategy, "backupStrategy");
        return Intrinsics.areEqual(backupStrategy, BackupStrategy.All.INSTANCE) || Intrinsics.areEqual(backupStrategy, BackupStrategy.GarageOnly.INSTANCE);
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
            ReminderDao reminderDao = this.reminderDao;
            anonymousClass1.L$0 = str;
            anonymousClass1.L$1 = fileManager;
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(id);
            anonymousClass1.label = 1;
            allAsync = reminderDao.getAllAsync(id, anonymousClass1);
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
            Timber.INSTANCE.d("There is no reminders to backup", new Object[0]);
            return Unit.INSTANCE;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            jSONArray.put(toJson((Reminder) it2.next()));
        }
        String str4 = "\"reminders\":" + jSONArray + ",";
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

    /* JADX WARN: Code duplicated, block: B:44:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:47:0x0118 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x0119  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0119 -> B:52:0x0134). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.piaggio.bike.data.backupdata.backuper.Backuper
    public java.lang.Object restore(org.json.JSONObject r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instruction units count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.piaggio.bike.data.backupdata.backuper.ReminderBackuper.restore(org.json.JSONObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final JSONObject toJson(Reminder reminder) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", reminder.getId());
        jSONObject.put("userId", reminder.getUserId());
        jSONObject.put("vehicleId", reminder.getVehicleId());
        jSONObject.put("type", reminder.getType().getCode());
        Long dueDate = reminder.getDueDate();
        jSONObject.put("dueDate", dueDate != null ? Long.valueOf(dueDate.longValue() / ((long) 1000)) : null);
        jSONObject.put("name", reminder.getName());
        jSONObject.put("done", reminder.getDone());
        jSONObject.put("notes", reminder.getNotes());
        jSONObject.put("latestUpdate", reminder.getUpdateTimestamp() / ((long) 1000));
        return jSONObject;
    }

    private final Reminder toReminder(JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString("id");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = jSONObject.getString("vehicleId");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = jSONObject.getString("userId");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        Reminder.TypeConv typeConv = new Reminder.TypeConv();
        String string4 = jSONObject.getString("type");
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        Reminder.Type type = typeConv.toType(string4);
        Intrinsics.checkNotNull(type);
        Reminder reminder = new Reminder(string, string2, string3, type);
        Long l = JsonExtensionKt.getLong(jSONObject, "dueDate", null);
        reminder.setDueDate(l != null ? Long.valueOf(l.longValue() * ((long) 1000)) : null);
        reminder.setName(JsonExtensionKt.getString(jSONObject, "name", null));
        Boolean bool = JsonExtensionKt.getBoolean(jSONObject, "done", false);
        reminder.setDone(bool != null ? bool.booleanValue() : false);
        reminder.setNotes(JsonExtensionKt.getString(jSONObject, "notes", null));
        reminder.setUpdateTimestamp(jSONObject.getLong("latestUpdate") * ((long) 1000));
        return reminder;
    }
}

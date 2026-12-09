package com.piaggio.bike.data.backupdata.backuper;

import com.piaggio.bike.data.backupdata.model.BackupStrategy;
import com.piaggio.bike.database.dao.SosConnectionDao;
import com.piaggio.bike.database.entities.SosConnectionEntity;
import com.piaggio.bike.ui.sos.model.SosConnection;
import com.piaggio.bike.utils.manager.FileManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SosConnectionBackuper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\f\u0010\u0015\u001a\u00020\u0013*\u00020\u0016H\u0002J\f\u0010\u0017\u001a\u00020\u0016*\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/piaggio/bike/data/backupdata/backuper/SosConnectionBackuper;", "Lcom/piaggio/bike/data/backupdata/backuper/Backuper;", "sosConnectionDao", "Lcom/piaggio/bike/database/dao/SosConnectionDao;", "<init>", "(Lcom/piaggio/bike/database/dao/SosConnectionDao;)V", "isValidateToBackup", "", "backupStrategy", "Lcom/piaggio/bike/data/backupdata/model/BackupStrategy;", "backup", "", "filePath", "", "fileManager", "Lcom/piaggio/bike/utils/manager/FileManager;", "(Ljava/lang/String;Lcom/piaggio/bike/utils/manager/FileManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restore", "restoredJsonObject", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toJson", "Lcom/piaggio/bike/ui/sos/model/SosConnection;", "toSosConnection", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SosConnectionBackuper implements Backuper {
    public static final String KEY_SOS_CONNECTIONS = "sos_connections";
    private final SosConnectionDao sosConnectionDao;

    /* JADX INFO: renamed from: com.piaggio.bike.data.backupdata.backuper.SosConnectionBackuper$backup$1, reason: invalid class name */
    /* JADX INFO: compiled from: SosConnectionBackuper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.backupdata.backuper.SosConnectionBackuper", f = "SosConnectionBackuper.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {28, 44}, m = "backup", n = {"filePath", "fileManager", "filePath", "fileManager", "sosConnections", "$this$backup_u24lambda_u242_u240", "data", "$i$a$-let-SosConnectionBackuper$backup$4", "$i$a$-apply-SosConnectionBackuper$backup$4$1"}, nl = {29, 45}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$4", "L$5", "I$0", "I$1"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SosConnectionBackuper.this.backup(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.backupdata.backuper.SosConnectionBackuper$restore$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosConnectionBackuper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.backupdata.backuper.SosConnectionBackuper", f = "SosConnectionBackuper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {70}, m = "restore", n = {"restoredJsonObject", "jsonArraySosConnections", "sosConnections", "$this$forEach$iv", "element$iv", "it", "$i$f$forEach", "$i$a$-forEach-SosConnectionBackuper$restore$3"}, nl = {71}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1"}, v = 2)
    static final class C03891 extends ContinuationImpl {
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

        C03891(Continuation<? super C03891> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SosConnectionBackuper.this.restore(null, this);
        }
    }

    public SosConnectionBackuper(SosConnectionDao sosConnectionDao) {
        Intrinsics.checkNotNullParameter(sosConnectionDao, "sosConnectionDao");
        this.sosConnectionDao = sosConnectionDao;
    }

    @Override // com.piaggio.bike.data.backupdata.backuper.Backuper
    public boolean isValidateToBackup(BackupStrategy backupStrategy) {
        Intrinsics.checkNotNullParameter(backupStrategy, "backupStrategy");
        return Intrinsics.areEqual(backupStrategy, BackupStrategy.All.INSTANCE) || Intrinsics.areEqual(backupStrategy, BackupStrategy.GarageOnly.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0110, code lost:
    
        if (r8.appendDataToFile(r7, r6, r0) == r1) goto L35;
     */
    @Override // com.piaggio.bike.data.backupdata.backuper.Backuper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object backup(String str, FileManager fileManager, Continuation<? super Unit> continuation) {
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
        Object objFirst = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objFirst);
            Flow<List<SosConnectionEntity>> flowObserveAll = this.sosConnectionDao.observeAll();
            anonymousClass1.L$0 = str;
            anonymousClass1.L$1 = fileManager;
            anonymousClass1.label = 1;
            objFirst = FlowKt.first(flowObserveAll, anonymousClass1);
            if (objFirst != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            fileManager = (FileManager) anonymousClass1.L$1;
            str = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objFirst);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = anonymousClass1.I$1;
            int i3 = anonymousClass1.I$0;
            ResultKt.throwOnFailure(objFirst);
        }
        return Unit.INSTANCE;
        if (((List) objFirst).isEmpty()) {
            objFirst = null;
        }
        List list = (List) objFirst;
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(SosConnection.INSTANCE.convertFromDatabaseEntity((SosConnectionEntity) it2.next()));
            }
            ArrayList arrayList2 = arrayList;
            JSONArray jSONArray = new JSONArray();
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                jSONArray.put(toJson((SosConnection) it3.next()));
            }
            String str2 = "\"sos_connections\":" + jSONArray + ",";
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(fileManager);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(arrayList2);
            anonymousClass1.L$3 = jSONArray;
            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(jSONArray);
            anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(str2);
            anonymousClass1.I$0 = 0;
            anonymousClass1.I$1 = 0;
            anonymousClass1.label = 2;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:45:0x011c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x011d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x011d -> B:50:0x0138). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.piaggio.bike.data.backupdata.backuper.Backuper
    public java.lang.Object restore(org.json.JSONObject r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instruction units count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.piaggio.bike.data.backupdata.backuper.SosConnectionBackuper.restore(org.json.JSONObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final JSONObject toJson(SosConnection sosConnection) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", sosConnection.getId());
        jSONObject.put("senderName", sosConnection.getSenderName());
        jSONObject.put("senderEmail", sosConnection.getSenderEmail());
        jSONObject.put("recipientName", sosConnection.getRecipientName());
        jSONObject.put("recipientEmail", sosConnection.getRecipientEmail());
        jSONObject.put("recipientPhone", sosConnection.getRecipientPhone());
        jSONObject.put("recipientRelationship", sosConnection.getRecipientRelationship());
        jSONObject.put("status", sosConnection.getStatus().getValue());
        jSONObject.put("primaryContact", sosConnection.getPrimaryContact());
        return jSONObject;
    }

    private final SosConnection toSosConnection(JSONObject jSONObject) {
        return new SosConnection(jSONObject.getString("id"), jSONObject.getString("senderName"), jSONObject.getString("senderEmail"), jSONObject.getString("recipientName"), jSONObject.getString("recipientEmail"), jSONObject.getString("recipientPhone"), jSONObject.getString("recipientRelationship"), SosConnection.Status.INSTANCE.convertFromValue(jSONObject.getString("status")), Boolean.valueOf(jSONObject.getBoolean("primaryContact")));
    }
}

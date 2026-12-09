package com.piaggio.bike.data.backupdata.backuper;

import com.google.firebase.crashlytics.ktx.FirebaseCrashlyticsKt;
import com.google.firebase.ktx.Firebase;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.piaggio.bike.data.backupdata.model.BackupStrategy;
import com.piaggio.bike.data.manager.CornerByCornerManager;
import com.piaggio.bike.data.model.LapTime;
import com.piaggio.bike.utils.manager.FileManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.codec.binary.BaseNCodec;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import timber.log.Timber;

/* JADX INFO: compiled from: CXCCircuitLapTimeBackuper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/piaggio/bike/data/backupdata/backuper/CXCCircuitLapTimeBackuper;", "Lcom/piaggio/bike/data/backupdata/backuper/Backuper;", "cornerByCornerManager", "Lcom/piaggio/bike/data/manager/CornerByCornerManager;", "<init>", "(Lcom/piaggio/bike/data/manager/CornerByCornerManager;)V", "gson", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "gson$delegate", "Lkotlin/Lazy;", "isValidateToBackup", "", "backupStrategy", "Lcom/piaggio/bike/data/backupdata/model/BackupStrategy;", "backup", "", "filePath", "", "fileManager", "Lcom/piaggio/bike/utils/manager/FileManager;", "(Ljava/lang/String;Lcom/piaggio/bike/utils/manager/FileManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restore", "restoredJsonObject", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CXCCircuitLapTimeBackuper implements Backuper {
    public static final String KEY_CIRCUIT_LAPTIMES = "circuit_laptimes";
    private final CornerByCornerManager cornerByCornerManager;

    /* JADX INFO: renamed from: gson$delegate, reason: from kotlin metadata */
    private final Lazy gson;

    /* JADX INFO: renamed from: com.piaggio.bike.data.backupdata.backuper.CXCCircuitLapTimeBackuper$backup$1, reason: invalid class name */
    /* JADX INFO: compiled from: CXCCircuitLapTimeBackuper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.backupdata.backuper.CXCCircuitLapTimeBackuper", f = "CXCCircuitLapTimeBackuper.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {36, 45}, m = "backup", n = {"filePath", "fileManager", "filePath", "fileManager", "lapTimes", "$this$backup_u24lambda_u240_u240", "data", "$i$a$-onSuccess-CXCCircuitLapTimeBackuper$backup$2", "$i$a$-apply-CXCCircuitLapTimeBackuper$backup$2$1"}, nl = {37, 46}, s = {"L$0", "L$1", "L$0", "L$1", "L$3", "L$5", "L$6", "I$0", "I$1"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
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

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CXCCircuitLapTimeBackuper.this.backup(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.backupdata.backuper.CXCCircuitLapTimeBackuper$restore$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CXCCircuitLapTimeBackuper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.backupdata.backuper.CXCCircuitLapTimeBackuper", f = "CXCCircuitLapTimeBackuper.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {BaseNCodec.MIME_CHUNK_SIZE}, m = "restore", n = {"restoredJsonObject", "jsonArrayLapTimes", "$this$forEach$iv", "element$iv", "it", "$i$f$forEach", "$i$a$-forEach-CXCCircuitLapTimeBackuper$restore$4"}, nl = {77}, s = {"L$0", "L$1", "L$2", "L$4", "L$5", "I$0", "I$1"}, v = 2)
    static final class C03871 extends ContinuationImpl {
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

        C03871(Continuation<? super C03871> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CXCCircuitLapTimeBackuper.this.restore(null, this);
        }
    }

    @Override // com.piaggio.bike.data.backupdata.backuper.Backuper
    public boolean isValidateToBackup(BackupStrategy backupStrategy) {
        Intrinsics.checkNotNullParameter(backupStrategy, "backupStrategy");
        return true;
    }

    public CXCCircuitLapTimeBackuper(CornerByCornerManager cornerByCornerManager) {
        Intrinsics.checkNotNullParameter(cornerByCornerManager, "cornerByCornerManager");
        this.cornerByCornerManager = cornerByCornerManager;
        this.gson = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.data.backupdata.backuper.CXCCircuitLapTimeBackuper$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CXCCircuitLapTimeBackuper.gson_delegate$lambda$0();
            }
        });
    }

    private final Gson getGson() {
        return (Gson) this.gson.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Gson gson_delegate$lambda$0() {
        return new Gson();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ee, code lost:
    
        if (r9.appendDataToFile(r8, r5, r0) == r1) goto L30;
     */
    @Override // com.piaggio.bike.data.backupdata.backuper.Backuper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object backup(String str, FileManager fileManager, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objMo971getAllLapTimesIoAF18A;
        Throwable thM1376exceptionOrNullimpl;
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
            CornerByCornerManager cornerByCornerManager = this.cornerByCornerManager;
            anonymousClass1.L$0 = str;
            anonymousClass1.L$1 = fileManager;
            anonymousClass1.label = 1;
            objMo971getAllLapTimesIoAF18A = cornerByCornerManager.mo971getAllLapTimesIoAF18A(anonymousClass1);
            if (objMo971getAllLapTimesIoAF18A != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            fileManager = (FileManager) anonymousClass1.L$1;
            str = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            objMo971getAllLapTimesIoAF18A = ((Result) obj).getValue();
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = anonymousClass1.I$1;
            int i3 = anonymousClass1.I$0;
            objMo971getAllLapTimesIoAF18A = anonymousClass1.L$2;
            ResultKt.throwOnFailure(obj);
        }
        thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(objMo971getAllLapTimesIoAF18A);
        if (thM1376exceptionOrNullimpl != null) {
            Timber.INSTANCE.e(thM1376exceptionOrNullimpl);
            FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).recordException(thM1376exceptionOrNullimpl);
        }
        return Unit.INSTANCE;
        if (Result.m1380isSuccessimpl(objMo971getAllLapTimesIoAF18A)) {
            List list = (List) objMo971getAllLapTimesIoAF18A;
            if (list.isEmpty()) {
                Timber.INSTANCE.d("There is no Circuit LapTime to backup", new Object[0]);
            } else {
                JSONArray jSONArray = new JSONArray();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    jSONArray.put(it2.next());
                }
                String str2 = "\"circuit_laptimes\":" + jSONArray + ",";
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(fileManager);
                anonymousClass1.L$2 = objMo971getAllLapTimesIoAF18A;
                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(list);
                anonymousClass1.L$4 = jSONArray;
                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(jSONArray);
                anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(str2);
                anonymousClass1.I$0 = 0;
                anonymousClass1.I$1 = 0;
                anonymousClass1.label = 2;
            }
        }
        thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(objMo971getAllLapTimesIoAF18A);
        if (thM1376exceptionOrNullimpl != null) {
            Timber.INSTANCE.e(thM1376exceptionOrNullimpl);
            FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).recordException(thM1376exceptionOrNullimpl);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.piaggio.bike.data.backupdata.backuper.Backuper
    public Object restore(JSONObject jSONObject, Continuation<? super Unit> continuation) {
        C03871 c03871;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        Iterator it2;
        Iterable iterable;
        int i;
        if (continuation instanceof C03871) {
            c03871 = (C03871) continuation;
            if ((c03871.label & Integer.MIN_VALUE) != 0) {
                c03871.label -= Integer.MIN_VALUE;
            } else {
                c03871 = new C03871(continuation);
            }
        } else {
            c03871 = new C03871(continuation);
        }
        Object obj = c03871.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03871.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                jSONArray = jSONObject.getJSONArray(KEY_CIRCUIT_LAPTIMES);
            } catch (JSONException e) {
                JSONException jSONException = e;
                Timber.INSTANCE.e(jSONException);
                FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).recordException(jSONException);
                jSONArray = null;
            }
            if (jSONArray == null || jSONArray.length() == 0) {
                Timber.INSTANCE.d("There is no Circuit LapTime to restore", new Object[0]);
                return Unit.INSTANCE;
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                String string = jSONArray.getJSONObject(i3).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                arrayList.add((LapTime) getGson().fromJson(string, new TypeToken<LapTime>() { // from class: com.piaggio.bike.data.backupdata.backuper.CXCCircuitLapTimeBackuper$restore$lambda$0$$inlined$fromJson$1
                }.getType()));
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = arrayList2.isEmpty() ? null : arrayList2;
            if (arrayList3 != null) {
                ArrayList arrayList4 = arrayList3;
                jSONArray2 = jSONArray;
                it2 = arrayList4.iterator();
                iterable = arrayList4;
                i = 0;
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i4 = c03871.I$1;
        int i5 = c03871.I$0;
        Object obj2 = c03871.L$4;
        it2 = (Iterator) c03871.L$3;
        iterable = (Iterable) c03871.L$2;
        jSONArray2 = (JSONArray) c03871.L$1;
        JSONObject jSONObject2 = (JSONObject) c03871.L$0;
        ResultKt.throwOnFailure(obj);
        i = i5;
        jSONObject = jSONObject2;
        while (it2.hasNext()) {
            Object next = it2.next();
            LapTime lapTime = (LapTime) next;
            CornerByCornerManager cornerByCornerManager = this.cornerByCornerManager;
            Intrinsics.checkNotNull(lapTime);
            LapTime[] lapTimeArr = {lapTime};
            c03871.L$0 = SpillingKt.nullOutSpilledVariable(jSONObject);
            c03871.L$1 = SpillingKt.nullOutSpilledVariable(jSONArray2);
            c03871.L$2 = SpillingKt.nullOutSpilledVariable(iterable);
            c03871.L$3 = it2;
            c03871.L$4 = SpillingKt.nullOutSpilledVariable(next);
            c03871.L$5 = SpillingKt.nullOutSpilledVariable(lapTime);
            c03871.I$0 = i;
            c03871.I$1 = 0;
            c03871.label = 1;
            if (cornerByCornerManager.saveLapTimes(lapTimeArr, c03871) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}

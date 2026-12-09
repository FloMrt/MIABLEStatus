package com.piaggio.bike.data.manager;

import android.content.Context;
import com.facebook.appevents.UserDataStore;
import com.facebook.share.internal.ShareInternalUtility;
import com.piaggio.bike.data.model.Circuit;
import com.piaggio.bike.data.model.CircuitDetail;
import com.piaggio.bike.data.model.CornerByCornerSetting;
import com.piaggio.bike.data.model.LapTime;
import com.piaggio.bike.data.model.TelemetryFile;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: CornerByCornerManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J>\u0010\u0002\u001a\u00020\u00032.\u0010\u0004\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00060\u0005\"\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H¦@¢\u0006\u0002\u0010\tJ2\u0010\n\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00060\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0004\b\u000f\u0010\u0010J,\u0010\u0011\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00060\u000b2\u0006\u0010\u0012\u001a\u00020\u000eH¦@¢\u0006\u0004\b\u0013\u0010\u0010J&\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\f0\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH¦@¢\u0006\u0004\b\u0015\u0010\u0010J*\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u000b2\u0006\u0010\u0017\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u0018\u0010\u0019J\"\u0010\u001a\u001a\u00020\u00032\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001b0\u0005\"\u00020\u001bH¦@¢\u0006\u0002\u0010\u001cJ\u001c\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\f0\u000bH¦@¢\u0006\u0004\b\u001e\u0010\u001fJ$\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\f0\u000b2\u0006\u0010!\u001a\u00020\u000eH¦@¢\u0006\u0004\b\"\u0010\u0010J\u0016\u0010#\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u0010J.\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u000b2\u0006\u0010&\u001a\u00020'2\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH¦@¢\u0006\u0004\b)\u0010*J&\u0010+\u001a\b\u0012\u0004\u0012\u00020%0\u000b2\u0006\u0010&\u001a\u00020'2\u0006\u0010!\u001a\u00020\u000eH¦@¢\u0006\u0004\b,\u0010-J\"\u0010.\u001a\u00020\u00032\u0012\u0010/\u001a\n\u0012\u0006\b\u0001\u0012\u0002000\u0005\"\u000200H¦@¢\u0006\u0002\u00101J\u001c\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\f0\u000bH¦@¢\u0006\u0004\b3\u0010\u001fJ*\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\f0\u000b2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000e0\fH¦@¢\u0006\u0004\b6\u00107J\u0016\u00108\u001a\u00020\u00032\u0006\u00109\u001a\u000200H¦@¢\u0006\u0002\u0010:J,\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0\f0\u000b2\u000e\b\u0002\u0010=\u001a\b\u0012\u0004\u0012\u00020\u000e0\fH¦@¢\u0006\u0004\b>\u00107J\u001e\u0010?\u001a\b\u0012\u0004\u0012\u00020%0\u000b2\u0006\u0010@\u001a\u00020<H¦@¢\u0006\u0004\bA\u0010B¨\u0006CÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/manager/CornerByCornerManager;", "", "saveCircuits", "", "data", "", "Lkotlin/Pair;", "Lcom/piaggio/bike/data/model/Circuit;", "Lcom/piaggio/bike/data/model/CircuitDetail;", "([Lkotlin/Pair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocalCircuitsByCountry", "Lkotlin/Result;", "", UserDataStore.COUNTRY, "", "getLocalCircuitsByCountry-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCircuitById", "id", "getCircuitById-gIAlu-s", "fetchCircuitsByCountry", "fetchCircuitsByCountry-gIAlu-s", "fetchCircuitDetail", "circuit", "fetchCircuitDetail-gIAlu-s", "(Lcom/piaggio/bike/data/model/Circuit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveCornerByCornerSettings", "Lcom/piaggio/bike/data/model/CornerByCornerSetting;", "([Lcom/piaggio/bike/data/model/CornerByCornerSetting;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllCornerByCornerSettings", "getAllCornerByCornerSettings-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCornerByCornerSettings", "circuitId", "getCornerByCornerSettings-gIAlu-s", "deleteCornerByCornerSetting", "pushSetting", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "settingId", "pushSetting-BWLJW6A", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pushDefaultSetting", "pushDefaultSetting-0E7RQCE", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveLapTimes", "lapTimes", "Lcom/piaggio/bike/data/model/LapTime;", "([Lcom/piaggio/bike/data/model/LapTime;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllLapTimes", "getAllLapTimes-IoAF18A", "getLapTimes", "circuitName", "getLapTimes-gIAlu-s", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteLapTime", "lapTime", "(Lcom/piaggio/bike/data/model/LapTime;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchCircuitTelemetryFiles", "Lcom/piaggio/bike/data/model/TelemetryFile;", "circuitNames", "fetchCircuitTelemetryFiles-gIAlu-s", "deleteCircuitTelemetryFile", ShareInternalUtility.STAGING_PARAM, "deleteCircuitTelemetryFile-gIAlu-s", "(Lcom/piaggio/bike/data/model/TelemetryFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CornerByCornerManager {
    /* JADX INFO: renamed from: deleteCircuitTelemetryFile-gIAlu-s, reason: not valid java name */
    Object mo966deleteCircuitTelemetryFilegIAlus(TelemetryFile telemetryFile, Continuation<? super Result<Boolean>> continuation);

    Object deleteCornerByCornerSetting(String str, Continuation<? super Unit> continuation);

    Object deleteLapTime(LapTime lapTime, Continuation<? super Unit> continuation);

    /* JADX INFO: renamed from: fetchCircuitDetail-gIAlu-s, reason: not valid java name */
    Object mo967fetchCircuitDetailgIAlus(Circuit circuit, Continuation<? super Result<Pair<Circuit, CircuitDetail>>> continuation);

    /* JADX INFO: renamed from: fetchCircuitTelemetryFiles-gIAlu-s, reason: not valid java name */
    Object mo968fetchCircuitTelemetryFilesgIAlus(List<String> list, Continuation<? super Result<? extends List<TelemetryFile>>> continuation);

    /* JADX INFO: renamed from: fetchCircuitsByCountry-gIAlu-s, reason: not valid java name */
    Object mo969fetchCircuitsByCountrygIAlus(String str, Continuation<? super Result<? extends List<Circuit>>> continuation);

    /* JADX INFO: renamed from: getAllCornerByCornerSettings-IoAF18A, reason: not valid java name */
    Object mo970getAllCornerByCornerSettingsIoAF18A(Continuation<? super Result<? extends List<CornerByCornerSetting>>> continuation);

    /* JADX INFO: renamed from: getAllLapTimes-IoAF18A, reason: not valid java name */
    Object mo971getAllLapTimesIoAF18A(Continuation<? super Result<? extends List<LapTime>>> continuation);

    /* JADX INFO: renamed from: getCircuitById-gIAlu-s, reason: not valid java name */
    Object mo972getCircuitByIdgIAlus(String str, Continuation<? super Result<Pair<Circuit, CircuitDetail>>> continuation);

    /* JADX INFO: renamed from: getCornerByCornerSettings-gIAlu-s, reason: not valid java name */
    Object mo973getCornerByCornerSettingsgIAlus(String str, Continuation<? super Result<? extends List<CornerByCornerSetting>>> continuation);

    /* JADX INFO: renamed from: getLapTimes-gIAlu-s, reason: not valid java name */
    Object mo974getLapTimesgIAlus(List<String> list, Continuation<? super Result<? extends List<LapTime>>> continuation);

    /* JADX INFO: renamed from: getLocalCircuitsByCountry-gIAlu-s, reason: not valid java name */
    Object mo975getLocalCircuitsByCountrygIAlus(String str, Continuation<? super Result<? extends List<Pair<Circuit, CircuitDetail>>>> continuation);

    /* JADX INFO: renamed from: pushDefaultSetting-0E7RQCE, reason: not valid java name */
    Object mo976pushDefaultSetting0E7RQCE(Context context, String str, Continuation<? super Result<Boolean>> continuation);

    /* JADX INFO: renamed from: pushSetting-BWLJW6A, reason: not valid java name */
    Object mo977pushSettingBWLJW6A(Context context, String str, String str2, Continuation<? super Result<Boolean>> continuation);

    Object saveCircuits(Pair<Circuit, CircuitDetail>[] pairArr, Continuation<? super Unit> continuation);

    Object saveCornerByCornerSettings(CornerByCornerSetting[] cornerByCornerSettingArr, Continuation<? super Unit> continuation);

    Object saveLapTimes(LapTime[] lapTimeArr, Continuation<? super Unit> continuation);

    /* JADX INFO: compiled from: CornerByCornerManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: fetchCircuitTelemetryFiles-gIAlu-s$default, reason: not valid java name */
    static /* synthetic */ Object m965fetchCircuitTelemetryFilesgIAlus$default(CornerByCornerManager cornerByCornerManager, List list, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchCircuitTelemetryFiles-gIAlu-s");
        }
        if ((i & 1) != 0) {
            list = CollectionsKt.listOf("ROAD");
        }
        return cornerByCornerManager.mo968fetchCircuitTelemetryFilesgIAlus(list, continuation);
    }
}

package com.piaggio.bike.data.manager;

import android.content.Context;
import com.facebook.appevents.UserDataStore;
import com.facebook.share.internal.ShareInternalUtility;
import com.piaggio.bike.connection.pmp4.PMP4Error;
import com.piaggio.bike.connection.pmp4.PMP4Manager;
import com.piaggio.bike.connection.pmp4.PMP4Utils;
import com.piaggio.bike.core.extension.CXCExtKt;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.model.Circuit;
import com.piaggio.bike.data.model.CircuitDetail;
import com.piaggio.bike.data.model.CircuitWaypoint;
import com.piaggio.bike.data.model.CornerByCornerSetting;
import com.piaggio.bike.data.model.CornerByCornerSettingMarkerType;
import com.piaggio.bike.data.model.CornerByCornerSettingPoint;
import com.piaggio.bike.data.model.LapTime;
import com.piaggio.bike.data.model.TelemetryFile;
import com.piaggio.bike.data.repository.CircuitLapTimesRepository;
import com.piaggio.bike.data.repository.CircuitSettingsRepository;
import com.piaggio.bike.data.repository.CircuitsRepository;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.database.entities.Vehicle;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: CornerByCornerManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ>\u0010\n\u001a\u00020\u000b2.\u0010\f\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000e0\r\"\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000eH\u0096@¢\u0006\u0002\u0010\u0011J2\u0010\u0012\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000e0\u00140\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J,\u0010\u0019\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000e0\u00132\u0006\u0010\u001a\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b\u001b\u0010\u0018J&\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00140\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0096@¢\u0006\u0004\b\u001d\u0010\u0018J*\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e0\u00132\u0006\u0010\u001f\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b \u0010!J\"\u0010\"\u001a\u00020\u000b2\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020#0\r\"\u00020#H\u0096@¢\u0006\u0002\u0010$J\u001c\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u00140\u0013H\u0096@¢\u0006\u0004\b&\u0010'J$\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u00140\u00132\u0006\u0010)\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b*\u0010\u0018J\u0016\u0010+\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u0018J&\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u00132\u0006\u0010.\u001a\u00020/2\u0006\u0010)\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b0\u00101J\u0016\u00102\u001a\u00020#2\u0006\u00103\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u00104J.\u00105\u001a\b\u0012\u0004\u0012\u00020-0\u00132\u0006\u0010.\u001a\u00020/2\u0006\u0010)\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b7\u00108J\u001e\u00109\u001a\b\u0012\u0004\u0012\u00020-0\u00132\u0006\u0010:\u001a\u00020;H\u0082@¢\u0006\u0004\b<\u0010=J\"\u0010>\u001a\u00020\u000b2\u0012\u0010?\u001a\n\u0012\u0006\b\u0001\u0012\u00020@0\r\"\u00020@H\u0096@¢\u0006\u0002\u0010AJ\u001c\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020@0\u00140\u0013H\u0096@¢\u0006\u0004\bC\u0010'J*\u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020@0\u00140\u00132\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00160\u0014H\u0096@¢\u0006\u0004\bF\u0010GJ\u0016\u0010H\u001a\u00020\u000b2\u0006\u0010I\u001a\u00020@H\u0096@¢\u0006\u0002\u0010JJ*\u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0\u00140\u00132\f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00160\u0014H\u0096@¢\u0006\u0004\bN\u0010GJ\u0012\u0010O\u001a\u0004\u0018\u00010P2\u0006\u0010Q\u001a\u00020\u0016H\u0002J\u0012\u0010R\u001a\u0004\u0018\u00010S2\u0006\u0010Q\u001a\u00020\u0016H\u0002J\u001e\u0010T\u001a\b\u0012\u0004\u0012\u00020-0\u00132\u0006\u0010:\u001a\u00020LH\u0096@¢\u0006\u0004\bU\u0010VJ*\u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00140\u00132\f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00160\u0014H\u0082@¢\u0006\u0004\bX\u0010GJ\u001c\u0010>\u001a\u00020\u000b2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00160\u0014H\u0082@¢\u0006\u0002\u0010GR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Z"}, d2 = {"Lcom/piaggio/bike/data/manager/CornerByCornerManagerImpl;", "Lcom/piaggio/bike/data/manager/CornerByCornerManager;", "circuitsRepository", "Lcom/piaggio/bike/data/repository/CircuitsRepository;", "circuitSettingsRepository", "Lcom/piaggio/bike/data/repository/CircuitSettingsRepository;", "circuitLapTimesRepository", "Lcom/piaggio/bike/data/repository/CircuitLapTimesRepository;", "<init>", "(Lcom/piaggio/bike/data/repository/CircuitsRepository;Lcom/piaggio/bike/data/repository/CircuitSettingsRepository;Lcom/piaggio/bike/data/repository/CircuitLapTimesRepository;)V", "saveCircuits", "", "data", "", "Lkotlin/Pair;", "Lcom/piaggio/bike/data/model/Circuit;", "Lcom/piaggio/bike/data/model/CircuitDetail;", "([Lkotlin/Pair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocalCircuitsByCountry", "Lkotlin/Result;", "", UserDataStore.COUNTRY, "", "getLocalCircuitsByCountry-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCircuitById", "id", "getCircuitById-gIAlu-s", "fetchCircuitsByCountry", "fetchCircuitsByCountry-gIAlu-s", "fetchCircuitDetail", "circuit", "fetchCircuitDetail-gIAlu-s", "(Lcom/piaggio/bike/data/model/Circuit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveCornerByCornerSettings", "Lcom/piaggio/bike/data/model/CornerByCornerSetting;", "([Lcom/piaggio/bike/data/model/CornerByCornerSetting;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllCornerByCornerSettings", "getAllCornerByCornerSettings-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCornerByCornerSettings", "circuitId", "getCornerByCornerSettings-gIAlu-s", "deleteCornerByCornerSetting", "pushDefaultSetting", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "pushDefaultSetting-0E7RQCE", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateDefaultCircuitSetting", "circuitDetail", "(Lcom/piaggio/bike/data/model/CircuitDetail;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pushSetting", "settingId", "pushSetting-BWLJW6A", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "storeSettingFile", ShareInternalUtility.STAGING_PARAM, "Ljava/io/File;", "storeSettingFile-gIAlu-s", "(Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveLapTimes", "lapTimes", "Lcom/piaggio/bike/data/model/LapTime;", "([Lcom/piaggio/bike/data/model/LapTime;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllLapTimes", "getAllLapTimes-IoAF18A", "getLapTimes", "circuitName", "getLapTimes-gIAlu-s", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteLapTime", "lapTime", "(Lcom/piaggio/bike/data/model/LapTime;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchCircuitTelemetryFiles", "Lcom/piaggio/bike/data/model/TelemetryFile;", "circuitNames", "fetchCircuitTelemetryFiles-gIAlu-s", "parseFileName", "Lcom/piaggio/bike/data/manager/ParsedFileName;", "fileName", "parseRoadFileName", "Lcom/piaggio/bike/data/manager/ParsedRoadFile;", "deleteCircuitTelemetryFile", "deleteCircuitTelemetryFile-gIAlu-s", "(Lcom/piaggio/bike/data/model/TelemetryFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTelemetryFilesFromDashWrapper", "getTelemetryFilesFromDashWrapper-gIAlu-s", "filenames", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CornerByCornerManagerImpl implements CornerByCornerManager {
    private final CircuitLapTimesRepository circuitLapTimesRepository;
    private final CircuitSettingsRepository circuitSettingsRepository;
    private final CircuitsRepository circuitsRepository;

    @Inject
    public CornerByCornerManagerImpl(CircuitsRepository circuitsRepository, CircuitSettingsRepository circuitSettingsRepository, CircuitLapTimesRepository circuitLapTimesRepository) {
        Intrinsics.checkNotNullParameter(circuitsRepository, "circuitsRepository");
        Intrinsics.checkNotNullParameter(circuitSettingsRepository, "circuitSettingsRepository");
        Intrinsics.checkNotNullParameter(circuitLapTimesRepository, "circuitLapTimesRepository");
        this.circuitsRepository = circuitsRepository;
        this.circuitSettingsRepository = circuitSettingsRepository;
        this.circuitLapTimesRepository = circuitLapTimesRepository;
    }

    @Override // com.piaggio.bike.data.manager.CornerByCornerManager
    public Object saveCircuits(Pair<Circuit, CircuitDetail>[] pairArr, Continuation<? super Unit> continuation) {
        Object objSaveCircuits = this.circuitsRepository.saveCircuits((Pair[]) Arrays.copyOf(pairArr, pairArr.length), continuation);
        return objSaveCircuits == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSaveCircuits : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006f, code lost:
    
        if (r7 == r1) goto L29;
     */
    @Override // com.piaggio.bike.data.manager.CornerByCornerManager
    /* JADX INFO: renamed from: getLocalCircuitsByCountry-gIAlu-s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo975getLocalCircuitsByCountrygIAlus(String str, Continuation<? super Result<? extends List<Pair<Circuit, CircuitDetail>>>> continuation) {
        CornerByCornerManagerImpl$getLocalCircuitsByCountry$1 cornerByCornerManagerImpl$getLocalCircuitsByCountry$1;
        List list;
        if (continuation instanceof CornerByCornerManagerImpl$getLocalCircuitsByCountry$1) {
            cornerByCornerManagerImpl$getLocalCircuitsByCountry$1 = (CornerByCornerManagerImpl$getLocalCircuitsByCountry$1) continuation;
            if ((cornerByCornerManagerImpl$getLocalCircuitsByCountry$1.label & Integer.MIN_VALUE) != 0) {
                cornerByCornerManagerImpl$getLocalCircuitsByCountry$1.label -= Integer.MIN_VALUE;
            } else {
                cornerByCornerManagerImpl$getLocalCircuitsByCountry$1 = new CornerByCornerManagerImpl$getLocalCircuitsByCountry$1(this, continuation);
            }
        } else {
            cornerByCornerManagerImpl$getLocalCircuitsByCountry$1 = new CornerByCornerManagerImpl$getLocalCircuitsByCountry$1(this, continuation);
        }
        Object localCircuitsByCountry = cornerByCornerManagerImpl$getLocalCircuitsByCountry$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = cornerByCornerManagerImpl$getLocalCircuitsByCountry$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(localCircuitsByCountry);
                if (str.length() == 0) {
                    CircuitsRepository circuitsRepository = this.circuitsRepository;
                    cornerByCornerManagerImpl$getLocalCircuitsByCountry$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    cornerByCornerManagerImpl$getLocalCircuitsByCountry$1.label = 1;
                    localCircuitsByCountry = circuitsRepository.getAllLocalCircuits(cornerByCornerManagerImpl$getLocalCircuitsByCountry$1);
                    if (localCircuitsByCountry == coroutine_suspended) {
                    }
                    list = (List) localCircuitsByCountry;
                } else {
                    CircuitsRepository circuitsRepository2 = this.circuitsRepository;
                    cornerByCornerManagerImpl$getLocalCircuitsByCountry$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    cornerByCornerManagerImpl$getLocalCircuitsByCountry$1.label = 2;
                    localCircuitsByCountry = circuitsRepository2.getLocalCircuitsByCountry(str, cornerByCornerManagerImpl$getLocalCircuitsByCountry$1);
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(localCircuitsByCountry);
                list = (List) localCircuitsByCountry;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(localCircuitsByCountry);
                list = (List) localCircuitsByCountry;
            }
            Result.Companion companion = Result.INSTANCE;
            return Result.m1373constructorimpl(list);
        } catch (Exception e) {
            Exception exc = e;
            Timber.INSTANCE.e(exc);
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m1373constructorimpl(ResultKt.createFailure(exc));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.piaggio.bike.data.manager.CornerByCornerManager
    /* JADX INFO: renamed from: getCircuitById-gIAlu-s */
    public Object mo972getCircuitByIdgIAlus(String str, Continuation<? super Result<Pair<Circuit, CircuitDetail>>> continuation) {
        CornerByCornerManagerImpl$getCircuitById$1 cornerByCornerManagerImpl$getCircuitById$1;
        if (continuation instanceof CornerByCornerManagerImpl$getCircuitById$1) {
            cornerByCornerManagerImpl$getCircuitById$1 = (CornerByCornerManagerImpl$getCircuitById$1) continuation;
            if ((cornerByCornerManagerImpl$getCircuitById$1.label & Integer.MIN_VALUE) != 0) {
                cornerByCornerManagerImpl$getCircuitById$1.label -= Integer.MIN_VALUE;
            } else {
                cornerByCornerManagerImpl$getCircuitById$1 = new CornerByCornerManagerImpl$getCircuitById$1(this, continuation);
            }
        } else {
            cornerByCornerManagerImpl$getCircuitById$1 = new CornerByCornerManagerImpl$getCircuitById$1(this, continuation);
        }
        Object localCircuitById = cornerByCornerManagerImpl$getCircuitById$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = cornerByCornerManagerImpl$getCircuitById$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(localCircuitById);
                CircuitsRepository circuitsRepository = this.circuitsRepository;
                cornerByCornerManagerImpl$getCircuitById$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                cornerByCornerManagerImpl$getCircuitById$1.label = 1;
                localCircuitById = circuitsRepository.getLocalCircuitById(str, cornerByCornerManagerImpl$getCircuitById$1);
                if (localCircuitById == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(localCircuitById);
            }
            Pair pair = (Pair) localCircuitById;
            if (pair != null) {
                Result.Companion companion = Result.INSTANCE;
                return Result.m1373constructorimpl(pair);
            }
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m1373constructorimpl(ResultKt.createFailure(new Exception("Circuit not found")));
        } catch (Exception e) {
            Exception exc = e;
            Timber.INSTANCE.e(exc);
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m1373constructorimpl(ResultKt.createFailure(exc));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.piaggio.bike.data.manager.CornerByCornerManager
    /* JADX INFO: renamed from: fetchCircuitsByCountry-gIAlu-s */
    public Object mo969fetchCircuitsByCountrygIAlus(String str, Continuation<? super Result<? extends List<Circuit>>> continuation) {
        CornerByCornerManagerImpl$fetchCircuitsByCountry$1 cornerByCornerManagerImpl$fetchCircuitsByCountry$1;
        if (continuation instanceof CornerByCornerManagerImpl$fetchCircuitsByCountry$1) {
            cornerByCornerManagerImpl$fetchCircuitsByCountry$1 = (CornerByCornerManagerImpl$fetchCircuitsByCountry$1) continuation;
            if ((cornerByCornerManagerImpl$fetchCircuitsByCountry$1.label & Integer.MIN_VALUE) != 0) {
                cornerByCornerManagerImpl$fetchCircuitsByCountry$1.label -= Integer.MIN_VALUE;
            } else {
                cornerByCornerManagerImpl$fetchCircuitsByCountry$1 = new CornerByCornerManagerImpl$fetchCircuitsByCountry$1(this, continuation);
            }
        } else {
            cornerByCornerManagerImpl$fetchCircuitsByCountry$1 = new CornerByCornerManagerImpl$fetchCircuitsByCountry$1(this, continuation);
        }
        Object objFetchCircuitsByCountry = cornerByCornerManagerImpl$fetchCircuitsByCountry$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = cornerByCornerManagerImpl$fetchCircuitsByCountry$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objFetchCircuitsByCountry);
                CircuitsRepository circuitsRepository = this.circuitsRepository;
                cornerByCornerManagerImpl$fetchCircuitsByCountry$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                cornerByCornerManagerImpl$fetchCircuitsByCountry$1.label = 1;
                objFetchCircuitsByCountry = circuitsRepository.fetchCircuitsByCountry(str, cornerByCornerManagerImpl$fetchCircuitsByCountry$1);
                if (objFetchCircuitsByCountry == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objFetchCircuitsByCountry);
            }
            Result.Companion companion = Result.INSTANCE;
            return Result.m1373constructorimpl((List) objFetchCircuitsByCountry);
        } catch (Exception e) {
            Exception exc = e;
            Timber.INSTANCE.e(exc);
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m1373constructorimpl(ResultKt.createFailure(exc));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.piaggio.bike.data.manager.CornerByCornerManager
    /* JADX INFO: renamed from: fetchCircuitDetail-gIAlu-s */
    public Object mo967fetchCircuitDetailgIAlus(Circuit circuit, Continuation<? super Result<Pair<Circuit, CircuitDetail>>> continuation) {
        CornerByCornerManagerImpl$fetchCircuitDetail$1 cornerByCornerManagerImpl$fetchCircuitDetail$1;
        if (continuation instanceof CornerByCornerManagerImpl$fetchCircuitDetail$1) {
            cornerByCornerManagerImpl$fetchCircuitDetail$1 = (CornerByCornerManagerImpl$fetchCircuitDetail$1) continuation;
            if ((cornerByCornerManagerImpl$fetchCircuitDetail$1.label & Integer.MIN_VALUE) != 0) {
                cornerByCornerManagerImpl$fetchCircuitDetail$1.label -= Integer.MIN_VALUE;
            } else {
                cornerByCornerManagerImpl$fetchCircuitDetail$1 = new CornerByCornerManagerImpl$fetchCircuitDetail$1(this, continuation);
            }
        } else {
            cornerByCornerManagerImpl$fetchCircuitDetail$1 = new CornerByCornerManagerImpl$fetchCircuitDetail$1(this, continuation);
        }
        Object objFetchCircuitDetail = cornerByCornerManagerImpl$fetchCircuitDetail$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = cornerByCornerManagerImpl$fetchCircuitDetail$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objFetchCircuitDetail);
                CircuitsRepository circuitsRepository = this.circuitsRepository;
                cornerByCornerManagerImpl$fetchCircuitDetail$1.L$0 = SpillingKt.nullOutSpilledVariable(circuit);
                cornerByCornerManagerImpl$fetchCircuitDetail$1.label = 1;
                objFetchCircuitDetail = circuitsRepository.fetchCircuitDetail(circuit, cornerByCornerManagerImpl$fetchCircuitDetail$1);
                if (objFetchCircuitDetail == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objFetchCircuitDetail);
            }
            Result.Companion companion = Result.INSTANCE;
            return Result.m1373constructorimpl((Pair) objFetchCircuitDetail);
        } catch (Exception e) {
            Exception exc = e;
            Timber.INSTANCE.e(exc);
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m1373constructorimpl(ResultKt.createFailure(exc));
        }
    }

    @Override // com.piaggio.bike.data.manager.CornerByCornerManager
    public Object saveCornerByCornerSettings(CornerByCornerSetting[] cornerByCornerSettingArr, Continuation<? super Unit> continuation) {
        Object objSaveCornerByCornerSettings = this.circuitSettingsRepository.saveCornerByCornerSettings((CornerByCornerSetting[]) Arrays.copyOf(cornerByCornerSettingArr, cornerByCornerSettingArr.length), continuation);
        return objSaveCornerByCornerSettings == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSaveCornerByCornerSettings : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.piaggio.bike.data.manager.CornerByCornerManager
    /* JADX INFO: renamed from: getAllCornerByCornerSettings-IoAF18A */
    public Object mo970getAllCornerByCornerSettingsIoAF18A(Continuation<? super Result<? extends List<CornerByCornerSetting>>> continuation) {
        CornerByCornerManagerImpl$getAllCornerByCornerSettings$1 cornerByCornerManagerImpl$getAllCornerByCornerSettings$1;
        String id;
        if (continuation instanceof CornerByCornerManagerImpl$getAllCornerByCornerSettings$1) {
            cornerByCornerManagerImpl$getAllCornerByCornerSettings$1 = (CornerByCornerManagerImpl$getAllCornerByCornerSettings$1) continuation;
            if ((cornerByCornerManagerImpl$getAllCornerByCornerSettings$1.label & Integer.MIN_VALUE) != 0) {
                cornerByCornerManagerImpl$getAllCornerByCornerSettings$1.label -= Integer.MIN_VALUE;
            } else {
                cornerByCornerManagerImpl$getAllCornerByCornerSettings$1 = new CornerByCornerManagerImpl$getAllCornerByCornerSettings$1(this, continuation);
            }
        } else {
            cornerByCornerManagerImpl$getAllCornerByCornerSettings$1 = new CornerByCornerManagerImpl$getAllCornerByCornerSettings$1(this, continuation);
        }
        Object allCornerByCornerSettings = cornerByCornerManagerImpl$getAllCornerByCornerSettings$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = cornerByCornerManagerImpl$getAllCornerByCornerSettings$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(allCornerByCornerSettings);
                User currentUser = DataManager.INSTANCE.getCurrentUser();
                if (currentUser == null || (id = currentUser.getId()) == null) {
                    id = "";
                }
                CircuitSettingsRepository circuitSettingsRepository = this.circuitSettingsRepository;
                cornerByCornerManagerImpl$getAllCornerByCornerSettings$1.L$0 = SpillingKt.nullOutSpilledVariable(id);
                cornerByCornerManagerImpl$getAllCornerByCornerSettings$1.label = 1;
                allCornerByCornerSettings = circuitSettingsRepository.getAllCornerByCornerSettings(id, cornerByCornerManagerImpl$getAllCornerByCornerSettings$1);
                if (allCornerByCornerSettings == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(allCornerByCornerSettings);
            }
            Result.Companion companion = Result.INSTANCE;
            return Result.m1373constructorimpl((List) allCornerByCornerSettings);
        } catch (Exception e) {
            Exception exc = e;
            Timber.INSTANCE.e(exc);
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m1373constructorimpl(ResultKt.createFailure(exc));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.piaggio.bike.data.manager.CornerByCornerManager
    /* JADX INFO: renamed from: getCornerByCornerSettings-gIAlu-s */
    public Object mo973getCornerByCornerSettingsgIAlus(String str, Continuation<? super Result<? extends List<CornerByCornerSetting>>> continuation) {
        CornerByCornerManagerImpl$getCornerByCornerSettings$1 cornerByCornerManagerImpl$getCornerByCornerSettings$1;
        String id;
        if (continuation instanceof CornerByCornerManagerImpl$getCornerByCornerSettings$1) {
            cornerByCornerManagerImpl$getCornerByCornerSettings$1 = (CornerByCornerManagerImpl$getCornerByCornerSettings$1) continuation;
            if ((cornerByCornerManagerImpl$getCornerByCornerSettings$1.label & Integer.MIN_VALUE) != 0) {
                cornerByCornerManagerImpl$getCornerByCornerSettings$1.label -= Integer.MIN_VALUE;
            } else {
                cornerByCornerManagerImpl$getCornerByCornerSettings$1 = new CornerByCornerManagerImpl$getCornerByCornerSettings$1(this, continuation);
            }
        } else {
            cornerByCornerManagerImpl$getCornerByCornerSettings$1 = new CornerByCornerManagerImpl$getCornerByCornerSettings$1(this, continuation);
        }
        Object cornerByCornerSettings = cornerByCornerManagerImpl$getCornerByCornerSettings$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = cornerByCornerManagerImpl$getCornerByCornerSettings$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(cornerByCornerSettings);
                User currentUser = DataManager.INSTANCE.getCurrentUser();
                if (currentUser == null || (id = currentUser.getId()) == null) {
                    id = "";
                }
                CircuitSettingsRepository circuitSettingsRepository = this.circuitSettingsRepository;
                cornerByCornerManagerImpl$getCornerByCornerSettings$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                cornerByCornerManagerImpl$getCornerByCornerSettings$1.L$1 = SpillingKt.nullOutSpilledVariable(id);
                cornerByCornerManagerImpl$getCornerByCornerSettings$1.label = 1;
                cornerByCornerSettings = circuitSettingsRepository.getCornerByCornerSettings(str, id, cornerByCornerManagerImpl$getCornerByCornerSettings$1);
                if (cornerByCornerSettings == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(cornerByCornerSettings);
            }
            Result.Companion companion = Result.INSTANCE;
            return Result.m1373constructorimpl((List) cornerByCornerSettings);
        } catch (Exception e) {
            Exception exc = e;
            Timber.INSTANCE.e(exc);
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m1373constructorimpl(ResultKt.createFailure(exc));
        }
    }

    @Override // com.piaggio.bike.data.manager.CornerByCornerManager
    public Object deleteCornerByCornerSetting(String str, Continuation<? super Unit> continuation) {
        Object objDeleteCornerByCornerSetting = this.circuitSettingsRepository.deleteCornerByCornerSetting(str, continuation);
        return objDeleteCornerByCornerSetting == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteCornerByCornerSetting : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0118  */
    /* JADX WARN: Code duplicated, block: B:36:0x0123  */
    /* JADX WARN: Code duplicated, block: B:39:0x016d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x016e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0174  */
    /* JADX WARN: Code duplicated, block: B:44:0x0188  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x0123, please report this as an issue */
    @Override // com.piaggio.bike.data.manager.CornerByCornerManager
    /* JADX INFO: renamed from: pushDefaultSetting-0E7RQCE */
    public Object mo976pushDefaultSetting0E7RQCE(Context context, String str, Continuation<? super Result<Boolean>> continuation) {
        CornerByCornerManagerImpl$pushDefaultSetting$1 cornerByCornerManagerImpl$pushDefaultSetting$1;
        Object objMo972getCircuitByIdgIAlus;
        Circuit circuit;
        Context context2;
        String str2;
        CircuitDetail circuitDetail;
        CornerByCornerSetting cornerByCornerSetting;
        Object objGenerateBinaryFile;
        String str3;
        CornerByCornerSetting cornerByCornerSetting2;
        Object value;
        Throwable thM1376exceptionOrNullimpl;
        Object objM982storeSettingFilegIAlus;
        if (continuation instanceof CornerByCornerManagerImpl$pushDefaultSetting$1) {
            cornerByCornerManagerImpl$pushDefaultSetting$1 = (CornerByCornerManagerImpl$pushDefaultSetting$1) continuation;
            if ((cornerByCornerManagerImpl$pushDefaultSetting$1.label & Integer.MIN_VALUE) != 0) {
                cornerByCornerManagerImpl$pushDefaultSetting$1.label -= Integer.MIN_VALUE;
            } else {
                cornerByCornerManagerImpl$pushDefaultSetting$1 = new CornerByCornerManagerImpl$pushDefaultSetting$1(this, continuation);
            }
        } else {
            cornerByCornerManagerImpl$pushDefaultSetting$1 = new CornerByCornerManagerImpl$pushDefaultSetting$1(this, continuation);
        }
        Object obj = cornerByCornerManagerImpl$pushDefaultSetting$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = cornerByCornerManagerImpl$pushDefaultSetting$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            cornerByCornerManagerImpl$pushDefaultSetting$1.L$0 = context;
            cornerByCornerManagerImpl$pushDefaultSetting$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
            cornerByCornerManagerImpl$pushDefaultSetting$1.label = 1;
            objMo972getCircuitByIdgIAlus = mo972getCircuitByIdgIAlus(str, cornerByCornerManagerImpl$pushDefaultSetting$1);
            if (objMo972getCircuitByIdgIAlus != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            str = (String) cornerByCornerManagerImpl$pushDefaultSetting$1.L$1;
            context = (Context) cornerByCornerManagerImpl$pushDefaultSetting$1.L$0;
            ResultKt.throwOnFailure(obj);
            objMo972getCircuitByIdgIAlus = ((Result) obj).getValue();
        } else {
            if (i == 2) {
                CircuitDetail circuitDetail2 = (CircuitDetail) cornerByCornerManagerImpl$pushDefaultSetting$1.L$3;
                Circuit circuit2 = (Circuit) cornerByCornerManagerImpl$pushDefaultSetting$1.L$2;
                String str4 = (String) cornerByCornerManagerImpl$pushDefaultSetting$1.L$1;
                context2 = (Context) cornerByCornerManagerImpl$pushDefaultSetting$1.L$0;
                ResultKt.throwOnFailure(obj);
                circuitDetail = circuitDetail2;
                str2 = str4;
                circuit = circuit2;
                cornerByCornerSetting = (CornerByCornerSetting) obj;
                Intrinsics.checkNotNull(circuitDetail);
                cornerByCornerManagerImpl$pushDefaultSetting$1.L$0 = SpillingKt.nullOutSpilledVariable(context2);
                cornerByCornerManagerImpl$pushDefaultSetting$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                cornerByCornerManagerImpl$pushDefaultSetting$1.L$2 = SpillingKt.nullOutSpilledVariable(circuit);
                cornerByCornerManagerImpl$pushDefaultSetting$1.L$3 = SpillingKt.nullOutSpilledVariable(circuitDetail);
                cornerByCornerManagerImpl$pushDefaultSetting$1.L$4 = SpillingKt.nullOutSpilledVariable(cornerByCornerSetting);
                cornerByCornerManagerImpl$pushDefaultSetting$1.label = 3;
                objGenerateBinaryFile = CXCExtKt.generateBinaryFile(cornerByCornerSetting, context2, circuit, circuitDetail, cornerByCornerManagerImpl$pushDefaultSetting$1);
                if (objGenerateBinaryFile != coroutine_suspended) {
                    str3 = str2;
                    cornerByCornerSetting2 = cornerByCornerSetting;
                    value = objGenerateBinaryFile;
                }
                return coroutine_suspended;
            }
            if (i != 3) {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i2 = cornerByCornerManagerImpl$pushDefaultSetting$1.I$0;
                ResultKt.throwOnFailure(obj);
                return ((Result) obj).getValue();
            }
            cornerByCornerSetting2 = (CornerByCornerSetting) cornerByCornerManagerImpl$pushDefaultSetting$1.L$4;
            circuitDetail = (CircuitDetail) cornerByCornerManagerImpl$pushDefaultSetting$1.L$3;
            circuit = (Circuit) cornerByCornerManagerImpl$pushDefaultSetting$1.L$2;
            str3 = (String) cornerByCornerManagerImpl$pushDefaultSetting$1.L$1;
            context2 = (Context) cornerByCornerManagerImpl$pushDefaultSetting$1.L$0;
            ResultKt.throwOnFailure(obj);
            value = ((Result) obj).getValue();
        }
        if (Result.m1380isSuccessimpl(value)) {
            File file = (File) value;
            Timber.INSTANCE.d("[CXC] Generate PCRT Success: " + file.getAbsolutePath(), new Object[0]);
            cornerByCornerManagerImpl$pushDefaultSetting$1.L$0 = SpillingKt.nullOutSpilledVariable(context2);
            cornerByCornerManagerImpl$pushDefaultSetting$1.L$1 = SpillingKt.nullOutSpilledVariable(str3);
            cornerByCornerManagerImpl$pushDefaultSetting$1.L$2 = SpillingKt.nullOutSpilledVariable(circuit);
            cornerByCornerManagerImpl$pushDefaultSetting$1.L$3 = SpillingKt.nullOutSpilledVariable(circuitDetail);
            cornerByCornerManagerImpl$pushDefaultSetting$1.L$4 = SpillingKt.nullOutSpilledVariable(cornerByCornerSetting2);
            cornerByCornerManagerImpl$pushDefaultSetting$1.L$5 = SpillingKt.nullOutSpilledVariable(file);
            cornerByCornerManagerImpl$pushDefaultSetting$1.I$0 = 0;
            cornerByCornerManagerImpl$pushDefaultSetting$1.label = 4;
            objM982storeSettingFilegIAlus = m982storeSettingFilegIAlus(file, cornerByCornerManagerImpl$pushDefaultSetting$1);
            if (objM982storeSettingFilegIAlus != coroutine_suspended) {
                return coroutine_suspended;
            }
            return objM982storeSettingFilegIAlus;
        }
        thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(value);
        if (thM1376exceptionOrNullimpl != null) {
            Timber.INSTANCE.e(thM1376exceptionOrNullimpl, "[CXC] Generate PCRT fail!", new Object[0]);
            Result.Companion companion = Result.INSTANCE;
            return Result.m1373constructorimpl(Boxing.boxBoolean(false));
        }
        Result.Companion companion2 = Result.INSTANCE;
        return Result.m1373constructorimpl(ResultKt.createFailure(new Exception("Failed to send corner by corner settings")));
        Throwable thM1376exceptionOrNullimpl2 = Result.m1376exceptionOrNullimpl(objMo972getCircuitByIdgIAlus);
        if (thM1376exceptionOrNullimpl2 == null) {
            Pair pair = (Pair) objMo972getCircuitByIdgIAlus;
            circuit = (Circuit) pair.component1();
            CircuitDetail circuitDetail3 = (CircuitDetail) pair.component2();
            Intrinsics.checkNotNull(circuitDetail3);
            cornerByCornerManagerImpl$pushDefaultSetting$1.L$0 = context;
            cornerByCornerManagerImpl$pushDefaultSetting$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
            cornerByCornerManagerImpl$pushDefaultSetting$1.L$2 = circuit;
            cornerByCornerManagerImpl$pushDefaultSetting$1.L$3 = circuitDetail3;
            cornerByCornerManagerImpl$pushDefaultSetting$1.label = 2;
            Object objGenerateDefaultCircuitSetting = generateDefaultCircuitSetting(circuitDetail3, cornerByCornerManagerImpl$pushDefaultSetting$1);
            if (objGenerateDefaultCircuitSetting != coroutine_suspended) {
                context2 = context;
                str2 = str;
                circuitDetail = circuitDetail3;
                obj = objGenerateDefaultCircuitSetting;
                cornerByCornerSetting = (CornerByCornerSetting) obj;
                Intrinsics.checkNotNull(circuitDetail);
                cornerByCornerManagerImpl$pushDefaultSetting$1.L$0 = SpillingKt.nullOutSpilledVariable(context2);
                cornerByCornerManagerImpl$pushDefaultSetting$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                cornerByCornerManagerImpl$pushDefaultSetting$1.L$2 = SpillingKt.nullOutSpilledVariable(circuit);
                cornerByCornerManagerImpl$pushDefaultSetting$1.L$3 = SpillingKt.nullOutSpilledVariable(circuitDetail);
                cornerByCornerManagerImpl$pushDefaultSetting$1.L$4 = SpillingKt.nullOutSpilledVariable(cornerByCornerSetting);
                cornerByCornerManagerImpl$pushDefaultSetting$1.label = 3;
                objGenerateBinaryFile = CXCExtKt.generateBinaryFile(cornerByCornerSetting, context2, circuit, circuitDetail, cornerByCornerManagerImpl$pushDefaultSetting$1);
                if (objGenerateBinaryFile != coroutine_suspended) {
                    str3 = str2;
                    cornerByCornerSetting2 = cornerByCornerSetting;
                    value = objGenerateBinaryFile;
                    if (Result.m1380isSuccessimpl(value)) {
                        File file2 = (File) value;
                        Timber.INSTANCE.d("[CXC] Generate PCRT Success: " + file2.getAbsolutePath(), new Object[0]);
                        cornerByCornerManagerImpl$pushDefaultSetting$1.L$0 = SpillingKt.nullOutSpilledVariable(context2);
                        cornerByCornerManagerImpl$pushDefaultSetting$1.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                        cornerByCornerManagerImpl$pushDefaultSetting$1.L$2 = SpillingKt.nullOutSpilledVariable(circuit);
                        cornerByCornerManagerImpl$pushDefaultSetting$1.L$3 = SpillingKt.nullOutSpilledVariable(circuitDetail);
                        cornerByCornerManagerImpl$pushDefaultSetting$1.L$4 = SpillingKt.nullOutSpilledVariable(cornerByCornerSetting2);
                        cornerByCornerManagerImpl$pushDefaultSetting$1.L$5 = SpillingKt.nullOutSpilledVariable(file2);
                        cornerByCornerManagerImpl$pushDefaultSetting$1.I$0 = 0;
                        cornerByCornerManagerImpl$pushDefaultSetting$1.label = 4;
                        objM982storeSettingFilegIAlus = m982storeSettingFilegIAlus(file2, cornerByCornerManagerImpl$pushDefaultSetting$1);
                        if (objM982storeSettingFilegIAlus != coroutine_suspended) {
                            return objM982storeSettingFilegIAlus;
                        }
                    } else {
                        thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(value);
                        if (thM1376exceptionOrNullimpl != null) {
                            Timber.INSTANCE.e(thM1376exceptionOrNullimpl, "[CXC] Generate PCRT fail!", new Object[0]);
                            Result.Companion companion3 = Result.INSTANCE;
                            return Result.m1373constructorimpl(Boxing.boxBoolean(false));
                        }
                        Result.Companion companion4 = Result.INSTANCE;
                        return Result.m1373constructorimpl(ResultKt.createFailure(new Exception("Failed to send corner by corner settings")));
                    }
                }
            }
            return coroutine_suspended;
        }
        Timber.INSTANCE.e(thM1376exceptionOrNullimpl2);
        Result.Companion companion5 = Result.INSTANCE;
        return Result.m1373constructorimpl(ResultKt.createFailure(new Exception("Failed to get corner by corner circuit data from database")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object generateDefaultCircuitSetting(CircuitDetail circuitDetail, Continuation<? super CornerByCornerSetting> continuation) {
        String version;
        String id;
        String model;
        String vin;
        String id2;
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        String str = (currentUser == null || (id2 = currentUser.getId()) == null) ? "" : id2;
        Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
        String str2 = (associatedVehicle == null || (vin = associatedVehicle.getVin()) == null) ? "" : vin;
        Vehicle associatedVehicle2 = DataManager.INSTANCE.getAssociatedVehicle();
        String str3 = (associatedVehicle2 == null || (model = associatedVehicle2.getModel()) == null) ? "" : model;
        ArrayList arrayList = new ArrayList();
        if (circuitDetail != null) {
            List<CircuitWaypoint> waypoints = circuitDetail.getWaypoints();
            ArrayList<CircuitWaypoint> arrayList2 = new ArrayList();
            for (Object obj : waypoints) {
                CircuitWaypoint circuitWaypoint = (CircuitWaypoint) obj;
                if (circuitWaypoint.getType() != null) {
                    Integer type = circuitWaypoint.getType();
                    int value = CornerByCornerSettingMarkerType.FL.getValue();
                    if (type == null || type.intValue() != value) {
                        Integer type2 = circuitWaypoint.getType();
                        int value2 = CornerByCornerSettingMarkerType.I1.getValue();
                        if (type2 == null || type2.intValue() != value2) {
                            Integer type3 = circuitWaypoint.getType();
                            int value3 = CornerByCornerSettingMarkerType.I2.getValue();
                            if (type3 == null || type3.intValue() != value3) {
                                Integer type4 = circuitWaypoint.getType();
                                int value4 = CornerByCornerSettingMarkerType.I3.getValue();
                                if (type4 == null || type4.intValue() != value4) {
                                    arrayList2.add(obj);
                                }
                            }
                        }
                    }
                }
            }
            int i = 0;
            for (CircuitWaypoint circuitWaypoint2 : arrayList2) {
                double lat = circuitWaypoint2.getLat();
                double d = circuitWaypoint2.getLong();
                String name = circuitWaypoint2.getName();
                if (name == null) {
                    i++;
                    name = String.valueOf(i);
                }
                String str4 = name;
                Integer type5 = circuitWaypoint2.getType();
                Intrinsics.checkNotNull(type5);
                int iIntValue = type5.intValue();
                Double heading = circuitWaypoint2.getHeading();
                arrayList.add(new CornerByCornerSettingPoint(lat, d, str4, iIntValue, heading != null ? heading.doubleValue() : 0.0d, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2097120, null));
            }
        }
        String str5 = (circuitDetail == null || (id = circuitDetail.getId()) == null) ? "" : id;
        if (circuitDetail == null || (version = circuitDetail.getVersion()) == null) {
            version = "1.0.0";
        }
        return new CornerByCornerSetting(null, str5, str, "unn", str2, arrayList, str3, version, 0L, 0L, false, 1793, null);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0120  */
    /* JADX WARN: Code duplicated, block: B:35:0x012c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0144  */
    /* JADX WARN: Code duplicated, block: B:43:0x0156  */
    /* JADX WARN: Code duplicated, block: B:46:0x0186  */
    /* JADX WARN: Code duplicated, block: B:49:0x0194  */
    /* JADX WARN: Code duplicated, block: B:52:0x01e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:55:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:57:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:59:0x0213  */
    /* JADX WARN: Code duplicated, block: B:63:0x013e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x0194, please report this as an issue */
    @Override // com.piaggio.bike.data.manager.CornerByCornerManager
    /* JADX INFO: renamed from: pushSetting-BWLJW6A */
    public Object mo977pushSettingBWLJW6A(Context context, String str, String str2, Continuation<? super Result<Boolean>> continuation) {
        CornerByCornerManagerImpl$pushSetting$1 cornerByCornerManagerImpl$pushSetting$1;
        Context context2;
        String str3;
        Object objMo972getCircuitByIdgIAlus;
        Circuit circuit;
        String str4;
        Context context3;
        Object value;
        String str5;
        CircuitDetail circuitDetail;
        Throwable thM1376exceptionOrNullimpl;
        Iterator it2;
        Object next;
        CornerByCornerSetting cornerByCornerSetting;
        Object objGenerateBinaryFile;
        Context context4;
        CornerByCornerSetting cornerByCornerSetting2;
        Object value2;
        Circuit circuit2;
        Throwable thM1376exceptionOrNullimpl2;
        Object objM982storeSettingFilegIAlus;
        String str6 = str;
        if (continuation instanceof CornerByCornerManagerImpl$pushSetting$1) {
            cornerByCornerManagerImpl$pushSetting$1 = (CornerByCornerManagerImpl$pushSetting$1) continuation;
            if ((cornerByCornerManagerImpl$pushSetting$1.label & Integer.MIN_VALUE) != 0) {
                cornerByCornerManagerImpl$pushSetting$1.label -= Integer.MIN_VALUE;
            } else {
                cornerByCornerManagerImpl$pushSetting$1 = new CornerByCornerManagerImpl$pushSetting$1(this, continuation);
            }
        } else {
            cornerByCornerManagerImpl$pushSetting$1 = new CornerByCornerManagerImpl$pushSetting$1(this, continuation);
        }
        Object obj = cornerByCornerManagerImpl$pushSetting$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = cornerByCornerManagerImpl$pushSetting$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            context2 = context;
            cornerByCornerManagerImpl$pushSetting$1.L$0 = context2;
            cornerByCornerManagerImpl$pushSetting$1.L$1 = str6;
            str3 = str2;
            cornerByCornerManagerImpl$pushSetting$1.L$2 = str3;
            cornerByCornerManagerImpl$pushSetting$1.label = 1;
            objMo972getCircuitByIdgIAlus = mo972getCircuitByIdgIAlus(str6, cornerByCornerManagerImpl$pushSetting$1);
            if (objMo972getCircuitByIdgIAlus != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            String str7 = (String) cornerByCornerManagerImpl$pushSetting$1.L$2;
            String str8 = (String) cornerByCornerManagerImpl$pushSetting$1.L$1;
            Context context5 = (Context) cornerByCornerManagerImpl$pushSetting$1.L$0;
            ResultKt.throwOnFailure(obj);
            str3 = str7;
            str6 = str8;
            objMo972getCircuitByIdgIAlus = ((Result) obj).getValue();
            context2 = context5;
        } else {
            if (i == 2) {
                CircuitDetail circuitDetail2 = (CircuitDetail) cornerByCornerManagerImpl$pushSetting$1.L$4;
                Circuit circuit3 = (Circuit) cornerByCornerManagerImpl$pushSetting$1.L$3;
                str5 = (String) cornerByCornerManagerImpl$pushSetting$1.L$2;
                str4 = (String) cornerByCornerManagerImpl$pushSetting$1.L$1;
                Context context6 = (Context) cornerByCornerManagerImpl$pushSetting$1.L$0;
                ResultKt.throwOnFailure(obj);
                value = ((Result) obj).getValue();
                circuitDetail = circuitDetail2;
                context3 = context6;
                circuit = circuit3;
                thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(value);
                if (thM1376exceptionOrNullimpl == null) {
                    Timber.INSTANCE.e(thM1376exceptionOrNullimpl);
                    Result.Companion companion = Result.INSTANCE;
                    return Result.m1373constructorimpl(ResultKt.createFailure(new Exception("Failed to get corner by corner settings from database")));
                }
                it2 = ((Iterable) value).iterator();
                do {
                    if (it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual(((CornerByCornerSetting) next).getId(), str5));
                cornerByCornerSetting = (CornerByCornerSetting) next;
                if (cornerByCornerSetting == null) {
                    Result.Companion companion2 = Result.INSTANCE;
                    return Result.m1373constructorimpl(ResultKt.createFailure(new Exception("Failed to get corner by corner settings from database")));
                }
                Intrinsics.checkNotNull(circuitDetail);
                cornerByCornerManagerImpl$pushSetting$1.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                cornerByCornerManagerImpl$pushSetting$1.L$1 = SpillingKt.nullOutSpilledVariable(str4);
                cornerByCornerManagerImpl$pushSetting$1.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                cornerByCornerManagerImpl$pushSetting$1.L$3 = SpillingKt.nullOutSpilledVariable(circuit);
                cornerByCornerManagerImpl$pushSetting$1.L$4 = SpillingKt.nullOutSpilledVariable(circuitDetail);
                cornerByCornerManagerImpl$pushSetting$1.L$5 = SpillingKt.nullOutSpilledVariable(cornerByCornerSetting);
                cornerByCornerManagerImpl$pushSetting$1.label = 3;
                objGenerateBinaryFile = CXCExtKt.generateBinaryFile(cornerByCornerSetting, context3, circuit, circuitDetail, cornerByCornerManagerImpl$pushSetting$1);
                if (objGenerateBinaryFile != coroutine_suspended) {
                    Circuit circuit4 = circuit;
                    context4 = context3;
                    cornerByCornerSetting2 = cornerByCornerSetting;
                    value2 = objGenerateBinaryFile;
                    circuit2 = circuit4;
                }
                return coroutine_suspended;
            }
            if (i != 3) {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i2 = cornerByCornerManagerImpl$pushSetting$1.I$0;
                ResultKt.throwOnFailure(obj);
                return ((Result) obj).getValue();
            }
            cornerByCornerSetting2 = (CornerByCornerSetting) cornerByCornerManagerImpl$pushSetting$1.L$5;
            circuitDetail = (CircuitDetail) cornerByCornerManagerImpl$pushSetting$1.L$4;
            circuit2 = (Circuit) cornerByCornerManagerImpl$pushSetting$1.L$3;
            str5 = (String) cornerByCornerManagerImpl$pushSetting$1.L$2;
            str4 = (String) cornerByCornerManagerImpl$pushSetting$1.L$1;
            context4 = (Context) cornerByCornerManagerImpl$pushSetting$1.L$0;
            ResultKt.throwOnFailure(obj);
            value2 = ((Result) obj).getValue();
        }
        if (Result.m1380isSuccessimpl(value2)) {
            File file = (File) value2;
            Timber.INSTANCE.d("[CXC] Generate PCRT Success: " + file.getAbsolutePath(), new Object[0]);
            cornerByCornerManagerImpl$pushSetting$1.L$0 = SpillingKt.nullOutSpilledVariable(context4);
            cornerByCornerManagerImpl$pushSetting$1.L$1 = SpillingKt.nullOutSpilledVariable(str4);
            cornerByCornerManagerImpl$pushSetting$1.L$2 = SpillingKt.nullOutSpilledVariable(str5);
            cornerByCornerManagerImpl$pushSetting$1.L$3 = SpillingKt.nullOutSpilledVariable(circuit2);
            cornerByCornerManagerImpl$pushSetting$1.L$4 = SpillingKt.nullOutSpilledVariable(circuitDetail);
            cornerByCornerManagerImpl$pushSetting$1.L$5 = SpillingKt.nullOutSpilledVariable(cornerByCornerSetting2);
            cornerByCornerManagerImpl$pushSetting$1.L$6 = SpillingKt.nullOutSpilledVariable(file);
            cornerByCornerManagerImpl$pushSetting$1.I$0 = 0;
            cornerByCornerManagerImpl$pushSetting$1.label = 4;
            objM982storeSettingFilegIAlus = m982storeSettingFilegIAlus(file, cornerByCornerManagerImpl$pushSetting$1);
            if (objM982storeSettingFilegIAlus != coroutine_suspended) {
                return coroutine_suspended;
            }
            return objM982storeSettingFilegIAlus;
        }
        thM1376exceptionOrNullimpl2 = Result.m1376exceptionOrNullimpl(value2);
        if (thM1376exceptionOrNullimpl2 != null) {
            Timber.INSTANCE.e(thM1376exceptionOrNullimpl2, "[CXC] Generate PCRT fail!", new Object[0]);
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m1373constructorimpl(Boxing.boxBoolean(false));
        }
        Result.Companion companion4 = Result.INSTANCE;
        return Result.m1373constructorimpl(ResultKt.createFailure(new Exception("Failed to send corner by corner settings")));
        Throwable thM1376exceptionOrNullimpl3 = Result.m1376exceptionOrNullimpl(objMo972getCircuitByIdgIAlus);
        if (thM1376exceptionOrNullimpl3 == null) {
            Pair pair = (Pair) objMo972getCircuitByIdgIAlus;
            circuit = (Circuit) pair.component1();
            CircuitDetail circuitDetail3 = (CircuitDetail) pair.component2();
            cornerByCornerManagerImpl$pushSetting$1.L$0 = context2;
            cornerByCornerManagerImpl$pushSetting$1.L$1 = SpillingKt.nullOutSpilledVariable(str6);
            cornerByCornerManagerImpl$pushSetting$1.L$2 = str3;
            cornerByCornerManagerImpl$pushSetting$1.L$3 = circuit;
            cornerByCornerManagerImpl$pushSetting$1.L$4 = circuitDetail3;
            cornerByCornerManagerImpl$pushSetting$1.label = 2;
            Object objMo973getCornerByCornerSettingsgIAlus = mo973getCornerByCornerSettingsgIAlus(str6, cornerByCornerManagerImpl$pushSetting$1);
            if (objMo973getCornerByCornerSettingsgIAlus != coroutine_suspended) {
                str4 = str6;
                context3 = context2;
                value = objMo973getCornerByCornerSettingsgIAlus;
                str5 = str3;
                circuitDetail = circuitDetail3;
                thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(value);
                if (thM1376exceptionOrNullimpl == null) {
                    Timber.INSTANCE.e(thM1376exceptionOrNullimpl);
                    Result.Companion companion5 = Result.INSTANCE;
                    return Result.m1373constructorimpl(ResultKt.createFailure(new Exception("Failed to get corner by corner settings from database")));
                }
                it2 = ((Iterable) value).iterator();
                do {
                    if (it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual(((CornerByCornerSetting) next).getId(), str5));
                cornerByCornerSetting = (CornerByCornerSetting) next;
                if (cornerByCornerSetting == null) {
                    Result.Companion companion6 = Result.INSTANCE;
                    return Result.m1373constructorimpl(ResultKt.createFailure(new Exception("Failed to get corner by corner settings from database")));
                }
                Intrinsics.checkNotNull(circuitDetail);
                cornerByCornerManagerImpl$pushSetting$1.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                cornerByCornerManagerImpl$pushSetting$1.L$1 = SpillingKt.nullOutSpilledVariable(str4);
                cornerByCornerManagerImpl$pushSetting$1.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                cornerByCornerManagerImpl$pushSetting$1.L$3 = SpillingKt.nullOutSpilledVariable(circuit);
                cornerByCornerManagerImpl$pushSetting$1.L$4 = SpillingKt.nullOutSpilledVariable(circuitDetail);
                cornerByCornerManagerImpl$pushSetting$1.L$5 = SpillingKt.nullOutSpilledVariable(cornerByCornerSetting);
                cornerByCornerManagerImpl$pushSetting$1.label = 3;
                objGenerateBinaryFile = CXCExtKt.generateBinaryFile(cornerByCornerSetting, context3, circuit, circuitDetail, cornerByCornerManagerImpl$pushSetting$1);
                if (objGenerateBinaryFile != coroutine_suspended) {
                    Circuit circuit5 = circuit;
                    context4 = context3;
                    cornerByCornerSetting2 = cornerByCornerSetting;
                    value2 = objGenerateBinaryFile;
                    circuit2 = circuit5;
                    if (Result.m1380isSuccessimpl(value2)) {
                        File file2 = (File) value2;
                        Timber.INSTANCE.d("[CXC] Generate PCRT Success: " + file2.getAbsolutePath(), new Object[0]);
                        cornerByCornerManagerImpl$pushSetting$1.L$0 = SpillingKt.nullOutSpilledVariable(context4);
                        cornerByCornerManagerImpl$pushSetting$1.L$1 = SpillingKt.nullOutSpilledVariable(str4);
                        cornerByCornerManagerImpl$pushSetting$1.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                        cornerByCornerManagerImpl$pushSetting$1.L$3 = SpillingKt.nullOutSpilledVariable(circuit2);
                        cornerByCornerManagerImpl$pushSetting$1.L$4 = SpillingKt.nullOutSpilledVariable(circuitDetail);
                        cornerByCornerManagerImpl$pushSetting$1.L$5 = SpillingKt.nullOutSpilledVariable(cornerByCornerSetting2);
                        cornerByCornerManagerImpl$pushSetting$1.L$6 = SpillingKt.nullOutSpilledVariable(file2);
                        cornerByCornerManagerImpl$pushSetting$1.I$0 = 0;
                        cornerByCornerManagerImpl$pushSetting$1.label = 4;
                        objM982storeSettingFilegIAlus = m982storeSettingFilegIAlus(file2, cornerByCornerManagerImpl$pushSetting$1);
                        if (objM982storeSettingFilegIAlus != coroutine_suspended) {
                            return objM982storeSettingFilegIAlus;
                        }
                    } else {
                        thM1376exceptionOrNullimpl2 = Result.m1376exceptionOrNullimpl(value2);
                        if (thM1376exceptionOrNullimpl2 != null) {
                            Timber.INSTANCE.e(thM1376exceptionOrNullimpl2, "[CXC] Generate PCRT fail!", new Object[0]);
                            Result.Companion companion7 = Result.INSTANCE;
                            return Result.m1373constructorimpl(Boxing.boxBoolean(false));
                        }
                        Result.Companion companion8 = Result.INSTANCE;
                        return Result.m1373constructorimpl(ResultKt.createFailure(new Exception("Failed to send corner by corner settings")));
                    }
                }
            }
            return coroutine_suspended;
        }
        Timber.INSTANCE.e(thM1376exceptionOrNullimpl3);
        Result.Companion companion9 = Result.INSTANCE;
        return Result.m1373constructorimpl(ResultKt.createFailure(new Exception("Failed to get corner by corner circuit data from database")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: storeSettingFile-gIAlu-s, reason: not valid java name */
    public final Object m982storeSettingFilegIAlus(File file, Continuation<? super Result<Boolean>> continuation) throws Throwable {
        CornerByCornerManagerImpl$storeSettingFile$1 cornerByCornerManagerImpl$storeSettingFile$1;
        if (continuation instanceof CornerByCornerManagerImpl$storeSettingFile$1) {
            cornerByCornerManagerImpl$storeSettingFile$1 = (CornerByCornerManagerImpl$storeSettingFile$1) continuation;
            if ((cornerByCornerManagerImpl$storeSettingFile$1.label & Integer.MIN_VALUE) != 0) {
                cornerByCornerManagerImpl$storeSettingFile$1.label -= Integer.MIN_VALUE;
            } else {
                cornerByCornerManagerImpl$storeSettingFile$1 = new CornerByCornerManagerImpl$storeSettingFile$1(this, continuation);
            }
        } else {
            cornerByCornerManagerImpl$storeSettingFile$1 = new CornerByCornerManagerImpl$storeSettingFile$1(this, continuation);
        }
        Object orThrow = cornerByCornerManagerImpl$storeSettingFile$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = cornerByCornerManagerImpl$storeSettingFile$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(orThrow);
            cornerByCornerManagerImpl$storeSettingFile$1.L$0 = file;
            cornerByCornerManagerImpl$storeSettingFile$1.label = 1;
            CornerByCornerManagerImpl$storeSettingFile$1 cornerByCornerManagerImpl$storeSettingFile$2 = cornerByCornerManagerImpl$storeSettingFile$1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(cornerByCornerManagerImpl$storeSettingFile$2));
            final SafeContinuation safeContinuation2 = safeContinuation;
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            PMP4Manager pMP4Manager = DataManager.INSTANCE.getPMP4Manager();
            if (pMP4Manager == null) {
                Timber.INSTANCE.e("[CXC] Cannot push settings file: no PMP4 manager, lost bike connection", new Object[0]);
                Result.Companion companion = Result.INSTANCE;
                storeSettingFile_gIAlu_s$lambda$0$resumeOnce(atomicBoolean, safeContinuation2, Result.m1373constructorimpl(ResultKt.createFailure(new Exception("Failed to send corner by corner settings"))));
            } else {
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                PMP4Manager.storeFile$default(pMP4Manager, name, FilesKt.readBytes(file), false, new Function2<PMP4Error, String, Unit>() { // from class: com.piaggio.bike.data.manager.CornerByCornerManagerImpl$storeSettingFile$2$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(PMP4Error pMP4Error, String str) {
                        invoke2(pMP4Error, str);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(PMP4Error error, String str) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        if (error != PMP4Error.NO_ERROR) {
                            Timber.INSTANCE.e("[CXC] Error pushing settings file to bike: " + error.name() + " - " + str, new Object[0]);
                            if (!DataManager.INSTANCE.getAppStatus().isVehicleConnectedState()) {
                                DataManager.INSTANCE.startConnectionService(null);
                            }
                            AtomicBoolean atomicBoolean2 = atomicBoolean;
                            Continuation<Result<Boolean>> continuation2 = safeContinuation2;
                            Result.Companion companion2 = Result.INSTANCE;
                            CornerByCornerManagerImpl.storeSettingFile_gIAlu_s$lambda$0$resumeOnce(atomicBoolean2, continuation2, Result.m1373constructorimpl(ResultKt.createFailure(new Exception("Failed to send corner by corner settings"))));
                            return;
                        }
                        Timber.INSTANCE.d("[CXC] Settings file pushed successfully", new Object[0]);
                        AtomicBoolean atomicBoolean3 = atomicBoolean;
                        Continuation<Result<Boolean>> continuation3 = safeContinuation2;
                        Result.Companion companion3 = Result.INSTANCE;
                        CornerByCornerManagerImpl.storeSettingFile_gIAlu_s$lambda$0$resumeOnce(atomicBoolean3, continuation3, Result.m1373constructorimpl(true));
                    }
                }, 4, null);
            }
            orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(cornerByCornerManagerImpl$storeSettingFile$2);
            }
            if (orThrow == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(orThrow);
        }
        return ((Result) orThrow).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void storeSettingFile_gIAlu_s$lambda$0$resumeOnce(AtomicBoolean atomicBoolean, Continuation<? super Result<Boolean>> continuation, Object obj) {
        if (atomicBoolean.compareAndSet(false, true)) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m1373constructorimpl(Result.m1372boximpl(obj)));
        } else {
            Timber.INSTANCE.w("[CXC] Ignoring duplicate completion for settings file push", new Object[0]);
        }
    }

    @Override // com.piaggio.bike.data.manager.CornerByCornerManager
    public Object saveLapTimes(LapTime[] lapTimeArr, Continuation<? super Unit> continuation) {
        Object objSaveLapTimes = this.circuitLapTimesRepository.saveLapTimes((LapTime[]) Arrays.copyOf(lapTimeArr, lapTimeArr.length), continuation);
        return objSaveLapTimes == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSaveLapTimes : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.piaggio.bike.data.manager.CornerByCornerManager
    /* JADX INFO: renamed from: getAllLapTimes-IoAF18A */
    public Object mo971getAllLapTimesIoAF18A(Continuation<? super Result<? extends List<LapTime>>> continuation) {
        CornerByCornerManagerImpl$getAllLapTimes$1 cornerByCornerManagerImpl$getAllLapTimes$1;
        String vin;
        if (continuation instanceof CornerByCornerManagerImpl$getAllLapTimes$1) {
            cornerByCornerManagerImpl$getAllLapTimes$1 = (CornerByCornerManagerImpl$getAllLapTimes$1) continuation;
            if ((cornerByCornerManagerImpl$getAllLapTimes$1.label & Integer.MIN_VALUE) != 0) {
                cornerByCornerManagerImpl$getAllLapTimes$1.label -= Integer.MIN_VALUE;
            } else {
                cornerByCornerManagerImpl$getAllLapTimes$1 = new CornerByCornerManagerImpl$getAllLapTimes$1(this, continuation);
            }
        } else {
            cornerByCornerManagerImpl$getAllLapTimes$1 = new CornerByCornerManagerImpl$getAllLapTimes$1(this, continuation);
        }
        Object allLapTimes = cornerByCornerManagerImpl$getAllLapTimes$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = cornerByCornerManagerImpl$getAllLapTimes$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(allLapTimes);
                Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
                if (associatedVehicle == null || (vin = associatedVehicle.getVin()) == null) {
                    vin = "";
                }
                CircuitLapTimesRepository circuitLapTimesRepository = this.circuitLapTimesRepository;
                cornerByCornerManagerImpl$getAllLapTimes$1.L$0 = SpillingKt.nullOutSpilledVariable(vin);
                cornerByCornerManagerImpl$getAllLapTimes$1.label = 1;
                allLapTimes = circuitLapTimesRepository.getAllLapTimes(vin, cornerByCornerManagerImpl$getAllLapTimes$1);
                if (allLapTimes == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(allLapTimes);
            }
            Result.Companion companion = Result.INSTANCE;
            return Result.m1373constructorimpl((List) allLapTimes);
        } catch (Exception e) {
            Exception exc = e;
            Timber.INSTANCE.e(exc);
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m1373constructorimpl(ResultKt.createFailure(exc));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c1, code lost:
    
        if (r13 == r1) goto L31;
     */
    @Override // com.piaggio.bike.data.manager.CornerByCornerManager
    /* JADX INFO: renamed from: getLapTimes-gIAlu-s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo974getLapTimesgIAlus(List<String> list, Continuation<? super Result<? extends List<LapTime>>> continuation) {
        CornerByCornerManagerImpl$getLapTimes$1 cornerByCornerManagerImpl$getLapTimes$1;
        String strReplace$default;
        List<String> listPlus;
        String vin;
        if (continuation instanceof CornerByCornerManagerImpl$getLapTimes$1) {
            cornerByCornerManagerImpl$getLapTimes$1 = (CornerByCornerManagerImpl$getLapTimes$1) continuation;
            if ((cornerByCornerManagerImpl$getLapTimes$1.label & Integer.MIN_VALUE) != 0) {
                cornerByCornerManagerImpl$getLapTimes$1.label -= Integer.MIN_VALUE;
            } else {
                cornerByCornerManagerImpl$getLapTimes$1 = new CornerByCornerManagerImpl$getLapTimes$1(this, continuation);
            }
        } else {
            cornerByCornerManagerImpl$getLapTimes$1 = new CornerByCornerManagerImpl$getLapTimes$1(this, continuation);
        }
        Object lapTimes = cornerByCornerManagerImpl$getLapTimes$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = cornerByCornerManagerImpl$getLapTimes$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(lapTimes);
                strReplace$default = StringsKt.replace$default(list.get(0), " ", "_", false, 4, (Object) null);
                listPlus = CollectionsKt.plus((Collection<? extends String>) list, strReplace$default);
                cornerByCornerManagerImpl$getLapTimes$1.L$0 = SpillingKt.nullOutSpilledVariable(list);
                cornerByCornerManagerImpl$getLapTimes$1.L$1 = SpillingKt.nullOutSpilledVariable(strReplace$default);
                cornerByCornerManagerImpl$getLapTimes$1.L$2 = listPlus;
                cornerByCornerManagerImpl$getLapTimes$1.label = 1;
                if (mo968fetchCircuitTelemetryFilesgIAlus(listPlus, cornerByCornerManagerImpl$getLapTimes$1) == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                List<String> list2 = (List) cornerByCornerManagerImpl$getLapTimes$1.L$2;
                strReplace$default = (String) cornerByCornerManagerImpl$getLapTimes$1.L$1;
                List<String> list3 = (List) cornerByCornerManagerImpl$getLapTimes$1.L$0;
                ResultKt.throwOnFailure(lapTimes);
                ((Result) lapTimes).getValue();
                listPlus = list2;
                list = list3;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(lapTimes);
            }
            Result.Companion companion = Result.INSTANCE;
            return Result.m1373constructorimpl((List) lapTimes);
            Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
            if (associatedVehicle == null || (vin = associatedVehicle.getVin()) == null) {
                vin = "";
            }
            CircuitLapTimesRepository circuitLapTimesRepository = this.circuitLapTimesRepository;
            cornerByCornerManagerImpl$getLapTimes$1.L$0 = SpillingKt.nullOutSpilledVariable(list);
            cornerByCornerManagerImpl$getLapTimes$1.L$1 = SpillingKt.nullOutSpilledVariable(strReplace$default);
            cornerByCornerManagerImpl$getLapTimes$1.L$2 = SpillingKt.nullOutSpilledVariable(listPlus);
            cornerByCornerManagerImpl$getLapTimes$1.L$3 = SpillingKt.nullOutSpilledVariable(vin);
            cornerByCornerManagerImpl$getLapTimes$1.label = 2;
            lapTimes = circuitLapTimesRepository.getLapTimes(vin, listPlus, cornerByCornerManagerImpl$getLapTimes$1);
        } catch (Exception e) {
            Exception exc = e;
            Timber.INSTANCE.e(exc);
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m1373constructorimpl(ResultKt.createFailure(exc));
        }
    }

    @Override // com.piaggio.bike.data.manager.CornerByCornerManager
    public Object deleteLapTime(LapTime lapTime, Continuation<? super Unit> continuation) {
        lapTime.setHidden(true);
        Object objSaveLapTime = this.circuitLapTimesRepository.saveLapTime(lapTime, continuation);
        return objSaveLapTime == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSaveLapTime : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:55:0x0113  */
    /* JADX WARN: Code duplicated, block: B:58:0x011a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0138  */
    /* JADX WARN: Code duplicated, block: B:69:0x014b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0153  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:85:0x0169 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x00b3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:58:0x011a, please report this as an issue */
    @Override // com.piaggio.bike.data.manager.CornerByCornerManager
    /* JADX INFO: renamed from: fetchCircuitTelemetryFiles-gIAlu-s */
    public Object mo968fetchCircuitTelemetryFilesgIAlus(List<String> list, Continuation<? super Result<? extends List<TelemetryFile>>> continuation) {
        CornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1 cornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1;
        List<String> list2;
        Object objM981getTelemetryFilesFromDashWrappergIAlus;
        List<String> list3;
        ArrayList arrayList;
        TelemetryFile telemetryFile;
        ParsedFileName fileName;
        Vehicle associatedVehicle;
        String vin;
        Vehicle associatedVehicle2;
        String str;
        TelemetryFile telemetryFile2;
        String model;
        ParsedRoadFile roadFileName;
        Vehicle associatedVehicle3;
        String str2;
        Vehicle associatedVehicle4;
        String str3;
        String model2;
        String vin2;
        if (continuation instanceof CornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1) {
            cornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1 = (CornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1) continuation;
            if ((cornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1.label & Integer.MIN_VALUE) != 0) {
                cornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1.label -= Integer.MIN_VALUE;
            } else {
                cornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1 = new CornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1(this, continuation);
            }
        } else {
            cornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1 = new CornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1(this, continuation);
        }
        Object obj = cornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = cornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!DataManager.INSTANCE.getAppStatus().isVehicleConnectedState()) {
                Result.Companion companion = Result.INSTANCE;
                return Result.m1373constructorimpl(CollectionsKt.emptyList());
            }
            cornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1.L$0 = SpillingKt.nullOutSpilledVariable(list);
            cornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1.label = 1;
            list2 = list;
            objM981getTelemetryFilesFromDashWrappergIAlus = m981getTelemetryFilesFromDashWrappergIAlus(list2, cornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1);
            if (objM981getTelemetryFilesFromDashWrappergIAlus != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            List<String> list4 = (List) cornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1.L$0;
            ResultKt.throwOnFailure(obj);
            objM981getTelemetryFilesFromDashWrappergIAlus = ((Result) obj).getValue();
            list2 = list4;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = cornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1.I$0;
            list3 = (List) cornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1.L$1;
            ResultKt.throwOnFailure(obj);
        }
        Result.Companion companion2 = Result.INSTANCE;
        arrayList = new ArrayList();
        for (String str4 : list3) {
            telemetryFile = null;
            if (StringsKt.startsWith$default(str4, "ROAD", false, 2, (Object) null)) {
                roadFileName = parseRoadFileName(str4);
                if (roadFileName != null) {
                    associatedVehicle3 = DataManager.INSTANCE.getAssociatedVehicle();
                    if (associatedVehicle3 != null || (vin2 = associatedVehicle3.getVin()) == null) {
                        str2 = "";
                    } else {
                        str2 = vin2;
                    }
                    associatedVehicle4 = DataManager.INSTANCE.getAssociatedVehicle();
                    if (associatedVehicle4 != null || (model2 = associatedVehicle4.getModel()) == null) {
                        str3 = "";
                    } else {
                        str3 = model2;
                    }
                    Date date = roadFileName.getDate();
                    telemetryFile2 = new TelemetryFile(str4, "ROAD", "", 0L, "", str2, str3, date != null ? date.getTime() : 0L, 0, false);
                    telemetryFile = telemetryFile2;
                }
            } else {
                fileName = parseFileName(str4);
                if (fileName != null) {
                    String circuitName = fileName.getCircuitName();
                    String settingName = fileName.getSettingName();
                    long lapTime = PMP4Utils.INSTANCE.parseLapTime(str4);
                    associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
                    if (associatedVehicle != null || (vin = associatedVehicle.getVin()) == null) {
                        vin = "";
                    }
                    associatedVehicle2 = DataManager.INSTANCE.getAssociatedVehicle();
                    if (associatedVehicle2 != null || (model = associatedVehicle2.getModel()) == null) {
                        str = "";
                    } else {
                        str = model;
                    }
                    Date date2 = fileName.getDate();
                    telemetryFile2 = new TelemetryFile(str4, circuitName, settingName, lapTime, "", vin, str, date2 != null ? date2.getTime() : 0L, 0, false);
                    telemetryFile = telemetryFile2;
                }
            }
            if (telemetryFile != null) {
                arrayList.add(telemetryFile);
            }
        }
        return Result.m1373constructorimpl(arrayList);
        if (Result.m1380isSuccessimpl(objM981getTelemetryFilesFromDashWrappergIAlus)) {
            List<String> list5 = (List) objM981getTelemetryFilesFromDashWrappergIAlus;
            cornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1.L$0 = SpillingKt.nullOutSpilledVariable(list2);
            cornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1.L$1 = list5;
            cornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1.I$0 = 0;
            cornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1.label = 2;
            if (saveLapTimes(list5, cornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1) != coroutine_suspended) {
                list3 = list5;
                Result.Companion companion3 = Result.INSTANCE;
                arrayList = new ArrayList();
                while (r2.hasNext()) {
                    telemetryFile = null;
                    if (StringsKt.startsWith$default(str4, "ROAD", false, 2, (Object) null)) {
                        roadFileName = parseRoadFileName(str4);
                        if (roadFileName != null) {
                            associatedVehicle3 = DataManager.INSTANCE.getAssociatedVehicle();
                            if (associatedVehicle3 != null) {
                                str2 = "";
                            } else {
                                str2 = "";
                            }
                            associatedVehicle4 = DataManager.INSTANCE.getAssociatedVehicle();
                            if (associatedVehicle4 != null) {
                                str3 = "";
                            } else {
                                str3 = "";
                            }
                            Date date3 = roadFileName.getDate();
                            telemetryFile2 = new TelemetryFile(str4, "ROAD", "", 0L, "", str2, str3, date3 != null ? date3.getTime() : 0L, 0, false);
                            telemetryFile = telemetryFile2;
                        }
                    } else {
                        fileName = parseFileName(str4);
                        if (fileName != null) {
                            String circuitName2 = fileName.getCircuitName();
                            String settingName2 = fileName.getSettingName();
                            long lapTime2 = PMP4Utils.INSTANCE.parseLapTime(str4);
                            associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
                            if (associatedVehicle != null) {
                                vin = "";
                            } else {
                                vin = "";
                            }
                            associatedVehicle2 = DataManager.INSTANCE.getAssociatedVehicle();
                            if (associatedVehicle2 != null) {
                                str = "";
                            } else {
                                str = "";
                            }
                            Date date4 = fileName.getDate();
                            if (date4 != null) {
                            }
                            telemetryFile2 = new TelemetryFile(str4, circuitName2, settingName2, lapTime2, "", vin, str, date4 != null ? date4.getTime() : 0L, 0, false);
                            telemetryFile = telemetryFile2;
                        }
                    }
                    if (telemetryFile != null) {
                        arrayList.add(telemetryFile);
                    }
                }
                return Result.m1373constructorimpl(arrayList);
            }
            return coroutine_suspended;
        }
        if (Result.m1376exceptionOrNullimpl(objM981getTelemetryFilesFromDashWrappergIAlus) != null) {
            Result.Companion companion4 = Result.INSTANCE;
            return Result.m1373constructorimpl(CollectionsKt.emptyList());
        }
        Result.Companion companion5 = Result.INSTANCE;
        return Result.m1373constructorimpl(CollectionsKt.emptyList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ParsedFileName parseFileName(String fileName) {
        Date date;
        List listSplit$default = StringsKt.split$default((CharSequence) fileName, new String[]{"_"}, false, 0, 6, (Object) null);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd-HH-mm-ss");
        simpleDateFormat.setLenient(false);
        Iterator it2 = listSplit$default.iterator();
        int i = 0;
        while (true) {
            if (!it2.hasNext()) {
                i = -1;
                date = null;
                break;
            }
            int i2 = i + 1;
            try {
                date = simpleDateFormat.parse((String) it2.next());
            } catch (Exception unused) {
                date = null;
            }
            if (date != null) {
                break;
            }
            i = i2;
        }
        if (i < 2 || date == null) {
            return null;
        }
        int i3 = i - 1;
        return new ParsedFileName(CollectionsKt.joinToString$default(listSplit$default.subList(0, i3), " ", null, null, 0, null, null, 62, null), (String) listSplit$default.get(i3), date);
    }

    private final ParsedRoadFile parseRoadFileName(String fileName) {
        Date date;
        List listSplit$default = StringsKt.split$default((CharSequence) fileName, new String[]{"_"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 3 || !Intrinsics.areEqual(listSplit$default.get(0), "ROAD")) {
            return null;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd-HH-mm-ss");
        simpleDateFormat.setLenient(false);
        try {
            date = simpleDateFormat.parse((String) listSplit$default.get(2));
        } catch (Exception unused) {
            date = null;
        }
        return new ParsedRoadFile((String) listSplit$default.get(1), date, StringsKt.substringAfter$default((String) listSplit$default.get(2), "-", (String) null, 2, (Object) null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.piaggio.bike.data.manager.CornerByCornerManager
    /* JADX INFO: renamed from: deleteCircuitTelemetryFile-gIAlu-s */
    public Object mo966deleteCircuitTelemetryFilegIAlus(TelemetryFile telemetryFile, Continuation<? super Result<Boolean>> continuation) {
        CornerByCornerManagerImpl$deleteCircuitTelemetryFile$1 cornerByCornerManagerImpl$deleteCircuitTelemetryFile$1;
        if (continuation instanceof CornerByCornerManagerImpl$deleteCircuitTelemetryFile$1) {
            cornerByCornerManagerImpl$deleteCircuitTelemetryFile$1 = (CornerByCornerManagerImpl$deleteCircuitTelemetryFile$1) continuation;
            if ((cornerByCornerManagerImpl$deleteCircuitTelemetryFile$1.label & Integer.MIN_VALUE) != 0) {
                cornerByCornerManagerImpl$deleteCircuitTelemetryFile$1.label -= Integer.MIN_VALUE;
            } else {
                cornerByCornerManagerImpl$deleteCircuitTelemetryFile$1 = new CornerByCornerManagerImpl$deleteCircuitTelemetryFile$1(this, continuation);
            }
        } else {
            cornerByCornerManagerImpl$deleteCircuitTelemetryFile$1 = new CornerByCornerManagerImpl$deleteCircuitTelemetryFile$1(this, continuation);
        }
        Object orThrow = cornerByCornerManagerImpl$deleteCircuitTelemetryFile$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = cornerByCornerManagerImpl$deleteCircuitTelemetryFile$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(orThrow);
            cornerByCornerManagerImpl$deleteCircuitTelemetryFile$1.L$0 = telemetryFile;
            cornerByCornerManagerImpl$deleteCircuitTelemetryFile$1.label = 1;
            CornerByCornerManagerImpl$deleteCircuitTelemetryFile$1 cornerByCornerManagerImpl$deleteCircuitTelemetryFile$2 = cornerByCornerManagerImpl$deleteCircuitTelemetryFile$1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(cornerByCornerManagerImpl$deleteCircuitTelemetryFile$2));
            final SafeContinuation safeContinuation2 = safeContinuation;
            PMP4Manager pMP4Manager = DataManager.INSTANCE.getPMP4Manager();
            if (pMP4Manager != null) {
                pMP4Manager.deleteFile(telemetryFile.getId(), new Function2<PMP4Error, String, Unit>() { // from class: com.piaggio.bike.data.manager.CornerByCornerManagerImpl$deleteCircuitTelemetryFile$result$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(PMP4Error pMP4Error, String str) {
                        invoke2(pMP4Error, str);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(PMP4Error error, String str) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        Continuation<Pair<? extends PMP4Error, String>> continuation2 = safeContinuation2;
                        Result.Companion companion = Result.INSTANCE;
                        continuation2.resumeWith(Result.m1373constructorimpl(new Pair(error, str)));
                    }
                });
            }
            orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(cornerByCornerManagerImpl$deleteCircuitTelemetryFile$2);
            }
            if (orThrow == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(orThrow);
        }
        if (((Pair) orThrow).getFirst() == PMP4Error.NO_ERROR) {
            Result.Companion companion = Result.INSTANCE;
            return Result.m1373constructorimpl(Boxing.boxBoolean(true));
        }
        Result.Companion companion2 = Result.INSTANCE;
        return Result.m1373constructorimpl(Boxing.boxBoolean(false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: getTelemetryFilesFromDashWrapper-gIAlu-s, reason: not valid java name */
    public final Object m981getTelemetryFilesFromDashWrappergIAlus(List<String> list, Continuation<? super Result<? extends List<String>>> continuation) throws Throwable {
        CornerByCornerManagerImpl$getTelemetryFilesFromDashWrapper$1 cornerByCornerManagerImpl$getTelemetryFilesFromDashWrapper$1;
        if (continuation instanceof CornerByCornerManagerImpl$getTelemetryFilesFromDashWrapper$1) {
            cornerByCornerManagerImpl$getTelemetryFilesFromDashWrapper$1 = (CornerByCornerManagerImpl$getTelemetryFilesFromDashWrapper$1) continuation;
            if ((cornerByCornerManagerImpl$getTelemetryFilesFromDashWrapper$1.label & Integer.MIN_VALUE) != 0) {
                cornerByCornerManagerImpl$getTelemetryFilesFromDashWrapper$1.label -= Integer.MIN_VALUE;
            } else {
                cornerByCornerManagerImpl$getTelemetryFilesFromDashWrapper$1 = new CornerByCornerManagerImpl$getTelemetryFilesFromDashWrapper$1(this, continuation);
            }
        } else {
            cornerByCornerManagerImpl$getTelemetryFilesFromDashWrapper$1 = new CornerByCornerManagerImpl$getTelemetryFilesFromDashWrapper$1(this, continuation);
        }
        Object orThrow = cornerByCornerManagerImpl$getTelemetryFilesFromDashWrapper$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = cornerByCornerManagerImpl$getTelemetryFilesFromDashWrapper$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(orThrow);
            cornerByCornerManagerImpl$getTelemetryFilesFromDashWrapper$1.L$0 = list;
            cornerByCornerManagerImpl$getTelemetryFilesFromDashWrapper$1.label = 1;
            CornerByCornerManagerImpl$getTelemetryFilesFromDashWrapper$1 cornerByCornerManagerImpl$getTelemetryFilesFromDashWrapper$2 = cornerByCornerManagerImpl$getTelemetryFilesFromDashWrapper$1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(cornerByCornerManagerImpl$getTelemetryFilesFromDashWrapper$2));
            final SafeContinuation safeContinuation2 = safeContinuation;
            PMP4Manager pMP4Manager = DataManager.INSTANCE.getPMP4Manager();
            if (pMP4Manager != null) {
                pMP4Manager.listTelemetryFiles(list, new Function2<PMP4Error, List<? extends String>, Unit>() { // from class: com.piaggio.bike.data.manager.CornerByCornerManagerImpl$getTelemetryFilesFromDashWrapper$2$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(PMP4Error pMP4Error, List<? extends String> list2) {
                        invoke2(pMP4Error, (List<String>) list2);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(PMP4Error error, List<String> fileNames) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        Intrinsics.checkNotNullParameter(fileNames, "fileNames");
                        if (error != PMP4Error.NO_ERROR) {
                            Timber.INSTANCE.e("[FTP] Error getting telemetry files: " + error.name(), new Object[0]);
                            Continuation<Result<? extends List<String>>> continuation2 = safeContinuation2;
                            Result.Companion companion = Result.INSTANCE;
                            Result resultM1372boximpl = Result.m1372boximpl(Result.m1373constructorimpl(CollectionsKt.emptyList()));
                            Result.Companion companion2 = Result.INSTANCE;
                            continuation2.resumeWith(Result.m1373constructorimpl(resultM1372boximpl));
                            return;
                        }
                        Timber.INSTANCE.d("[FTP] Filenames:\n" + fileNames, new Object[0]);
                        Continuation<Result<? extends List<String>>> continuation3 = safeContinuation2;
                        Result.Companion companion3 = Result.INSTANCE;
                        Result resultM1372boximpl2 = Result.m1372boximpl(Result.m1373constructorimpl(fileNames));
                        Result.Companion companion4 = Result.INSTANCE;
                        continuation3.resumeWith(Result.m1373constructorimpl(resultM1372boximpl2));
                    }
                });
            }
            orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(cornerByCornerManagerImpl$getTelemetryFilesFromDashWrapper$2);
            }
            if (orThrow == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(orThrow);
        }
        return ((Result) orThrow).getValue();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.manager.CornerByCornerManagerImpl$saveLapTimes$3, reason: invalid class name */
    /* JADX INFO: compiled from: CornerByCornerManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.manager.CornerByCornerManagerImpl$saveLapTimes$3", f = "CornerByCornerManager.kt", i = {0, 0, 1, 1, 1}, l = {546, 549}, m = "invokeSuspend", n = {"vin", "name", "vin", "name", "parsed"}, nl = {547, 562}, s = {"L$0", "L$2", "L$0", "L$2", "L$3"}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $filenames;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ CornerByCornerManagerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(List<String> list, CornerByCornerManagerImpl cornerByCornerManagerImpl, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$filenames = list;
            this.this$0 = cornerByCornerManagerImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$filenames, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x003f A[PHI: r2 r5 r6 r7
          0x003f: PHI (r2v6 java.lang.String) = (r2v14 java.lang.String), (r2v16 java.lang.String) binds: [B:20:0x0080, B:9:0x002e] A[DONT_GENERATE, DONT_INLINE]
          0x003f: PHI (r5v2 java.util.Iterator<java.lang.String>) = (r5v3 java.util.Iterator<java.lang.String>), (r5v5 java.util.Iterator<java.lang.String>) binds: [B:20:0x0080, B:9:0x002e] A[DONT_GENERATE, DONT_INLINE]
          0x003f: PHI (r6v1 java.lang.String) = (r6v7 java.lang.String), (r6v9 java.lang.String) binds: [B:20:0x0080, B:9:0x002e] A[DONT_GENERATE, DONT_INLINE]
          0x003f: PHI (r7v0 java.lang.Object) = (r7v9 java.lang.Object), (r7v10 java.lang.Object) binds: [B:20:0x0080, B:9:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:19:0x0062  */
        /* JADX WARN: Code duplicated, block: B:24:0x008b  */
        /* JADX WARN: Code duplicated, block: B:31:0x00c0  */
        /* JADX WARN: Code duplicated, block: B:32:0x00c5  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00e8 -> B:17:0x005c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 238
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.piaggio.bike.data.manager.CornerByCornerManagerImpl.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object saveLapTimes(List<String> list, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass3(list, this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}

package com.piaggio.bike.core.extension;

import android.content.Context;
import com.google.firebase.crashlytics.ktx.FirebaseCrashlyticsKt;
import com.google.firebase.ktx.Firebase;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.backupdata.exception.StorageFullException;
import com.piaggio.bike.data.model.Circuit;
import com.piaggio.bike.data.model.CircuitDetail;
import com.piaggio.bike.data.model.CircuitWaypoint;
import com.piaggio.bike.data.model.CornerByCornerSetting;
import com.piaggio.bike.data.model.CornerByCornerSettingMarkerType;
import com.piaggio.bike.data.model.CornerByCornerSettingPoint;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: CXCExt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\u0010\b\n\u0002\u0010\n\n\u0000\u001a0\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\n\u001a0\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\n\u001a\n\u0010\f\u001a\u00020\r*\u00020\u000e\u001a\n\u0010\f\u001a\u00020\r*\u00020\u000f¨\u0006\u0010"}, d2 = {"generateCSV", "Lkotlin/Result;", "Ljava/io/File;", "Lcom/piaggio/bike/data/model/CornerByCornerSetting;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "circuit", "Lcom/piaggio/bike/data/model/Circuit;", "circuitDetail", "Lcom/piaggio/bike/data/model/CircuitDetail;", "(Lcom/piaggio/bike/data/model/CornerByCornerSetting;Landroid/content/Context;Lcom/piaggio/bike/data/model/Circuit;Lcom/piaggio/bike/data/model/CircuitDetail;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateBinaryFile", "toBigEndianBytes", "", "", "", "app_motoguzziRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CXCExtKt {

    /* JADX INFO: renamed from: com.piaggio.bike.core.extension.CXCExtKt$generateBinaryFile$1, reason: invalid class name */
    /* JADX INFO: compiled from: CXCExt.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.core.extension.CXCExtKt", f = "CXCExt.kt", i = {0, 0, 0, 0, 0}, l = {118}, m = "generateBinaryFile", n = {"$this$generateBinaryFile", JexlScriptEngine.CONTEXT_KEY, "circuit", "circuitDetail", "cbcModes"}, nl = {-1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objGenerateBinaryFile = CXCExtKt.generateBinaryFile(null, null, null, null, this);
            return objGenerateBinaryFile == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objGenerateBinaryFile : Result.m1372boximpl(objGenerateBinaryFile);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.core.extension.CXCExtKt$generateCSV$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CXCExt.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.core.extension.CXCExtKt", f = "CXCExt.kt", i = {0, 0, 0, 0}, l = {25}, m = "generateCSV", n = {"$this$generateCSV", JexlScriptEngine.CONTEXT_KEY, "circuit", "circuitDetail"}, nl = {-1}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class C03651 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C03651(Continuation<? super C03651> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objGenerateCSV = CXCExtKt.generateCSV(null, null, null, null, this);
            return objGenerateCSV == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objGenerateCSV : Result.m1372boximpl(objGenerateCSV);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object generateCSV(CornerByCornerSetting cornerByCornerSetting, Context context, Circuit circuit, CircuitDetail circuitDetail, Continuation<? super Result<? extends File>> continuation) {
        C03651 c03651;
        if (continuation instanceof C03651) {
            c03651 = (C03651) continuation;
            if ((c03651.label & Integer.MIN_VALUE) != 0) {
                c03651.label -= Integer.MIN_VALUE;
            } else {
                c03651 = new C03651(continuation);
            }
        } else {
            c03651 = new C03651(continuation);
        }
        Object objWithContext = c03651.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03651.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            C03662 c03662 = new C03662(circuitDetail, cornerByCornerSetting, context, null);
            c03651.L$0 = SpillingKt.nullOutSpilledVariable(cornerByCornerSetting);
            c03651.L$1 = SpillingKt.nullOutSpilledVariable(context);
            c03651.L$2 = SpillingKt.nullOutSpilledVariable(circuit);
            c03651.L$3 = SpillingKt.nullOutSpilledVariable(circuitDetail);
            c03651.label = 1;
            objWithContext = BuildersKt.withContext(io2, c03662, c03651);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        return ((Result) objWithContext).getValue();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.core.extension.CXCExtKt$generateCSV$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CXCExt.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.core.extension.CXCExtKt$generateCSV$2", f = "CXCExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C03662 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends File>>, Object> {
        final /* synthetic */ CircuitDetail $circuitDetail;
        final /* synthetic */ Context $context;
        final /* synthetic */ CornerByCornerSetting $this_generateCSV;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03662(CircuitDetail circuitDetail, CornerByCornerSetting cornerByCornerSetting, Context context, Continuation<? super C03662> continuation) {
            super(2, continuation);
            this.$circuitDetail = circuitDetail;
            this.$this_generateCSV = cornerByCornerSetting;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C03662(this.$circuitDetail, this.$this_generateCSV, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends File>> continuation) {
            return ((C03662) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM1373constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.$circuitDetail.getId());
            arrayList.add(String.valueOf(this.$circuitDetail.getType()));
            arrayList.add("latitude;longitude;heading;marker;ATC[-2-+2];AWC[1-3];ADCMode[1-3];AEB[1-3];ASC[1-3];ASC_Fxd_FC[0-100];ASC_Fxd_FR[0-100];ASC_Fxd_RC[0-100];ASC_Fxd_RR[0-100];ASC_Fxd_SD[0-100];ASC_OBTi_BR[-5-+5];ASC_OBTi_AC[-5-+5];ASC_OBTi_CO[-5-+5];ASC_OBTi_FF[-5-+5];ASC_OBTi_RF[-5-+5];ASC_OBTi_SD[-5-+5]");
            for (CornerByCornerSettingPoint cornerByCornerSettingPoint : this.$this_generateCSV.getSettings()) {
                arrayList.add((((((((((((((((((((cornerByCornerSettingPoint.getLatitude() + ";") + cornerByCornerSettingPoint.getLongitude() + ";") + ((int) cornerByCornerSettingPoint.getHeading()) + ";") + CornerByCornerSettingMarkerType.INSTANCE.getNameByValue(cornerByCornerSettingPoint.getType()) + ";") + cornerByCornerSettingPoint.getAtc() + ";") + cornerByCornerSettingPoint.getAwc() + ";") + cornerByCornerSettingPoint.getAdcMode() + ";") + cornerByCornerSettingPoint.getAeb() + ";") + cornerByCornerSettingPoint.getAsc() + ";") + cornerByCornerSettingPoint.getAscFxdFC() + ";") + cornerByCornerSettingPoint.getAscFxdFR() + ";") + cornerByCornerSettingPoint.getAscFxdRC() + ";") + cornerByCornerSettingPoint.getAscFxdRR() + ";") + cornerByCornerSettingPoint.getAscFxdSD() + ";") + cornerByCornerSettingPoint.getAscOBTiBR() + ";") + cornerByCornerSettingPoint.getAscOBTiAC() + ";") + cornerByCornerSettingPoint.getAscOBTiCO() + ";") + cornerByCornerSettingPoint.getAscOBTiFF() + ";") + cornerByCornerSettingPoint.getAscOBTiRF() + ";") + cornerByCornerSettingPoint.getAscOBTiSD());
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "\n", null, null, 0, null, null, 62, null);
            File file = new File(this.$context.getCacheDir(), this.$this_generateCSV.getName() + ".csv");
            try {
                Writer outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), Charsets.UTF_8);
                BufferedWriter bufferedWriter = outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192);
                try {
                    bufferedWriter.write(strJoinToString$default);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(bufferedWriter, null);
                    Result.Companion companion = Result.INSTANCE;
                    objM1373constructorimpl = Result.m1373constructorimpl(file);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedWriter, th);
                        throw th2;
                    }
                }
            } catch (Exception e) {
                Exception exc = e;
                FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).recordException(exc);
                String message = e.getMessage();
                if (message != null && StringsKt.contains$default((CharSequence) message, (CharSequence) "ENOSPC", false, 2, (Object) null)) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM1373constructorimpl = Result.m1373constructorimpl(ResultKt.createFailure(new StorageFullException()));
                } else {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM1373constructorimpl = Result.m1373constructorimpl(ResultKt.createFailure(exc));
                }
            }
            return Result.m1372boximpl(objM1373constructorimpl);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object generateBinaryFile(CornerByCornerSetting cornerByCornerSetting, Context context, Circuit circuit, CircuitDetail circuitDetail, Continuation<? super Result<? extends File>> continuation) {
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
        Object objWithContext = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            DataManager.CbcSettingsState cbcSettingsStateCheckCbcSetting = DataManager.INSTANCE.checkCbcSetting();
            CoroutineDispatcher io2 = Dispatchers.getIO();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(circuitDetail, cornerByCornerSetting, context, cbcSettingsStateCheckCbcSetting, null);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(cornerByCornerSetting);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(context);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(circuit);
            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(circuitDetail);
            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(cbcSettingsStateCheckCbcSetting);
            anonymousClass1.label = 1;
            objWithContext = BuildersKt.withContext(io2, anonymousClass2, anonymousClass1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        return ((Result) objWithContext).getValue();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.core.extension.CXCExtKt$generateBinaryFile$2, reason: invalid class name */
    /* JADX INFO: compiled from: CXCExt.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.core.extension.CXCExtKt$generateBinaryFile$2", f = "CXCExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends File>>, Object> {
        final /* synthetic */ DataManager.CbcSettingsState $cbcModes;
        final /* synthetic */ CircuitDetail $circuitDetail;
        final /* synthetic */ Context $context;
        final /* synthetic */ CornerByCornerSetting $this_generateBinaryFile;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(CircuitDetail circuitDetail, CornerByCornerSetting cornerByCornerSetting, Context context, DataManager.CbcSettingsState cbcSettingsState, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$circuitDetail = circuitDetail;
            this.$this_generateBinaryFile = cornerByCornerSetting;
            this.$context = context;
            this.$cbcModes = cbcSettingsState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$circuitDetail, this.$this_generateBinaryFile, this.$context, this.$cbcModes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends File>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM1373constructorimpl;
            byte b;
            int awc;
            int aeb;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                ArrayList arrayList = new ArrayList();
                byte[] bytes = (this.$circuitDetail.getId() + ";" + this.$this_generateBinaryFile.getName()).getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                arrayList.addAll(CollectionsKt.asReversed(ArraysKt.toList(CXCExtKt.toBigEndianBytes((short) bytes.length))));
                arrayList.addAll(ArraysKt.toList(bytes));
                arrayList.add(Boxing.boxByte((byte) this.$circuitDetail.getType()));
                List<CornerByCornerSettingPoint> mutableList = CollectionsKt.toMutableList((Collection) this.$this_generateBinaryFile.getSettings());
                List<CircuitWaypoint> waypoints = this.$circuitDetail.getWaypoints();
                ArrayList<CircuitWaypoint> arrayList2 = new ArrayList();
                for (Object obj2 : waypoints) {
                    CircuitWaypoint circuitWaypoint = (CircuitWaypoint) obj2;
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
                                if (type4 != null && type4.intValue() == value4) {
                                }
                            }
                        }
                    }
                    arrayList2.add(obj2);
                }
                for (CircuitWaypoint circuitWaypoint2 : arrayList2) {
                    if (circuitWaypoint2.getType() != null && circuitWaypoint2.getName() != null && circuitWaypoint2.getHeading() != null) {
                        Timber.INSTANCE.d("PCRT adding point " + circuitWaypoint2.getName(), new Object[0]);
                        mutableList.add(new CornerByCornerSettingPoint(circuitWaypoint2.getLat(), circuitWaypoint2.getLong(), circuitWaypoint2.getName(), circuitWaypoint2.getType().intValue(), circuitWaypoint2.getHeading().doubleValue(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2097120, null));
                    }
                }
                Timber.INSTANCE.d("PCRT " + arrayList.size(), new Object[0]);
                DataManager.CbcSettingsState cbcSettingsState = this.$cbcModes;
                byte type5 = (byte) 5;
                for (CornerByCornerSettingPoint cornerByCornerSettingPoint : mutableList) {
                    arrayList.addAll(CollectionsKt.asReversed(ArraysKt.toList(CXCExtKt.toBigEndianBytes((int) (cornerByCornerSettingPoint.getLatitude() * 1.0E7d)))));
                    arrayList.addAll(CollectionsKt.asReversed(ArraysKt.toList(CXCExtKt.toBigEndianBytes((int) (cornerByCornerSettingPoint.getLongitude() * 1.0E7d)))));
                    int atc = 10;
                    arrayList.addAll(CollectionsKt.asReversed(ArraysKt.toList(CXCExtKt.toBigEndianBytes(cornerByCornerSettingPoint.getHeading() == -1.0d ? (short) -1 : (short) (cornerByCornerSettingPoint.getHeading() * ((double) 10))))));
                    if (cornerByCornerSettingPoint.getType() != CornerByCornerSettingMarkerType.CBC.getValue()) {
                        b = type5;
                        type5 = (byte) cornerByCornerSettingPoint.getType();
                    } else {
                        b = (byte) (type5 + 1);
                    }
                    arrayList.add(Boxing.boxByte(type5));
                    if (cbcSettingsState.isCbcEngine()) {
                        awc = (cornerByCornerSettingPoint.getAwc() + 1) & 15;
                        atc = cornerByCornerSettingPoint.getAtc() + 7;
                        aeb = cornerByCornerSettingPoint.getAeb() & 15;
                    } else {
                        awc = 5;
                        aeb = 4;
                    }
                    int adcMode = cbcSettingsState.isCbcSuspension() ? cornerByCornerSettingPoint.getAdcMode() & 15 : 0;
                    arrayList.add(Boxing.boxByte((byte) ((awc & 15) | (atc << 4))));
                    arrayList.add(Boxing.boxByte((byte) ((aeb << 4) | adcMode)));
                    arrayList.add(Boxing.boxByte((byte) (cornerByCornerSettingPoint.getAsc() & 15)));
                    arrayList.add(Boxing.boxByte((byte) cornerByCornerSettingPoint.getAscFxdFC()));
                    arrayList.add(Boxing.boxByte((byte) cornerByCornerSettingPoint.getAscFxdFR()));
                    arrayList.add(Boxing.boxByte((byte) cornerByCornerSettingPoint.getAscFxdRC()));
                    arrayList.add(Boxing.boxByte((byte) cornerByCornerSettingPoint.getAscFxdRR()));
                    arrayList.add(Boxing.boxByte((byte) cornerByCornerSettingPoint.getAscFxdSD()));
                    byte ascOBTiAC = (byte) (((cornerByCornerSettingPoint.getAscOBTiAC() + 5) << 4) | (cornerByCornerSettingPoint.getAscOBTiBR() + 5));
                    byte ascOBTiFF = (byte) (((cornerByCornerSettingPoint.getAscOBTiFF() + 5) << 4) | (cornerByCornerSettingPoint.getAscOBTiCO() + 5));
                    byte ascOBTiRF = (byte) ((cornerByCornerSettingPoint.getAscOBTiRF() + 5) | ((cornerByCornerSettingPoint.getAscOBTiSD() + 5) << 4));
                    arrayList.add(Boxing.boxByte(ascOBTiAC));
                    arrayList.add(Boxing.boxByte(ascOBTiFF));
                    arrayList.add(Boxing.boxByte(ascOBTiRF));
                    type5 = b;
                }
                File file = new File(this.$context.getCacheDir(), this.$this_generateBinaryFile.getName() + ".pcrt");
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    fileOutputStream.write(CollectionsKt.toByteArray(arrayList));
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileOutputStream, null);
                    Result.Companion companion = Result.INSTANCE;
                    objM1373constructorimpl = Result.m1373constructorimpl(file);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Exception e) {
                Exception exc = e;
                FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).recordException(exc);
                Result.Companion companion2 = Result.INSTANCE;
                objM1373constructorimpl = Result.m1373constructorimpl(ResultKt.createFailure(exc));
            }
            return Result.m1372boximpl(objM1373constructorimpl);
        }
    }

    public static final byte[] toBigEndianBytes(int i) {
        byte[] bArrArray = ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN).putInt(i).array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        return bArrArray;
    }

    public static final byte[] toBigEndianBytes(short s) {
        byte[] bArrArray = ByteBuffer.allocate(2).order(ByteOrder.BIG_ENDIAN).putShort(s).array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        return bArrArray;
    }
}

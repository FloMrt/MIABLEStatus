package com.piaggio.bike.data.repository;

import android.content.Context;
import androidx.appcompat.app.AppCompatDelegate;
import com.facebook.appevents.UserDataStore;
import com.hella.pmp3lib.BLE;
import com.piaggio.bike.core.extension.MapperKt;
import com.piaggio.bike.data.mapper.CircuitDetailResponseToModelMapper;
import com.piaggio.bike.data.mapper.CircuitEntityToModelMapper;
import com.piaggio.bike.data.model.Circuit;
import com.piaggio.bike.data.model.CircuitDetail;
import com.piaggio.bike.data.model.response.FetchCircuitDetailResponse;
import com.piaggio.bike.data.remote.api.CornerByCornerApi;
import com.piaggio.bike.database.dao.CircuitDao;
import com.piaggio.bike.database.entities.CircuitEntity;
import dagger.hilt.android.qualifiers.ApplicationContext;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.internal.ws.WebSocketProtocol;
import timber.log.Timber;

/* JADX INFO: compiled from: CircuitsRepository.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u000fJ>\u0010\u0010\u001a\u00020\u000b2.\u0010\u0011\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00130\u0012\"\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0013H\u0096@¢\u0006\u0002\u0010\u0016J\"\u0010\u0017\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00130\u0018H\u0096@¢\u0006\u0002\u0010\u0019J*\u0010\u001a\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00130\u00182\u0006\u0010\u001b\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u001cJ&\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u00132\u0006\u0010\u001e\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u001cJ\u001e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00140\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0002\u0010\u001cJ\"\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010!\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010\"R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/piaggio/bike/data/repository/CircuitsRepositoryImpl;", "Lcom/piaggio/bike/data/repository/CircuitsRepository;", "api", "Lcom/piaggio/bike/data/remote/api/CornerByCornerApi;", "circuitDao", "Lcom/piaggio/bike/database/dao/CircuitDao;", "appContext", "Landroid/content/Context;", "<init>", "(Lcom/piaggio/bike/data/remote/api/CornerByCornerApi;Lcom/piaggio/bike/database/dao/CircuitDao;Landroid/content/Context;)V", "downloadImage", "", "urlStr", "", "fileName", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveCircuits", "data", "", "Lkotlin/Pair;", "Lcom/piaggio/bike/data/model/Circuit;", "Lcom/piaggio/bike/data/model/CircuitDetail;", "([Lkotlin/Pair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllLocalCircuits", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocalCircuitsByCountry", UserDataStore.COUNTRY, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocalCircuitById", "id", "fetchCircuitsByCountry", "fetchCircuitDetail", "circuit", "(Lcom/piaggio/bike/data/model/Circuit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CircuitsRepositoryImpl implements CircuitsRepository {
    private final CornerByCornerApi api;
    private final Context appContext;
    private final CircuitDao circuitDao;

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.CircuitsRepositoryImpl$fetchCircuitDetail$1, reason: invalid class name */
    /* JADX INFO: compiled from: CircuitsRepository.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.CircuitsRepositoryImpl", f = "CircuitsRepository.kt", i = {0, 1, 1, 1, 1}, l = {183, 188}, m = "fetchCircuitDetail", n = {"circuit", "circuit", "response", "circuitDetail", "updatedLocalCircuit"}, nl = {184, 189}, s = {"L$0", "L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CircuitsRepositoryImpl.this.fetchCircuitDetail(null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.CircuitsRepositoryImpl$fetchCircuitsByCountry$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitsRepository.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.CircuitsRepositoryImpl", f = "CircuitsRepository.kt", i = {0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {148, 161, 163, 171}, m = "fetchCircuitsByCountry", n = {UserDataStore.COUNTRY, UserDataStore.COUNTRY, "response", "mapper", "circuits", UserDataStore.COUNTRY, "response", "mapper", "circuits", UserDataStore.COUNTRY, "response", "mapper", "circuits", "localCircuits", "$this$forEach$iv", "element$iv", "circuit", "localCircuit", "$i$f$forEach", "$i$a$-forEach-CircuitsRepositoryImpl$fetchCircuitsByCountry$3", "$i$a$-let-CircuitsRepositoryImpl$fetchCircuitsByCountry$3$2"}, nl = {151, 163, 160, 172}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$8", "L$9", "I$0", "I$1", "I$2"}, v = 2)
    static final class C04171 extends ContinuationImpl {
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

        C04171(Continuation<? super C04171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CircuitsRepositoryImpl.this.fetchCircuitsByCountry(null, this);
        }
    }

    @Inject
    public CircuitsRepositoryImpl(CornerByCornerApi api, CircuitDao circuitDao, @ApplicationContext Context appContext) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(circuitDao, "circuitDao");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.api = api;
        this.circuitDao = circuitDao;
        this.appContext = appContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object downloadImage(String str, String str2, Continuation<? super Unit> continuation) {
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.connect();
            InputStream inputStream = httpURLConnection.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            FileOutputStream fileOutputStreamOpenFileOutput = this.appContext.openFileOutput(str2, 0);
            try {
                FileOutputStream fileOutputStream = fileOutputStreamOpenFileOutput;
                fileOutputStream.write(ByteStreamsKt.readBytes(inputStream));
                fileOutputStream.flush();
                fileOutputStream.close();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStreamOpenFileOutput, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStreamOpenFileOutput, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            Timber.INSTANCE.e(e);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.CircuitsRepositoryImpl$saveCircuits$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitsRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.CircuitsRepositoryImpl$saveCircuits$2", f = "CircuitsRepository.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {BLE.Interfaces.BLEOperationCallback.EVENT_ID_TRIP_DATA_B4, 111}, m = "invokeSuspend", n = {"mapper", "$this$forEach$iv", "element$iv", "it", "flag", "thumbnail", "flagFileName", "thumbFileName", "fileList", "$i$f$forEach", "$i$a$-forEach-CircuitsRepositoryImpl$saveCircuits$2$1", "mapper", "$this$forEach$iv", "element$iv", "it", "flag", "thumbnail", "flagFileName", "thumbFileName", "fileList", "$i$f$forEach", "$i$a$-forEach-CircuitsRepositoryImpl$saveCircuits$2$1"}, nl = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, 113}, s = {"L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$3", "L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$3"}, v = 2)
    static final class C04202 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Pair<Circuit, CircuitDetail>[] $data;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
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
        final /* synthetic */ CircuitsRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04202(Pair<Circuit, CircuitDetail>[] pairArr, CircuitsRepositoryImpl circuitsRepositoryImpl, Continuation<? super C04202> continuation) {
            super(2, continuation);
            this.$data = pairArr;
            this.this$0 = circuitsRepositoryImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C04202(this.$data, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04202) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0097  */
        /* JADX WARN: Code duplicated, block: B:14:0x010b  */
        /* JADX WARN: Code duplicated, block: B:17:0x013d  */
        /* JADX WARN: Code duplicated, block: B:22:0x016c  */
        /* JADX WARN: Code duplicated, block: B:25:0x01a2  */
        /* JADX WARN: Code duplicated, block: B:28:0x01ab  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x01a2 -> B:26:0x01a3). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x01ab -> B:27:0x01a4). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r35) {
            /*
                Method dump skipped, instruction units count: 497
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.piaggio.bike.data.repository.CircuitsRepositoryImpl.C04202.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.piaggio.bike.data.repository.CircuitsRepository
    public Object saveCircuits(Pair<Circuit, CircuitDetail>[] pairArr, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C04202(pairArr, this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.CircuitsRepositoryImpl$getAllLocalCircuits$2, reason: invalid class name */
    /* JADX INFO: compiled from: CircuitsRepository.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00020\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlin/Pair;", "Lcom/piaggio/bike/data/model/Circuit;", "Lcom/piaggio/bike/data/model/CircuitDetail;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.CircuitsRepositoryImpl$getAllLocalCircuits$2", f = "CircuitsRepository.kt", i = {0}, l = {125}, m = "invokeSuspend", n = {"mapper"}, nl = {WebSocketProtocol.PAYLOAD_SHORT}, s = {"L$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Pair<? extends Circuit, ? extends CircuitDetail>>>, Object> {
        Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CircuitsRepositoryImpl.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Pair<? extends Circuit, ? extends CircuitDetail>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<Pair<Circuit, CircuitDetail>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Pair<Circuit, CircuitDetail>>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CircuitEntityToModelMapper circuitEntityToModelMapper;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CircuitEntityToModelMapper circuitEntityToModelMapper2 = new CircuitEntityToModelMapper();
                this.L$0 = circuitEntityToModelMapper2;
                this.label = 1;
                Object all = CircuitsRepositoryImpl.this.circuitDao.getAll(this);
                if (all == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = all;
                circuitEntityToModelMapper = circuitEntityToModelMapper2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                circuitEntityToModelMapper = (CircuitEntityToModelMapper) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add((Pair) MapperKt.mapWith((CircuitEntity) it2.next(), circuitEntityToModelMapper));
            }
            return arrayList;
        }
    }

    @Override // com.piaggio.bike.data.repository.CircuitsRepository
    public Object getAllLocalCircuits(Continuation<? super List<Pair<Circuit, CircuitDetail>>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.CircuitsRepositoryImpl$getLocalCircuitsByCountry$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitsRepository.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00020\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlin/Pair;", "Lcom/piaggio/bike/data/model/Circuit;", "Lcom/piaggio/bike/data/model/CircuitDetail;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.CircuitsRepositoryImpl$getLocalCircuitsByCountry$2", f = "CircuitsRepository.kt", i = {0}, l = {133}, m = "invokeSuspend", n = {"mapper"}, nl = {134}, s = {"L$0"}, v = 2)
    static final class C04192 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Pair<? extends Circuit, ? extends CircuitDetail>>>, Object> {
        final /* synthetic */ String $country;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04192(String str, Continuation<? super C04192> continuation) {
            super(2, continuation);
            this.$country = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CircuitsRepositoryImpl.this.new C04192(this.$country, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Pair<? extends Circuit, ? extends CircuitDetail>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<Pair<Circuit, CircuitDetail>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Pair<Circuit, CircuitDetail>>> continuation) {
            return ((C04192) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CircuitEntityToModelMapper circuitEntityToModelMapper;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CircuitEntityToModelMapper circuitEntityToModelMapper2 = new CircuitEntityToModelMapper();
                this.L$0 = circuitEntityToModelMapper2;
                this.label = 1;
                Object byCountry = CircuitsRepositoryImpl.this.circuitDao.getByCountry(this.$country, this);
                if (byCountry == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = byCountry;
                circuitEntityToModelMapper = circuitEntityToModelMapper2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                circuitEntityToModelMapper = (CircuitEntityToModelMapper) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add((Pair) MapperKt.mapWith((CircuitEntity) it2.next(), circuitEntityToModelMapper));
            }
            return arrayList;
        }
    }

    @Override // com.piaggio.bike.data.repository.CircuitsRepository
    public Object getLocalCircuitsByCountry(String str, Continuation<? super List<Pair<Circuit, CircuitDetail>>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C04192(str, null), continuation);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.CircuitsRepositoryImpl$getLocalCircuitById$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitsRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/piaggio/bike/data/model/Circuit;", "Lcom/piaggio/bike/data/model/CircuitDetail;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.CircuitsRepositoryImpl$getLocalCircuitById$2", f = "CircuitsRepository.kt", i = {}, l = {140}, m = "invokeSuspend", n = {}, nl = {141}, s = {}, v = 2)
    static final class C04182 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Circuit, ? extends CircuitDetail>>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04182(String str, Continuation<? super C04182> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CircuitsRepositoryImpl.this.new C04182(this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Circuit, ? extends CircuitDetail>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<Circuit, CircuitDetail>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<Circuit, CircuitDetail>> continuation) {
            return ((C04182) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = CircuitsRepositoryImpl.this.circuitDao.getById(this.$id, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CircuitEntity circuitEntity = (CircuitEntity) obj;
            if (circuitEntity != null) {
                return MapperKt.mapWith(circuitEntity, new CircuitEntityToModelMapper());
            }
            return null;
        }
    }

    @Override // com.piaggio.bike.data.repository.CircuitsRepository
    public Object getLocalCircuitById(String str, Continuation<? super Pair<Circuit, CircuitDetail>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C04182(str, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0191  */
    /* JADX WARN: Code duplicated, block: B:54:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:61:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:63:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:66:0x0229  */
    /* JADX WARN: Code duplicated, block: B:68:0x022e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0235  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x0229 -> B:67:0x022a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x022e -> B:70:0x0238). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x0235 -> B:70:0x0238). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.piaggio.bike.data.repository.CircuitsRepository
    public java.lang.Object fetchCircuitsByCountry(java.lang.String r21, kotlin.coroutines.Continuation<? super java.util.List<com.piaggio.bike.data.model.Circuit>> r22) {
        /*
            Method dump skipped, instruction units count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.piaggio.bike.data.repository.CircuitsRepositoryImpl.fetchCircuitsByCountry(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.piaggio.bike.data.repository.CircuitsRepository
    public Object fetchCircuitDetail(Circuit circuit, Continuation<? super Pair<Circuit, CircuitDetail>> continuation) {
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
        Object objFetchCircuitDetail = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objFetchCircuitDetail);
            CornerByCornerApi cornerByCornerApi = this.api;
            String id = circuit.getId();
            anonymousClass1.L$0 = circuit;
            anonymousClass1.label = 1;
            objFetchCircuitDetail = cornerByCornerApi.fetchCircuitDetail(id, anonymousClass1);
            if (objFetchCircuitDetail != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Pair pair = (Pair) anonymousClass1.L$3;
            ResultKt.throwOnFailure(objFetchCircuitDetail);
            return pair;
        }
        circuit = (Circuit) anonymousClass1.L$0;
        ResultKt.throwOnFailure(objFetchCircuitDetail);
        FetchCircuitDetailResponse fetchCircuitDetailResponse = (FetchCircuitDetailResponse) objFetchCircuitDetail;
        CircuitDetail circuitDetail = (CircuitDetail) MapperKt.mapWith(fetchCircuitDetailResponse.getCircuitDetail(), new CircuitDetailResponseToModelMapper());
        circuit.setNeedUpdate(false);
        Pair<Circuit, CircuitDetail> pair2 = new Pair<>(circuit, circuitDetail);
        Pair<Circuit, CircuitDetail>[] pairArr = {pair2};
        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(circuit);
        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(fetchCircuitDetailResponse);
        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(circuitDetail);
        anonymousClass1.L$3 = pair2;
        anonymousClass1.label = 2;
        return saveCircuits(pairArr, anonymousClass1) == coroutine_suspended ? coroutine_suspended : pair2;
    }
}

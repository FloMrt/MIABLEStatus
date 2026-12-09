package com.piaggio.bike.data.repository;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.text.HtmlCompat;
import com.gigya.android.sdk.ui.plugin.PluginAuthEventDef;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.here.posclient.analytics.TrackerEvent;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.data.remote.api.service.SosApi;
import com.piaggio.bike.data.remote.entity.request.CreateSosConnectionRequest;
import com.piaggio.bike.data.remote.entity.request.CreateSosUserProfileRequest;
import com.piaggio.bike.data.remote.entity.request.LogoutSosUserProfileRequest;
import com.piaggio.bike.data.remote.entity.request.ReportFallRequest;
import com.piaggio.bike.data.remote.entity.request.TogglePrimaryConnectionRequest;
import com.piaggio.bike.data.remote.entity.response.SosConnectionEntity;
import com.piaggio.bike.data.remote.entity.response.SosConnectionEntityKt;
import com.piaggio.bike.data.remote.entity.response.SosEventEntity;
import com.piaggio.bike.data.remote.entity.response.SosEventEntityKt;
import com.piaggio.bike.database.dao.SosConnectionDao;
import com.piaggio.bike.ui.sos.model.SosConnection;
import com.piaggio.bike.ui.sos.model.SosEvent;
import com.piaggio.bike.ui.sos.model.SosUserProfile;
import com.yalantis.ucrop.UCrop;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.codec.binary.BaseNCodec;
import org.apache.commons.jexl2.parser.ParserConstants;
import retrofit2.Response;

/* JADX INFO: compiled from: SosRepository.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0014\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bH\u0016J\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0016JI\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0002\u0010\u0019J\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000fH\u0016J\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000fH\u0016J\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000fH\u0016J\u001e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000fH\u0016J0\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u000fH\u0016J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J:\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f2\b\u0010%\u001a\u0004\u0018\u00010\u000f2\b\u0010&\u001a\u0004\u0018\u00010\u000fH\u0016J>\u0010'\u001a\b\u0012\u0004\u0012\u00020#0\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\b\u0010%\u001a\u0004\u0018\u00010\u000f2\b\u0010&\u001a\u0004\u0018\u00010\u000fH\u0016J \u0010(\u001a\b\u0012\u0004\u0012\u00020#0\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010%\u001a\u0004\u0018\u00010\u000fH\u0016J.\u0010)\u001a\u00020*2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,2\u0006\u0010\u0015\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010.J\u0016\u0010/\u001a\u0002002\f\u00101\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016J\u0010\u00102\u001a\u0002002\u0006\u00103\u001a\u00020\rH\u0016J\u0010\u00104\u001a\u0002002\u0006\u0010\u001d\u001a\u00020\u000fH\u0016J\u0010\u00105\u001a\u0002002\u0006\u00103\u001a\u00020\rH\u0016J\u0010\u00106\u001a\u0002002\u0006\u00103\u001a\u00020\rH\u0016J\u0010\u00107\u001a\u0002002\u0006\u00103\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/piaggio/bike/data/repository/SosRepositoryImpl;", "Lcom/piaggio/bike/data/repository/SosRepository;", "sosApi", "Lcom/piaggio/bike/data/remote/api/service/SosApi;", "sosConnectionDao", "Lcom/piaggio/bike/database/dao/SosConnectionDao;", "gson", "Lcom/google/gson/Gson;", "<init>", "(Lcom/piaggio/bike/data/remote/api/service/SosApi;Lcom/piaggio/bike/database/dao/SosConnectionDao;Lcom/google/gson/Gson;)V", "getConnectionsRemote", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/piaggio/bike/ui/sos/model/SosConnection;", "brand", "", "observeConnectionsLocal", "getConnectionRemote", "email", PluginAuthEventDef.ADD_CONNECTION, "fullName", "phoneNumber", "relationship", "primaryContact", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lkotlinx/coroutines/flow/Flow;", "deleteConnection", "id", "acceptConnection", "connectionId", "declineConnection", "markSafe", "fallId", "togglePrimaryConnection", "getSosUserProfile", "Lcom/piaggio/bike/ui/sos/model/SosUserProfile;", "createSosUserProfile", "playerId", "preferredLanguage", "updateSosUserProfile", "logoutSosUserProfile", "reportFall", "Lcom/piaggio/bike/ui/sos/model/SosEvent;", "lat", "", "lng", "(Ljava/lang/String;DDLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertConnectionsLocal", "", "sosConnections", "insertConnectionLocal", "connection", "deleteConnectionLocal", "acceptConnectionLocal", "declineConnectionLocal", "togglePrimaryConnectionLocal", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SosRepositoryImpl implements SosRepository {
    private final Gson gson;
    private final SosApi sosApi;
    private final SosConnectionDao sosConnectionDao;

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.SosRepositoryImpl$reportFall$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosRepository.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.SosRepositoryImpl", f = "SosRepository.kt", i = {0, 0, 0, 0, 0}, l = {170}, m = "reportFall", n = {"brand", "phoneNumber", "request", "lat", "lng"}, nl = {171}, s = {"L$0", "L$1", "L$2", "D$0", "D$1"}, v = 2)
    static final class C04321 extends ContinuationImpl {
        double D$0;
        double D$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C04321(Continuation<? super C04321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SosRepositoryImpl.this.reportFall(null, 0.0d, 0.0d, null, this);
        }
    }

    @Inject
    public SosRepositoryImpl(SosApi sosApi, SosConnectionDao sosConnectionDao, Gson gson) {
        Intrinsics.checkNotNullParameter(sosApi, "sosApi");
        Intrinsics.checkNotNullParameter(sosConnectionDao, "sosConnectionDao");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.sosApi = sosApi;
        this.sosConnectionDao = sosConnectionDao;
        this.gson = gson;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.SosRepositoryImpl$getConnectionsRemote$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/piaggio/bike/ui/sos/model/SosConnection;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.SosRepositoryImpl$getConnectionsRemote$1", f = "SosRepository.kt", i = {0, 1, 1}, l = {30, 31}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "connections"}, nl = {247, 32}, s = {"L$0", "L$0", "L$1"}, v = 2)
    static final class C04281 extends SuspendLambda implements Function2<FlowCollector<? super List<? extends SosConnection>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $brand;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04281(String str, Continuation<? super C04281> continuation) {
            super(2, continuation);
            this.$brand = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04281 c04281 = SosRepositoryImpl.this.new C04281(this.$brand, continuation);
            c04281.L$0 = obj;
            return c04281;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends SosConnection>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super List<SosConnection>>) flowCollector, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super List<SosConnection>> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04281) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x007d, code lost:
        
            if (r0.emit(r2, r6) == r1) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = flowCollector;
                this.label = 1;
                obj = SosRepositoryImpl.this.sosApi.getConnections(this.$brand, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                arrayList.add(SosConnectionEntityKt.toDomain((SosConnectionEntity) it2.next()));
            }
            ArrayList arrayList2 = arrayList;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList2);
            this.label = 2;
        }
    }

    @Override // com.piaggio.bike.data.repository.SosRepository
    public Flow<List<SosConnection>> getConnectionsRemote(String brand) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        return FlowKt.flow(new C04281(brand, null));
    }

    @Override // com.piaggio.bike.data.repository.SosRepository
    public Flow<List<SosConnection>> observeConnectionsLocal() {
        final Flow<List<com.piaggio.bike.database.entities.SosConnectionEntity>> flowObserveAll = this.sosConnectionDao.observeAll();
        return (Flow) new Flow<List<? extends SosConnection>>() { // from class: com.piaggio.bike.data.repository.SosRepositoryImpl$observeConnectionsLocal$$inlined$map$1

            /* JADX INFO: renamed from: com.piaggio.bike.data.repository.SosRepositoryImpl$observeConnectionsLocal$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.data.repository.SosRepositoryImpl$observeConnectionsLocal$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.data.repository.SosRepositoryImpl$observeConnectionsLocal$$inlined$map$1$2", f = "SosRepository.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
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
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        List list = (List) obj;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(SosConnection.INSTANCE.convertFromDatabaseEntity((com.piaggio.bike.database.entities.SosConnectionEntity) it2.next()));
                        }
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(arrayList, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = anonymousClass1.I$0;
                        Object obj3 = anonymousClass1.L$2;
                        Object obj4 = anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super List<? extends SosConnection>> flowCollector, Continuation continuation) {
                Object objCollect = flowObserveAll.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.SosRepositoryImpl$getConnectionRemote$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/piaggio/bike/ui/sos/model/SosConnection;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.SosRepositoryImpl$getConnectionRemote$1", f = "SosRepository.kt", i = {0, 1, 1}, l = {47, 48}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "connection"}, nl = {48, 49}, s = {"L$0", "L$0", "L$1"}, v = 2)
    static final class C04271 extends SuspendLambda implements Function2<FlowCollector<? super SosConnection>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $brand;
        final /* synthetic */ String $email;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04271(String str, String str2, Continuation<? super C04271> continuation) {
            super(2, continuation);
            this.$brand = str;
            this.$email = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04271 c04271 = SosRepositoryImpl.this.new C04271(this.$brand, this.$email, continuation);
            c04271.L$0 = obj;
            return c04271;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super SosConnection> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04271) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x005c, code lost:
        
            if (r0.emit(r8, r7) == r1) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = flowCollector;
                this.label = 1;
                obj = SosRepositoryImpl.this.sosApi.getConnection(this.$brand, this.$email, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            SosConnection domain = SosConnectionEntityKt.toDomain((SosConnectionEntity) obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(domain);
            this.label = 2;
        }
    }

    @Override // com.piaggio.bike.data.repository.SosRepository
    public Flow<SosConnection> getConnectionRemote(String brand, String email) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(email, "email");
        return FlowKt.flow(new C04271(brand, email, null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.SosRepositoryImpl$addConnection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/piaggio/bike/ui/sos/model/SosConnection;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.SosRepositoryImpl$addConnection$1", f = "SosRepository.kt", i = {0, 0, 1, 1, 1}, l = {55, ParserConstants.IDENTIFIER}, m = "invokeSuspend", n = {"$this$flow", "request", "$this$flow", "request", "sosConnection"}, nl = {ParserConstants.IDENTIFIER, ParserConstants.LETTER}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"}, v = 2)
    static final class C04231 extends SuspendLambda implements Function2<FlowCollector<? super SosConnection>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $brand;
        final /* synthetic */ String $email;
        final /* synthetic */ String $fullName;
        final /* synthetic */ String $phoneNumber;
        final /* synthetic */ Boolean $primaryContact;
        final /* synthetic */ String $relationship;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ SosRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04231(String str, String str2, String str3, String str4, Boolean bool, SosRepositoryImpl sosRepositoryImpl, String str5, Continuation<? super C04231> continuation) {
            super(2, continuation);
            this.$email = str;
            this.$fullName = str2;
            this.$phoneNumber = str3;
            this.$relationship = str4;
            this.$primaryContact = bool;
            this.this$0 = sosRepositoryImpl;
            this.$brand = str5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04231 c04231 = new C04231(this.$email, this.$fullName, this.$phoneNumber, this.$relationship, this.$primaryContact, this.this$0, this.$brand, continuation);
            c04231.L$0 = obj;
            return c04231;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super SosConnection> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04231) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0080, code lost:
        
            if (r0.emit(r13, r12) == r1) goto L16;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CreateSosConnectionRequest createSosConnectionRequest;
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CreateSosConnectionRequest createSosConnectionRequest2 = new CreateSosConnectionRequest(this.$email, this.$fullName, "", this.$phoneNumber, this.$relationship, this.$primaryContact);
                this.L$0 = flowCollector;
                this.L$1 = SpillingKt.nullOutSpilledVariable(createSosConnectionRequest2);
                this.label = 1;
                obj = this.this$0.sosApi.createConnection(this.$brand, createSosConnectionRequest2, this);
                if (obj != coroutine_suspended) {
                    createSosConnectionRequest = createSosConnectionRequest2;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                createSosConnectionRequest = (CreateSosConnectionRequest) this.L$1;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            SosConnection domain = SosConnectionEntityKt.toDomain((SosConnectionEntity) obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(createSosConnectionRequest);
            this.L$2 = SpillingKt.nullOutSpilledVariable(domain);
            this.label = 2;
        }
    }

    @Override // com.piaggio.bike.data.repository.SosRepository
    public Flow<SosConnection> addConnection(String brand, String fullName, String email, String phoneNumber, String relationship, Boolean primaryContact) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(email, "email");
        return FlowKt.flow(new C04231(email, fullName, phoneNumber, relationship, primaryContact, this, brand, null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.SosRepositoryImpl$deleteConnection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.SosRepositoryImpl$deleteConnection$1", f = "SosRepository.kt", i = {0, 1, 1}, l = {ParserConstants.STRING_LITERAL, HtmlCompat.FROM_HTML_MODE_COMPACT}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "response"}, nl = {HtmlCompat.FROM_HTML_MODE_COMPACT, 64}, s = {"L$0", "L$0", "L$1"}, v = 2)
    static final class C04261 extends SuspendLambda implements Function2<FlowCollector<? super Boolean>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $brand;
        final /* synthetic */ String $id;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04261(String str, String str2, Continuation<? super C04261> continuation) {
            super(2, continuation);
            this.$brand = str;
            this.$id = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04261 c04261 = SosRepositoryImpl.this.new C04261(this.$brand, this.$id, continuation);
            c04261.L$0 = obj;
            return c04261;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Boolean> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04261) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0060, code lost:
        
            if (r0.emit(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8.isSuccessful()), r7) == r1) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = flowCollector;
                this.label = 1;
                obj = SosRepositoryImpl.this.sosApi.deleteConnection(this.$brand, this.$id, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            Response response = (Response) obj;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(response);
            this.label = 2;
        }
    }

    @Override // com.piaggio.bike.data.repository.SosRepository
    public Flow<Boolean> deleteConnection(String brand, String id) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(id, "id");
        return FlowKt.flow(new C04261(brand, id, null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.SosRepositoryImpl$acceptConnection$1, reason: invalid class name */
    /* JADX INFO: compiled from: SosRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.SosRepositoryImpl$acceptConnection$1", f = "SosRepository.kt", i = {0, 1}, l = {UCrop.REQUEST_CROP, 70}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, nl = {70, 71}, s = {"L$0", "L$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super Boolean>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $brand;
        final /* synthetic */ String $connectionId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$brand = str;
            this.$connectionId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = SosRepositoryImpl.this.new AnonymousClass1(this.$brand, this.$connectionId, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Boolean> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
        
            if (r0.emit(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(true), r7) == r1) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = flowCollector;
                this.label = 1;
                if (SosRepositoryImpl.this.sosApi.acceptConnection(this.$brand, this.$connectionId, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.label = 2;
        }
    }

    @Override // com.piaggio.bike.data.repository.SosRepository
    public Flow<Boolean> acceptConnection(String brand, String connectionId) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(connectionId, "connectionId");
        return FlowKt.flow(new AnonymousClass1(brand, connectionId, null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.SosRepositoryImpl$declineConnection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.SosRepositoryImpl$declineConnection$1", f = "SosRepository.kt", i = {0, 1}, l = {BaseNCodec.MIME_CHUNK_SIZE, 77}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, nl = {77, 78}, s = {"L$0", "L$0"}, v = 2)
    static final class C04251 extends SuspendLambda implements Function2<FlowCollector<? super Boolean>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $brand;
        final /* synthetic */ String $connectionId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04251(String str, String str2, Continuation<? super C04251> continuation) {
            super(2, continuation);
            this.$brand = str;
            this.$connectionId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04251 c04251 = SosRepositoryImpl.this.new C04251(this.$brand, this.$connectionId, continuation);
            c04251.L$0 = obj;
            return c04251;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Boolean> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04251) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
        
            if (r0.emit(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(true), r7) == r1) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = flowCollector;
                this.label = 1;
                if (SosRepositoryImpl.this.sosApi.declineConnection(this.$brand, this.$connectionId, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.label = 2;
        }
    }

    @Override // com.piaggio.bike.data.repository.SosRepository
    public Flow<Boolean> declineConnection(String brand, String connectionId) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(connectionId, "connectionId");
        return FlowKt.flow(new C04251(brand, connectionId, null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.SosRepositoryImpl$markSafe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.SosRepositoryImpl$markSafe$1", f = "SosRepository.kt", i = {0, 1}, l = {83, 84}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, nl = {84, 85}, s = {"L$0", "L$0"}, v = 2)
    static final class C04311 extends SuspendLambda implements Function2<FlowCollector<? super Boolean>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $brand;
        final /* synthetic */ String $fallId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04311(String str, String str2, Continuation<? super C04311> continuation) {
            super(2, continuation);
            this.$brand = str;
            this.$fallId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04311 c04311 = SosRepositoryImpl.this.new C04311(this.$brand, this.$fallId, continuation);
            c04311.L$0 = obj;
            return c04311;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Boolean> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04311) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
        
            if (r0.emit(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(true), r7) == r1) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = flowCollector;
                this.label = 1;
                if (SosRepositoryImpl.this.sosApi.markSafe(this.$brand, this.$fallId, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.label = 2;
        }
    }

    @Override // com.piaggio.bike.data.repository.SosRepository
    public Flow<Boolean> markSafe(String brand, String fallId) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(fallId, "fallId");
        return FlowKt.flow(new C04311(brand, fallId, null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.SosRepositoryImpl$togglePrimaryConnection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/piaggio/bike/ui/sos/model/SosConnection;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.SosRepositoryImpl$togglePrimaryConnection$1", f = "SosRepository.kt", i = {0, 0, 1, 1, 1}, l = {UCrop.RESULT_ERROR, 97}, m = "invokeSuspend", n = {"$this$flow", "request", "$this$flow", "request", "sosConnection"}, nl = {247, 98}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"}, v = 2)
    static final class C04331 extends SuspendLambda implements Function2<FlowCollector<? super SosConnection>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $brand;
        final /* synthetic */ String $connectionId;
        final /* synthetic */ String $phoneNumber;
        final /* synthetic */ boolean $primaryContact;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ SosRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04331(String str, boolean z, SosRepositoryImpl sosRepositoryImpl, String str2, String str3, Continuation<? super C04331> continuation) {
            super(2, continuation);
            this.$phoneNumber = str;
            this.$primaryContact = z;
            this.this$0 = sosRepositoryImpl;
            this.$brand = str2;
            this.$connectionId = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04331 c04331 = new C04331(this.$phoneNumber, this.$primaryContact, this.this$0, this.$brand, this.$connectionId, continuation);
            c04331.L$0 = obj;
            return c04331;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super SosConnection> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04331) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0096, code lost:
        
            if (r0.emit(r10, r9) == r1) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            TogglePrimaryConnectionRequest togglePrimaryConnectionRequest;
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                togglePrimaryConnectionRequest = new TogglePrimaryConnectionRequest(this.$phoneNumber, this.$primaryContact);
                this.L$0 = flowCollector;
                this.L$1 = SpillingKt.nullOutSpilledVariable(togglePrimaryConnectionRequest);
                this.label = 1;
                obj = this.this$0.sosApi.togglePrimaryConnection(this.$brand, this.$connectionId, togglePrimaryConnectionRequest, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                togglePrimaryConnectionRequest = (TogglePrimaryConnectionRequest) this.L$1;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            String str = this.$connectionId;
            for (SosConnectionEntity sosConnectionEntity : (Iterable) obj) {
                if (Intrinsics.areEqual(sosConnectionEntity.getId(), str)) {
                    SosConnection domain = SosConnectionEntityKt.toDomain(sosConnectionEntity);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(togglePrimaryConnectionRequest);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(domain);
                    this.label = 2;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
    }

    @Override // com.piaggio.bike.data.repository.SosRepository
    public Flow<SosConnection> togglePrimaryConnection(String brand, String connectionId, boolean primaryContact, String phoneNumber) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(connectionId, "connectionId");
        return FlowKt.flow(new C04331(phoneNumber, primaryContact, this, brand, connectionId, null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.SosRepositoryImpl$getSosUserProfile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/piaggio/bike/ui/sos/model/SosUserProfile;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.SosRepositoryImpl$getSosUserProfile$1", f = "SosRepository.kt", i = {0, 0, 1, 1}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, 113}, m = "invokeSuspend", n = {"$this$flow", "currentSosProfile", "$this$flow", "currentSosProfile"}, nl = {111, 114}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 2)
    static final class C04291 extends SuspendLambda implements Function2<FlowCollector<? super SosUserProfile>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $brand;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04291(String str, Continuation<? super C04291> continuation) {
            super(2, continuation);
            this.$brand = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04291 c04291 = SosRepositoryImpl.this.new C04291(this.$brand, continuation);
            c04291.L$0 = obj;
            return c04291;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super SosUserProfile> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04291) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x007a, code lost:
        
            if (r8 == r1) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x00a3, code lost:
        
            if (r0.emit(r8, r7) == r1) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            SosUserProfile sosUserProfile;
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String sosUserProfile2 = PersistentPreferences.INSTANCE.getSosUserProfile();
                if (sosUserProfile2 == null || sosUserProfile2.length() == 0) {
                    sosUserProfile = null;
                } else {
                    Gson gson = SosRepositoryImpl.this.gson;
                    String sosUserProfile3 = PersistentPreferences.INSTANCE.getSosUserProfile();
                    Intrinsics.checkNotNull(sosUserProfile3);
                    sosUserProfile = (SosUserProfile) gson.fromJson(sosUserProfile3, new TypeToken<SosUserProfile>() { // from class: com.piaggio.bike.data.repository.SosRepositoryImpl$getSosUserProfile$1$invokeSuspend$$inlined$fromJson$1
                    }.getType());
                }
                if (sosUserProfile == null) {
                    this.L$0 = flowCollector;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(sosUserProfile);
                    this.label = 1;
                    obj = SosRepositoryImpl.this.sosApi.getSosUserProfile(this.$brand, this);
                } else {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(sosUserProfile);
                    this.label = 2;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            sosUserProfile = (SosUserProfile) obj;
            PersistentPreferences.INSTANCE.setSosUserProfile(SosRepositoryImpl.this.gson.toJson(sosUserProfile));
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(sosUserProfile);
            this.label = 2;
        }
    }

    @Override // com.piaggio.bike.data.repository.SosRepository
    public Flow<SosUserProfile> getSosUserProfile(String brand) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        return FlowKt.flow(new C04291(brand, null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.SosRepositoryImpl$createSosUserProfile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/piaggio/bike/ui/sos/model/SosUserProfile;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.SosRepositoryImpl$createSosUserProfile$1", f = "SosRepository.kt", i = {0, 0, 1, 1, 1}, l = {WebSocketProtocol.PAYLOAD_SHORT, TrackerEvent.PositioningOfflineOutdoor}, m = "invokeSuspend", n = {"$this$flow", "request", "$this$flow", "request", "sosUserProfile"}, nl = {129, 132}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"}, v = 2)
    static final class C04241 extends SuspendLambda implements Function2<FlowCollector<? super SosUserProfile>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $brand;
        final /* synthetic */ String $email;
        final /* synthetic */ String $fullName;
        final /* synthetic */ String $playerId;
        final /* synthetic */ String $preferredLanguage;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ SosRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04241(String str, String str2, String str3, String str4, SosRepositoryImpl sosRepositoryImpl, String str5, Continuation<? super C04241> continuation) {
            super(2, continuation);
            this.$email = str;
            this.$fullName = str2;
            this.$playerId = str3;
            this.$preferredLanguage = str4;
            this.this$0 = sosRepositoryImpl;
            this.$brand = str5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04241 c04241 = new C04241(this.$email, this.$fullName, this.$playerId, this.$preferredLanguage, this.this$0, this.$brand, continuation);
            c04241.L$0 = obj;
            return c04241;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super SosUserProfile> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04241) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0086, code lost:
        
            if (r0.emit(r9, r8) == r1) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CreateSosUserProfileRequest createSosUserProfileRequest;
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                createSosUserProfileRequest = new CreateSosUserProfileRequest(this.$email, this.$fullName, this.$playerId, this.$preferredLanguage);
                this.L$0 = flowCollector;
                this.L$1 = SpillingKt.nullOutSpilledVariable(createSosUserProfileRequest);
                this.label = 1;
                obj = this.this$0.sosApi.createSosUserProfile(this.$brand, createSosUserProfileRequest, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                createSosUserProfileRequest = (CreateSosUserProfileRequest) this.L$1;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            SosUserProfile sosUserProfile = (SosUserProfile) obj;
            PersistentPreferences.INSTANCE.setSosUserProfile(this.this$0.gson.toJson(sosUserProfile));
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(createSosUserProfileRequest);
            this.L$2 = SpillingKt.nullOutSpilledVariable(sosUserProfile);
            this.label = 2;
        }
    }

    @Override // com.piaggio.bike.data.repository.SosRepository
    public Flow<SosUserProfile> createSosUserProfile(String brand, String email, String fullName, String playerId, String preferredLanguage) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        return FlowKt.flow(new C04241(email, fullName, playerId, preferredLanguage, this, brand, null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.SosRepositoryImpl$updateSosUserProfile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/piaggio/bike/ui/sos/model/SosUserProfile;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.SosRepositoryImpl$updateSosUserProfile$1", f = "SosRepository.kt", i = {0, 0, 1, 1, 1}, l = {144, 149}, m = "invokeSuspend", n = {"$this$flow", "request", "$this$flow", "request", "sosUserProfile"}, nl = {147, 150}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"}, v = 2)
    static final class C04341 extends SuspendLambda implements Function2<FlowCollector<? super SosUserProfile>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $brand;
        final /* synthetic */ String $email;
        final /* synthetic */ String $fullName;
        final /* synthetic */ String $playerId;
        final /* synthetic */ String $preferredLanguage;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ SosRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04341(String str, String str2, String str3, String str4, SosRepositoryImpl sosRepositoryImpl, String str5, Continuation<? super C04341> continuation) {
            super(2, continuation);
            this.$email = str;
            this.$fullName = str2;
            this.$playerId = str3;
            this.$preferredLanguage = str4;
            this.this$0 = sosRepositoryImpl;
            this.$brand = str5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04341 c04341 = new C04341(this.$email, this.$fullName, this.$playerId, this.$preferredLanguage, this.this$0, this.$brand, continuation);
            c04341.L$0 = obj;
            return c04341;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super SosUserProfile> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04341) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0086, code lost:
        
            if (r0.emit(r9, r8) == r1) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CreateSosUserProfileRequest createSosUserProfileRequest;
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                createSosUserProfileRequest = new CreateSosUserProfileRequest(this.$email, this.$fullName, this.$playerId, this.$preferredLanguage);
                this.L$0 = flowCollector;
                this.L$1 = SpillingKt.nullOutSpilledVariable(createSosUserProfileRequest);
                this.label = 1;
                obj = this.this$0.sosApi.updateSosUserProfile(this.$brand, createSosUserProfileRequest, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                createSosUserProfileRequest = (CreateSosUserProfileRequest) this.L$1;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            SosUserProfile sosUserProfile = (SosUserProfile) obj;
            PersistentPreferences.INSTANCE.setSosUserProfile(this.this$0.gson.toJson(sosUserProfile));
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(createSosUserProfileRequest);
            this.L$2 = SpillingKt.nullOutSpilledVariable(sosUserProfile);
            this.label = 2;
        }
    }

    @Override // com.piaggio.bike.data.repository.SosRepository
    public Flow<SosUserProfile> updateSosUserProfile(String brand, String email, String fullName, String playerId, String preferredLanguage) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        return FlowKt.flow(new C04341(email, fullName, playerId, preferredLanguage, this, brand, null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.SosRepositoryImpl$logoutSosUserProfile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/piaggio/bike/ui/sos/model/SosUserProfile;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.SosRepositoryImpl$logoutSosUserProfile$1", f = "SosRepository.kt", i = {0, 0, 1, 1, 1}, l = {159, 164}, m = "invokeSuspend", n = {"$this$flow", "request", "$this$flow", "request", "sosUserProfile"}, nl = {162, 165}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"}, v = 2)
    static final class C04301 extends SuspendLambda implements Function2<FlowCollector<? super SosUserProfile>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $brand;
        final /* synthetic */ String $playerId;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ SosRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04301(String str, SosRepositoryImpl sosRepositoryImpl, String str2, Continuation<? super C04301> continuation) {
            super(2, continuation);
            this.$playerId = str;
            this.this$0 = sosRepositoryImpl;
            this.$brand = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04301 c04301 = new C04301(this.$playerId, this.this$0, this.$brand, continuation);
            c04301.L$0 = obj;
            return c04301;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super SosUserProfile> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04301) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0078, code lost:
        
            if (r0.emit(r9, r8) == r1) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            LogoutSosUserProfileRequest logoutSosUserProfileRequest;
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                logoutSosUserProfileRequest = new LogoutSosUserProfileRequest(this.$playerId);
                this.L$0 = flowCollector;
                this.L$1 = SpillingKt.nullOutSpilledVariable(logoutSosUserProfileRequest);
                this.label = 1;
                obj = this.this$0.sosApi.logout(this.$brand, logoutSosUserProfileRequest, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                logoutSosUserProfileRequest = (LogoutSosUserProfileRequest) this.L$1;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            SosUserProfile sosUserProfile = (SosUserProfile) obj;
            PersistentPreferences.INSTANCE.setSosUserProfile("");
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(logoutSosUserProfileRequest);
            this.L$2 = SpillingKt.nullOutSpilledVariable(sosUserProfile);
            this.label = 2;
        }
    }

    @Override // com.piaggio.bike.data.repository.SosRepository
    public Flow<SosUserProfile> logoutSosUserProfile(String brand, String playerId) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        return FlowKt.flow(new C04301(playerId, this, brand, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Override // com.piaggio.bike.data.repository.SosRepository
    public Object reportFall(String str, double d, double d2, String str2, Continuation<? super SosEvent> continuation) {
        C04321 c04321;
        if (continuation instanceof C04321) {
            c04321 = (C04321) continuation;
            if ((c04321.label & Integer.MIN_VALUE) != 0) {
                c04321.label -= Integer.MIN_VALUE;
            } else {
                c04321 = new C04321(continuation);
            }
        } else {
            c04321 = new C04321(continuation);
        }
        Object objReportFall = c04321.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c04321.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objReportFall);
            ReportFallRequest reportFallRequest = new ReportFallRequest(str, d, d2, str2);
            SosApi sosApi = this.sosApi;
            c04321.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c04321.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            c04321.L$2 = SpillingKt.nullOutSpilledVariable(reportFallRequest);
            c04321.D$0 = d;
            c04321.D$1 = d2;
            c04321.label = 1;
            objReportFall = sosApi.reportFall(str, reportFallRequest, c04321);
            if (objReportFall == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            double d3 = c04321.D$1;
            double d4 = c04321.D$0;
            ResultKt.throwOnFailure(objReportFall);
        }
        return SosEventEntityKt.toDomain((SosEventEntity) CollectionsKt.first((List) objReportFall));
    }

    @Override // com.piaggio.bike.data.repository.SosRepository
    public void insertConnectionsLocal(List<SosConnection> sosConnections) {
        Intrinsics.checkNotNullParameter(sosConnections, "sosConnections");
        List<SosConnection> list = sosConnections;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(SosConnection.INSTANCE.convertToDatabaseEntity((SosConnection) it2.next()));
        }
        this.sosConnectionDao.replace(arrayList);
    }

    @Override // com.piaggio.bike.data.repository.SosRepository
    public void insertConnectionLocal(SosConnection connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        this.sosConnectionDao.insertOrUpdate(SosConnection.INSTANCE.convertToDatabaseEntity(connection));
    }

    @Override // com.piaggio.bike.data.repository.SosRepository
    public void deleteConnectionLocal(String connectionId) {
        Intrinsics.checkNotNullParameter(connectionId, "connectionId");
        this.sosConnectionDao.deleteById(connectionId);
    }

    @Override // com.piaggio.bike.data.repository.SosRepository
    public void acceptConnectionLocal(SosConnection connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        com.piaggio.bike.database.entities.SosConnectionEntity sosConnectionEntityConvertToDatabaseEntity = SosConnection.INSTANCE.convertToDatabaseEntity(connection);
        sosConnectionEntityConvertToDatabaseEntity.setStatus(SosConnection.Status.Accepted.INSTANCE.getValue());
        this.sosConnectionDao.insertOrUpdate(sosConnectionEntityConvertToDatabaseEntity);
    }

    @Override // com.piaggio.bike.data.repository.SosRepository
    public void declineConnectionLocal(SosConnection connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        SosConnectionDao sosConnectionDao = this.sosConnectionDao;
        String id = connection.getId();
        Intrinsics.checkNotNull(id);
        sosConnectionDao.deleteById(id);
    }

    @Override // com.piaggio.bike.data.repository.SosRepository
    public void togglePrimaryConnectionLocal(SosConnection connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        this.sosConnectionDao.insertOrUpdate(SosConnection.INSTANCE.convertToDatabaseEntity(connection));
    }
}

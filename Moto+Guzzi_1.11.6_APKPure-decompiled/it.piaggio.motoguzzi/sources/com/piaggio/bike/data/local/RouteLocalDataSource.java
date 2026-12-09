package com.piaggio.bike.data.local;

import com.piaggio.bike.data.gpx.model.Route;
import com.piaggio.bike.database.dao.RouteDao;
import com.piaggio.bike.database.entities.RouteEntity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteLocalDataSource.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ \u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000fJ\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u00112\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u0012J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u0012J\"\u0010\u0018\u001a\u00020\u00072\u0012\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\u001a\"\u00020\tH\u0086@¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/piaggio/bike/data/local/RouteLocalDataSource;", "Lcom/piaggio/bike/data/local/BaseLocalDataSource;", "routeDao", "Lcom/piaggio/bike/database/dao/RouteDao;", "<init>", "(Lcom/piaggio/bike/database/dao/RouteDao;)V", "insertRoute", "", "route", "Lcom/piaggio/bike/data/gpx/model/Route;", "(Lcom/piaggio/bike/data/gpx/model/Route;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRouteById", "userId", "", "routeId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRoutes", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNextDisplayOrder", "", "getOngoingRoute", "deleteRoute", "id", "updateRoute", "routes", "", "([Lcom/piaggio/bike/data/gpx/model/Route;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RouteLocalDataSource extends BaseLocalDataSource {
    private final RouteDao routeDao;

    /* JADX INFO: renamed from: com.piaggio.bike.data.local.RouteLocalDataSource$getNextDisplayOrder$1, reason: invalid class name */
    /* JADX INFO: compiled from: RouteLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.local.RouteLocalDataSource", f = "RouteLocalDataSource.kt", i = {0}, l = {30}, m = "getNextDisplayOrder", n = {"userId"}, nl = {31}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RouteLocalDataSource.this.getNextDisplayOrder(null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.local.RouteLocalDataSource$getOngoingRoute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RouteLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.local.RouteLocalDataSource", f = "RouteLocalDataSource.kt", i = {0}, l = {35}, m = "getOngoingRoute", n = {"userId"}, nl = {36}, s = {"L$0"}, v = 2)
    static final class C04011 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C04011(Continuation<? super C04011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RouteLocalDataSource.this.getOngoingRoute(null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.local.RouteLocalDataSource$getRouteById$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RouteLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.local.RouteLocalDataSource", f = "RouteLocalDataSource.kt", i = {0, 0}, l = {18}, m = "getRouteById", n = {"userId", "routeId"}, nl = {19}, s = {"L$0", "L$1"}, v = 2)
    static final class C04021 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C04021(Continuation<? super C04021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RouteLocalDataSource.this.getRouteById(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.local.RouteLocalDataSource$getRoutes$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RouteLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.local.RouteLocalDataSource", f = "RouteLocalDataSource.kt", i = {0}, l = {23}, m = "getRoutes", n = {"userId"}, nl = {24}, s = {"L$0"}, v = 2)
    static final class C04031 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C04031(Continuation<? super C04031> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RouteLocalDataSource.this.getRoutes(null, this);
        }
    }

    @Inject
    public RouteLocalDataSource(RouteDao routeDao) {
        Intrinsics.checkNotNullParameter(routeDao, "routeDao");
        this.routeDao = routeDao;
    }

    public final Object insertRoute(Route route, Continuation<? super Unit> continuation) {
        Object objInsertOrUpdateAsync = this.routeDao.insertOrUpdateAsync(new RouteEntity[]{RouteLocalDataSourceKt.toEntity(route)}, continuation);
        return objInsertOrUpdateAsync == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsertOrUpdateAsync : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object getRouteById(String str, String str2, Continuation<? super Route> continuation) {
        C04021 c04021;
        if (continuation instanceof C04021) {
            c04021 = (C04021) continuation;
            if ((c04021.label & Integer.MIN_VALUE) != 0) {
                c04021.label -= Integer.MIN_VALUE;
            } else {
                c04021 = new C04021(continuation);
            }
        } else {
            c04021 = new C04021(continuation);
        }
        Object objQuery = c04021.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c04021.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objQuery);
            RouteDao routeDao = this.routeDao;
            c04021.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c04021.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            c04021.label = 1;
            objQuery = routeDao.query(str, str2, c04021);
            if (objQuery == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objQuery);
        }
        RouteEntity routeEntity = (RouteEntity) CollectionsKt.firstOrNull((List) objQuery);
        if (routeEntity != null) {
            return RouteLocalDataSourceKt.toDomain(routeEntity);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object getRoutes(String str, Continuation<? super List<Route>> continuation) {
        C04031 c04031;
        if (continuation instanceof C04031) {
            c04031 = (C04031) continuation;
            if ((c04031.label & Integer.MIN_VALUE) != 0) {
                c04031.label -= Integer.MIN_VALUE;
            } else {
                c04031 = new C04031(continuation);
            }
        } else {
            c04031 = new C04031(continuation);
        }
        Object objQueryAll = c04031.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c04031.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objQueryAll);
            RouteDao routeDao = this.routeDao;
            c04031.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c04031.label = 1;
            objQueryAll = routeDao.queryAll(str, c04031);
            if (objQueryAll == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objQueryAll);
        }
        List list = (List) objQueryAll;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(RouteLocalDataSourceKt.toDomain((RouteEntity) it2.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object getNextDisplayOrder(String str, Continuation<? super Integer> continuation) {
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
        Object objQueryCurrentDisplayOrder = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objQueryCurrentDisplayOrder);
            RouteDao routeDao = this.routeDao;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.label = 1;
            objQueryCurrentDisplayOrder = routeDao.queryCurrentDisplayOrder(str, anonymousClass1);
            if (objQueryCurrentDisplayOrder == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objQueryCurrentDisplayOrder);
        }
        Integer num = (Integer) objQueryCurrentDisplayOrder;
        return Boxing.boxInt((num != null ? num.intValue() : -1) + 1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object getOngoingRoute(String str, Continuation<? super Route> continuation) {
        C04011 c04011;
        if (continuation instanceof C04011) {
            c04011 = (C04011) continuation;
            if ((c04011.label & Integer.MIN_VALUE) != 0) {
                c04011.label -= Integer.MIN_VALUE;
            } else {
                c04011 = new C04011(continuation);
            }
        } else {
            c04011 = new C04011(continuation);
        }
        Object objQueryOngoingRoute = c04011.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c04011.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objQueryOngoingRoute);
            RouteDao routeDao = this.routeDao;
            c04011.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c04011.label = 1;
            objQueryOngoingRoute = routeDao.queryOngoingRoute(str, c04011);
            if (objQueryOngoingRoute == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objQueryOngoingRoute);
        }
        RouteEntity routeEntity = (RouteEntity) CollectionsKt.firstOrNull((List) objQueryOngoingRoute);
        if (routeEntity != null) {
            return RouteLocalDataSourceKt.toDomain(routeEntity);
        }
        return null;
    }

    public final Object deleteRoute(String str, Continuation<? super Unit> continuation) {
        Object objDelete = this.routeDao.delete(str, continuation);
        return objDelete == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDelete : Unit.INSTANCE;
    }

    public final Object updateRoute(Route[] routeArr, Continuation<? super Unit> continuation) {
        ArrayList arrayList = new ArrayList(routeArr.length);
        for (Route route : routeArr) {
            arrayList.add(RouteLocalDataSourceKt.toEntity(route));
        }
        RouteEntity[] routeEntityArr = (RouteEntity[]) arrayList.toArray(new RouteEntity[0]);
        Object objUpdateAsync = this.routeDao.updateAsync(Arrays.copyOf(routeEntityArr, routeEntityArr.length), (Continuation<? super Integer>) continuation);
        return objUpdateAsync == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateAsync : Unit.INSTANCE;
    }
}

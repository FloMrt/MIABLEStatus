package com.piaggio.bike.database.dao;

import com.google.android.gms.actions.SearchIntents;
import com.piaggio.bike.database.entities.RouteEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: RouteDao.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J$\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH§@¢\u0006\u0002\u0010\nJ\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\fJ\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\fJ\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\bH§@¢\u0006\u0002\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/piaggio/bike/database/dao/RouteDao;", "Lcom/piaggio/bike/database/dao/BaseDao;", "Lcom/piaggio/bike/database/entities/RouteEntity;", "<init>", "()V", SearchIntents.EXTRA_QUERY, "", "userId", "", "routeId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryAll", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryCurrentDisplayOrder", "", "queryOngoingRoute", "delete", "", "id", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RouteDao extends BaseDao<RouteEntity> {
    public abstract Object delete(String str, Continuation<? super Unit> continuation);

    public abstract Object query(String str, String str2, Continuation<? super List<RouteEntity>> continuation);

    public abstract Object queryAll(String str, Continuation<? super List<RouteEntity>> continuation);

    public abstract Object queryCurrentDisplayOrder(String str, Continuation<? super Integer> continuation);

    public abstract Object queryOngoingRoute(String str, Continuation<? super List<RouteEntity>> continuation);
}

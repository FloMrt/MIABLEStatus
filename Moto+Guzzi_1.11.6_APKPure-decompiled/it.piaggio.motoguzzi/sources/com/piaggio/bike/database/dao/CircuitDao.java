package com.piaggio.bike.database.dao;

import com.facebook.appevents.UserDataStore;
import com.piaggio.bike.database.entities.CircuitEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: CircuitDao.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\nH§@¢\u0006\u0002\u0010\u000bJ\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\r\u001a\u00020\nH§@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nH§@¢\u0006\u0002\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/database/dao/CircuitDao;", "Lcom/piaggio/bike/database/dao/BaseDao;", "Lcom/piaggio/bike/database/entities/CircuitEntity;", "<init>", "()V", "getAll", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getById", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getByCountry", UserDataStore.COUNTRY, "deleteById", "", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CircuitDao extends BaseDao<CircuitEntity> {
    public abstract Object deleteById(String str, Continuation<? super Unit> continuation);

    public abstract Object getAll(Continuation<? super List<CircuitEntity>> continuation);

    public abstract Object getByCountry(String str, Continuation<? super List<CircuitEntity>> continuation);

    public abstract Object getById(String str, Continuation<? super CircuitEntity> continuation);
}

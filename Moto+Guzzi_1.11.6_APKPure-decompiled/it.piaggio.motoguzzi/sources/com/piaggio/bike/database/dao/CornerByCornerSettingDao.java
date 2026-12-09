package com.piaggio.bike.database.dao;

import com.piaggio.bike.database.entities.CornerByCornerSettingEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: CornerByCornerSettingDao.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\tJ$\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\bH§@¢\u0006\u0002\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/database/dao/CornerByCornerSettingDao;", "Lcom/piaggio/bike/database/dao/BaseDao;", "Lcom/piaggio/bike/database/entities/CornerByCornerSettingEntity;", "<init>", "()V", "getAll", "", "userId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getById", "circuitId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteById", "", "id", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CornerByCornerSettingDao extends BaseDao<CornerByCornerSettingEntity> {
    public abstract Object deleteById(String str, Continuation<? super Unit> continuation);

    public abstract Object getAll(String str, Continuation<? super List<CornerByCornerSettingEntity>> continuation);

    public abstract Object getById(String str, String str2, Continuation<? super List<CornerByCornerSettingEntity>> continuation);
}

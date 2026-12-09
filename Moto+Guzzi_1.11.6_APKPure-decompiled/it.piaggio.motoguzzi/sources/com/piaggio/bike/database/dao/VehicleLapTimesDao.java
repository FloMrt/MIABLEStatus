package com.piaggio.bike.database.dao;

import com.piaggio.bike.database.entities.VehicleLapTimeEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: VehicleLapTimesDao.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\tJ*\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0006H§@¢\u0006\u0002\u0010\fJ\u0018\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\bH§@¢\u0006\u0002\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/piaggio/bike/database/dao/VehicleLapTimesDao;", "Lcom/piaggio/bike/database/dao/BaseDao;", "Lcom/piaggio/bike/database/entities/VehicleLapTimeEntity;", "<init>", "()V", "getAllLapTimes", "", "vin", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLapTimes", "circuitNames", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLapTimeById", "id", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class VehicleLapTimesDao extends BaseDao<VehicleLapTimeEntity> {
    public abstract Object getAllLapTimes(String str, Continuation<? super List<VehicleLapTimeEntity>> continuation);

    public abstract Object getLapTimeById(String str, Continuation<? super VehicleLapTimeEntity> continuation);

    public abstract Object getLapTimes(String str, List<String> list, Continuation<? super List<VehicleLapTimeEntity>> continuation);
}

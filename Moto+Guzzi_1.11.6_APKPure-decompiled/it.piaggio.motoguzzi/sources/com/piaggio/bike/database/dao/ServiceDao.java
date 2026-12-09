package com.piaggio.bike.database.dao;

import androidx.lifecycle.LiveData;
import com.piaggio.bike.database.entities.Service;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ServiceDao.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001c\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH'J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH'J\"\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH'J\b\u0010\u000e\u001a\u00020\u000fH'¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/database/dao/ServiceDao;", "Lcom/piaggio/bike/database/dao/BaseDao;", "Lcom/piaggio/bike/database/entities/Service;", "<init>", "()V", "getAllLive", "Landroidx/lifecycle/LiveData;", "", "userId", "", "getAll", "vehicleId", "get", "planId", "deleteAll", "", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ServiceDao extends BaseDao<Service> {
    public abstract void deleteAll();

    public abstract Service get(String vehicleId, String userId, String planId);

    public abstract List<Service> getAll(String userId, String vehicleId);

    public abstract LiveData<List<Service>> getAllLive(String userId);
}

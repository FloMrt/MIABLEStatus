package com.piaggio.bike.database.dao;

import androidx.lifecycle.LiveData;
import com.piaggio.bike.data.service.VehicleService;
import com.piaggio.bike.database.entities.Vehicle;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: VehicleDao.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH'J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH§@¢\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH'J&\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0006H'J\u001e\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH'J\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH'J \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH'J\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\bH'J\u001a\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH'J \u0010\u0015\u001a\u00020\u00162\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0006H'¨\u0006\u0018"}, d2 = {"Lcom/piaggio/bike/database/dao/VehicleDao;", "Lcom/piaggio/bike/database/dao/BaseDao;", "Lcom/piaggio/bike/database/entities/Vehicle;", "<init>", "()V", "getAll", "", "userId", "", "getAllAsync", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllIds", "getAllByIds", "vehicleSerialList", "getAllLive", "Landroidx/lifecycle/LiveData;", "get", VehicleService.EXTRA_VEHICLE_SERIAL, "getLive", "getPaired", "getPairedLive", "deleteByIds", "", "ids", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class VehicleDao extends BaseDao<Vehicle> {
    public abstract void deleteByIds(String userId, List<String> ids);

    public abstract Vehicle get(String serial, String userId);

    public abstract List<Vehicle> getAll(String userId);

    public abstract Object getAllAsync(String str, Continuation<? super List<Vehicle>> continuation);

    public abstract List<Vehicle> getAllByIds(String userId, List<String> vehicleSerialList);

    public abstract List<String> getAllIds(String userId);

    public abstract LiveData<List<Vehicle>> getAllLive(String userId);

    public abstract LiveData<Vehicle> getLive(String serial, String userId);

    public abstract Vehicle getPaired(String userId);

    public abstract LiveData<Vehicle> getPairedLive(String userId);
}

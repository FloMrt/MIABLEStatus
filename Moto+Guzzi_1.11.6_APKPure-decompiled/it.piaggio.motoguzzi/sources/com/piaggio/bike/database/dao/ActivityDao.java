package com.piaggio.bike.database.dao;

import androidx.lifecycle.LiveData;
import com.piaggio.bike.database.entities.Activity;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ActivityDao.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH'J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH§@¢\u0006\u0002\u0010\nJ&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0006H'J\u001c\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\u000e2\u0006\u0010\u000f\u001a\u00020\bH'J\u001c\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\u000e2\u0006\u0010\u000f\u001a\u00020\bH'J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u000f\u001a\u00020\bH'J\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H'J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0013H'J,\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0017H'J$\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0013H'J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\bH'J \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0015\u001a\u00020\u0013H'J\b\u0010\u0019\u001a\u00020\u001aH'J \u0010\u001c\u001a\u00020\u001a2\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u0006H'¨\u0006\u001e"}, d2 = {"Lcom/piaggio/bike/database/dao/ActivityDao;", "Lcom/piaggio/bike/database/dao/BaseDao;", "Lcom/piaggio/bike/database/entities/Activity;", "<init>", "()V", "getAll", "", "userId", "", "getAllAsync", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllByIds", "idList", "getByVehicle", "Landroidx/lifecycle/LiveData;", "vehicleId", "getAllByVehicle", "getAllByVehicleNotLive", "type", "Lcom/piaggio/bike/database/entities/Activity$Type;", "getLastOfType", "activityType", "limit", "", "getAllOfType", "deleteAll", "", "getAllNotConcludedOfType", "deleteByIds", "ids", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ActivityDao extends BaseDao<Activity> {
    public abstract void deleteAll();

    public abstract void deleteAll(String vehicleId);

    public abstract void deleteByIds(String userId, List<String> ids);

    public abstract List<Activity> getAll(String userId);

    public abstract Object getAllAsync(String str, Continuation<? super List<Activity>> continuation);

    public abstract List<Activity> getAllByIds(String userId, List<String> idList);

    public abstract LiveData<List<Activity>> getAllByVehicle(String vehicleId);

    public abstract List<Activity> getAllByVehicle(String vehicleId, Activity.Type type);

    public abstract List<Activity> getAllByVehicleNotLive(String vehicleId);

    public abstract List<Activity> getAllNotConcludedOfType(String vehicleId, Activity.Type activityType);

    public abstract LiveData<List<Activity>> getAllOfType(String vehicleId, Activity.Type activityType);

    public abstract LiveData<List<Activity>> getByVehicle(String vehicleId);

    public abstract LiveData<List<Activity>> getLastOfType(String vehicleId, Activity.Type activityType, int limit);

    public abstract Activity getLastOfType(String vehicleId, Activity.Type activityType);
}

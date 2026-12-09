package com.piaggio.bike.database.dao;

import androidx.lifecycle.LiveData;
import com.piaggio.bike.database.entities.Reminder;
import com.piaggio.bike.database.entities.ReminderWithVehicle;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: ReminderWithVehicleDao.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH'J\u001e\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH'J\u001e\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\r2\b\u0010\b\u001a\u0004\u0018\u00010\tH'¨\u0006\u000e"}, d2 = {"Lcom/piaggio/bike/database/dao/ReminderWithVehicleDao;", "Lcom/piaggio/bike/database/dao/BaseDao;", "Lcom/piaggio/bike/database/entities/Reminder;", "<init>", "()V", "getAllWithVehicle", "", "Lcom/piaggio/bike/database/entities/ReminderWithVehicle;", "userId", "", "getAllWithVehicleLive", "Landroidx/lifecycle/LiveData;", "observeAllFlow", "Lkotlinx/coroutines/flow/Flow;", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReminderWithVehicleDao extends BaseDao<Reminder> {
    public abstract List<ReminderWithVehicle> getAllWithVehicle(String userId);

    public abstract LiveData<List<ReminderWithVehicle>> getAllWithVehicleLive(String userId);

    public abstract Flow<List<ReminderWithVehicle>> observeAllFlow(String userId);
}

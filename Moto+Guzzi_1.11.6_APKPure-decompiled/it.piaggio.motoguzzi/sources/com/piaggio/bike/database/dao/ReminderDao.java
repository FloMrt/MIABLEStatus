package com.piaggio.bike.database.dao;

import androidx.lifecycle.LiveData;
import com.piaggio.bike.database.entities.Reminder;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ReminderDao.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001e\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00070\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH'J\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH'J\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH§@¢\u0006\u0002\u0010\fJ&\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u0007H'J\b\u0010\u000f\u001a\u00020\u0010H'J \u0010\u0011\u001a\u00020\u00102\b\u0010\b\u001a\u0004\u0018\u00010\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u0007H'¨\u0006\u0013"}, d2 = {"Lcom/piaggio/bike/database/dao/ReminderDao;", "Lcom/piaggio/bike/database/dao/BaseDao;", "Lcom/piaggio/bike/database/entities/Reminder;", "<init>", "()V", "getAllLive", "Landroidx/lifecycle/LiveData;", "", "userId", "", "getAll", "getAllAsync", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllByIds", "idList", "deleteAll", "", "deleteByIds", "ids", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReminderDao extends BaseDao<Reminder> {
    public abstract void deleteAll();

    public abstract void deleteByIds(String userId, List<String> ids);

    public abstract List<Reminder> getAll(String userId);

    public abstract Object getAllAsync(String str, Continuation<? super List<Reminder>> continuation);

    public abstract List<Reminder> getAllByIds(String userId, List<String> idList);

    public abstract LiveData<List<Reminder>> getAllLive(String userId);
}

package com.piaggio.bike.database.dao;

import androidx.lifecycle.LiveData;
import com.piaggio.bike.database.entities.User;
import kotlin.Metadata;

/* JADX INFO: compiled from: UserDao.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H'J\u001a\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H'¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/database/dao/UserDao;", "Lcom/piaggio/bike/database/dao/BaseDao;", "Lcom/piaggio/bike/database/entities/User;", "<init>", "()V", "getUser", "id", "", "getUserLive", "Landroidx/lifecycle/LiveData;", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class UserDao extends BaseDao<User> {
    public abstract User getUser(String id);

    public abstract LiveData<User> getUserLive(String id);
}

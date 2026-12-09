package com.piaggio.bike.database.dao;

import com.google.android.gms.actions.SearchIntents;
import com.piaggio.bike.database.entities.NavigatorLicenseEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: NavigatorLicenseDao.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J$\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH§@¢\u0006\u0002\u0010\nJ\u001c\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\f2\u0006\u0010\u0007\u001a\u00020\bH'¨\u0006\r"}, d2 = {"Lcom/piaggio/bike/database/dao/NavigatorLicenseDao;", "Lcom/piaggio/bike/database/dao/BaseDao;", "Lcom/piaggio/bike/database/entities/NavigatorLicenseEntity;", "<init>", "()V", SearchIntents.EXTRA_QUERY, "", "vehicleId", "", "userId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observe", "Lkotlinx/coroutines/flow/Flow;", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class NavigatorLicenseDao extends BaseDao<NavigatorLicenseEntity> {
    public abstract Flow<List<NavigatorLicenseEntity>> observe(String vehicleId);

    public abstract Object query(String str, String str2, Continuation<? super List<NavigatorLicenseEntity>> continuation);
}

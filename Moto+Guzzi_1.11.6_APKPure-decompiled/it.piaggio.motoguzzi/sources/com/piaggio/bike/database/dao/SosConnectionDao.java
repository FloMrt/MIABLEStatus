package com.piaggio.bike.database.dao;

import com.piaggio.bike.database.entities.SosConnectionEntity;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: SosConnectionDao.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00070\u0006H'J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH'J\b\u0010\f\u001a\u00020\tH'J\u0016\u0010\r\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0017¨\u0006\u000f"}, d2 = {"Lcom/piaggio/bike/database/dao/SosConnectionDao;", "Lcom/piaggio/bike/database/dao/BaseDao;", "Lcom/piaggio/bike/database/entities/SosConnectionEntity;", "<init>", "()V", "observeAll", "Lkotlinx/coroutines/flow/Flow;", "", "deleteById", "", "id", "", "deleteAll", "replace", "newEntities", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SosConnectionDao extends BaseDao<SosConnectionEntity> {
    public abstract void deleteAll();

    public abstract void deleteById(String id);

    public abstract Flow<List<SosConnectionEntity>> observeAll();

    public void replace(List<SosConnectionEntity> newEntities) {
        Intrinsics.checkNotNullParameter(newEntities, "newEntities");
        deleteAll();
        SosConnectionEntity[] sosConnectionEntityArr = (SosConnectionEntity[]) newEntities.toArray(new SosConnectionEntity[0]);
        insert(Arrays.copyOf(sosConnectionEntityArr, sosConnectionEntityArr.length));
    }
}

package com.piaggio.bike.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.piaggio.bike.database.entities.Service;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class ServiceDao_Impl extends ServiceDao {
    private final RoomDatabase __db;
    private final EntityInsertAdapter<Service> __insertAdapterOfService = new EntityInsertAdapter<Service>() { // from class: com.piaggio.bike.database.dao.ServiceDao_Impl.1
        @Override // androidx.room.EntityInsertAdapter
        protected String createQuery() {
            return "INSERT OR ABORT INTO `Service` (`vehicleId`,`planId`,`userId`,`km`,`date`,`dealerId`,`dealerName`,`operations`,`notes`,`timestamp`,`updateTimestamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityInsertAdapter
        public void bind(final SQLiteStatement statement, final Service entity) {
            if (entity.getVehicleId() == null) {
                statement.mo212bindNull(1);
            } else {
                statement.mo213bindText(1, entity.getVehicleId());
            }
            if (entity.getPlanId() == null) {
                statement.mo212bindNull(2);
            } else {
                statement.mo213bindText(2, entity.getPlanId());
            }
            if (entity.getUserId() == null) {
                statement.mo212bindNull(3);
            } else {
                statement.mo213bindText(3, entity.getUserId());
            }
            statement.mo211bindLong(4, entity.getKm());
            statement.mo211bindLong(5, entity.getDate());
            if (entity.getDealerId() == null) {
                statement.mo212bindNull(6);
            } else {
                statement.mo213bindText(6, entity.getDealerId());
            }
            if (entity.getDealerName() == null) {
                statement.mo212bindNull(7);
            } else {
                statement.mo213bindText(7, entity.getDealerName());
            }
            if (entity.getOperations() == null) {
                statement.mo212bindNull(8);
            } else {
                statement.mo213bindText(8, entity.getOperations());
            }
            if (entity.getNotes() == null) {
                statement.mo212bindNull(9);
            } else {
                statement.mo213bindText(9, entity.getNotes());
            }
            statement.mo211bindLong(10, entity.getTimestamp());
            statement.mo211bindLong(11, entity.getUpdateTimestamp());
        }
    };
    private final EntityInsertAdapter<Service> __insertAdapterOfService_1 = new EntityInsertAdapter<Service>() { // from class: com.piaggio.bike.database.dao.ServiceDao_Impl.2
        @Override // androidx.room.EntityInsertAdapter
        protected String createQuery() {
            return "INSERT OR IGNORE INTO `Service` (`vehicleId`,`planId`,`userId`,`km`,`date`,`dealerId`,`dealerName`,`operations`,`notes`,`timestamp`,`updateTimestamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityInsertAdapter
        public void bind(final SQLiteStatement statement, final Service entity) {
            if (entity.getVehicleId() == null) {
                statement.mo212bindNull(1);
            } else {
                statement.mo213bindText(1, entity.getVehicleId());
            }
            if (entity.getPlanId() == null) {
                statement.mo212bindNull(2);
            } else {
                statement.mo213bindText(2, entity.getPlanId());
            }
            if (entity.getUserId() == null) {
                statement.mo212bindNull(3);
            } else {
                statement.mo213bindText(3, entity.getUserId());
            }
            statement.mo211bindLong(4, entity.getKm());
            statement.mo211bindLong(5, entity.getDate());
            if (entity.getDealerId() == null) {
                statement.mo212bindNull(6);
            } else {
                statement.mo213bindText(6, entity.getDealerId());
            }
            if (entity.getDealerName() == null) {
                statement.mo212bindNull(7);
            } else {
                statement.mo213bindText(7, entity.getDealerName());
            }
            if (entity.getOperations() == null) {
                statement.mo212bindNull(8);
            } else {
                statement.mo213bindText(8, entity.getOperations());
            }
            if (entity.getNotes() == null) {
                statement.mo212bindNull(9);
            } else {
                statement.mo213bindText(9, entity.getNotes());
            }
            statement.mo211bindLong(10, entity.getTimestamp());
            statement.mo211bindLong(11, entity.getUpdateTimestamp());
        }
    };
    private final EntityDeleteOrUpdateAdapter<Service> __deleteAdapterOfService = new EntityDeleteOrUpdateAdapter<Service>() { // from class: com.piaggio.bike.database.dao.ServiceDao_Impl.3
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        protected String createQuery() {
            return "DELETE FROM `Service` WHERE `vehicleId` = ? AND `planId` = ? AND `userId` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public void bind(final SQLiteStatement statement, final Service entity) {
            if (entity.getVehicleId() == null) {
                statement.mo212bindNull(1);
            } else {
                statement.mo213bindText(1, entity.getVehicleId());
            }
            if (entity.getPlanId() == null) {
                statement.mo212bindNull(2);
            } else {
                statement.mo213bindText(2, entity.getPlanId());
            }
            if (entity.getUserId() == null) {
                statement.mo212bindNull(3);
            } else {
                statement.mo213bindText(3, entity.getUserId());
            }
        }
    };
    private final EntityDeleteOrUpdateAdapter<Service> __updateAdapterOfService = new EntityDeleteOrUpdateAdapter<Service>() { // from class: com.piaggio.bike.database.dao.ServiceDao_Impl.4
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        protected String createQuery() {
            return "UPDATE OR ABORT `Service` SET `vehicleId` = ?,`planId` = ?,`userId` = ?,`km` = ?,`date` = ?,`dealerId` = ?,`dealerName` = ?,`operations` = ?,`notes` = ?,`timestamp` = ?,`updateTimestamp` = ? WHERE `vehicleId` = ? AND `planId` = ? AND `userId` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public void bind(final SQLiteStatement statement, final Service entity) {
            if (entity.getVehicleId() == null) {
                statement.mo212bindNull(1);
            } else {
                statement.mo213bindText(1, entity.getVehicleId());
            }
            if (entity.getPlanId() == null) {
                statement.mo212bindNull(2);
            } else {
                statement.mo213bindText(2, entity.getPlanId());
            }
            if (entity.getUserId() == null) {
                statement.mo212bindNull(3);
            } else {
                statement.mo213bindText(3, entity.getUserId());
            }
            statement.mo211bindLong(4, entity.getKm());
            statement.mo211bindLong(5, entity.getDate());
            if (entity.getDealerId() == null) {
                statement.mo212bindNull(6);
            } else {
                statement.mo213bindText(6, entity.getDealerId());
            }
            if (entity.getDealerName() == null) {
                statement.mo212bindNull(7);
            } else {
                statement.mo213bindText(7, entity.getDealerName());
            }
            if (entity.getOperations() == null) {
                statement.mo212bindNull(8);
            } else {
                statement.mo213bindText(8, entity.getOperations());
            }
            if (entity.getNotes() == null) {
                statement.mo212bindNull(9);
            } else {
                statement.mo213bindText(9, entity.getNotes());
            }
            statement.mo211bindLong(10, entity.getTimestamp());
            statement.mo211bindLong(11, entity.getUpdateTimestamp());
            if (entity.getVehicleId() == null) {
                statement.mo212bindNull(12);
            } else {
                statement.mo213bindText(12, entity.getVehicleId());
            }
            if (entity.getPlanId() == null) {
                statement.mo212bindNull(13);
            } else {
                statement.mo213bindText(13, entity.getPlanId());
            }
            if (entity.getUserId() == null) {
                statement.mo212bindNull(14);
            } else {
                statement.mo213bindText(14, entity.getUserId());
            }
        }
    };

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrIgnoreAsync(final Service obj, final Continuation $completion) {
        return insertOrIgnoreAsync2(obj, (Continuation<? super Long>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrIgnoreAsync(final Service[] obj, final Continuation $completion) {
        return insertOrIgnoreAsync2(obj, (Continuation<? super List<Long>>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrUpdateAsync(final Service[] obj, final Continuation $completion) {
        return insertOrUpdateAsync2(obj, (Continuation<? super Unit>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object updateAsync(final Service obj, final Continuation $completion) {
        return updateAsync2(obj, (Continuation<? super Integer>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object updateAsync(final Service[] obj, final Continuation $completion) {
        return updateAsync2(obj, (Continuation<? super Integer>) $completion);
    }

    public ServiceDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public long insert(final Service obj) {
        obj.getClass();
        return ((Long) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ServiceDao_Impl$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insert$0(obj, (SQLiteConnection) obj2);
            }
        })).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insert$0(Service service, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfService.insertAndReturnId(sQLiteConnection, service));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public List<Long> insert(final Service... obj) {
        obj.getClass();
        return (List) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ServiceDao_Impl$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insert$1(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insert$1(Service[] serviceArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfService.insertAndReturnIdsList(sQLiteConnection, serviceArr);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public long insertOrIgnore(final Service obj) {
        obj.getClass();
        return ((Long) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ServiceDao_Impl$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnore$2(obj, (SQLiteConnection) obj2);
            }
        })).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insertOrIgnore$2(Service service, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfService_1.insertAndReturnId(sQLiteConnection, service));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public List<Long> insertOrIgnore(final Service... obj) {
        obj.getClass();
        return (List) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ServiceDao_Impl$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnore$3(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertOrIgnore$3(Service[] serviceArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfService_1.insertAndReturnIdsList(sQLiteConnection, serviceArr);
    }

    /* JADX INFO: renamed from: insertOrIgnoreAsync, reason: avoid collision after fix types in other method */
    public Object insertOrIgnoreAsync2(final Service obj, final Continuation<? super Long> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ServiceDao_Impl$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnoreAsync$4(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insertOrIgnoreAsync$4(Service service, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfService_1.insertAndReturnId(sQLiteConnection, service));
    }

    /* JADX INFO: renamed from: insertOrIgnoreAsync, reason: avoid collision after fix types in other method */
    public Object insertOrIgnoreAsync2(final Service[] obj, final Continuation<? super List<Long>> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ServiceDao_Impl$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnoreAsync$5(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertOrIgnoreAsync$5(Service[] serviceArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfService_1.insertAndReturnIdsList(sQLiteConnection, serviceArr);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int delete(final Service obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ServiceDao_Impl$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$delete$6(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$delete$6(Service service, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__deleteAdapterOfService.handle(sQLiteConnection, service));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int delete(final Service... obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ServiceDao_Impl$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$delete$7(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$delete$7(Service[] serviceArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__deleteAdapterOfService.handleMultiple(sQLiteConnection, serviceArr));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int update(final Service obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ServiceDao_Impl$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$update$8(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$update$8(Service service, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfService.handle(sQLiteConnection, service));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int update(final Service... obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ServiceDao_Impl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$update$9(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$update$9(Service[] serviceArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfService.handleMultiple(sQLiteConnection, serviceArr));
    }

    /* JADX INFO: renamed from: updateAsync, reason: avoid collision after fix types in other method */
    public Object updateAsync2(final Service obj, final Continuation<? super Integer> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ServiceDao_Impl$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$updateAsync$10(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateAsync$10(Service service, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfService.handle(sQLiteConnection, service));
    }

    /* JADX INFO: renamed from: updateAsync, reason: avoid collision after fix types in other method */
    public Object updateAsync2(final Service[] obj, final Continuation<? super Integer> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ServiceDao_Impl$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$updateAsync$11(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateAsync$11(Service[] serviceArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfService.handleMultiple(sQLiteConnection, serviceArr));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public void insertOrUpdate(final Service obj) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ServiceDao_Impl$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdate$12(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$insertOrUpdate$12(Service service, SQLiteConnection sQLiteConnection) {
        super.insertOrUpdate(service);
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public void insertOrUpdate(final Service... obj) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ServiceDao_Impl$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdate$13(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$insertOrUpdate$13(Service[] serviceArr, SQLiteConnection sQLiteConnection) {
        super.insertOrUpdate((Object[]) serviceArr);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: insertOrUpdateAsync, reason: avoid collision after fix types in other method */
    public Object insertOrUpdateAsync2(final Service[] obj, final Continuation<? super Unit> $completion) {
        return DBUtil.performInTransactionSuspending(this.__db, new Function1() { // from class: com.piaggio.bike.database.dao.ServiceDao_Impl$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdateAsync$14(obj, (Continuation) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$insertOrUpdateAsync$14(Service[] serviceArr, Continuation continuation) {
        return super.insertOrUpdateAsync((Object[]) serviceArr, (Continuation<? super Unit>) continuation);
    }

    @Override // com.piaggio.bike.database.dao.ServiceDao
    public LiveData<List<Service>> getAllLive(final String userId) {
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"service"}, false, new Function1() { // from class: com.piaggio.bike.database.dao.ServiceDao_Impl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ServiceDao_Impl.lambda$getAllLive$15(userId, (SQLiteConnection) obj);
            }
        });
    }

    static /* synthetic */ List lambda$getAllLive$15(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM service WHERE userId = ? ORDER BY timestamp DESC");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vehicleId");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "planId");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "userId");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "km");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "dealerId");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "dealerName");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "operations");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "notes");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timestamp");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                Service service = new Service(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), sQLiteStatementPrepare.getLong(columnIndexOrThrow4), sQLiteStatementPrepare.getLong(columnIndexOrThrow5), sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6), sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7), sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8), sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                service.setTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                service.setUpdateTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                arrayList.add(service);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.ServiceDao
    public List<Service> getAll(final String userId, final String vehicleId) {
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.ServiceDao_Impl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ServiceDao_Impl.lambda$getAll$16(userId, vehicleId, (SQLiteConnection) obj);
            }
        });
    }

    static /* synthetic */ List lambda$getAll$16(String str, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM service WHERE userId = ? AND vehicleId = ? ORDER BY timestamp DESC");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            if (str2 == null) {
                sQLiteStatementPrepare.mo212bindNull(2);
            } else {
                sQLiteStatementPrepare.mo213bindText(2, str2);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vehicleId");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "planId");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "userId");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "km");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "dealerId");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "dealerName");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "operations");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "notes");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timestamp");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                Service service = new Service(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), sQLiteStatementPrepare.getLong(columnIndexOrThrow4), sQLiteStatementPrepare.getLong(columnIndexOrThrow5), sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6), sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7), sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8), sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                service.setTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                service.setUpdateTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                arrayList.add(service);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.ServiceDao
    public Service get(final String vehicleId, final String userId, final String planId) {
        return (Service) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.ServiceDao_Impl$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ServiceDao_Impl.lambda$get$17(vehicleId, planId, userId, (SQLiteConnection) obj);
            }
        });
    }

    static /* synthetic */ Service lambda$get$17(String str, String str2, String str3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM service WHERE vehicleId = ? AND planId = ? AND userId = ? ORDER BY timestamp DESC");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            if (str2 == null) {
                sQLiteStatementPrepare.mo212bindNull(2);
            } else {
                sQLiteStatementPrepare.mo213bindText(2, str2);
            }
            if (str3 == null) {
                sQLiteStatementPrepare.mo212bindNull(3);
            } else {
                sQLiteStatementPrepare.mo213bindText(3, str3);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vehicleId");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "planId");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "userId");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "km");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "dealerId");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "dealerName");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "operations");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "notes");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timestamp");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            Service service = null;
            if (sQLiteStatementPrepare.step()) {
                Service service2 = new Service(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), sQLiteStatementPrepare.getLong(columnIndexOrThrow4), sQLiteStatementPrepare.getLong(columnIndexOrThrow5), sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6), sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7), sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8), sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                service2.setTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                service2.setUpdateTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                service = service2;
            }
            sQLiteStatementPrepare.close();
            return service;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.ServiceDao
    public void deleteAll() {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ServiceDao_Impl$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ServiceDao_Impl.lambda$deleteAll$18((SQLiteConnection) obj);
            }
        });
    }

    static /* synthetic */ Object lambda$deleteAll$18(SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("DELETE FROM service");
        try {
            sQLiteStatementPrepare.step();
            return null;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}

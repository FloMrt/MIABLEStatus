package com.piaggio.bike.database.dao;

import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.piaggio.bike.database.entities.VehicleLapTimeEntity;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class VehicleLapTimesDao_Impl extends VehicleLapTimesDao {
    private final RoomDatabase __db;
    private final EntityInsertAdapter<VehicleLapTimeEntity> __insertAdapterOfVehicleLapTimeEntity = new EntityInsertAdapter<VehicleLapTimeEntity>() { // from class: com.piaggio.bike.database.dao.VehicleLapTimesDao_Impl.1
        @Override // androidx.room.EntityInsertAdapter
        protected String createQuery() {
            return "INSERT OR ABORT INTO `tbl_vehicle_lap_time` (`id`,`circuit_name`,`setting_id`,`setting_name`,`vin`,`lap_time`,`date`,`is_hidden`) VALUES (?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityInsertAdapter
        public void bind(SQLiteStatement sQLiteStatement, VehicleLapTimeEntity vehicleLapTimeEntity) {
            if (vehicleLapTimeEntity.getId() == null) {
                sQLiteStatement.mo212bindNull(1);
            } else {
                sQLiteStatement.mo213bindText(1, vehicleLapTimeEntity.getId());
            }
            if (vehicleLapTimeEntity.getCircuitName() == null) {
                sQLiteStatement.mo212bindNull(2);
            } else {
                sQLiteStatement.mo213bindText(2, vehicleLapTimeEntity.getCircuitName());
            }
            if (vehicleLapTimeEntity.getSettingId() == null) {
                sQLiteStatement.mo212bindNull(3);
            } else {
                sQLiteStatement.mo213bindText(3, vehicleLapTimeEntity.getSettingId());
            }
            if (vehicleLapTimeEntity.getSettingName() == null) {
                sQLiteStatement.mo212bindNull(4);
            } else {
                sQLiteStatement.mo213bindText(4, vehicleLapTimeEntity.getSettingName());
            }
            if (vehicleLapTimeEntity.getVin() == null) {
                sQLiteStatement.mo212bindNull(5);
            } else {
                sQLiteStatement.mo213bindText(5, vehicleLapTimeEntity.getVin());
            }
            sQLiteStatement.mo211bindLong(6, vehicleLapTimeEntity.getLapTime());
            sQLiteStatement.mo211bindLong(7, vehicleLapTimeEntity.getDate());
            sQLiteStatement.mo211bindLong(8, vehicleLapTimeEntity.isHidden() ? 1L : 0L);
        }
    };
    private final EntityInsertAdapter<VehicleLapTimeEntity> __insertAdapterOfVehicleLapTimeEntity_1 = new EntityInsertAdapter<VehicleLapTimeEntity>() { // from class: com.piaggio.bike.database.dao.VehicleLapTimesDao_Impl.2
        @Override // androidx.room.EntityInsertAdapter
        protected String createQuery() {
            return "INSERT OR IGNORE INTO `tbl_vehicle_lap_time` (`id`,`circuit_name`,`setting_id`,`setting_name`,`vin`,`lap_time`,`date`,`is_hidden`) VALUES (?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityInsertAdapter
        public void bind(SQLiteStatement sQLiteStatement, VehicleLapTimeEntity vehicleLapTimeEntity) {
            if (vehicleLapTimeEntity.getId() == null) {
                sQLiteStatement.mo212bindNull(1);
            } else {
                sQLiteStatement.mo213bindText(1, vehicleLapTimeEntity.getId());
            }
            if (vehicleLapTimeEntity.getCircuitName() == null) {
                sQLiteStatement.mo212bindNull(2);
            } else {
                sQLiteStatement.mo213bindText(2, vehicleLapTimeEntity.getCircuitName());
            }
            if (vehicleLapTimeEntity.getSettingId() == null) {
                sQLiteStatement.mo212bindNull(3);
            } else {
                sQLiteStatement.mo213bindText(3, vehicleLapTimeEntity.getSettingId());
            }
            if (vehicleLapTimeEntity.getSettingName() == null) {
                sQLiteStatement.mo212bindNull(4);
            } else {
                sQLiteStatement.mo213bindText(4, vehicleLapTimeEntity.getSettingName());
            }
            if (vehicleLapTimeEntity.getVin() == null) {
                sQLiteStatement.mo212bindNull(5);
            } else {
                sQLiteStatement.mo213bindText(5, vehicleLapTimeEntity.getVin());
            }
            sQLiteStatement.mo211bindLong(6, vehicleLapTimeEntity.getLapTime());
            sQLiteStatement.mo211bindLong(7, vehicleLapTimeEntity.getDate());
            sQLiteStatement.mo211bindLong(8, vehicleLapTimeEntity.isHidden() ? 1L : 0L);
        }
    };
    private final EntityDeleteOrUpdateAdapter<VehicleLapTimeEntity> __deleteAdapterOfVehicleLapTimeEntity = new EntityDeleteOrUpdateAdapter<VehicleLapTimeEntity>() { // from class: com.piaggio.bike.database.dao.VehicleLapTimesDao_Impl.3
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        protected String createQuery() {
            return "DELETE FROM `tbl_vehicle_lap_time` WHERE `id` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public void bind(final SQLiteStatement statement, final VehicleLapTimeEntity entity) {
            if (entity.getId() == null) {
                statement.mo212bindNull(1);
            } else {
                statement.mo213bindText(1, entity.getId());
            }
        }
    };
    private final EntityDeleteOrUpdateAdapter<VehicleLapTimeEntity> __updateAdapterOfVehicleLapTimeEntity = new EntityDeleteOrUpdateAdapter<VehicleLapTimeEntity>() { // from class: com.piaggio.bike.database.dao.VehicleLapTimesDao_Impl.4
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        protected String createQuery() {
            return "UPDATE OR ABORT `tbl_vehicle_lap_time` SET `id` = ?,`circuit_name` = ?,`setting_id` = ?,`setting_name` = ?,`vin` = ?,`lap_time` = ?,`date` = ?,`is_hidden` = ? WHERE `id` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public void bind(SQLiteStatement sQLiteStatement, VehicleLapTimeEntity vehicleLapTimeEntity) {
            if (vehicleLapTimeEntity.getId() == null) {
                sQLiteStatement.mo212bindNull(1);
            } else {
                sQLiteStatement.mo213bindText(1, vehicleLapTimeEntity.getId());
            }
            if (vehicleLapTimeEntity.getCircuitName() == null) {
                sQLiteStatement.mo212bindNull(2);
            } else {
                sQLiteStatement.mo213bindText(2, vehicleLapTimeEntity.getCircuitName());
            }
            if (vehicleLapTimeEntity.getSettingId() == null) {
                sQLiteStatement.mo212bindNull(3);
            } else {
                sQLiteStatement.mo213bindText(3, vehicleLapTimeEntity.getSettingId());
            }
            if (vehicleLapTimeEntity.getSettingName() == null) {
                sQLiteStatement.mo212bindNull(4);
            } else {
                sQLiteStatement.mo213bindText(4, vehicleLapTimeEntity.getSettingName());
            }
            if (vehicleLapTimeEntity.getVin() == null) {
                sQLiteStatement.mo212bindNull(5);
            } else {
                sQLiteStatement.mo213bindText(5, vehicleLapTimeEntity.getVin());
            }
            sQLiteStatement.mo211bindLong(6, vehicleLapTimeEntity.getLapTime());
            sQLiteStatement.mo211bindLong(7, vehicleLapTimeEntity.getDate());
            sQLiteStatement.mo211bindLong(8, vehicleLapTimeEntity.isHidden() ? 1L : 0L);
            if (vehicleLapTimeEntity.getId() == null) {
                sQLiteStatement.mo212bindNull(9);
            } else {
                sQLiteStatement.mo213bindText(9, vehicleLapTimeEntity.getId());
            }
        }
    };

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrIgnoreAsync(final VehicleLapTimeEntity obj, final Continuation $completion) {
        return insertOrIgnoreAsync2(obj, (Continuation<? super Long>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrIgnoreAsync(final VehicleLapTimeEntity[] obj, final Continuation $completion) {
        return insertOrIgnoreAsync2(obj, (Continuation<? super List<Long>>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrUpdateAsync(final VehicleLapTimeEntity[] obj, final Continuation $completion) {
        return insertOrUpdateAsync2(obj, (Continuation<? super Unit>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object updateAsync(final VehicleLapTimeEntity obj, final Continuation $completion) {
        return updateAsync2(obj, (Continuation<? super Integer>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object updateAsync(final VehicleLapTimeEntity[] obj, final Continuation $completion) {
        return updateAsync2(obj, (Continuation<? super Integer>) $completion);
    }

    public VehicleLapTimesDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public long insert(final VehicleLapTimeEntity obj) {
        obj.getClass();
        return ((Long) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleLapTimesDao_Impl$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insert$0(obj, (SQLiteConnection) obj2);
            }
        })).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insert$0(VehicleLapTimeEntity vehicleLapTimeEntity, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfVehicleLapTimeEntity.insertAndReturnId(sQLiteConnection, vehicleLapTimeEntity));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public List<Long> insert(final VehicleLapTimeEntity... obj) {
        obj.getClass();
        return (List) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleLapTimesDao_Impl$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insert$1(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insert$1(VehicleLapTimeEntity[] vehicleLapTimeEntityArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfVehicleLapTimeEntity.insertAndReturnIdsList(sQLiteConnection, vehicleLapTimeEntityArr);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public long insertOrIgnore(final VehicleLapTimeEntity obj) {
        obj.getClass();
        return ((Long) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleLapTimesDao_Impl$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnore$2(obj, (SQLiteConnection) obj2);
            }
        })).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insertOrIgnore$2(VehicleLapTimeEntity vehicleLapTimeEntity, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfVehicleLapTimeEntity_1.insertAndReturnId(sQLiteConnection, vehicleLapTimeEntity));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public List<Long> insertOrIgnore(final VehicleLapTimeEntity... obj) {
        obj.getClass();
        return (List) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleLapTimesDao_Impl$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnore$3(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertOrIgnore$3(VehicleLapTimeEntity[] vehicleLapTimeEntityArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfVehicleLapTimeEntity_1.insertAndReturnIdsList(sQLiteConnection, vehicleLapTimeEntityArr);
    }

    /* JADX INFO: renamed from: insertOrIgnoreAsync, reason: avoid collision after fix types in other method */
    public Object insertOrIgnoreAsync2(final VehicleLapTimeEntity obj, final Continuation<? super Long> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleLapTimesDao_Impl$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnoreAsync$4(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insertOrIgnoreAsync$4(VehicleLapTimeEntity vehicleLapTimeEntity, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfVehicleLapTimeEntity_1.insertAndReturnId(sQLiteConnection, vehicleLapTimeEntity));
    }

    /* JADX INFO: renamed from: insertOrIgnoreAsync, reason: avoid collision after fix types in other method */
    public Object insertOrIgnoreAsync2(final VehicleLapTimeEntity[] obj, final Continuation<? super List<Long>> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleLapTimesDao_Impl$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnoreAsync$5(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertOrIgnoreAsync$5(VehicleLapTimeEntity[] vehicleLapTimeEntityArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfVehicleLapTimeEntity_1.insertAndReturnIdsList(sQLiteConnection, vehicleLapTimeEntityArr);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int delete(final VehicleLapTimeEntity obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleLapTimesDao_Impl$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$delete$6(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$delete$6(VehicleLapTimeEntity vehicleLapTimeEntity, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__deleteAdapterOfVehicleLapTimeEntity.handle(sQLiteConnection, vehicleLapTimeEntity));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int delete(final VehicleLapTimeEntity... obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleLapTimesDao_Impl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$delete$7(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$delete$7(VehicleLapTimeEntity[] vehicleLapTimeEntityArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__deleteAdapterOfVehicleLapTimeEntity.handleMultiple(sQLiteConnection, vehicleLapTimeEntityArr));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int update(final VehicleLapTimeEntity obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleLapTimesDao_Impl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$update$8(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$update$8(VehicleLapTimeEntity vehicleLapTimeEntity, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfVehicleLapTimeEntity.handle(sQLiteConnection, vehicleLapTimeEntity));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int update(final VehicleLapTimeEntity... obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleLapTimesDao_Impl$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$update$9(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$update$9(VehicleLapTimeEntity[] vehicleLapTimeEntityArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfVehicleLapTimeEntity.handleMultiple(sQLiteConnection, vehicleLapTimeEntityArr));
    }

    /* JADX INFO: renamed from: updateAsync, reason: avoid collision after fix types in other method */
    public Object updateAsync2(final VehicleLapTimeEntity obj, final Continuation<? super Integer> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleLapTimesDao_Impl$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$updateAsync$10(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateAsync$10(VehicleLapTimeEntity vehicleLapTimeEntity, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfVehicleLapTimeEntity.handle(sQLiteConnection, vehicleLapTimeEntity));
    }

    /* JADX INFO: renamed from: updateAsync, reason: avoid collision after fix types in other method */
    public Object updateAsync2(final VehicleLapTimeEntity[] obj, final Continuation<? super Integer> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleLapTimesDao_Impl$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$updateAsync$11(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateAsync$11(VehicleLapTimeEntity[] vehicleLapTimeEntityArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfVehicleLapTimeEntity.handleMultiple(sQLiteConnection, vehicleLapTimeEntityArr));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public void insertOrUpdate(final VehicleLapTimeEntity obj) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleLapTimesDao_Impl$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdate$12(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$insertOrUpdate$12(VehicleLapTimeEntity vehicleLapTimeEntity, SQLiteConnection sQLiteConnection) {
        super.insertOrUpdate(vehicleLapTimeEntity);
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public void insertOrUpdate(final VehicleLapTimeEntity... obj) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleLapTimesDao_Impl$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdate$13(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$insertOrUpdate$13(VehicleLapTimeEntity[] vehicleLapTimeEntityArr, SQLiteConnection sQLiteConnection) {
        super.insertOrUpdate((Object[]) vehicleLapTimeEntityArr);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: insertOrUpdateAsync, reason: avoid collision after fix types in other method */
    public Object insertOrUpdateAsync2(final VehicleLapTimeEntity[] obj, final Continuation<? super Unit> $completion) {
        return DBUtil.performInTransactionSuspending(this.__db, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleLapTimesDao_Impl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdateAsync$14(obj, (Continuation) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$insertOrUpdateAsync$14(VehicleLapTimeEntity[] vehicleLapTimeEntityArr, Continuation continuation) {
        return super.insertOrUpdateAsync((Object[]) vehicleLapTimeEntityArr, (Continuation<? super Unit>) continuation);
    }

    @Override // com.piaggio.bike.database.dao.VehicleLapTimesDao
    public Object getAllLapTimes(final String vin, final Continuation<? super List<VehicleLapTimeEntity>> $completion) {
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleLapTimesDao_Impl$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VehicleLapTimesDao_Impl.lambda$getAllLapTimes$15(vin, (SQLiteConnection) obj);
            }
        }, $completion);
    }

    static /* synthetic */ List lambda$getAllLapTimes$15(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM tbl_vehicle_lap_time WHERE vin = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "circuit_name");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "setting_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "setting_name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vin");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lap_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "is_hidden");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(new VehicleLapTimeEntity(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4), sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5), sQLiteStatementPrepare.getLong(columnIndexOrThrow6), sQLiteStatementPrepare.getLong(columnIndexOrThrow7), ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8)) != 0));
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.VehicleLapTimesDao
    public Object getLapTimes(final String vin, final List<String> circuitNames, final Continuation<? super List<VehicleLapTimeEntity>> $completion) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n    SELECT * \n    FROM tbl_vehicle_lap_time\n    WHERE vin = ?\n      AND circuit_name IN (");
        StringUtil.appendPlaceholders(sb, circuitNames.size());
        sb.append(Constants.CLOSER);
        sb.append("\n");
        final String string = sb.toString();
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleLapTimesDao_Impl$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VehicleLapTimesDao_Impl.lambda$getLapTimes$16(string, vin, circuitNames, (SQLiteConnection) obj);
            }
        }, $completion);
    }

    static /* synthetic */ List lambda$getLapTimes$16(String str, String str2, List list, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str2);
            }
            Iterator it2 = list.iterator();
            int i = 2;
            while (it2.hasNext()) {
                String str3 = (String) it2.next();
                if (str3 == null) {
                    sQLiteStatementPrepare.mo212bindNull(i);
                } else {
                    sQLiteStatementPrepare.mo213bindText(i, str3);
                }
                i++;
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "circuit_name");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "setting_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "setting_name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vin");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lap_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "is_hidden");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(new VehicleLapTimeEntity(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4), sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5), sQLiteStatementPrepare.getLong(columnIndexOrThrow6), sQLiteStatementPrepare.getLong(columnIndexOrThrow7), ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8)) != 0));
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.VehicleLapTimesDao
    public Object getLapTimeById(final String id, final Continuation<? super VehicleLapTimeEntity> $completion) {
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleLapTimesDao_Impl$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VehicleLapTimesDao_Impl.lambda$getLapTimeById$17(id, (SQLiteConnection) obj);
            }
        }, $completion);
    }

    static /* synthetic */ VehicleLapTimeEntity lambda$getLapTimeById$17(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM tbl_vehicle_lap_time WHERE id = ?");
        boolean z = true;
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "circuit_name");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "setting_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "setting_name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vin");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lap_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "is_hidden");
            VehicleLapTimeEntity vehicleLapTimeEntity = null;
            if (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                String text4 = sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                String text5 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                long j = sQLiteStatementPrepare.getLong(columnIndexOrThrow6);
                long j2 = sQLiteStatementPrepare.getLong(columnIndexOrThrow7);
                if (((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8)) == 0) {
                    z = false;
                }
                vehicleLapTimeEntity = new VehicleLapTimeEntity(text, text2, text3, text4, text5, j, j2, z);
            }
            sQLiteStatementPrepare.close();
            return vehicleLapTimeEntity;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}

package com.piaggio.bike.database.dao;

import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.facebook.internal.ServerProtocol;
import com.piaggio.bike.database.entities.CornerByCornerSettingEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class CornerByCornerSettingDao_Impl extends CornerByCornerSettingDao {
    private final RoomDatabase __db;
    private final EntityInsertAdapter<CornerByCornerSettingEntity> __insertAdapterOfCornerByCornerSettingEntity = new EntityInsertAdapter<CornerByCornerSettingEntity>() { // from class: com.piaggio.bike.database.dao.CornerByCornerSettingDao_Impl.1
        @Override // androidx.room.EntityInsertAdapter
        protected String createQuery() {
            return "INSERT OR ABORT INTO `tbl_corner_by_corner_setting` (`id`,`circuit_id`,`created_by`,`name`,`vehicle_vin`,`settings`,`vehicle_model`,`version`,`created_at`,`modified_at`) VALUES (?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityInsertAdapter
        public void bind(final SQLiteStatement statement, final CornerByCornerSettingEntity entity) {
            if (entity.getId() == null) {
                statement.mo212bindNull(1);
            } else {
                statement.mo213bindText(1, entity.getId());
            }
            if (entity.getCircuitId() == null) {
                statement.mo212bindNull(2);
            } else {
                statement.mo213bindText(2, entity.getCircuitId());
            }
            if (entity.getCreatedBy() == null) {
                statement.mo212bindNull(3);
            } else {
                statement.mo213bindText(3, entity.getCreatedBy());
            }
            if (entity.getName() == null) {
                statement.mo212bindNull(4);
            } else {
                statement.mo213bindText(4, entity.getName());
            }
            if (entity.getVehicleVin() == null) {
                statement.mo212bindNull(5);
            } else {
                statement.mo213bindText(5, entity.getVehicleVin());
            }
            if (entity.getSettings() == null) {
                statement.mo212bindNull(6);
            } else {
                statement.mo213bindText(6, entity.getSettings());
            }
            if (entity.getVehicleModel() == null) {
                statement.mo212bindNull(7);
            } else {
                statement.mo213bindText(7, entity.getVehicleModel());
            }
            if (entity.getVersion() == null) {
                statement.mo212bindNull(8);
            } else {
                statement.mo213bindText(8, entity.getVersion());
            }
            statement.mo211bindLong(9, entity.getCreatedAt());
            statement.mo211bindLong(10, entity.getModifiedAt());
        }
    };
    private final EntityInsertAdapter<CornerByCornerSettingEntity> __insertAdapterOfCornerByCornerSettingEntity_1 = new EntityInsertAdapter<CornerByCornerSettingEntity>() { // from class: com.piaggio.bike.database.dao.CornerByCornerSettingDao_Impl.2
        @Override // androidx.room.EntityInsertAdapter
        protected String createQuery() {
            return "INSERT OR IGNORE INTO `tbl_corner_by_corner_setting` (`id`,`circuit_id`,`created_by`,`name`,`vehicle_vin`,`settings`,`vehicle_model`,`version`,`created_at`,`modified_at`) VALUES (?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityInsertAdapter
        public void bind(final SQLiteStatement statement, final CornerByCornerSettingEntity entity) {
            if (entity.getId() == null) {
                statement.mo212bindNull(1);
            } else {
                statement.mo213bindText(1, entity.getId());
            }
            if (entity.getCircuitId() == null) {
                statement.mo212bindNull(2);
            } else {
                statement.mo213bindText(2, entity.getCircuitId());
            }
            if (entity.getCreatedBy() == null) {
                statement.mo212bindNull(3);
            } else {
                statement.mo213bindText(3, entity.getCreatedBy());
            }
            if (entity.getName() == null) {
                statement.mo212bindNull(4);
            } else {
                statement.mo213bindText(4, entity.getName());
            }
            if (entity.getVehicleVin() == null) {
                statement.mo212bindNull(5);
            } else {
                statement.mo213bindText(5, entity.getVehicleVin());
            }
            if (entity.getSettings() == null) {
                statement.mo212bindNull(6);
            } else {
                statement.mo213bindText(6, entity.getSettings());
            }
            if (entity.getVehicleModel() == null) {
                statement.mo212bindNull(7);
            } else {
                statement.mo213bindText(7, entity.getVehicleModel());
            }
            if (entity.getVersion() == null) {
                statement.mo212bindNull(8);
            } else {
                statement.mo213bindText(8, entity.getVersion());
            }
            statement.mo211bindLong(9, entity.getCreatedAt());
            statement.mo211bindLong(10, entity.getModifiedAt());
        }
    };
    private final EntityDeleteOrUpdateAdapter<CornerByCornerSettingEntity> __deleteAdapterOfCornerByCornerSettingEntity = new EntityDeleteOrUpdateAdapter<CornerByCornerSettingEntity>() { // from class: com.piaggio.bike.database.dao.CornerByCornerSettingDao_Impl.3
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        protected String createQuery() {
            return "DELETE FROM `tbl_corner_by_corner_setting` WHERE `id` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public void bind(final SQLiteStatement statement, final CornerByCornerSettingEntity entity) {
            if (entity.getId() == null) {
                statement.mo212bindNull(1);
            } else {
                statement.mo213bindText(1, entity.getId());
            }
        }
    };
    private final EntityDeleteOrUpdateAdapter<CornerByCornerSettingEntity> __updateAdapterOfCornerByCornerSettingEntity = new EntityDeleteOrUpdateAdapter<CornerByCornerSettingEntity>() { // from class: com.piaggio.bike.database.dao.CornerByCornerSettingDao_Impl.4
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        protected String createQuery() {
            return "UPDATE OR ABORT `tbl_corner_by_corner_setting` SET `id` = ?,`circuit_id` = ?,`created_by` = ?,`name` = ?,`vehicle_vin` = ?,`settings` = ?,`vehicle_model` = ?,`version` = ?,`created_at` = ?,`modified_at` = ? WHERE `id` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public void bind(final SQLiteStatement statement, final CornerByCornerSettingEntity entity) {
            if (entity.getId() == null) {
                statement.mo212bindNull(1);
            } else {
                statement.mo213bindText(1, entity.getId());
            }
            if (entity.getCircuitId() == null) {
                statement.mo212bindNull(2);
            } else {
                statement.mo213bindText(2, entity.getCircuitId());
            }
            if (entity.getCreatedBy() == null) {
                statement.mo212bindNull(3);
            } else {
                statement.mo213bindText(3, entity.getCreatedBy());
            }
            if (entity.getName() == null) {
                statement.mo212bindNull(4);
            } else {
                statement.mo213bindText(4, entity.getName());
            }
            if (entity.getVehicleVin() == null) {
                statement.mo212bindNull(5);
            } else {
                statement.mo213bindText(5, entity.getVehicleVin());
            }
            if (entity.getSettings() == null) {
                statement.mo212bindNull(6);
            } else {
                statement.mo213bindText(6, entity.getSettings());
            }
            if (entity.getVehicleModel() == null) {
                statement.mo212bindNull(7);
            } else {
                statement.mo213bindText(7, entity.getVehicleModel());
            }
            if (entity.getVersion() == null) {
                statement.mo212bindNull(8);
            } else {
                statement.mo213bindText(8, entity.getVersion());
            }
            statement.mo211bindLong(9, entity.getCreatedAt());
            statement.mo211bindLong(10, entity.getModifiedAt());
            if (entity.getId() == null) {
                statement.mo212bindNull(11);
            } else {
                statement.mo213bindText(11, entity.getId());
            }
        }
    };

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrIgnoreAsync(final CornerByCornerSettingEntity obj, final Continuation $completion) {
        return insertOrIgnoreAsync2(obj, (Continuation<? super Long>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrIgnoreAsync(final CornerByCornerSettingEntity[] obj, final Continuation $completion) {
        return insertOrIgnoreAsync2(obj, (Continuation<? super List<Long>>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrUpdateAsync(final CornerByCornerSettingEntity[] obj, final Continuation $completion) {
        return insertOrUpdateAsync2(obj, (Continuation<? super Unit>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object updateAsync(final CornerByCornerSettingEntity obj, final Continuation $completion) {
        return updateAsync2(obj, (Continuation<? super Integer>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object updateAsync(final CornerByCornerSettingEntity[] obj, final Continuation $completion) {
        return updateAsync2(obj, (Continuation<? super Integer>) $completion);
    }

    public CornerByCornerSettingDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public long insert(final CornerByCornerSettingEntity obj) {
        obj.getClass();
        return ((Long) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CornerByCornerSettingDao_Impl$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insert$0(obj, (SQLiteConnection) obj2);
            }
        })).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insert$0(CornerByCornerSettingEntity cornerByCornerSettingEntity, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfCornerByCornerSettingEntity.insertAndReturnId(sQLiteConnection, cornerByCornerSettingEntity));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public List<Long> insert(final CornerByCornerSettingEntity... obj) {
        obj.getClass();
        return (List) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CornerByCornerSettingDao_Impl$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insert$1(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insert$1(CornerByCornerSettingEntity[] cornerByCornerSettingEntityArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfCornerByCornerSettingEntity.insertAndReturnIdsList(sQLiteConnection, cornerByCornerSettingEntityArr);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public long insertOrIgnore(final CornerByCornerSettingEntity obj) {
        obj.getClass();
        return ((Long) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CornerByCornerSettingDao_Impl$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnore$2(obj, (SQLiteConnection) obj2);
            }
        })).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insertOrIgnore$2(CornerByCornerSettingEntity cornerByCornerSettingEntity, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfCornerByCornerSettingEntity_1.insertAndReturnId(sQLiteConnection, cornerByCornerSettingEntity));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public List<Long> insertOrIgnore(final CornerByCornerSettingEntity... obj) {
        obj.getClass();
        return (List) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CornerByCornerSettingDao_Impl$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnore$3(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertOrIgnore$3(CornerByCornerSettingEntity[] cornerByCornerSettingEntityArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfCornerByCornerSettingEntity_1.insertAndReturnIdsList(sQLiteConnection, cornerByCornerSettingEntityArr);
    }

    /* JADX INFO: renamed from: insertOrIgnoreAsync, reason: avoid collision after fix types in other method */
    public Object insertOrIgnoreAsync2(final CornerByCornerSettingEntity obj, final Continuation<? super Long> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CornerByCornerSettingDao_Impl$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnoreAsync$4(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insertOrIgnoreAsync$4(CornerByCornerSettingEntity cornerByCornerSettingEntity, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfCornerByCornerSettingEntity_1.insertAndReturnId(sQLiteConnection, cornerByCornerSettingEntity));
    }

    /* JADX INFO: renamed from: insertOrIgnoreAsync, reason: avoid collision after fix types in other method */
    public Object insertOrIgnoreAsync2(final CornerByCornerSettingEntity[] obj, final Continuation<? super List<Long>> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CornerByCornerSettingDao_Impl$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnoreAsync$5(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertOrIgnoreAsync$5(CornerByCornerSettingEntity[] cornerByCornerSettingEntityArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfCornerByCornerSettingEntity_1.insertAndReturnIdsList(sQLiteConnection, cornerByCornerSettingEntityArr);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int delete(final CornerByCornerSettingEntity obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CornerByCornerSettingDao_Impl$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$delete$6(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$delete$6(CornerByCornerSettingEntity cornerByCornerSettingEntity, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__deleteAdapterOfCornerByCornerSettingEntity.handle(sQLiteConnection, cornerByCornerSettingEntity));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int delete(final CornerByCornerSettingEntity... obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CornerByCornerSettingDao_Impl$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$delete$7(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$delete$7(CornerByCornerSettingEntity[] cornerByCornerSettingEntityArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__deleteAdapterOfCornerByCornerSettingEntity.handleMultiple(sQLiteConnection, cornerByCornerSettingEntityArr));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int update(final CornerByCornerSettingEntity obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CornerByCornerSettingDao_Impl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$update$8(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$update$8(CornerByCornerSettingEntity cornerByCornerSettingEntity, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfCornerByCornerSettingEntity.handle(sQLiteConnection, cornerByCornerSettingEntity));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int update(final CornerByCornerSettingEntity... obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CornerByCornerSettingDao_Impl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$update$9(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$update$9(CornerByCornerSettingEntity[] cornerByCornerSettingEntityArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfCornerByCornerSettingEntity.handleMultiple(sQLiteConnection, cornerByCornerSettingEntityArr));
    }

    /* JADX INFO: renamed from: updateAsync, reason: avoid collision after fix types in other method */
    public Object updateAsync2(final CornerByCornerSettingEntity obj, final Continuation<? super Integer> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CornerByCornerSettingDao_Impl$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$updateAsync$10(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateAsync$10(CornerByCornerSettingEntity cornerByCornerSettingEntity, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfCornerByCornerSettingEntity.handle(sQLiteConnection, cornerByCornerSettingEntity));
    }

    /* JADX INFO: renamed from: updateAsync, reason: avoid collision after fix types in other method */
    public Object updateAsync2(final CornerByCornerSettingEntity[] obj, final Continuation<? super Integer> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CornerByCornerSettingDao_Impl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$updateAsync$11(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateAsync$11(CornerByCornerSettingEntity[] cornerByCornerSettingEntityArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfCornerByCornerSettingEntity.handleMultiple(sQLiteConnection, cornerByCornerSettingEntityArr));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public void insertOrUpdate(final CornerByCornerSettingEntity obj) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CornerByCornerSettingDao_Impl$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdate$12(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$insertOrUpdate$12(CornerByCornerSettingEntity cornerByCornerSettingEntity, SQLiteConnection sQLiteConnection) {
        super.insertOrUpdate(cornerByCornerSettingEntity);
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public void insertOrUpdate(final CornerByCornerSettingEntity... obj) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CornerByCornerSettingDao_Impl$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdate$13(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$insertOrUpdate$13(CornerByCornerSettingEntity[] cornerByCornerSettingEntityArr, SQLiteConnection sQLiteConnection) {
        super.insertOrUpdate((Object[]) cornerByCornerSettingEntityArr);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: insertOrUpdateAsync, reason: avoid collision after fix types in other method */
    public Object insertOrUpdateAsync2(final CornerByCornerSettingEntity[] obj, final Continuation<? super Unit> $completion) {
        return DBUtil.performInTransactionSuspending(this.__db, new Function1() { // from class: com.piaggio.bike.database.dao.CornerByCornerSettingDao_Impl$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdateAsync$14(obj, (Continuation) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$insertOrUpdateAsync$14(CornerByCornerSettingEntity[] cornerByCornerSettingEntityArr, Continuation continuation) {
        return super.insertOrUpdateAsync((Object[]) cornerByCornerSettingEntityArr, (Continuation<? super Unit>) continuation);
    }

    @Override // com.piaggio.bike.database.dao.CornerByCornerSettingDao
    public Object getAll(final String userId, final Continuation<? super List<CornerByCornerSettingEntity>> $completion) {
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.CornerByCornerSettingDao_Impl$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CornerByCornerSettingDao_Impl.lambda$getAll$15(userId, (SQLiteConnection) obj);
            }
        }, $completion);
    }

    static /* synthetic */ List lambda$getAll$15(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM tbl_corner_by_corner_setting WHERE created_by = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "circuit_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "created_by");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vehicle_vin");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "settings");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vehicle_model");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "created_at");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_at");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(new CornerByCornerSettingEntity(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4), sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5), sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6), sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7), sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8), sQLiteStatementPrepare.getLong(columnIndexOrThrow9), sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.CornerByCornerSettingDao
    public Object getById(final String circuitId, final String userId, final Continuation<? super List<CornerByCornerSettingEntity>> $completion) {
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.CornerByCornerSettingDao_Impl$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CornerByCornerSettingDao_Impl.lambda$getById$16(circuitId, userId, (SQLiteConnection) obj);
            }
        }, $completion);
    }

    static /* synthetic */ List lambda$getById$16(String str, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM tbl_corner_by_corner_setting WHERE circuit_id = ? AND created_by = ?");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "circuit_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "created_by");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vehicle_vin");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "settings");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vehicle_model");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "created_at");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_at");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(new CornerByCornerSettingEntity(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4), sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5), sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6), sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7), sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8), sQLiteStatementPrepare.getLong(columnIndexOrThrow9), sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.CornerByCornerSettingDao
    public Object deleteById(final String id, final Continuation<? super Unit> $completion) {
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CornerByCornerSettingDao_Impl$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CornerByCornerSettingDao_Impl.lambda$deleteById$17(id, (SQLiteConnection) obj);
            }
        }, $completion);
    }

    static /* synthetic */ Unit lambda$deleteById$17(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("DELETE FROM tbl_corner_by_corner_setting WHERE id = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            sQLiteStatementPrepare.step();
            Unit unit = Unit.INSTANCE;
            sQLiteStatementPrepare.close();
            return unit;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}

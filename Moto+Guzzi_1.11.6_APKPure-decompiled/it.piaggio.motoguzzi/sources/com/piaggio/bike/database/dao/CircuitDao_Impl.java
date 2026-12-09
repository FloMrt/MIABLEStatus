package com.piaggio.bike.database.dao;

import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.facebook.appevents.UserDataStore;
import com.facebook.internal.ServerProtocol;
import com.piaggio.bike.database.entities.CircuitEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class CircuitDao_Impl extends CircuitDao {
    private final RoomDatabase __db;
    private final EntityInsertAdapter<CircuitEntity> __insertAdapterOfCircuitEntity = new EntityInsertAdapter<CircuitEntity>() { // from class: com.piaggio.bike.database.dao.CircuitDao_Impl.1
        @Override // androidx.room.EntityInsertAdapter
        protected String createQuery() {
            return "INSERT OR ABORT INTO `tbl_circuit` (`id`,`name`,`thumbnail`,`country`,`latitude`,`longitude`,`flag`,`last_updated`,`version`,`detail_data`) VALUES (?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityInsertAdapter
        public void bind(final SQLiteStatement statement, final CircuitEntity entity) {
            if (entity.getId() == null) {
                statement.mo212bindNull(1);
            } else {
                statement.mo213bindText(1, entity.getId());
            }
            if (entity.getName() == null) {
                statement.mo212bindNull(2);
            } else {
                statement.mo213bindText(2, entity.getName());
            }
            if (entity.getThumbnail() == null) {
                statement.mo212bindNull(3);
            } else {
                statement.mo213bindText(3, entity.getThumbnail());
            }
            if (entity.getCountry() == null) {
                statement.mo212bindNull(4);
            } else {
                statement.mo213bindText(4, entity.getCountry());
            }
            statement.mo210bindDouble(5, entity.getLatitude());
            statement.mo210bindDouble(6, entity.getLongitude());
            if (entity.getFlag() == null) {
                statement.mo212bindNull(7);
            } else {
                statement.mo213bindText(7, entity.getFlag());
            }
            statement.mo211bindLong(8, entity.getLastUpdated());
            if (entity.getVersion() == null) {
                statement.mo212bindNull(9);
            } else {
                statement.mo213bindText(9, entity.getVersion());
            }
            if (entity.getDetailData() == null) {
                statement.mo212bindNull(10);
            } else {
                statement.mo213bindText(10, entity.getDetailData());
            }
        }
    };
    private final EntityInsertAdapter<CircuitEntity> __insertAdapterOfCircuitEntity_1 = new EntityInsertAdapter<CircuitEntity>() { // from class: com.piaggio.bike.database.dao.CircuitDao_Impl.2
        @Override // androidx.room.EntityInsertAdapter
        protected String createQuery() {
            return "INSERT OR IGNORE INTO `tbl_circuit` (`id`,`name`,`thumbnail`,`country`,`latitude`,`longitude`,`flag`,`last_updated`,`version`,`detail_data`) VALUES (?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityInsertAdapter
        public void bind(final SQLiteStatement statement, final CircuitEntity entity) {
            if (entity.getId() == null) {
                statement.mo212bindNull(1);
            } else {
                statement.mo213bindText(1, entity.getId());
            }
            if (entity.getName() == null) {
                statement.mo212bindNull(2);
            } else {
                statement.mo213bindText(2, entity.getName());
            }
            if (entity.getThumbnail() == null) {
                statement.mo212bindNull(3);
            } else {
                statement.mo213bindText(3, entity.getThumbnail());
            }
            if (entity.getCountry() == null) {
                statement.mo212bindNull(4);
            } else {
                statement.mo213bindText(4, entity.getCountry());
            }
            statement.mo210bindDouble(5, entity.getLatitude());
            statement.mo210bindDouble(6, entity.getLongitude());
            if (entity.getFlag() == null) {
                statement.mo212bindNull(7);
            } else {
                statement.mo213bindText(7, entity.getFlag());
            }
            statement.mo211bindLong(8, entity.getLastUpdated());
            if (entity.getVersion() == null) {
                statement.mo212bindNull(9);
            } else {
                statement.mo213bindText(9, entity.getVersion());
            }
            if (entity.getDetailData() == null) {
                statement.mo212bindNull(10);
            } else {
                statement.mo213bindText(10, entity.getDetailData());
            }
        }
    };
    private final EntityDeleteOrUpdateAdapter<CircuitEntity> __deleteAdapterOfCircuitEntity = new EntityDeleteOrUpdateAdapter<CircuitEntity>() { // from class: com.piaggio.bike.database.dao.CircuitDao_Impl.3
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        protected String createQuery() {
            return "DELETE FROM `tbl_circuit` WHERE `id` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public void bind(final SQLiteStatement statement, final CircuitEntity entity) {
            if (entity.getId() == null) {
                statement.mo212bindNull(1);
            } else {
                statement.mo213bindText(1, entity.getId());
            }
        }
    };
    private final EntityDeleteOrUpdateAdapter<CircuitEntity> __updateAdapterOfCircuitEntity = new EntityDeleteOrUpdateAdapter<CircuitEntity>() { // from class: com.piaggio.bike.database.dao.CircuitDao_Impl.4
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        protected String createQuery() {
            return "UPDATE OR ABORT `tbl_circuit` SET `id` = ?,`name` = ?,`thumbnail` = ?,`country` = ?,`latitude` = ?,`longitude` = ?,`flag` = ?,`last_updated` = ?,`version` = ?,`detail_data` = ? WHERE `id` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public void bind(final SQLiteStatement statement, final CircuitEntity entity) {
            if (entity.getId() == null) {
                statement.mo212bindNull(1);
            } else {
                statement.mo213bindText(1, entity.getId());
            }
            if (entity.getName() == null) {
                statement.mo212bindNull(2);
            } else {
                statement.mo213bindText(2, entity.getName());
            }
            if (entity.getThumbnail() == null) {
                statement.mo212bindNull(3);
            } else {
                statement.mo213bindText(3, entity.getThumbnail());
            }
            if (entity.getCountry() == null) {
                statement.mo212bindNull(4);
            } else {
                statement.mo213bindText(4, entity.getCountry());
            }
            statement.mo210bindDouble(5, entity.getLatitude());
            statement.mo210bindDouble(6, entity.getLongitude());
            if (entity.getFlag() == null) {
                statement.mo212bindNull(7);
            } else {
                statement.mo213bindText(7, entity.getFlag());
            }
            statement.mo211bindLong(8, entity.getLastUpdated());
            if (entity.getVersion() == null) {
                statement.mo212bindNull(9);
            } else {
                statement.mo213bindText(9, entity.getVersion());
            }
            if (entity.getDetailData() == null) {
                statement.mo212bindNull(10);
            } else {
                statement.mo213bindText(10, entity.getDetailData());
            }
            if (entity.getId() == null) {
                statement.mo212bindNull(11);
            } else {
                statement.mo213bindText(11, entity.getId());
            }
        }
    };

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrIgnoreAsync(final CircuitEntity obj, final Continuation $completion) {
        return insertOrIgnoreAsync2(obj, (Continuation<? super Long>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrIgnoreAsync(final CircuitEntity[] obj, final Continuation $completion) {
        return insertOrIgnoreAsync2(obj, (Continuation<? super List<Long>>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrUpdateAsync(final CircuitEntity[] obj, final Continuation $completion) {
        return insertOrUpdateAsync2(obj, (Continuation<? super Unit>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object updateAsync(final CircuitEntity obj, final Continuation $completion) {
        return updateAsync2(obj, (Continuation<? super Integer>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object updateAsync(final CircuitEntity[] obj, final Continuation $completion) {
        return updateAsync2(obj, (Continuation<? super Integer>) $completion);
    }

    public CircuitDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public long insert(final CircuitEntity obj) {
        obj.getClass();
        return ((Long) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CircuitDao_Impl$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insert$0(obj, (SQLiteConnection) obj2);
            }
        })).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insert$0(CircuitEntity circuitEntity, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfCircuitEntity.insertAndReturnId(sQLiteConnection, circuitEntity));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public List<Long> insert(final CircuitEntity... obj) {
        obj.getClass();
        return (List) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CircuitDao_Impl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insert$1(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insert$1(CircuitEntity[] circuitEntityArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfCircuitEntity.insertAndReturnIdsList(sQLiteConnection, circuitEntityArr);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public long insertOrIgnore(final CircuitEntity obj) {
        obj.getClass();
        return ((Long) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CircuitDao_Impl$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnore$2(obj, (SQLiteConnection) obj2);
            }
        })).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insertOrIgnore$2(CircuitEntity circuitEntity, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfCircuitEntity_1.insertAndReturnId(sQLiteConnection, circuitEntity));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public List<Long> insertOrIgnore(final CircuitEntity... obj) {
        obj.getClass();
        return (List) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CircuitDao_Impl$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnore$3(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertOrIgnore$3(CircuitEntity[] circuitEntityArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfCircuitEntity_1.insertAndReturnIdsList(sQLiteConnection, circuitEntityArr);
    }

    /* JADX INFO: renamed from: insertOrIgnoreAsync, reason: avoid collision after fix types in other method */
    public Object insertOrIgnoreAsync2(final CircuitEntity obj, final Continuation<? super Long> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CircuitDao_Impl$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnoreAsync$4(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insertOrIgnoreAsync$4(CircuitEntity circuitEntity, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfCircuitEntity_1.insertAndReturnId(sQLiteConnection, circuitEntity));
    }

    /* JADX INFO: renamed from: insertOrIgnoreAsync, reason: avoid collision after fix types in other method */
    public Object insertOrIgnoreAsync2(final CircuitEntity[] obj, final Continuation<? super List<Long>> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CircuitDao_Impl$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnoreAsync$5(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertOrIgnoreAsync$5(CircuitEntity[] circuitEntityArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfCircuitEntity_1.insertAndReturnIdsList(sQLiteConnection, circuitEntityArr);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int delete(final CircuitEntity obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CircuitDao_Impl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$delete$6(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$delete$6(CircuitEntity circuitEntity, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__deleteAdapterOfCircuitEntity.handle(sQLiteConnection, circuitEntity));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int delete(final CircuitEntity... obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CircuitDao_Impl$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$delete$7(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$delete$7(CircuitEntity[] circuitEntityArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__deleteAdapterOfCircuitEntity.handleMultiple(sQLiteConnection, circuitEntityArr));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int update(final CircuitEntity obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CircuitDao_Impl$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$update$8(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$update$8(CircuitEntity circuitEntity, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfCircuitEntity.handle(sQLiteConnection, circuitEntity));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int update(final CircuitEntity... obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CircuitDao_Impl$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$update$9(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$update$9(CircuitEntity[] circuitEntityArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfCircuitEntity.handleMultiple(sQLiteConnection, circuitEntityArr));
    }

    /* JADX INFO: renamed from: updateAsync, reason: avoid collision after fix types in other method */
    public Object updateAsync2(final CircuitEntity obj, final Continuation<? super Integer> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CircuitDao_Impl$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$updateAsync$10(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateAsync$10(CircuitEntity circuitEntity, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfCircuitEntity.handle(sQLiteConnection, circuitEntity));
    }

    /* JADX INFO: renamed from: updateAsync, reason: avoid collision after fix types in other method */
    public Object updateAsync2(final CircuitEntity[] obj, final Continuation<? super Integer> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CircuitDao_Impl$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$updateAsync$11(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateAsync$11(CircuitEntity[] circuitEntityArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfCircuitEntity.handleMultiple(sQLiteConnection, circuitEntityArr));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public void insertOrUpdate(final CircuitEntity obj) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CircuitDao_Impl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdate$12(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$insertOrUpdate$12(CircuitEntity circuitEntity, SQLiteConnection sQLiteConnection) {
        super.insertOrUpdate(circuitEntity);
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public void insertOrUpdate(final CircuitEntity... obj) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CircuitDao_Impl$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdate$13(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$insertOrUpdate$13(CircuitEntity[] circuitEntityArr, SQLiteConnection sQLiteConnection) {
        super.insertOrUpdate((Object[]) circuitEntityArr);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: insertOrUpdateAsync, reason: avoid collision after fix types in other method */
    public Object insertOrUpdateAsync2(final CircuitEntity[] obj, final Continuation<? super Unit> $completion) {
        return DBUtil.performInTransactionSuspending(this.__db, new Function1() { // from class: com.piaggio.bike.database.dao.CircuitDao_Impl$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdateAsync$14(obj, (Continuation) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$insertOrUpdateAsync$14(CircuitEntity[] circuitEntityArr, Continuation continuation) {
        return super.insertOrUpdateAsync((Object[]) circuitEntityArr, (Continuation<? super Unit>) continuation);
    }

    @Override // com.piaggio.bike.database.dao.CircuitDao
    public Object getAll(final Continuation<? super List<CircuitEntity>> $completion) {
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.CircuitDao_Impl$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitDao_Impl.lambda$getAll$15((SQLiteConnection) obj);
            }
        }, $completion);
    }

    static /* synthetic */ List lambda$getAll$15(SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM tbl_circuit");
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "thumbnail");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, UserDataStore.COUNTRY);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "latitude");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "longitude");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "flag");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_updated");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "detail_data");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(new CircuitEntity(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4), sQLiteStatementPrepare.getDouble(columnIndexOrThrow5), sQLiteStatementPrepare.getDouble(columnIndexOrThrow6), sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7), sQLiteStatementPrepare.getLong(columnIndexOrThrow8), sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9), sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10)));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    @Override // com.piaggio.bike.database.dao.CircuitDao
    public Object getById(final String id, final Continuation<? super CircuitEntity> $completion) {
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.CircuitDao_Impl$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitDao_Impl.lambda$getById$16(id, (SQLiteConnection) obj);
            }
        }, $completion);
    }

    static /* synthetic */ CircuitEntity lambda$getById$16(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM tbl_circuit WHERE id = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "thumbnail");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, UserDataStore.COUNTRY);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "latitude");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "longitude");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "flag");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_updated");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "detail_data");
            CircuitEntity circuitEntity = null;
            if (sQLiteStatementPrepare.step()) {
                circuitEntity = new CircuitEntity(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4), sQLiteStatementPrepare.getDouble(columnIndexOrThrow5), sQLiteStatementPrepare.getDouble(columnIndexOrThrow6), sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7), sQLiteStatementPrepare.getLong(columnIndexOrThrow8), sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9), sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
            }
            sQLiteStatementPrepare.close();
            return circuitEntity;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.CircuitDao
    public Object getByCountry(final String country, final Continuation<? super List<CircuitEntity>> $completion) {
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.CircuitDao_Impl$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitDao_Impl.lambda$getByCountry$17(country, (SQLiteConnection) obj);
            }
        }, $completion);
    }

    static /* synthetic */ List lambda$getByCountry$17(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM tbl_circuit WHERE country = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "thumbnail");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, UserDataStore.COUNTRY);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "latitude");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "longitude");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "flag");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_updated");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "detail_data");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(new CircuitEntity(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4), sQLiteStatementPrepare.getDouble(columnIndexOrThrow5), sQLiteStatementPrepare.getDouble(columnIndexOrThrow6), sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7), sQLiteStatementPrepare.getLong(columnIndexOrThrow8), sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9), sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10)));
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.CircuitDao
    public Object deleteById(final String id, final Continuation<? super Unit> $completion) {
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.CircuitDao_Impl$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitDao_Impl.lambda$deleteById$18(id, (SQLiteConnection) obj);
            }
        }, $completion);
    }

    static /* synthetic */ Unit lambda$deleteById$18(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("DELETE FROM tbl_circuit WHERE id = ?");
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

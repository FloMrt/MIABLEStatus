package com.piaggio.bike.database.dao;

import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.piaggio.bike.database.entities.NavigatorLicenseEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes4.dex */
public final class NavigatorLicenseDao_Impl extends NavigatorLicenseDao {
    private final RoomDatabase __db;
    private final EntityInsertAdapter<NavigatorLicenseEntity> __insertAdapterOfNavigatorLicenseEntity = new EntityInsertAdapter<NavigatorLicenseEntity>() { // from class: com.piaggio.bike.database.dao.NavigatorLicenseDao_Impl.1
        @Override // androidx.room.EntityInsertAdapter
        protected String createQuery() {
            return "INSERT OR ABORT INTO `tbl_navigator_license` (`_id`,`user_id`,`vid`,`ts`,`exp`,`brand`,`model`,`status`) VALUES (?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityInsertAdapter
        public void bind(final SQLiteStatement statement, final NavigatorLicenseEntity entity) {
            if (entity.get_id() == null) {
                statement.mo212bindNull(1);
            } else {
                statement.mo213bindText(1, entity.get_id());
            }
            if (entity.getUserId() == null) {
                statement.mo212bindNull(2);
            } else {
                statement.mo213bindText(2, entity.getUserId());
            }
            if (entity.getVid() == null) {
                statement.mo212bindNull(3);
            } else {
                statement.mo213bindText(3, entity.getVid());
            }
            statement.mo211bindLong(4, entity.getTs());
            statement.mo211bindLong(5, entity.getExp());
            if (entity.getBrand() == null) {
                statement.mo212bindNull(6);
            } else {
                statement.mo213bindText(6, entity.getBrand());
            }
            if (entity.getModel() == null) {
                statement.mo212bindNull(7);
            } else {
                statement.mo213bindText(7, entity.getModel());
            }
            if (entity.getStatus() == null) {
                statement.mo212bindNull(8);
            } else {
                statement.mo213bindText(8, entity.getStatus());
            }
        }
    };
    private final EntityInsertAdapter<NavigatorLicenseEntity> __insertAdapterOfNavigatorLicenseEntity_1 = new EntityInsertAdapter<NavigatorLicenseEntity>() { // from class: com.piaggio.bike.database.dao.NavigatorLicenseDao_Impl.2
        @Override // androidx.room.EntityInsertAdapter
        protected String createQuery() {
            return "INSERT OR IGNORE INTO `tbl_navigator_license` (`_id`,`user_id`,`vid`,`ts`,`exp`,`brand`,`model`,`status`) VALUES (?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityInsertAdapter
        public void bind(final SQLiteStatement statement, final NavigatorLicenseEntity entity) {
            if (entity.get_id() == null) {
                statement.mo212bindNull(1);
            } else {
                statement.mo213bindText(1, entity.get_id());
            }
            if (entity.getUserId() == null) {
                statement.mo212bindNull(2);
            } else {
                statement.mo213bindText(2, entity.getUserId());
            }
            if (entity.getVid() == null) {
                statement.mo212bindNull(3);
            } else {
                statement.mo213bindText(3, entity.getVid());
            }
            statement.mo211bindLong(4, entity.getTs());
            statement.mo211bindLong(5, entity.getExp());
            if (entity.getBrand() == null) {
                statement.mo212bindNull(6);
            } else {
                statement.mo213bindText(6, entity.getBrand());
            }
            if (entity.getModel() == null) {
                statement.mo212bindNull(7);
            } else {
                statement.mo213bindText(7, entity.getModel());
            }
            if (entity.getStatus() == null) {
                statement.mo212bindNull(8);
            } else {
                statement.mo213bindText(8, entity.getStatus());
            }
        }
    };
    private final EntityDeleteOrUpdateAdapter<NavigatorLicenseEntity> __deleteAdapterOfNavigatorLicenseEntity = new EntityDeleteOrUpdateAdapter<NavigatorLicenseEntity>() { // from class: com.piaggio.bike.database.dao.NavigatorLicenseDao_Impl.3
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        protected String createQuery() {
            return "DELETE FROM `tbl_navigator_license` WHERE `vid` = ? AND `user_id` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public void bind(final SQLiteStatement statement, final NavigatorLicenseEntity entity) {
            if (entity.getVid() == null) {
                statement.mo212bindNull(1);
            } else {
                statement.mo213bindText(1, entity.getVid());
            }
            if (entity.getUserId() == null) {
                statement.mo212bindNull(2);
            } else {
                statement.mo213bindText(2, entity.getUserId());
            }
        }
    };
    private final EntityDeleteOrUpdateAdapter<NavigatorLicenseEntity> __updateAdapterOfNavigatorLicenseEntity = new EntityDeleteOrUpdateAdapter<NavigatorLicenseEntity>() { // from class: com.piaggio.bike.database.dao.NavigatorLicenseDao_Impl.4
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        protected String createQuery() {
            return "UPDATE OR ABORT `tbl_navigator_license` SET `_id` = ?,`user_id` = ?,`vid` = ?,`ts` = ?,`exp` = ?,`brand` = ?,`model` = ?,`status` = ? WHERE `vid` = ? AND `user_id` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public void bind(final SQLiteStatement statement, final NavigatorLicenseEntity entity) {
            if (entity.get_id() == null) {
                statement.mo212bindNull(1);
            } else {
                statement.mo213bindText(1, entity.get_id());
            }
            if (entity.getUserId() == null) {
                statement.mo212bindNull(2);
            } else {
                statement.mo213bindText(2, entity.getUserId());
            }
            if (entity.getVid() == null) {
                statement.mo212bindNull(3);
            } else {
                statement.mo213bindText(3, entity.getVid());
            }
            statement.mo211bindLong(4, entity.getTs());
            statement.mo211bindLong(5, entity.getExp());
            if (entity.getBrand() == null) {
                statement.mo212bindNull(6);
            } else {
                statement.mo213bindText(6, entity.getBrand());
            }
            if (entity.getModel() == null) {
                statement.mo212bindNull(7);
            } else {
                statement.mo213bindText(7, entity.getModel());
            }
            if (entity.getStatus() == null) {
                statement.mo212bindNull(8);
            } else {
                statement.mo213bindText(8, entity.getStatus());
            }
            if (entity.getVid() == null) {
                statement.mo212bindNull(9);
            } else {
                statement.mo213bindText(9, entity.getVid());
            }
            if (entity.getUserId() == null) {
                statement.mo212bindNull(10);
            } else {
                statement.mo213bindText(10, entity.getUserId());
            }
        }
    };

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrIgnoreAsync(final NavigatorLicenseEntity obj, final Continuation $completion) {
        return insertOrIgnoreAsync2(obj, (Continuation<? super Long>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrIgnoreAsync(final NavigatorLicenseEntity[] obj, final Continuation $completion) {
        return insertOrIgnoreAsync2(obj, (Continuation<? super List<Long>>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrUpdateAsync(final NavigatorLicenseEntity[] obj, final Continuation $completion) {
        return insertOrUpdateAsync2(obj, (Continuation<? super Unit>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object updateAsync(final NavigatorLicenseEntity obj, final Continuation $completion) {
        return updateAsync2(obj, (Continuation<? super Integer>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object updateAsync(final NavigatorLicenseEntity[] obj, final Continuation $completion) {
        return updateAsync2(obj, (Continuation<? super Integer>) $completion);
    }

    public NavigatorLicenseDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public long insert(final NavigatorLicenseEntity obj) {
        obj.getClass();
        return ((Long) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.NavigatorLicenseDao_Impl$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insert$0(obj, (SQLiteConnection) obj2);
            }
        })).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insert$0(NavigatorLicenseEntity navigatorLicenseEntity, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfNavigatorLicenseEntity.insertAndReturnId(sQLiteConnection, navigatorLicenseEntity));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public List<Long> insert(final NavigatorLicenseEntity... obj) {
        obj.getClass();
        return (List) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.NavigatorLicenseDao_Impl$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insert$1(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insert$1(NavigatorLicenseEntity[] navigatorLicenseEntityArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfNavigatorLicenseEntity.insertAndReturnIdsList(sQLiteConnection, navigatorLicenseEntityArr);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public long insertOrIgnore(final NavigatorLicenseEntity obj) {
        obj.getClass();
        return ((Long) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.NavigatorLicenseDao_Impl$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnore$2(obj, (SQLiteConnection) obj2);
            }
        })).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insertOrIgnore$2(NavigatorLicenseEntity navigatorLicenseEntity, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfNavigatorLicenseEntity_1.insertAndReturnId(sQLiteConnection, navigatorLicenseEntity));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public List<Long> insertOrIgnore(final NavigatorLicenseEntity... obj) {
        obj.getClass();
        return (List) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.NavigatorLicenseDao_Impl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnore$3(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertOrIgnore$3(NavigatorLicenseEntity[] navigatorLicenseEntityArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfNavigatorLicenseEntity_1.insertAndReturnIdsList(sQLiteConnection, navigatorLicenseEntityArr);
    }

    /* JADX INFO: renamed from: insertOrIgnoreAsync, reason: avoid collision after fix types in other method */
    public Object insertOrIgnoreAsync2(final NavigatorLicenseEntity obj, final Continuation<? super Long> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.NavigatorLicenseDao_Impl$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnoreAsync$4(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insertOrIgnoreAsync$4(NavigatorLicenseEntity navigatorLicenseEntity, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfNavigatorLicenseEntity_1.insertAndReturnId(sQLiteConnection, navigatorLicenseEntity));
    }

    /* JADX INFO: renamed from: insertOrIgnoreAsync, reason: avoid collision after fix types in other method */
    public Object insertOrIgnoreAsync2(final NavigatorLicenseEntity[] obj, final Continuation<? super List<Long>> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.NavigatorLicenseDao_Impl$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnoreAsync$5(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertOrIgnoreAsync$5(NavigatorLicenseEntity[] navigatorLicenseEntityArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfNavigatorLicenseEntity_1.insertAndReturnIdsList(sQLiteConnection, navigatorLicenseEntityArr);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int delete(final NavigatorLicenseEntity obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.NavigatorLicenseDao_Impl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$delete$6(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$delete$6(NavigatorLicenseEntity navigatorLicenseEntity, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__deleteAdapterOfNavigatorLicenseEntity.handle(sQLiteConnection, navigatorLicenseEntity));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int delete(final NavigatorLicenseEntity... obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.NavigatorLicenseDao_Impl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$delete$7(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$delete$7(NavigatorLicenseEntity[] navigatorLicenseEntityArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__deleteAdapterOfNavigatorLicenseEntity.handleMultiple(sQLiteConnection, navigatorLicenseEntityArr));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int update(final NavigatorLicenseEntity obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.NavigatorLicenseDao_Impl$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$update$8(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$update$8(NavigatorLicenseEntity navigatorLicenseEntity, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfNavigatorLicenseEntity.handle(sQLiteConnection, navigatorLicenseEntity));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int update(final NavigatorLicenseEntity... obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.NavigatorLicenseDao_Impl$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$update$9(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$update$9(NavigatorLicenseEntity[] navigatorLicenseEntityArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfNavigatorLicenseEntity.handleMultiple(sQLiteConnection, navigatorLicenseEntityArr));
    }

    /* JADX INFO: renamed from: updateAsync, reason: avoid collision after fix types in other method */
    public Object updateAsync2(final NavigatorLicenseEntity obj, final Continuation<? super Integer> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.NavigatorLicenseDao_Impl$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$updateAsync$10(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateAsync$10(NavigatorLicenseEntity navigatorLicenseEntity, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfNavigatorLicenseEntity.handle(sQLiteConnection, navigatorLicenseEntity));
    }

    /* JADX INFO: renamed from: updateAsync, reason: avoid collision after fix types in other method */
    public Object updateAsync2(final NavigatorLicenseEntity[] obj, final Continuation<? super Integer> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.NavigatorLicenseDao_Impl$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$updateAsync$11(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateAsync$11(NavigatorLicenseEntity[] navigatorLicenseEntityArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfNavigatorLicenseEntity.handleMultiple(sQLiteConnection, navigatorLicenseEntityArr));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public void insertOrUpdate(final NavigatorLicenseEntity obj) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.NavigatorLicenseDao_Impl$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdate$12(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$insertOrUpdate$12(NavigatorLicenseEntity navigatorLicenseEntity, SQLiteConnection sQLiteConnection) {
        super.insertOrUpdate(navigatorLicenseEntity);
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public void insertOrUpdate(final NavigatorLicenseEntity... obj) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.NavigatorLicenseDao_Impl$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdate$13(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$insertOrUpdate$13(NavigatorLicenseEntity[] navigatorLicenseEntityArr, SQLiteConnection sQLiteConnection) {
        super.insertOrUpdate((Object[]) navigatorLicenseEntityArr);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: insertOrUpdateAsync, reason: avoid collision after fix types in other method */
    public Object insertOrUpdateAsync2(final NavigatorLicenseEntity[] obj, final Continuation<? super Unit> $completion) {
        return DBUtil.performInTransactionSuspending(this.__db, new Function1() { // from class: com.piaggio.bike.database.dao.NavigatorLicenseDao_Impl$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdateAsync$14(obj, (Continuation) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$insertOrUpdateAsync$14(NavigatorLicenseEntity[] navigatorLicenseEntityArr, Continuation continuation) {
        return super.insertOrUpdateAsync((Object[]) navigatorLicenseEntityArr, (Continuation<? super Unit>) continuation);
    }

    @Override // com.piaggio.bike.database.dao.NavigatorLicenseDao
    public Object query(final String vehicleId, final String userId, final Continuation<? super List<NavigatorLicenseEntity>> $completion) {
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.NavigatorLicenseDao_Impl$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavigatorLicenseDao_Impl.lambda$query$15(vehicleId, userId, (SQLiteConnection) obj);
            }
        }, $completion);
    }

    static /* synthetic */ List lambda$query$15(String str, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM tbl_navigator_license WHERE vid = ? AND user_id = ?");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "user_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ts");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, AuthenticationTokenClaims.JSON_KEY_EXP);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "brand");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DeviceRequestsHelper.DEVICE_INFO_MODEL);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "status");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(new NavigatorLicenseEntity(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), sQLiteStatementPrepare.getLong(columnIndexOrThrow4), sQLiteStatementPrepare.getLong(columnIndexOrThrow5), sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6), sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7), sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8)));
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.NavigatorLicenseDao
    public Flow<List<NavigatorLicenseEntity>> observe(final String vehicleId) {
        return FlowUtil.createFlow(this.__db, false, new String[]{"tbl_navigator_license"}, new Function1() { // from class: com.piaggio.bike.database.dao.NavigatorLicenseDao_Impl$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavigatorLicenseDao_Impl.lambda$observe$16(vehicleId, (SQLiteConnection) obj);
            }
        });
    }

    static /* synthetic */ List lambda$observe$16(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM tbl_navigator_license WHERE vid = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "user_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ts");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, AuthenticationTokenClaims.JSON_KEY_EXP);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "brand");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DeviceRequestsHelper.DEVICE_INFO_MODEL);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "status");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(new NavigatorLicenseEntity(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), sQLiteStatementPrepare.getLong(columnIndexOrThrow4), sQLiteStatementPrepare.getLong(columnIndexOrThrow5), sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6), sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7), sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8)));
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}

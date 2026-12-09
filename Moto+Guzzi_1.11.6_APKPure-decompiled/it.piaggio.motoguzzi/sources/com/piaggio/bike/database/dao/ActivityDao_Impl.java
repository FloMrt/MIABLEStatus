package com.piaggio.bike.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.piaggio.bike.database.entities.Activity;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityDao_Impl extends ActivityDao {
    private final RoomDatabase __db;
    private final Activity.TypeConv __typeConv = new Activity.TypeConv();
    private final EntityInsertAdapter<Activity> __insertAdapterOfActivity = new EntityInsertAdapter<Activity>() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl.1
        @Override // androidx.room.EntityInsertAdapter
        protected String createQuery() {
            return "INSERT OR ABORT INTO `Activity` (`id`,`vehicleId`,`userId`,`type`,`timestamp`,`endTimestamp`,`isAlarmOn`,`fuelLevel`,`startingValue`,`updatedValue`,`avgTripFuelConsumption`,`avgTripEnergyConsumption`,`soc`,`ecoLevelTrip`,`tripEnergyCons`,`tripEarnedKm`,`tripRecoveredEnergy`,`tractionControlCounter`,`updateTimestamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityInsertAdapter
        public void bind(SQLiteStatement sQLiteStatement, Activity activity) {
            if (activity.getId() == null) {
                sQLiteStatement.mo212bindNull(1);
            } else {
                sQLiteStatement.mo213bindText(1, activity.getId());
            }
            if (activity.getVehicleId() == null) {
                sQLiteStatement.mo212bindNull(2);
            } else {
                sQLiteStatement.mo213bindText(2, activity.getVehicleId());
            }
            if (activity.getUserId() == null) {
                sQLiteStatement.mo212bindNull(3);
            } else {
                sQLiteStatement.mo213bindText(3, activity.getUserId());
            }
            String string = ActivityDao_Impl.this.__typeConv.toString(activity.getType());
            if (string == null) {
                sQLiteStatement.mo212bindNull(4);
            } else {
                sQLiteStatement.mo213bindText(4, string);
            }
            sQLiteStatement.mo211bindLong(5, activity.getTimestamp());
            if (activity.getEndTimestamp() == null) {
                sQLiteStatement.mo212bindNull(6);
            } else {
                sQLiteStatement.mo211bindLong(6, activity.getEndTimestamp().longValue());
            }
            sQLiteStatement.mo211bindLong(7, activity.getIsAlarmOn() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(8, activity.getFuelLevel());
            sQLiteStatement.mo210bindDouble(9, activity.getStartingValue());
            sQLiteStatement.mo210bindDouble(10, activity.getUpdatedValue());
            sQLiteStatement.mo210bindDouble(11, activity.getAvgTripFuelConsumption());
            sQLiteStatement.mo210bindDouble(12, activity.getAvgTripEnergyConsumption());
            sQLiteStatement.mo210bindDouble(13, activity.getSoc());
            sQLiteStatement.mo210bindDouble(14, activity.getEcoLevelTrip());
            sQLiteStatement.mo210bindDouble(15, activity.getTripEnergyCons());
            sQLiteStatement.mo210bindDouble(16, activity.getTripEarnedKm());
            sQLiteStatement.mo210bindDouble(17, activity.getTripRecoveredEnergy());
            if (activity.getTractionControlCounter() == null) {
                sQLiteStatement.mo212bindNull(18);
            } else {
                sQLiteStatement.mo211bindLong(18, activity.getTractionControlCounter().intValue());
            }
            sQLiteStatement.mo211bindLong(19, activity.getUpdateTimestamp());
        }
    };
    private final EntityInsertAdapter<Activity> __insertAdapterOfActivity_1 = new EntityInsertAdapter<Activity>() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl.2
        @Override // androidx.room.EntityInsertAdapter
        protected String createQuery() {
            return "INSERT OR IGNORE INTO `Activity` (`id`,`vehicleId`,`userId`,`type`,`timestamp`,`endTimestamp`,`isAlarmOn`,`fuelLevel`,`startingValue`,`updatedValue`,`avgTripFuelConsumption`,`avgTripEnergyConsumption`,`soc`,`ecoLevelTrip`,`tripEnergyCons`,`tripEarnedKm`,`tripRecoveredEnergy`,`tractionControlCounter`,`updateTimestamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityInsertAdapter
        public void bind(SQLiteStatement sQLiteStatement, Activity activity) {
            if (activity.getId() == null) {
                sQLiteStatement.mo212bindNull(1);
            } else {
                sQLiteStatement.mo213bindText(1, activity.getId());
            }
            if (activity.getVehicleId() == null) {
                sQLiteStatement.mo212bindNull(2);
            } else {
                sQLiteStatement.mo213bindText(2, activity.getVehicleId());
            }
            if (activity.getUserId() == null) {
                sQLiteStatement.mo212bindNull(3);
            } else {
                sQLiteStatement.mo213bindText(3, activity.getUserId());
            }
            String string = ActivityDao_Impl.this.__typeConv.toString(activity.getType());
            if (string == null) {
                sQLiteStatement.mo212bindNull(4);
            } else {
                sQLiteStatement.mo213bindText(4, string);
            }
            sQLiteStatement.mo211bindLong(5, activity.getTimestamp());
            if (activity.getEndTimestamp() == null) {
                sQLiteStatement.mo212bindNull(6);
            } else {
                sQLiteStatement.mo211bindLong(6, activity.getEndTimestamp().longValue());
            }
            sQLiteStatement.mo211bindLong(7, activity.getIsAlarmOn() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(8, activity.getFuelLevel());
            sQLiteStatement.mo210bindDouble(9, activity.getStartingValue());
            sQLiteStatement.mo210bindDouble(10, activity.getUpdatedValue());
            sQLiteStatement.mo210bindDouble(11, activity.getAvgTripFuelConsumption());
            sQLiteStatement.mo210bindDouble(12, activity.getAvgTripEnergyConsumption());
            sQLiteStatement.mo210bindDouble(13, activity.getSoc());
            sQLiteStatement.mo210bindDouble(14, activity.getEcoLevelTrip());
            sQLiteStatement.mo210bindDouble(15, activity.getTripEnergyCons());
            sQLiteStatement.mo210bindDouble(16, activity.getTripEarnedKm());
            sQLiteStatement.mo210bindDouble(17, activity.getTripRecoveredEnergy());
            if (activity.getTractionControlCounter() == null) {
                sQLiteStatement.mo212bindNull(18);
            } else {
                sQLiteStatement.mo211bindLong(18, activity.getTractionControlCounter().intValue());
            }
            sQLiteStatement.mo211bindLong(19, activity.getUpdateTimestamp());
        }
    };
    private final EntityDeleteOrUpdateAdapter<Activity> __deleteAdapterOfActivity = new EntityDeleteOrUpdateAdapter<Activity>() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl.3
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        protected String createQuery() {
            return "DELETE FROM `Activity` WHERE `id` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public void bind(final SQLiteStatement statement, final Activity entity) {
            if (entity.getId() == null) {
                statement.mo212bindNull(1);
            } else {
                statement.mo213bindText(1, entity.getId());
            }
        }
    };
    private final EntityDeleteOrUpdateAdapter<Activity> __updateAdapterOfActivity = new EntityDeleteOrUpdateAdapter<Activity>() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl.4
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        protected String createQuery() {
            return "UPDATE OR ABORT `Activity` SET `id` = ?,`vehicleId` = ?,`userId` = ?,`type` = ?,`timestamp` = ?,`endTimestamp` = ?,`isAlarmOn` = ?,`fuelLevel` = ?,`startingValue` = ?,`updatedValue` = ?,`avgTripFuelConsumption` = ?,`avgTripEnergyConsumption` = ?,`soc` = ?,`ecoLevelTrip` = ?,`tripEnergyCons` = ?,`tripEarnedKm` = ?,`tripRecoveredEnergy` = ?,`tractionControlCounter` = ?,`updateTimestamp` = ? WHERE `id` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public void bind(SQLiteStatement sQLiteStatement, Activity activity) {
            if (activity.getId() == null) {
                sQLiteStatement.mo212bindNull(1);
            } else {
                sQLiteStatement.mo213bindText(1, activity.getId());
            }
            if (activity.getVehicleId() == null) {
                sQLiteStatement.mo212bindNull(2);
            } else {
                sQLiteStatement.mo213bindText(2, activity.getVehicleId());
            }
            if (activity.getUserId() == null) {
                sQLiteStatement.mo212bindNull(3);
            } else {
                sQLiteStatement.mo213bindText(3, activity.getUserId());
            }
            String string = ActivityDao_Impl.this.__typeConv.toString(activity.getType());
            if (string == null) {
                sQLiteStatement.mo212bindNull(4);
            } else {
                sQLiteStatement.mo213bindText(4, string);
            }
            sQLiteStatement.mo211bindLong(5, activity.getTimestamp());
            if (activity.getEndTimestamp() == null) {
                sQLiteStatement.mo212bindNull(6);
            } else {
                sQLiteStatement.mo211bindLong(6, activity.getEndTimestamp().longValue());
            }
            sQLiteStatement.mo211bindLong(7, activity.getIsAlarmOn() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(8, activity.getFuelLevel());
            sQLiteStatement.mo210bindDouble(9, activity.getStartingValue());
            sQLiteStatement.mo210bindDouble(10, activity.getUpdatedValue());
            sQLiteStatement.mo210bindDouble(11, activity.getAvgTripFuelConsumption());
            sQLiteStatement.mo210bindDouble(12, activity.getAvgTripEnergyConsumption());
            sQLiteStatement.mo210bindDouble(13, activity.getSoc());
            sQLiteStatement.mo210bindDouble(14, activity.getEcoLevelTrip());
            sQLiteStatement.mo210bindDouble(15, activity.getTripEnergyCons());
            sQLiteStatement.mo210bindDouble(16, activity.getTripEarnedKm());
            sQLiteStatement.mo210bindDouble(17, activity.getTripRecoveredEnergy());
            if (activity.getTractionControlCounter() == null) {
                sQLiteStatement.mo212bindNull(18);
            } else {
                sQLiteStatement.mo211bindLong(18, activity.getTractionControlCounter().intValue());
            }
            sQLiteStatement.mo211bindLong(19, activity.getUpdateTimestamp());
            if (activity.getId() == null) {
                sQLiteStatement.mo212bindNull(20);
            } else {
                sQLiteStatement.mo213bindText(20, activity.getId());
            }
        }
    };

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrIgnoreAsync(final Activity obj, final Continuation $completion) {
        return insertOrIgnoreAsync2(obj, (Continuation<? super Long>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrIgnoreAsync(final Activity[] obj, final Continuation $completion) {
        return insertOrIgnoreAsync2(obj, (Continuation<? super List<Long>>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrUpdateAsync(final Activity[] obj, final Continuation $completion) {
        return insertOrUpdateAsync2(obj, (Continuation<? super Unit>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object updateAsync(final Activity obj, final Continuation $completion) {
        return updateAsync2(obj, (Continuation<? super Integer>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object updateAsync(final Activity[] obj, final Continuation $completion) {
        return updateAsync2(obj, (Continuation<? super Integer>) $completion);
    }

    public ActivityDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public long insert(final Activity obj) {
        obj.getClass();
        return ((Long) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insert$0(obj, (SQLiteConnection) obj2);
            }
        })).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insert$0(Activity activity, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfActivity.insertAndReturnId(sQLiteConnection, activity));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public List<Long> insert(final Activity... obj) {
        obj.getClass();
        return (List) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda27
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insert$1(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insert$1(Activity[] activityArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfActivity.insertAndReturnIdsList(sQLiteConnection, activityArr);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public long insertOrIgnore(final Activity obj) {
        obj.getClass();
        return ((Long) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda25
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnore$2(obj, (SQLiteConnection) obj2);
            }
        })).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insertOrIgnore$2(Activity activity, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfActivity_1.insertAndReturnId(sQLiteConnection, activity));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public List<Long> insertOrIgnore(final Activity... obj) {
        obj.getClass();
        return (List) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnore$3(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertOrIgnore$3(Activity[] activityArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfActivity_1.insertAndReturnIdsList(sQLiteConnection, activityArr);
    }

    /* JADX INFO: renamed from: insertOrIgnoreAsync, reason: avoid collision after fix types in other method */
    public Object insertOrIgnoreAsync2(final Activity obj, final Continuation<? super Long> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnoreAsync$4(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insertOrIgnoreAsync$4(Activity activity, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfActivity_1.insertAndReturnId(sQLiteConnection, activity));
    }

    /* JADX INFO: renamed from: insertOrIgnoreAsync, reason: avoid collision after fix types in other method */
    public Object insertOrIgnoreAsync2(final Activity[] obj, final Continuation<? super List<Long>> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnoreAsync$5(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertOrIgnoreAsync$5(Activity[] activityArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfActivity_1.insertAndReturnIdsList(sQLiteConnection, activityArr);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int delete(final Activity obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$delete$6(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$delete$6(Activity activity, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__deleteAdapterOfActivity.handle(sQLiteConnection, activity));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int delete(final Activity... obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$delete$7(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$delete$7(Activity[] activityArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__deleteAdapterOfActivity.handleMultiple(sQLiteConnection, activityArr));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int update(final Activity obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$update$8(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$update$8(Activity activity, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfActivity.handle(sQLiteConnection, activity));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int update(final Activity... obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$update$9(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$update$9(Activity[] activityArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfActivity.handleMultiple(sQLiteConnection, activityArr));
    }

    /* JADX INFO: renamed from: updateAsync, reason: avoid collision after fix types in other method */
    public Object updateAsync2(final Activity obj, final Continuation<? super Integer> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$updateAsync$10(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateAsync$10(Activity activity, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfActivity.handle(sQLiteConnection, activity));
    }

    /* JADX INFO: renamed from: updateAsync, reason: avoid collision after fix types in other method */
    public Object updateAsync2(final Activity[] obj, final Continuation<? super Integer> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda24
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$updateAsync$11(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateAsync$11(Activity[] activityArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfActivity.handleMultiple(sQLiteConnection, activityArr));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public void insertOrUpdate(final Activity obj) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdate$12(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$insertOrUpdate$12(Activity activity, SQLiteConnection sQLiteConnection) {
        super.insertOrUpdate(activity);
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public void insertOrUpdate(final Activity... obj) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdate$13(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$insertOrUpdate$13(Activity[] activityArr, SQLiteConnection sQLiteConnection) {
        super.insertOrUpdate((Object[]) activityArr);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: insertOrUpdateAsync, reason: avoid collision after fix types in other method */
    public Object insertOrUpdateAsync2(final Activity[] obj, final Continuation<? super Unit> $completion) {
        return DBUtil.performInTransactionSuspending(this.__db, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdateAsync$14(obj, (Continuation) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$insertOrUpdateAsync$14(Activity[] activityArr, Continuation continuation) {
        return super.insertOrUpdateAsync((Object[]) activityArr, (Continuation<? super Unit>) continuation);
    }

    @Override // com.piaggio.bike.database.dao.ActivityDao
    public List<Activity> getAll(final String userId) {
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.lambda$getAll$15(userId, (SQLiteConnection) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getAll$15(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM activity WHERE userId = ? ORDER BY timestamp DESC");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vehicleId");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "userId");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "endTimestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isAlarmOn");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fuelLevel");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "startingValue");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updatedValue");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avgTripFuelConsumption");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avgTripEnergyConsumption");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "soc");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ecoLevelTrip");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripEnergyCons");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripEarnedKm");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripRecoveredEnergy");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tractionControlCounter");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                Activity activity = new Activity(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), this.__typeConv.toType(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4)));
                activity.setTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                activity.setEndTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
                activity.setAlarmOn(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0);
                activity.setFuelLevel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                activity.setStartingValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow9));
                activity.setUpdatedValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow10));
                activity.setAvgTripFuelConsumption(sQLiteStatementPrepare.getDouble(columnIndexOrThrow11));
                activity.setAvgTripEnergyConsumption(sQLiteStatementPrepare.getDouble(columnIndexOrThrow12));
                activity.setSoc(sQLiteStatementPrepare.getDouble(columnIndexOrThrow13));
                int i = columnIndexOrThrow14;
                activity.setEcoLevelTrip(sQLiteStatementPrepare.getDouble(i));
                int i2 = columnIndexOrThrow15;
                activity.setTripEnergyCons(sQLiteStatementPrepare.getDouble(i2));
                columnIndexOrThrow15 = i2;
                int i3 = columnIndexOrThrow16;
                activity.setTripEarnedKm(sQLiteStatementPrepare.getDouble(i3));
                columnIndexOrThrow16 = i3;
                int i4 = columnIndexOrThrow17;
                activity.setTripRecoveredEnergy(sQLiteStatementPrepare.getDouble(i4));
                int i5 = columnIndexOrThrow18;
                activity.setTractionControlCounter(sQLiteStatementPrepare.isNull(i5) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i5)));
                columnIndexOrThrow17 = i4;
                columnIndexOrThrow18 = i5;
                int i6 = columnIndexOrThrow19;
                activity.setUpdateTimestamp(sQLiteStatementPrepare.getLong(i6));
                arrayList = arrayList;
                arrayList.add(activity);
                columnIndexOrThrow14 = i;
                columnIndexOrThrow19 = i6;
                columnIndexOrThrow = columnIndexOrThrow;
                columnIndexOrThrow2 = columnIndexOrThrow2;
                columnIndexOrThrow3 = columnIndexOrThrow3;
                columnIndexOrThrow4 = columnIndexOrThrow4;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.ActivityDao
    public Object getAllAsync(final String userId, final Continuation<? super List<Activity>> $completion) {
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.lambda$getAllAsync$16(userId, (SQLiteConnection) obj);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getAllAsync$16(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM activity WHERE userId = ? ORDER BY timestamp DESC");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vehicleId");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "userId");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "endTimestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isAlarmOn");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fuelLevel");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "startingValue");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updatedValue");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avgTripFuelConsumption");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avgTripEnergyConsumption");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "soc");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ecoLevelTrip");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripEnergyCons");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripEarnedKm");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripRecoveredEnergy");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tractionControlCounter");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                Activity activity = new Activity(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), this.__typeConv.toType(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4)));
                activity.setTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                activity.setEndTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
                activity.setAlarmOn(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0);
                activity.setFuelLevel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                activity.setStartingValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow9));
                activity.setUpdatedValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow10));
                activity.setAvgTripFuelConsumption(sQLiteStatementPrepare.getDouble(columnIndexOrThrow11));
                activity.setAvgTripEnergyConsumption(sQLiteStatementPrepare.getDouble(columnIndexOrThrow12));
                activity.setSoc(sQLiteStatementPrepare.getDouble(columnIndexOrThrow13));
                int i = columnIndexOrThrow14;
                activity.setEcoLevelTrip(sQLiteStatementPrepare.getDouble(i));
                int i2 = columnIndexOrThrow15;
                activity.setTripEnergyCons(sQLiteStatementPrepare.getDouble(i2));
                columnIndexOrThrow15 = i2;
                int i3 = columnIndexOrThrow16;
                activity.setTripEarnedKm(sQLiteStatementPrepare.getDouble(i3));
                columnIndexOrThrow16 = i3;
                int i4 = columnIndexOrThrow17;
                activity.setTripRecoveredEnergy(sQLiteStatementPrepare.getDouble(i4));
                int i5 = columnIndexOrThrow18;
                activity.setTractionControlCounter(sQLiteStatementPrepare.isNull(i5) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i5)));
                columnIndexOrThrow17 = i4;
                columnIndexOrThrow18 = i5;
                int i6 = columnIndexOrThrow19;
                activity.setUpdateTimestamp(sQLiteStatementPrepare.getLong(i6));
                arrayList = arrayList;
                arrayList.add(activity);
                columnIndexOrThrow14 = i;
                columnIndexOrThrow19 = i6;
                columnIndexOrThrow = columnIndexOrThrow;
                columnIndexOrThrow2 = columnIndexOrThrow2;
                columnIndexOrThrow3 = columnIndexOrThrow3;
                columnIndexOrThrow4 = columnIndexOrThrow4;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.ActivityDao
    public List<Activity> getAllByIds(final String userId, final List<String> idList) {
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM activity WHERE userId = ? AND id IN(");
        StringUtil.appendPlaceholders(sb, idList.size());
        sb.append(Constants.CLOSER);
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.lambda$getAllByIds$17(string, userId, idList, (SQLiteConnection) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getAllByIds$17(String str, String str2, List list, SQLiteConnection sQLiteConnection) {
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
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vehicleId");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "userId");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "endTimestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isAlarmOn");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fuelLevel");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "startingValue");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updatedValue");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avgTripFuelConsumption");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avgTripEnergyConsumption");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "soc");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ecoLevelTrip");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripEnergyCons");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripEarnedKm");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripRecoveredEnergy");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tractionControlCounter");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                Activity activity = new Activity(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), this.__typeConv.toType(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4)));
                activity.setTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                activity.setEndTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
                activity.setAlarmOn(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0);
                activity.setFuelLevel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                activity.setStartingValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow9));
                activity.setUpdatedValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow10));
                activity.setAvgTripFuelConsumption(sQLiteStatementPrepare.getDouble(columnIndexOrThrow11));
                activity.setAvgTripEnergyConsumption(sQLiteStatementPrepare.getDouble(columnIndexOrThrow12));
                activity.setSoc(sQLiteStatementPrepare.getDouble(columnIndexOrThrow13));
                int i2 = columnIndexOrThrow14;
                activity.setEcoLevelTrip(sQLiteStatementPrepare.getDouble(i2));
                int i3 = columnIndexOrThrow15;
                activity.setTripEnergyCons(sQLiteStatementPrepare.getDouble(i3));
                int i4 = columnIndexOrThrow16;
                columnIndexOrThrow15 = i3;
                activity.setTripEarnedKm(sQLiteStatementPrepare.getDouble(i4));
                int i5 = columnIndexOrThrow17;
                columnIndexOrThrow16 = i4;
                activity.setTripRecoveredEnergy(sQLiteStatementPrepare.getDouble(i5));
                int i6 = columnIndexOrThrow18;
                activity.setTractionControlCounter(sQLiteStatementPrepare.isNull(i6) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i6)));
                columnIndexOrThrow17 = i5;
                columnIndexOrThrow18 = i6;
                int i7 = columnIndexOrThrow19;
                activity.setUpdateTimestamp(sQLiteStatementPrepare.getLong(i7));
                arrayList = arrayList;
                arrayList.add(activity);
                columnIndexOrThrow14 = i2;
                columnIndexOrThrow19 = i7;
                columnIndexOrThrow = columnIndexOrThrow;
                columnIndexOrThrow2 = columnIndexOrThrow2;
                columnIndexOrThrow3 = columnIndexOrThrow3;
                columnIndexOrThrow4 = columnIndexOrThrow4;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.ActivityDao
    public LiveData<List<Activity>> getByVehicle(final String vehicleId) {
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"activity"}, false, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda26
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.lambda$getByVehicle$18(vehicleId, (SQLiteConnection) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getByVehicle$18(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM activity WHERE vehicleId = ? ORDER BY timestamp DESC LIMIT 30");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vehicleId");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "userId");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "endTimestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isAlarmOn");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fuelLevel");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "startingValue");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updatedValue");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avgTripFuelConsumption");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avgTripEnergyConsumption");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "soc");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ecoLevelTrip");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripEnergyCons");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripEarnedKm");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripRecoveredEnergy");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tractionControlCounter");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                Activity activity = new Activity(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), this.__typeConv.toType(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4)));
                activity.setTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                activity.setEndTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
                activity.setAlarmOn(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0);
                activity.setFuelLevel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                activity.setStartingValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow9));
                activity.setUpdatedValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow10));
                activity.setAvgTripFuelConsumption(sQLiteStatementPrepare.getDouble(columnIndexOrThrow11));
                activity.setAvgTripEnergyConsumption(sQLiteStatementPrepare.getDouble(columnIndexOrThrow12));
                activity.setSoc(sQLiteStatementPrepare.getDouble(columnIndexOrThrow13));
                int i = columnIndexOrThrow14;
                activity.setEcoLevelTrip(sQLiteStatementPrepare.getDouble(i));
                int i2 = columnIndexOrThrow15;
                activity.setTripEnergyCons(sQLiteStatementPrepare.getDouble(i2));
                columnIndexOrThrow15 = i2;
                int i3 = columnIndexOrThrow16;
                activity.setTripEarnedKm(sQLiteStatementPrepare.getDouble(i3));
                columnIndexOrThrow16 = i3;
                int i4 = columnIndexOrThrow17;
                activity.setTripRecoveredEnergy(sQLiteStatementPrepare.getDouble(i4));
                int i5 = columnIndexOrThrow18;
                activity.setTractionControlCounter(sQLiteStatementPrepare.isNull(i5) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i5)));
                columnIndexOrThrow17 = i4;
                columnIndexOrThrow18 = i5;
                int i6 = columnIndexOrThrow19;
                activity.setUpdateTimestamp(sQLiteStatementPrepare.getLong(i6));
                arrayList = arrayList;
                arrayList.add(activity);
                columnIndexOrThrow14 = i;
                columnIndexOrThrow19 = i6;
                columnIndexOrThrow = columnIndexOrThrow;
                columnIndexOrThrow2 = columnIndexOrThrow2;
                columnIndexOrThrow3 = columnIndexOrThrow3;
                columnIndexOrThrow4 = columnIndexOrThrow4;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.ActivityDao
    public LiveData<List<Activity>> getAllByVehicle(final String vehicleId) {
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"activity"}, false, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.lambda$getAllByVehicle$19(vehicleId, (SQLiteConnection) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getAllByVehicle$19(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM activity WHERE vehicleId = ? ORDER BY timestamp DESC");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vehicleId");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "userId");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "endTimestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isAlarmOn");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fuelLevel");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "startingValue");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updatedValue");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avgTripFuelConsumption");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avgTripEnergyConsumption");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "soc");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ecoLevelTrip");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripEnergyCons");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripEarnedKm");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripRecoveredEnergy");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tractionControlCounter");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                Activity activity = new Activity(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), this.__typeConv.toType(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4)));
                activity.setTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                activity.setEndTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
                activity.setAlarmOn(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0);
                activity.setFuelLevel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                activity.setStartingValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow9));
                activity.setUpdatedValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow10));
                activity.setAvgTripFuelConsumption(sQLiteStatementPrepare.getDouble(columnIndexOrThrow11));
                activity.setAvgTripEnergyConsumption(sQLiteStatementPrepare.getDouble(columnIndexOrThrow12));
                activity.setSoc(sQLiteStatementPrepare.getDouble(columnIndexOrThrow13));
                int i = columnIndexOrThrow14;
                activity.setEcoLevelTrip(sQLiteStatementPrepare.getDouble(i));
                int i2 = columnIndexOrThrow15;
                activity.setTripEnergyCons(sQLiteStatementPrepare.getDouble(i2));
                columnIndexOrThrow15 = i2;
                int i3 = columnIndexOrThrow16;
                activity.setTripEarnedKm(sQLiteStatementPrepare.getDouble(i3));
                columnIndexOrThrow16 = i3;
                int i4 = columnIndexOrThrow17;
                activity.setTripRecoveredEnergy(sQLiteStatementPrepare.getDouble(i4));
                int i5 = columnIndexOrThrow18;
                activity.setTractionControlCounter(sQLiteStatementPrepare.isNull(i5) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i5)));
                columnIndexOrThrow17 = i4;
                columnIndexOrThrow18 = i5;
                int i6 = columnIndexOrThrow19;
                activity.setUpdateTimestamp(sQLiteStatementPrepare.getLong(i6));
                arrayList = arrayList;
                arrayList.add(activity);
                columnIndexOrThrow14 = i;
                columnIndexOrThrow19 = i6;
                columnIndexOrThrow = columnIndexOrThrow;
                columnIndexOrThrow2 = columnIndexOrThrow2;
                columnIndexOrThrow3 = columnIndexOrThrow3;
                columnIndexOrThrow4 = columnIndexOrThrow4;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.ActivityDao
    public List<Activity> getAllByVehicle(final String vehicleId, final Activity.Type type) {
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda28
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.lambda$getAllByVehicle$20(vehicleId, type, (SQLiteConnection) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getAllByVehicle$20(String str, Activity.Type type, SQLiteConnection sQLiteConnection) {
        ActivityDao_Impl activityDao_Impl = this;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM activity WHERE vehicleId = ? AND type = ? ORDER BY timestamp DESC");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            String string = activityDao_Impl.__typeConv.toString(type);
            if (string == null) {
                sQLiteStatementPrepare.mo212bindNull(2);
            } else {
                sQLiteStatementPrepare.mo213bindText(2, string);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vehicleId");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "userId");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "endTimestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isAlarmOn");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fuelLevel");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "startingValue");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updatedValue");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avgTripFuelConsumption");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avgTripEnergyConsumption");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "soc");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ecoLevelTrip");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripEnergyCons");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripEarnedKm");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripRecoveredEnergy");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tractionControlCounter");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                Activity activity = new Activity(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), activityDao_Impl.__typeConv.toType(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4)));
                activity.setTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                activity.setEndTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
                activity.setAlarmOn(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0);
                activity.setFuelLevel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                activity.setStartingValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow9));
                activity.setUpdatedValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow10));
                activity.setAvgTripFuelConsumption(sQLiteStatementPrepare.getDouble(columnIndexOrThrow11));
                activity.setAvgTripEnergyConsumption(sQLiteStatementPrepare.getDouble(columnIndexOrThrow12));
                activity.setSoc(sQLiteStatementPrepare.getDouble(columnIndexOrThrow13));
                int i = columnIndexOrThrow14;
                activity.setEcoLevelTrip(sQLiteStatementPrepare.getDouble(i));
                int i2 = columnIndexOrThrow15;
                activity.setTripEnergyCons(sQLiteStatementPrepare.getDouble(i2));
                columnIndexOrThrow14 = i;
                int i3 = columnIndexOrThrow16;
                activity.setTripEarnedKm(sQLiteStatementPrepare.getDouble(i3));
                columnIndexOrThrow15 = i2;
                columnIndexOrThrow16 = i3;
                int i4 = columnIndexOrThrow17;
                activity.setTripRecoveredEnergy(sQLiteStatementPrepare.getDouble(i4));
                int i5 = columnIndexOrThrow18;
                activity.setTractionControlCounter(sQLiteStatementPrepare.isNull(i5) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i5)));
                int i6 = columnIndexOrThrow19;
                activity.setUpdateTimestamp(sQLiteStatementPrepare.getLong(i6));
                arrayList2.add(activity);
                columnIndexOrThrow17 = i4;
                columnIndexOrThrow18 = i5;
                columnIndexOrThrow19 = i6;
                arrayList = arrayList2;
                columnIndexOrThrow = columnIndexOrThrow;
                columnIndexOrThrow2 = columnIndexOrThrow2;
                columnIndexOrThrow3 = columnIndexOrThrow3;
                columnIndexOrThrow4 = columnIndexOrThrow4;
                activityDao_Impl = this;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.ActivityDao
    public List<Activity> getAllByVehicleNotLive(final String vehicleId) {
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.lambda$getAllByVehicleNotLive$21(vehicleId, (SQLiteConnection) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getAllByVehicleNotLive$21(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM activity WHERE vehicleId = ? ORDER BY timestamp DESC");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vehicleId");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "userId");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "endTimestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isAlarmOn");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fuelLevel");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "startingValue");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updatedValue");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avgTripFuelConsumption");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avgTripEnergyConsumption");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "soc");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ecoLevelTrip");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripEnergyCons");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripEarnedKm");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripRecoveredEnergy");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tractionControlCounter");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                Activity activity = new Activity(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), this.__typeConv.toType(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4)));
                activity.setTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                activity.setEndTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
                activity.setAlarmOn(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0);
                activity.setFuelLevel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                activity.setStartingValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow9));
                activity.setUpdatedValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow10));
                activity.setAvgTripFuelConsumption(sQLiteStatementPrepare.getDouble(columnIndexOrThrow11));
                activity.setAvgTripEnergyConsumption(sQLiteStatementPrepare.getDouble(columnIndexOrThrow12));
                activity.setSoc(sQLiteStatementPrepare.getDouble(columnIndexOrThrow13));
                int i = columnIndexOrThrow14;
                activity.setEcoLevelTrip(sQLiteStatementPrepare.getDouble(i));
                int i2 = columnIndexOrThrow15;
                activity.setTripEnergyCons(sQLiteStatementPrepare.getDouble(i2));
                columnIndexOrThrow15 = i2;
                int i3 = columnIndexOrThrow16;
                activity.setTripEarnedKm(sQLiteStatementPrepare.getDouble(i3));
                columnIndexOrThrow16 = i3;
                int i4 = columnIndexOrThrow17;
                activity.setTripRecoveredEnergy(sQLiteStatementPrepare.getDouble(i4));
                int i5 = columnIndexOrThrow18;
                activity.setTractionControlCounter(sQLiteStatementPrepare.isNull(i5) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i5)));
                columnIndexOrThrow17 = i4;
                columnIndexOrThrow18 = i5;
                int i6 = columnIndexOrThrow19;
                activity.setUpdateTimestamp(sQLiteStatementPrepare.getLong(i6));
                arrayList = arrayList;
                arrayList.add(activity);
                columnIndexOrThrow14 = i;
                columnIndexOrThrow19 = i6;
                columnIndexOrThrow = columnIndexOrThrow;
                columnIndexOrThrow2 = columnIndexOrThrow2;
                columnIndexOrThrow3 = columnIndexOrThrow3;
                columnIndexOrThrow4 = columnIndexOrThrow4;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.ActivityDao
    public Activity getLastOfType(final String vehicleId, final Activity.Type activityType) {
        return (Activity) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.lambda$getLastOfType$22(vehicleId, activityType, (SQLiteConnection) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Activity lambda$getLastOfType$22(String str, Activity.Type type, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM activity WHERE vehicleId = ? AND type = ? ORDER BY timestamp DESC");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            String string = this.__typeConv.toString(type);
            if (string == null) {
                sQLiteStatementPrepare.mo212bindNull(2);
            } else {
                sQLiteStatementPrepare.mo213bindText(2, string);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vehicleId");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "userId");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "endTimestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isAlarmOn");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fuelLevel");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "startingValue");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updatedValue");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avgTripFuelConsumption");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avgTripEnergyConsumption");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "soc");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ecoLevelTrip");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripEnergyCons");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripEarnedKm");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripRecoveredEnergy");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tractionControlCounter");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            Activity activity = null;
            if (sQLiteStatementPrepare.step()) {
                Activity activity2 = new Activity(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), this.__typeConv.toType(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4)));
                activity2.setTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                activity2.setEndTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
                activity2.setAlarmOn(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0);
                activity2.setFuelLevel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                activity2.setStartingValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow9));
                activity2.setUpdatedValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow10));
                activity2.setAvgTripFuelConsumption(sQLiteStatementPrepare.getDouble(columnIndexOrThrow11));
                activity2.setAvgTripEnergyConsumption(sQLiteStatementPrepare.getDouble(columnIndexOrThrow12));
                activity2.setSoc(sQLiteStatementPrepare.getDouble(columnIndexOrThrow13));
                activity2.setEcoLevelTrip(sQLiteStatementPrepare.getDouble(columnIndexOrThrow14));
                activity2.setTripEnergyCons(sQLiteStatementPrepare.getDouble(columnIndexOrThrow15));
                activity2.setTripEarnedKm(sQLiteStatementPrepare.getDouble(columnIndexOrThrow16));
                activity2.setTripRecoveredEnergy(sQLiteStatementPrepare.getDouble(columnIndexOrThrow17));
                activity2.setTractionControlCounter(sQLiteStatementPrepare.isNull(columnIndexOrThrow18) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow18)));
                activity2.setUpdateTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow19));
                activity = activity2;
            }
            sQLiteStatementPrepare.close();
            return activity;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.ActivityDao
    public LiveData<List<Activity>> getLastOfType(final String vehicleId, final Activity.Type activityType, final int limit) {
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"activity"}, false, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.lambda$getLastOfType$23(vehicleId, activityType, limit, (SQLiteConnection) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getLastOfType$23(String str, Activity.Type type, int i, SQLiteConnection sQLiteConnection) {
        ActivityDao_Impl activityDao_Impl = this;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM activity WHERE vehicleId = ? AND type = ? ORDER BY timestamp DESC LIMIT ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            String string = activityDao_Impl.__typeConv.toString(type);
            if (string == null) {
                sQLiteStatementPrepare.mo212bindNull(2);
            } else {
                sQLiteStatementPrepare.mo213bindText(2, string);
            }
            sQLiteStatementPrepare.mo211bindLong(3, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vehicleId");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "userId");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "endTimestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isAlarmOn");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fuelLevel");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "startingValue");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updatedValue");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avgTripFuelConsumption");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avgTripEnergyConsumption");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "soc");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ecoLevelTrip");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripEnergyCons");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripEarnedKm");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripRecoveredEnergy");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tractionControlCounter");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                Activity activity = new Activity(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), activityDao_Impl.__typeConv.toType(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4)));
                activity.setTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                activity.setEndTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
                activity.setAlarmOn(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0);
                activity.setFuelLevel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                activity.setStartingValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow9));
                activity.setUpdatedValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow10));
                activity.setAvgTripFuelConsumption(sQLiteStatementPrepare.getDouble(columnIndexOrThrow11));
                activity.setAvgTripEnergyConsumption(sQLiteStatementPrepare.getDouble(columnIndexOrThrow12));
                activity.setSoc(sQLiteStatementPrepare.getDouble(columnIndexOrThrow13));
                int i2 = columnIndexOrThrow14;
                activity.setEcoLevelTrip(sQLiteStatementPrepare.getDouble(i2));
                int i3 = columnIndexOrThrow15;
                activity.setTripEnergyCons(sQLiteStatementPrepare.getDouble(i3));
                int i4 = columnIndexOrThrow16;
                columnIndexOrThrow14 = i2;
                activity.setTripEarnedKm(sQLiteStatementPrepare.getDouble(i4));
                columnIndexOrThrow15 = i3;
                columnIndexOrThrow16 = i4;
                int i5 = columnIndexOrThrow17;
                activity.setTripRecoveredEnergy(sQLiteStatementPrepare.getDouble(i5));
                int i6 = columnIndexOrThrow18;
                activity.setTractionControlCounter(sQLiteStatementPrepare.isNull(i6) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i6)));
                int i7 = columnIndexOrThrow19;
                activity.setUpdateTimestamp(sQLiteStatementPrepare.getLong(i7));
                arrayList2.add(activity);
                columnIndexOrThrow17 = i5;
                columnIndexOrThrow18 = i6;
                columnIndexOrThrow19 = i7;
                arrayList = arrayList2;
                columnIndexOrThrow = columnIndexOrThrow;
                columnIndexOrThrow2 = columnIndexOrThrow2;
                columnIndexOrThrow3 = columnIndexOrThrow3;
                columnIndexOrThrow4 = columnIndexOrThrow4;
                activityDao_Impl = this;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.ActivityDao
    public LiveData<List<Activity>> getAllOfType(final String vehicleId, final Activity.Type activityType) {
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"activity"}, false, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.lambda$getAllOfType$24(vehicleId, activityType, (SQLiteConnection) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getAllOfType$24(String str, Activity.Type type, SQLiteConnection sQLiteConnection) {
        ActivityDao_Impl activityDao_Impl = this;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM activity WHERE vehicleId = ? AND type = ? ORDER BY timestamp DESC");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            String string = activityDao_Impl.__typeConv.toString(type);
            if (string == null) {
                sQLiteStatementPrepare.mo212bindNull(2);
            } else {
                sQLiteStatementPrepare.mo213bindText(2, string);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vehicleId");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "userId");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "endTimestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isAlarmOn");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fuelLevel");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "startingValue");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updatedValue");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avgTripFuelConsumption");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avgTripEnergyConsumption");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "soc");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ecoLevelTrip");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripEnergyCons");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripEarnedKm");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripRecoveredEnergy");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tractionControlCounter");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                Activity activity = new Activity(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), activityDao_Impl.__typeConv.toType(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4)));
                activity.setTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                activity.setEndTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
                activity.setAlarmOn(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0);
                activity.setFuelLevel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                activity.setStartingValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow9));
                activity.setUpdatedValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow10));
                activity.setAvgTripFuelConsumption(sQLiteStatementPrepare.getDouble(columnIndexOrThrow11));
                activity.setAvgTripEnergyConsumption(sQLiteStatementPrepare.getDouble(columnIndexOrThrow12));
                activity.setSoc(sQLiteStatementPrepare.getDouble(columnIndexOrThrow13));
                int i = columnIndexOrThrow14;
                activity.setEcoLevelTrip(sQLiteStatementPrepare.getDouble(i));
                int i2 = columnIndexOrThrow15;
                activity.setTripEnergyCons(sQLiteStatementPrepare.getDouble(i2));
                columnIndexOrThrow14 = i;
                int i3 = columnIndexOrThrow16;
                activity.setTripEarnedKm(sQLiteStatementPrepare.getDouble(i3));
                columnIndexOrThrow15 = i2;
                columnIndexOrThrow16 = i3;
                int i4 = columnIndexOrThrow17;
                activity.setTripRecoveredEnergy(sQLiteStatementPrepare.getDouble(i4));
                int i5 = columnIndexOrThrow18;
                activity.setTractionControlCounter(sQLiteStatementPrepare.isNull(i5) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i5)));
                int i6 = columnIndexOrThrow19;
                activity.setUpdateTimestamp(sQLiteStatementPrepare.getLong(i6));
                arrayList2.add(activity);
                columnIndexOrThrow17 = i4;
                columnIndexOrThrow18 = i5;
                columnIndexOrThrow19 = i6;
                arrayList = arrayList2;
                columnIndexOrThrow = columnIndexOrThrow;
                columnIndexOrThrow2 = columnIndexOrThrow2;
                columnIndexOrThrow3 = columnIndexOrThrow3;
                columnIndexOrThrow4 = columnIndexOrThrow4;
                activityDao_Impl = this;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.ActivityDao
    public List<Activity> getAllNotConcludedOfType(final String vehicleId, final Activity.Type activityType) {
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.lambda$getAllNotConcludedOfType$25(vehicleId, activityType, (SQLiteConnection) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getAllNotConcludedOfType$25(String str, Activity.Type type, SQLiteConnection sQLiteConnection) {
        ActivityDao_Impl activityDao_Impl = this;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM activity WHERE vehicleId = ? AND type = ? AND endTimestamp IS NULL");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            String string = activityDao_Impl.__typeConv.toString(type);
            if (string == null) {
                sQLiteStatementPrepare.mo212bindNull(2);
            } else {
                sQLiteStatementPrepare.mo213bindText(2, string);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vehicleId");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "userId");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "endTimestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isAlarmOn");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fuelLevel");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "startingValue");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updatedValue");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avgTripFuelConsumption");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avgTripEnergyConsumption");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "soc");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ecoLevelTrip");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripEnergyCons");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripEarnedKm");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tripRecoveredEnergy");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tractionControlCounter");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                Activity activity = new Activity(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), activityDao_Impl.__typeConv.toType(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4)));
                activity.setTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                activity.setEndTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
                activity.setAlarmOn(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0);
                activity.setFuelLevel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                activity.setStartingValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow9));
                activity.setUpdatedValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow10));
                activity.setAvgTripFuelConsumption(sQLiteStatementPrepare.getDouble(columnIndexOrThrow11));
                activity.setAvgTripEnergyConsumption(sQLiteStatementPrepare.getDouble(columnIndexOrThrow12));
                activity.setSoc(sQLiteStatementPrepare.getDouble(columnIndexOrThrow13));
                int i = columnIndexOrThrow14;
                activity.setEcoLevelTrip(sQLiteStatementPrepare.getDouble(i));
                int i2 = columnIndexOrThrow15;
                activity.setTripEnergyCons(sQLiteStatementPrepare.getDouble(i2));
                columnIndexOrThrow14 = i;
                int i3 = columnIndexOrThrow16;
                activity.setTripEarnedKm(sQLiteStatementPrepare.getDouble(i3));
                columnIndexOrThrow15 = i2;
                columnIndexOrThrow16 = i3;
                int i4 = columnIndexOrThrow17;
                activity.setTripRecoveredEnergy(sQLiteStatementPrepare.getDouble(i4));
                int i5 = columnIndexOrThrow18;
                activity.setTractionControlCounter(sQLiteStatementPrepare.isNull(i5) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i5)));
                int i6 = columnIndexOrThrow19;
                activity.setUpdateTimestamp(sQLiteStatementPrepare.getLong(i6));
                arrayList2.add(activity);
                columnIndexOrThrow17 = i4;
                columnIndexOrThrow18 = i5;
                columnIndexOrThrow19 = i6;
                arrayList = arrayList2;
                columnIndexOrThrow = columnIndexOrThrow;
                columnIndexOrThrow2 = columnIndexOrThrow2;
                columnIndexOrThrow3 = columnIndexOrThrow3;
                columnIndexOrThrow4 = columnIndexOrThrow4;
                activityDao_Impl = this;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.ActivityDao
    public void deleteAll(final String vehicleId) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ActivityDao_Impl.lambda$deleteAll$26(vehicleId, (SQLiteConnection) obj);
            }
        });
    }

    static /* synthetic */ Object lambda$deleteAll$26(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("DELETE FROM activity WHERE vehicleId = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            sQLiteStatementPrepare.step();
            sQLiteStatementPrepare.close();
            return null;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.ActivityDao
    public void deleteAll() {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ActivityDao_Impl.lambda$deleteAll$27((SQLiteConnection) obj);
            }
        });
    }

    static /* synthetic */ Object lambda$deleteAll$27(SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("DELETE FROM activity");
        try {
            sQLiteStatementPrepare.step();
            return null;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    @Override // com.piaggio.bike.database.dao.ActivityDao
    public void deleteByIds(final String userId, final List<String> ids) {
        StringBuilder sb = new StringBuilder();
        sb.append("DELETE FROM activity WHERE userId = ? AND id IN (");
        StringUtil.appendPlaceholders(sb, ids.size());
        sb.append(Constants.CLOSER);
        final String string = sb.toString();
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ActivityDao_Impl$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ActivityDao_Impl.lambda$deleteByIds$28(string, userId, ids, (SQLiteConnection) obj);
            }
        });
    }

    static /* synthetic */ Object lambda$deleteByIds$28(String str, String str2, List list, SQLiteConnection sQLiteConnection) {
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
            sQLiteStatementPrepare.step();
            sQLiteStatementPrepare.close();
            return null;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}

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
import com.piaggio.bike.database.entities.Reminder;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class ReminderDao_Impl extends ReminderDao {
    private final RoomDatabase __db;
    private final Reminder.TypeConv __typeConv = new Reminder.TypeConv();
    private final EntityInsertAdapter<Reminder> __insertAdapterOfReminder = new EntityInsertAdapter<Reminder>() { // from class: com.piaggio.bike.database.dao.ReminderDao_Impl.1
        @Override // androidx.room.EntityInsertAdapter
        protected String createQuery() {
            return "INSERT OR ABORT INTO `Reminder` (`id`,`vehicleId`,`userId`,`type`,`name`,`notes`,`dueDate`,`done`,`timestamp`,`updateTimestamp`) VALUES (?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityInsertAdapter
        public void bind(SQLiteStatement sQLiteStatement, Reminder reminder) {
            if (reminder.getId() == null) {
                sQLiteStatement.mo212bindNull(1);
            } else {
                sQLiteStatement.mo213bindText(1, reminder.getId());
            }
            if (reminder.getVehicleId() == null) {
                sQLiteStatement.mo212bindNull(2);
            } else {
                sQLiteStatement.mo213bindText(2, reminder.getVehicleId());
            }
            if (reminder.getUserId() == null) {
                sQLiteStatement.mo212bindNull(3);
            } else {
                sQLiteStatement.mo213bindText(3, reminder.getUserId());
            }
            String string = ReminderDao_Impl.this.__typeConv.toString(reminder.getType());
            if (string == null) {
                sQLiteStatement.mo212bindNull(4);
            } else {
                sQLiteStatement.mo213bindText(4, string);
            }
            if (reminder.getName() == null) {
                sQLiteStatement.mo212bindNull(5);
            } else {
                sQLiteStatement.mo213bindText(5, reminder.getName());
            }
            if (reminder.getNotes() == null) {
                sQLiteStatement.mo212bindNull(6);
            } else {
                sQLiteStatement.mo213bindText(6, reminder.getNotes());
            }
            if (reminder.getDueDate() == null) {
                sQLiteStatement.mo212bindNull(7);
            } else {
                sQLiteStatement.mo211bindLong(7, reminder.getDueDate().longValue());
            }
            sQLiteStatement.mo211bindLong(8, reminder.getDone() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(9, reminder.getTimestamp());
            sQLiteStatement.mo211bindLong(10, reminder.getUpdateTimestamp());
        }
    };
    private final EntityInsertAdapter<Reminder> __insertAdapterOfReminder_1 = new EntityInsertAdapter<Reminder>() { // from class: com.piaggio.bike.database.dao.ReminderDao_Impl.2
        @Override // androidx.room.EntityInsertAdapter
        protected String createQuery() {
            return "INSERT OR IGNORE INTO `Reminder` (`id`,`vehicleId`,`userId`,`type`,`name`,`notes`,`dueDate`,`done`,`timestamp`,`updateTimestamp`) VALUES (?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityInsertAdapter
        public void bind(SQLiteStatement sQLiteStatement, Reminder reminder) {
            if (reminder.getId() == null) {
                sQLiteStatement.mo212bindNull(1);
            } else {
                sQLiteStatement.mo213bindText(1, reminder.getId());
            }
            if (reminder.getVehicleId() == null) {
                sQLiteStatement.mo212bindNull(2);
            } else {
                sQLiteStatement.mo213bindText(2, reminder.getVehicleId());
            }
            if (reminder.getUserId() == null) {
                sQLiteStatement.mo212bindNull(3);
            } else {
                sQLiteStatement.mo213bindText(3, reminder.getUserId());
            }
            String string = ReminderDao_Impl.this.__typeConv.toString(reminder.getType());
            if (string == null) {
                sQLiteStatement.mo212bindNull(4);
            } else {
                sQLiteStatement.mo213bindText(4, string);
            }
            if (reminder.getName() == null) {
                sQLiteStatement.mo212bindNull(5);
            } else {
                sQLiteStatement.mo213bindText(5, reminder.getName());
            }
            if (reminder.getNotes() == null) {
                sQLiteStatement.mo212bindNull(6);
            } else {
                sQLiteStatement.mo213bindText(6, reminder.getNotes());
            }
            if (reminder.getDueDate() == null) {
                sQLiteStatement.mo212bindNull(7);
            } else {
                sQLiteStatement.mo211bindLong(7, reminder.getDueDate().longValue());
            }
            sQLiteStatement.mo211bindLong(8, reminder.getDone() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(9, reminder.getTimestamp());
            sQLiteStatement.mo211bindLong(10, reminder.getUpdateTimestamp());
        }
    };
    private final EntityDeleteOrUpdateAdapter<Reminder> __deleteAdapterOfReminder = new EntityDeleteOrUpdateAdapter<Reminder>() { // from class: com.piaggio.bike.database.dao.ReminderDao_Impl.3
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        protected String createQuery() {
            return "DELETE FROM `Reminder` WHERE `id` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public void bind(final SQLiteStatement statement, final Reminder entity) {
            if (entity.getId() == null) {
                statement.mo212bindNull(1);
            } else {
                statement.mo213bindText(1, entity.getId());
            }
        }
    };
    private final EntityDeleteOrUpdateAdapter<Reminder> __updateAdapterOfReminder = new EntityDeleteOrUpdateAdapter<Reminder>() { // from class: com.piaggio.bike.database.dao.ReminderDao_Impl.4
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        protected String createQuery() {
            return "UPDATE OR ABORT `Reminder` SET `id` = ?,`vehicleId` = ?,`userId` = ?,`type` = ?,`name` = ?,`notes` = ?,`dueDate` = ?,`done` = ?,`timestamp` = ?,`updateTimestamp` = ? WHERE `id` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public void bind(SQLiteStatement sQLiteStatement, Reminder reminder) {
            if (reminder.getId() == null) {
                sQLiteStatement.mo212bindNull(1);
            } else {
                sQLiteStatement.mo213bindText(1, reminder.getId());
            }
            if (reminder.getVehicleId() == null) {
                sQLiteStatement.mo212bindNull(2);
            } else {
                sQLiteStatement.mo213bindText(2, reminder.getVehicleId());
            }
            if (reminder.getUserId() == null) {
                sQLiteStatement.mo212bindNull(3);
            } else {
                sQLiteStatement.mo213bindText(3, reminder.getUserId());
            }
            String string = ReminderDao_Impl.this.__typeConv.toString(reminder.getType());
            if (string == null) {
                sQLiteStatement.mo212bindNull(4);
            } else {
                sQLiteStatement.mo213bindText(4, string);
            }
            if (reminder.getName() == null) {
                sQLiteStatement.mo212bindNull(5);
            } else {
                sQLiteStatement.mo213bindText(5, reminder.getName());
            }
            if (reminder.getNotes() == null) {
                sQLiteStatement.mo212bindNull(6);
            } else {
                sQLiteStatement.mo213bindText(6, reminder.getNotes());
            }
            if (reminder.getDueDate() == null) {
                sQLiteStatement.mo212bindNull(7);
            } else {
                sQLiteStatement.mo211bindLong(7, reminder.getDueDate().longValue());
            }
            sQLiteStatement.mo211bindLong(8, reminder.getDone() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(9, reminder.getTimestamp());
            sQLiteStatement.mo211bindLong(10, reminder.getUpdateTimestamp());
            if (reminder.getId() == null) {
                sQLiteStatement.mo212bindNull(11);
            } else {
                sQLiteStatement.mo213bindText(11, reminder.getId());
            }
        }
    };

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrIgnoreAsync(final Reminder obj, final Continuation $completion) {
        return insertOrIgnoreAsync2(obj, (Continuation<? super Long>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrIgnoreAsync(final Reminder[] obj, final Continuation $completion) {
        return insertOrIgnoreAsync2(obj, (Continuation<? super List<Long>>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrUpdateAsync(final Reminder[] obj, final Continuation $completion) {
        return insertOrUpdateAsync2(obj, (Continuation<? super Unit>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object updateAsync(final Reminder obj, final Continuation $completion) {
        return updateAsync2(obj, (Continuation<? super Integer>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object updateAsync(final Reminder[] obj, final Continuation $completion) {
        return updateAsync2(obj, (Continuation<? super Integer>) $completion);
    }

    public ReminderDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public long insert(final Reminder obj) {
        obj.getClass();
        return ((Long) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ReminderDao_Impl$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insert$0(obj, (SQLiteConnection) obj2);
            }
        })).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insert$0(Reminder reminder, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfReminder.insertAndReturnId(sQLiteConnection, reminder));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public List<Long> insert(final Reminder... obj) {
        obj.getClass();
        return (List) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ReminderDao_Impl$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insert$1(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insert$1(Reminder[] reminderArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfReminder.insertAndReturnIdsList(sQLiteConnection, reminderArr);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public long insertOrIgnore(final Reminder obj) {
        obj.getClass();
        return ((Long) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ReminderDao_Impl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnore$2(obj, (SQLiteConnection) obj2);
            }
        })).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insertOrIgnore$2(Reminder reminder, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfReminder_1.insertAndReturnId(sQLiteConnection, reminder));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public List<Long> insertOrIgnore(final Reminder... obj) {
        obj.getClass();
        return (List) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ReminderDao_Impl$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnore$3(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertOrIgnore$3(Reminder[] reminderArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfReminder_1.insertAndReturnIdsList(sQLiteConnection, reminderArr);
    }

    /* JADX INFO: renamed from: insertOrIgnoreAsync, reason: avoid collision after fix types in other method */
    public Object insertOrIgnoreAsync2(final Reminder obj, final Continuation<? super Long> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ReminderDao_Impl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnoreAsync$4(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insertOrIgnoreAsync$4(Reminder reminder, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfReminder_1.insertAndReturnId(sQLiteConnection, reminder));
    }

    /* JADX INFO: renamed from: insertOrIgnoreAsync, reason: avoid collision after fix types in other method */
    public Object insertOrIgnoreAsync2(final Reminder[] obj, final Continuation<? super List<Long>> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ReminderDao_Impl$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnoreAsync$5(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertOrIgnoreAsync$5(Reminder[] reminderArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfReminder_1.insertAndReturnIdsList(sQLiteConnection, reminderArr);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int delete(final Reminder obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ReminderDao_Impl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$delete$6(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$delete$6(Reminder reminder, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__deleteAdapterOfReminder.handle(sQLiteConnection, reminder));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int delete(final Reminder... obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ReminderDao_Impl$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$delete$7(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$delete$7(Reminder[] reminderArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__deleteAdapterOfReminder.handleMultiple(sQLiteConnection, reminderArr));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int update(final Reminder obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ReminderDao_Impl$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$update$8(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$update$8(Reminder reminder, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfReminder.handle(sQLiteConnection, reminder));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int update(final Reminder... obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ReminderDao_Impl$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$update$9(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$update$9(Reminder[] reminderArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfReminder.handleMultiple(sQLiteConnection, reminderArr));
    }

    /* JADX INFO: renamed from: updateAsync, reason: avoid collision after fix types in other method */
    public Object updateAsync2(final Reminder obj, final Continuation<? super Integer> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ReminderDao_Impl$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$updateAsync$10(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateAsync$10(Reminder reminder, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfReminder.handle(sQLiteConnection, reminder));
    }

    /* JADX INFO: renamed from: updateAsync, reason: avoid collision after fix types in other method */
    public Object updateAsync2(final Reminder[] obj, final Continuation<? super Integer> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ReminderDao_Impl$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$updateAsync$11(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateAsync$11(Reminder[] reminderArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfReminder.handleMultiple(sQLiteConnection, reminderArr));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public void insertOrUpdate(final Reminder obj) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ReminderDao_Impl$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdate$12(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$insertOrUpdate$12(Reminder reminder, SQLiteConnection sQLiteConnection) {
        super.insertOrUpdate(reminder);
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public void insertOrUpdate(final Reminder... obj) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ReminderDao_Impl$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdate$13(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$insertOrUpdate$13(Reminder[] reminderArr, SQLiteConnection sQLiteConnection) {
        super.insertOrUpdate((Object[]) reminderArr);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: insertOrUpdateAsync, reason: avoid collision after fix types in other method */
    public Object insertOrUpdateAsync2(final Reminder[] obj, final Continuation<? super Unit> $completion) {
        return DBUtil.performInTransactionSuspending(this.__db, new Function1() { // from class: com.piaggio.bike.database.dao.ReminderDao_Impl$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdateAsync$14(obj, (Continuation) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$insertOrUpdateAsync$14(Reminder[] reminderArr, Continuation continuation) {
        return super.insertOrUpdateAsync((Object[]) reminderArr, (Continuation<? super Unit>) continuation);
    }

    @Override // com.piaggio.bike.database.dao.ReminderDao
    public LiveData<List<Reminder>> getAllLive(final String userId) {
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"reminder"}, false, new Function1() { // from class: com.piaggio.bike.database.dao.ReminderDao_Impl$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.lambda$getAllLive$15(userId, (SQLiteConnection) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getAllLive$15(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM reminder WHERE userId = ? ORDER BY timestamp DESC");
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
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "notes");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "dueDate");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "done");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timestamp");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                Reminder reminder = new Reminder(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), this.__typeConv.toType(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4)));
                reminder.setName(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                reminder.setNotes(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                reminder.setDueDate(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow7)));
                reminder.setDone(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8)) != 0);
                reminder.setTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                reminder.setUpdateTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                arrayList.add(reminder);
                columnIndexOrThrow = columnIndexOrThrow;
                columnIndexOrThrow2 = columnIndexOrThrow2;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.ReminderDao
    public List<Reminder> getAll(final String userId) {
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.ReminderDao_Impl$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.lambda$getAll$16(userId, (SQLiteConnection) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getAll$16(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM reminder WHERE userId = ? ORDER BY timestamp DESC");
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
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "notes");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "dueDate");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "done");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timestamp");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                Reminder reminder = new Reminder(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), this.__typeConv.toType(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4)));
                reminder.setName(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                reminder.setNotes(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                reminder.setDueDate(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow7)));
                reminder.setDone(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8)) != 0);
                reminder.setTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                reminder.setUpdateTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                arrayList.add(reminder);
                columnIndexOrThrow = columnIndexOrThrow;
                columnIndexOrThrow2 = columnIndexOrThrow2;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.ReminderDao
    public Object getAllAsync(final String userId, final Continuation<? super List<Reminder>> $completion) {
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.ReminderDao_Impl$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.lambda$getAllAsync$17(userId, (SQLiteConnection) obj);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getAllAsync$17(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM reminder WHERE userId = ? ORDER BY timestamp DESC");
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
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "notes");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "dueDate");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "done");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timestamp");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                Reminder reminder = new Reminder(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), this.__typeConv.toType(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4)));
                reminder.setName(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                reminder.setNotes(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                reminder.setDueDate(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow7)));
                reminder.setDone(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8)) != 0);
                reminder.setTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                reminder.setUpdateTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                arrayList.add(reminder);
                columnIndexOrThrow = columnIndexOrThrow;
                columnIndexOrThrow2 = columnIndexOrThrow2;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.ReminderDao
    public List<Reminder> getAllByIds(final String userId, final List<String> idList) {
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM reminder WHERE userId = ? AND id IN(");
        StringUtil.appendPlaceholders(sb, idList.size());
        sb.append(Constants.CLOSER);
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.ReminderDao_Impl$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.lambda$getAllByIds$18(string, userId, idList, (SQLiteConnection) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getAllByIds$18(String str, String str2, List list, SQLiteConnection sQLiteConnection) {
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
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "notes");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "dueDate");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "done");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timestamp");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                int i2 = columnIndexOrThrow;
                int i3 = columnIndexOrThrow2;
                Reminder reminder = new Reminder(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), this.__typeConv.toType(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4)));
                reminder.setName(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                reminder.setNotes(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                reminder.setDueDate(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow7)));
                reminder.setDone(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8)) != 0);
                reminder.setTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                reminder.setUpdateTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                arrayList.add(reminder);
                columnIndexOrThrow = i2;
                columnIndexOrThrow2 = i3;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.ReminderDao
    public void deleteAll() {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ReminderDao_Impl$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReminderDao_Impl.lambda$deleteAll$19((SQLiteConnection) obj);
            }
        });
    }

    static /* synthetic */ Object lambda$deleteAll$19(SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("DELETE FROM reminder");
        try {
            sQLiteStatementPrepare.step();
            return null;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    @Override // com.piaggio.bike.database.dao.ReminderDao
    public void deleteByIds(final String userId, final List<String> ids) {
        StringBuilder sb = new StringBuilder();
        sb.append("DELETE FROM reminder WHERE userId = ? AND id IN (");
        StringUtil.appendPlaceholders(sb, ids.size());
        sb.append(Constants.CLOSER);
        final String string = sb.toString();
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.ReminderDao_Impl$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReminderDao_Impl.lambda$deleteByIds$20(string, userId, ids, (SQLiteConnection) obj);
            }
        });
    }

    static /* synthetic */ Object lambda$deleteByIds$20(String str, String str2, List list, SQLiteConnection sQLiteConnection) {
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

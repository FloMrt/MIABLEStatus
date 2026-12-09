package com.piaggio.bike.database.dao;

import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.piaggio.bike.database.entities.SosConnectionEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes4.dex */
public final class SosConnectionDao_Impl extends SosConnectionDao {
    private final RoomDatabase __db;
    private final EntityInsertAdapter<SosConnectionEntity> __insertAdapterOfSosConnectionEntity = new EntityInsertAdapter<SosConnectionEntity>() { // from class: com.piaggio.bike.database.dao.SosConnectionDao_Impl.1
        @Override // androidx.room.EntityInsertAdapter
        protected String createQuery() {
            return "INSERT OR ABORT INTO `tbl_sos_connection` (`_id`,`sender_name`,`sender_email`,`recipient_name`,`recipient_email`,`recipient_phone`,`recipient_relationship`,`status`,`primaryContact`) VALUES (?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityInsertAdapter
        public void bind(SQLiteStatement sQLiteStatement, SosConnectionEntity sosConnectionEntity) {
            if (sosConnectionEntity.getId() == null) {
                sQLiteStatement.mo212bindNull(1);
            } else {
                sQLiteStatement.mo213bindText(1, sosConnectionEntity.getId());
            }
            if (sosConnectionEntity.getSenderName() == null) {
                sQLiteStatement.mo212bindNull(2);
            } else {
                sQLiteStatement.mo213bindText(2, sosConnectionEntity.getSenderName());
            }
            if (sosConnectionEntity.getSenderEmail() == null) {
                sQLiteStatement.mo212bindNull(3);
            } else {
                sQLiteStatement.mo213bindText(3, sosConnectionEntity.getSenderEmail());
            }
            if (sosConnectionEntity.getRecipientName() == null) {
                sQLiteStatement.mo212bindNull(4);
            } else {
                sQLiteStatement.mo213bindText(4, sosConnectionEntity.getRecipientName());
            }
            if (sosConnectionEntity.getRecipientEmail() == null) {
                sQLiteStatement.mo212bindNull(5);
            } else {
                sQLiteStatement.mo213bindText(5, sosConnectionEntity.getRecipientEmail());
            }
            if (sosConnectionEntity.getRecipientPhone() == null) {
                sQLiteStatement.mo212bindNull(6);
            } else {
                sQLiteStatement.mo213bindText(6, sosConnectionEntity.getRecipientPhone());
            }
            if (sosConnectionEntity.getRecipientRelationship() == null) {
                sQLiteStatement.mo212bindNull(7);
            } else {
                sQLiteStatement.mo213bindText(7, sosConnectionEntity.getRecipientRelationship());
            }
            if (sosConnectionEntity.getStatus() == null) {
                sQLiteStatement.mo212bindNull(8);
            } else {
                sQLiteStatement.mo213bindText(8, sosConnectionEntity.getStatus());
            }
            Integer numValueOf = sosConnectionEntity.getPrimaryContact() == null ? null : Integer.valueOf(sosConnectionEntity.getPrimaryContact().booleanValue() ? 1 : 0);
            if (numValueOf == null) {
                sQLiteStatement.mo212bindNull(9);
            } else {
                sQLiteStatement.mo211bindLong(9, numValueOf.intValue());
            }
        }
    };
    private final EntityInsertAdapter<SosConnectionEntity> __insertAdapterOfSosConnectionEntity_1 = new EntityInsertAdapter<SosConnectionEntity>() { // from class: com.piaggio.bike.database.dao.SosConnectionDao_Impl.2
        @Override // androidx.room.EntityInsertAdapter
        protected String createQuery() {
            return "INSERT OR IGNORE INTO `tbl_sos_connection` (`_id`,`sender_name`,`sender_email`,`recipient_name`,`recipient_email`,`recipient_phone`,`recipient_relationship`,`status`,`primaryContact`) VALUES (?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityInsertAdapter
        public void bind(SQLiteStatement sQLiteStatement, SosConnectionEntity sosConnectionEntity) {
            if (sosConnectionEntity.getId() == null) {
                sQLiteStatement.mo212bindNull(1);
            } else {
                sQLiteStatement.mo213bindText(1, sosConnectionEntity.getId());
            }
            if (sosConnectionEntity.getSenderName() == null) {
                sQLiteStatement.mo212bindNull(2);
            } else {
                sQLiteStatement.mo213bindText(2, sosConnectionEntity.getSenderName());
            }
            if (sosConnectionEntity.getSenderEmail() == null) {
                sQLiteStatement.mo212bindNull(3);
            } else {
                sQLiteStatement.mo213bindText(3, sosConnectionEntity.getSenderEmail());
            }
            if (sosConnectionEntity.getRecipientName() == null) {
                sQLiteStatement.mo212bindNull(4);
            } else {
                sQLiteStatement.mo213bindText(4, sosConnectionEntity.getRecipientName());
            }
            if (sosConnectionEntity.getRecipientEmail() == null) {
                sQLiteStatement.mo212bindNull(5);
            } else {
                sQLiteStatement.mo213bindText(5, sosConnectionEntity.getRecipientEmail());
            }
            if (sosConnectionEntity.getRecipientPhone() == null) {
                sQLiteStatement.mo212bindNull(6);
            } else {
                sQLiteStatement.mo213bindText(6, sosConnectionEntity.getRecipientPhone());
            }
            if (sosConnectionEntity.getRecipientRelationship() == null) {
                sQLiteStatement.mo212bindNull(7);
            } else {
                sQLiteStatement.mo213bindText(7, sosConnectionEntity.getRecipientRelationship());
            }
            if (sosConnectionEntity.getStatus() == null) {
                sQLiteStatement.mo212bindNull(8);
            } else {
                sQLiteStatement.mo213bindText(8, sosConnectionEntity.getStatus());
            }
            Integer numValueOf = sosConnectionEntity.getPrimaryContact() == null ? null : Integer.valueOf(sosConnectionEntity.getPrimaryContact().booleanValue() ? 1 : 0);
            if (numValueOf == null) {
                sQLiteStatement.mo212bindNull(9);
            } else {
                sQLiteStatement.mo211bindLong(9, numValueOf.intValue());
            }
        }
    };
    private final EntityDeleteOrUpdateAdapter<SosConnectionEntity> __deleteAdapterOfSosConnectionEntity = new EntityDeleteOrUpdateAdapter<SosConnectionEntity>() { // from class: com.piaggio.bike.database.dao.SosConnectionDao_Impl.3
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        protected String createQuery() {
            return "DELETE FROM `tbl_sos_connection` WHERE `_id` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public void bind(final SQLiteStatement statement, final SosConnectionEntity entity) {
            if (entity.getId() == null) {
                statement.mo212bindNull(1);
            } else {
                statement.mo213bindText(1, entity.getId());
            }
        }
    };
    private final EntityDeleteOrUpdateAdapter<SosConnectionEntity> __updateAdapterOfSosConnectionEntity = new EntityDeleteOrUpdateAdapter<SosConnectionEntity>() { // from class: com.piaggio.bike.database.dao.SosConnectionDao_Impl.4
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        protected String createQuery() {
            return "UPDATE OR ABORT `tbl_sos_connection` SET `_id` = ?,`sender_name` = ?,`sender_email` = ?,`recipient_name` = ?,`recipient_email` = ?,`recipient_phone` = ?,`recipient_relationship` = ?,`status` = ?,`primaryContact` = ? WHERE `_id` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public void bind(SQLiteStatement sQLiteStatement, SosConnectionEntity sosConnectionEntity) {
            if (sosConnectionEntity.getId() == null) {
                sQLiteStatement.mo212bindNull(1);
            } else {
                sQLiteStatement.mo213bindText(1, sosConnectionEntity.getId());
            }
            if (sosConnectionEntity.getSenderName() == null) {
                sQLiteStatement.mo212bindNull(2);
            } else {
                sQLiteStatement.mo213bindText(2, sosConnectionEntity.getSenderName());
            }
            if (sosConnectionEntity.getSenderEmail() == null) {
                sQLiteStatement.mo212bindNull(3);
            } else {
                sQLiteStatement.mo213bindText(3, sosConnectionEntity.getSenderEmail());
            }
            if (sosConnectionEntity.getRecipientName() == null) {
                sQLiteStatement.mo212bindNull(4);
            } else {
                sQLiteStatement.mo213bindText(4, sosConnectionEntity.getRecipientName());
            }
            if (sosConnectionEntity.getRecipientEmail() == null) {
                sQLiteStatement.mo212bindNull(5);
            } else {
                sQLiteStatement.mo213bindText(5, sosConnectionEntity.getRecipientEmail());
            }
            if (sosConnectionEntity.getRecipientPhone() == null) {
                sQLiteStatement.mo212bindNull(6);
            } else {
                sQLiteStatement.mo213bindText(6, sosConnectionEntity.getRecipientPhone());
            }
            if (sosConnectionEntity.getRecipientRelationship() == null) {
                sQLiteStatement.mo212bindNull(7);
            } else {
                sQLiteStatement.mo213bindText(7, sosConnectionEntity.getRecipientRelationship());
            }
            if (sosConnectionEntity.getStatus() == null) {
                sQLiteStatement.mo212bindNull(8);
            } else {
                sQLiteStatement.mo213bindText(8, sosConnectionEntity.getStatus());
            }
            Integer numValueOf = sosConnectionEntity.getPrimaryContact() == null ? null : Integer.valueOf(sosConnectionEntity.getPrimaryContact().booleanValue() ? 1 : 0);
            if (numValueOf == null) {
                sQLiteStatement.mo212bindNull(9);
            } else {
                sQLiteStatement.mo211bindLong(9, numValueOf.intValue());
            }
            if (sosConnectionEntity.getId() == null) {
                sQLiteStatement.mo212bindNull(10);
            } else {
                sQLiteStatement.mo213bindText(10, sosConnectionEntity.getId());
            }
        }
    };

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrIgnoreAsync(final SosConnectionEntity obj, final Continuation $completion) {
        return insertOrIgnoreAsync2(obj, (Continuation<? super Long>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrIgnoreAsync(final SosConnectionEntity[] obj, final Continuation $completion) {
        return insertOrIgnoreAsync2(obj, (Continuation<? super List<Long>>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrUpdateAsync(final SosConnectionEntity[] obj, final Continuation $completion) {
        return insertOrUpdateAsync2(obj, (Continuation<? super Unit>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object updateAsync(final SosConnectionEntity obj, final Continuation $completion) {
        return updateAsync2(obj, (Continuation<? super Integer>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object updateAsync(final SosConnectionEntity[] obj, final Continuation $completion) {
        return updateAsync2(obj, (Continuation<? super Integer>) $completion);
    }

    public SosConnectionDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public long insert(final SosConnectionEntity obj) {
        obj.getClass();
        return ((Long) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.SosConnectionDao_Impl$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insert$0(obj, (SQLiteConnection) obj2);
            }
        })).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insert$0(SosConnectionEntity sosConnectionEntity, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfSosConnectionEntity.insertAndReturnId(sQLiteConnection, sosConnectionEntity));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public List<Long> insert(final SosConnectionEntity... obj) {
        obj.getClass();
        return (List) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.SosConnectionDao_Impl$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insert$1(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insert$1(SosConnectionEntity[] sosConnectionEntityArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfSosConnectionEntity.insertAndReturnIdsList(sQLiteConnection, sosConnectionEntityArr);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public long insertOrIgnore(final SosConnectionEntity obj) {
        obj.getClass();
        return ((Long) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.SosConnectionDao_Impl$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnore$2(obj, (SQLiteConnection) obj2);
            }
        })).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insertOrIgnore$2(SosConnectionEntity sosConnectionEntity, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfSosConnectionEntity_1.insertAndReturnId(sQLiteConnection, sosConnectionEntity));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public List<Long> insertOrIgnore(final SosConnectionEntity... obj) {
        obj.getClass();
        return (List) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.SosConnectionDao_Impl$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnore$3(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertOrIgnore$3(SosConnectionEntity[] sosConnectionEntityArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfSosConnectionEntity_1.insertAndReturnIdsList(sQLiteConnection, sosConnectionEntityArr);
    }

    /* JADX INFO: renamed from: insertOrIgnoreAsync, reason: avoid collision after fix types in other method */
    public Object insertOrIgnoreAsync2(final SosConnectionEntity obj, final Continuation<? super Long> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.SosConnectionDao_Impl$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnoreAsync$4(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insertOrIgnoreAsync$4(SosConnectionEntity sosConnectionEntity, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfSosConnectionEntity_1.insertAndReturnId(sQLiteConnection, sosConnectionEntity));
    }

    /* JADX INFO: renamed from: insertOrIgnoreAsync, reason: avoid collision after fix types in other method */
    public Object insertOrIgnoreAsync2(final SosConnectionEntity[] obj, final Continuation<? super List<Long>> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.SosConnectionDao_Impl$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnoreAsync$5(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertOrIgnoreAsync$5(SosConnectionEntity[] sosConnectionEntityArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfSosConnectionEntity_1.insertAndReturnIdsList(sQLiteConnection, sosConnectionEntityArr);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int delete(final SosConnectionEntity obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.SosConnectionDao_Impl$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$delete$6(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$delete$6(SosConnectionEntity sosConnectionEntity, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__deleteAdapterOfSosConnectionEntity.handle(sQLiteConnection, sosConnectionEntity));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int delete(final SosConnectionEntity... obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.SosConnectionDao_Impl$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$delete$7(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$delete$7(SosConnectionEntity[] sosConnectionEntityArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__deleteAdapterOfSosConnectionEntity.handleMultiple(sQLiteConnection, sosConnectionEntityArr));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int update(final SosConnectionEntity obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.SosConnectionDao_Impl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$update$8(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$update$8(SosConnectionEntity sosConnectionEntity, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfSosConnectionEntity.handle(sQLiteConnection, sosConnectionEntity));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int update(final SosConnectionEntity... obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.SosConnectionDao_Impl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$update$9(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$update$9(SosConnectionEntity[] sosConnectionEntityArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfSosConnectionEntity.handleMultiple(sQLiteConnection, sosConnectionEntityArr));
    }

    /* JADX INFO: renamed from: updateAsync, reason: avoid collision after fix types in other method */
    public Object updateAsync2(final SosConnectionEntity obj, final Continuation<? super Integer> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.SosConnectionDao_Impl$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$updateAsync$10(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateAsync$10(SosConnectionEntity sosConnectionEntity, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfSosConnectionEntity.handle(sQLiteConnection, sosConnectionEntity));
    }

    /* JADX INFO: renamed from: updateAsync, reason: avoid collision after fix types in other method */
    public Object updateAsync2(final SosConnectionEntity[] obj, final Continuation<? super Integer> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.SosConnectionDao_Impl$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$updateAsync$11(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateAsync$11(SosConnectionEntity[] sosConnectionEntityArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfSosConnectionEntity.handleMultiple(sQLiteConnection, sosConnectionEntityArr));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public void insertOrUpdate(final SosConnectionEntity obj) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.SosConnectionDao_Impl$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdate$12(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$insertOrUpdate$12(SosConnectionEntity sosConnectionEntity, SQLiteConnection sQLiteConnection) {
        super.insertOrUpdate(sosConnectionEntity);
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public void insertOrUpdate(final SosConnectionEntity... obj) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.SosConnectionDao_Impl$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdate$13(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$insertOrUpdate$13(SosConnectionEntity[] sosConnectionEntityArr, SQLiteConnection sQLiteConnection) {
        super.insertOrUpdate((Object[]) sosConnectionEntityArr);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: insertOrUpdateAsync, reason: avoid collision after fix types in other method */
    public Object insertOrUpdateAsync2(final SosConnectionEntity[] obj, final Continuation<? super Unit> $completion) {
        return DBUtil.performInTransactionSuspending(this.__db, new Function1() { // from class: com.piaggio.bike.database.dao.SosConnectionDao_Impl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdateAsync$14(obj, (Continuation) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$insertOrUpdateAsync$14(SosConnectionEntity[] sosConnectionEntityArr, Continuation continuation) {
        return super.insertOrUpdateAsync((Object[]) sosConnectionEntityArr, (Continuation<? super Unit>) continuation);
    }

    @Override // com.piaggio.bike.database.dao.SosConnectionDao
    public void replace(final List<SosConnectionEntity> newEntities) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.SosConnectionDao_Impl$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.lambda$replace$15(newEntities, (SQLiteConnection) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$replace$15(List list, SQLiteConnection sQLiteConnection) {
        super.replace(list);
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.database.dao.SosConnectionDao
    public Flow<List<SosConnectionEntity>> observeAll() {
        return FlowUtil.createFlow(this.__db, false, new String[]{"tbl_sos_connection"}, new Function1() { // from class: com.piaggio.bike.database.dao.SosConnectionDao_Impl$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SosConnectionDao_Impl.lambda$observeAll$16((SQLiteConnection) obj);
            }
        });
    }

    static /* synthetic */ List lambda$observeAll$16(SQLiteConnection sQLiteConnection) {
        Boolean boolValueOf;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM tbl_sos_connection");
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sender_name");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sender_email");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "recipient_name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "recipient_email");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "recipient_phone");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "recipient_relationship");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "status");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "primaryContact");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                String text4 = sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                String text5 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                String text6 = sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                String text7 = sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7);
                String text8 = sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8);
                Integer numValueOf = sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                if (numValueOf == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                arrayList.add(new SosConnectionEntity(text, text2, text3, text4, text5, text6, text7, text8, boolValueOf));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    @Override // com.piaggio.bike.database.dao.SosConnectionDao
    public void deleteById(final String id) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.SosConnectionDao_Impl$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SosConnectionDao_Impl.lambda$deleteById$17(id, (SQLiteConnection) obj);
            }
        });
    }

    static /* synthetic */ Object lambda$deleteById$17(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("DELETE FROM tbl_sos_connection WHERE _id = ?");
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

    @Override // com.piaggio.bike.database.dao.SosConnectionDao
    public void deleteAll() {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.SosConnectionDao_Impl$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SosConnectionDao_Impl.lambda$deleteAll$18((SQLiteConnection) obj);
            }
        });
    }

    static /* synthetic */ Object lambda$deleteAll$18(SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("DELETE FROM tbl_sos_connection");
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

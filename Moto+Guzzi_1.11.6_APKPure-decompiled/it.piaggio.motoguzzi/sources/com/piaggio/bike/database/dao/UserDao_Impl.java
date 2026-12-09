package com.piaggio.bike.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.piaggio.bike.database.entities.User;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class UserDao_Impl extends UserDao {
    private final RoomDatabase __db;
    private final EntityInsertAdapter<User> __insertAdapterOfUser = new EntityInsertAdapter<User>() { // from class: com.piaggio.bike.database.dao.UserDao_Impl.1
        @Override // androidx.room.EntityInsertAdapter
        protected String createQuery() {
            return "INSERT OR ABORT INTO `User` (`id`,`name`,`lastName`,`nickname`,`email`,`birthday`,`driverLicense`,`countryCode`,`zipCode`,`photoFileName`,`phoneNumber`,`isShowVehicleNotificationSetting`,`isShowTemperatureNotificationSetting`,`isShowFuelNotificationSetting`,`isShowBatteryEmptyNotificationSetting`,`isShowBatteryHintNotificationSetting`,`isShowFindMyVespaNotificationSetting`,`hasMarketingConsent`,`updateTimestamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityInsertAdapter
        public void bind(SQLiteStatement sQLiteStatement, User user) {
            if (user.getId() == null) {
                sQLiteStatement.mo212bindNull(1);
            } else {
                sQLiteStatement.mo213bindText(1, user.getId());
            }
            if (user.getName() == null) {
                sQLiteStatement.mo212bindNull(2);
            } else {
                sQLiteStatement.mo213bindText(2, user.getName());
            }
            if (user.getLastName() == null) {
                sQLiteStatement.mo212bindNull(3);
            } else {
                sQLiteStatement.mo213bindText(3, user.getLastName());
            }
            if (user.getNickname() == null) {
                sQLiteStatement.mo212bindNull(4);
            } else {
                sQLiteStatement.mo213bindText(4, user.getNickname());
            }
            if (user.getEmail() == null) {
                sQLiteStatement.mo212bindNull(5);
            } else {
                sQLiteStatement.mo213bindText(5, user.getEmail());
            }
            if (user.getBirthday() == null) {
                sQLiteStatement.mo212bindNull(6);
            } else {
                sQLiteStatement.mo211bindLong(6, user.getBirthday().longValue());
            }
            if (user.getDriverLicense() == null) {
                sQLiteStatement.mo212bindNull(7);
            } else {
                sQLiteStatement.mo213bindText(7, user.getDriverLicense());
            }
            if (user.getCountryCode() == null) {
                sQLiteStatement.mo212bindNull(8);
            } else {
                sQLiteStatement.mo213bindText(8, user.getCountryCode());
            }
            if (user.getZipCode() == null) {
                sQLiteStatement.mo212bindNull(9);
            } else {
                sQLiteStatement.mo213bindText(9, user.getZipCode());
            }
            if (user.getPhotoFileName() == null) {
                sQLiteStatement.mo212bindNull(10);
            } else {
                sQLiteStatement.mo213bindText(10, user.getPhotoFileName());
            }
            if (user.getPhoneNumber() == null) {
                sQLiteStatement.mo212bindNull(11);
            } else {
                sQLiteStatement.mo213bindText(11, user.getPhoneNumber());
            }
            sQLiteStatement.mo211bindLong(12, user.getIsShowVehicleNotificationSetting() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(13, user.getIsShowTemperatureNotificationSetting() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(14, user.getIsShowFuelNotificationSetting() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(15, user.getIsShowBatteryEmptyNotificationSetting() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(16, user.getIsShowBatteryHintNotificationSetting() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(17, user.getIsShowFindMyVespaNotificationSetting() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(18, user.getHasMarketingConsent() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(19, user.getUpdateTimestamp());
        }
    };
    private final EntityInsertAdapter<User> __insertAdapterOfUser_1 = new EntityInsertAdapter<User>() { // from class: com.piaggio.bike.database.dao.UserDao_Impl.2
        @Override // androidx.room.EntityInsertAdapter
        protected String createQuery() {
            return "INSERT OR IGNORE INTO `User` (`id`,`name`,`lastName`,`nickname`,`email`,`birthday`,`driverLicense`,`countryCode`,`zipCode`,`photoFileName`,`phoneNumber`,`isShowVehicleNotificationSetting`,`isShowTemperatureNotificationSetting`,`isShowFuelNotificationSetting`,`isShowBatteryEmptyNotificationSetting`,`isShowBatteryHintNotificationSetting`,`isShowFindMyVespaNotificationSetting`,`hasMarketingConsent`,`updateTimestamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityInsertAdapter
        public void bind(SQLiteStatement sQLiteStatement, User user) {
            if (user.getId() == null) {
                sQLiteStatement.mo212bindNull(1);
            } else {
                sQLiteStatement.mo213bindText(1, user.getId());
            }
            if (user.getName() == null) {
                sQLiteStatement.mo212bindNull(2);
            } else {
                sQLiteStatement.mo213bindText(2, user.getName());
            }
            if (user.getLastName() == null) {
                sQLiteStatement.mo212bindNull(3);
            } else {
                sQLiteStatement.mo213bindText(3, user.getLastName());
            }
            if (user.getNickname() == null) {
                sQLiteStatement.mo212bindNull(4);
            } else {
                sQLiteStatement.mo213bindText(4, user.getNickname());
            }
            if (user.getEmail() == null) {
                sQLiteStatement.mo212bindNull(5);
            } else {
                sQLiteStatement.mo213bindText(5, user.getEmail());
            }
            if (user.getBirthday() == null) {
                sQLiteStatement.mo212bindNull(6);
            } else {
                sQLiteStatement.mo211bindLong(6, user.getBirthday().longValue());
            }
            if (user.getDriverLicense() == null) {
                sQLiteStatement.mo212bindNull(7);
            } else {
                sQLiteStatement.mo213bindText(7, user.getDriverLicense());
            }
            if (user.getCountryCode() == null) {
                sQLiteStatement.mo212bindNull(8);
            } else {
                sQLiteStatement.mo213bindText(8, user.getCountryCode());
            }
            if (user.getZipCode() == null) {
                sQLiteStatement.mo212bindNull(9);
            } else {
                sQLiteStatement.mo213bindText(9, user.getZipCode());
            }
            if (user.getPhotoFileName() == null) {
                sQLiteStatement.mo212bindNull(10);
            } else {
                sQLiteStatement.mo213bindText(10, user.getPhotoFileName());
            }
            if (user.getPhoneNumber() == null) {
                sQLiteStatement.mo212bindNull(11);
            } else {
                sQLiteStatement.mo213bindText(11, user.getPhoneNumber());
            }
            sQLiteStatement.mo211bindLong(12, user.getIsShowVehicleNotificationSetting() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(13, user.getIsShowTemperatureNotificationSetting() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(14, user.getIsShowFuelNotificationSetting() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(15, user.getIsShowBatteryEmptyNotificationSetting() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(16, user.getIsShowBatteryHintNotificationSetting() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(17, user.getIsShowFindMyVespaNotificationSetting() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(18, user.getHasMarketingConsent() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(19, user.getUpdateTimestamp());
        }
    };
    private final EntityDeleteOrUpdateAdapter<User> __deleteAdapterOfUser = new EntityDeleteOrUpdateAdapter<User>() { // from class: com.piaggio.bike.database.dao.UserDao_Impl.3
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        protected String createQuery() {
            return "DELETE FROM `User` WHERE `id` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public void bind(final SQLiteStatement statement, final User entity) {
            if (entity.getId() == null) {
                statement.mo212bindNull(1);
            } else {
                statement.mo213bindText(1, entity.getId());
            }
        }
    };
    private final EntityDeleteOrUpdateAdapter<User> __updateAdapterOfUser = new EntityDeleteOrUpdateAdapter<User>() { // from class: com.piaggio.bike.database.dao.UserDao_Impl.4
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        protected String createQuery() {
            return "UPDATE OR ABORT `User` SET `id` = ?,`name` = ?,`lastName` = ?,`nickname` = ?,`email` = ?,`birthday` = ?,`driverLicense` = ?,`countryCode` = ?,`zipCode` = ?,`photoFileName` = ?,`phoneNumber` = ?,`isShowVehicleNotificationSetting` = ?,`isShowTemperatureNotificationSetting` = ?,`isShowFuelNotificationSetting` = ?,`isShowBatteryEmptyNotificationSetting` = ?,`isShowBatteryHintNotificationSetting` = ?,`isShowFindMyVespaNotificationSetting` = ?,`hasMarketingConsent` = ?,`updateTimestamp` = ? WHERE `id` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public void bind(SQLiteStatement sQLiteStatement, User user) {
            if (user.getId() == null) {
                sQLiteStatement.mo212bindNull(1);
            } else {
                sQLiteStatement.mo213bindText(1, user.getId());
            }
            if (user.getName() == null) {
                sQLiteStatement.mo212bindNull(2);
            } else {
                sQLiteStatement.mo213bindText(2, user.getName());
            }
            if (user.getLastName() == null) {
                sQLiteStatement.mo212bindNull(3);
            } else {
                sQLiteStatement.mo213bindText(3, user.getLastName());
            }
            if (user.getNickname() == null) {
                sQLiteStatement.mo212bindNull(4);
            } else {
                sQLiteStatement.mo213bindText(4, user.getNickname());
            }
            if (user.getEmail() == null) {
                sQLiteStatement.mo212bindNull(5);
            } else {
                sQLiteStatement.mo213bindText(5, user.getEmail());
            }
            if (user.getBirthday() == null) {
                sQLiteStatement.mo212bindNull(6);
            } else {
                sQLiteStatement.mo211bindLong(6, user.getBirthday().longValue());
            }
            if (user.getDriverLicense() == null) {
                sQLiteStatement.mo212bindNull(7);
            } else {
                sQLiteStatement.mo213bindText(7, user.getDriverLicense());
            }
            if (user.getCountryCode() == null) {
                sQLiteStatement.mo212bindNull(8);
            } else {
                sQLiteStatement.mo213bindText(8, user.getCountryCode());
            }
            if (user.getZipCode() == null) {
                sQLiteStatement.mo212bindNull(9);
            } else {
                sQLiteStatement.mo213bindText(9, user.getZipCode());
            }
            if (user.getPhotoFileName() == null) {
                sQLiteStatement.mo212bindNull(10);
            } else {
                sQLiteStatement.mo213bindText(10, user.getPhotoFileName());
            }
            if (user.getPhoneNumber() == null) {
                sQLiteStatement.mo212bindNull(11);
            } else {
                sQLiteStatement.mo213bindText(11, user.getPhoneNumber());
            }
            sQLiteStatement.mo211bindLong(12, user.getIsShowVehicleNotificationSetting() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(13, user.getIsShowTemperatureNotificationSetting() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(14, user.getIsShowFuelNotificationSetting() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(15, user.getIsShowBatteryEmptyNotificationSetting() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(16, user.getIsShowBatteryHintNotificationSetting() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(17, user.getIsShowFindMyVespaNotificationSetting() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(18, user.getHasMarketingConsent() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(19, user.getUpdateTimestamp());
            if (user.getId() == null) {
                sQLiteStatement.mo212bindNull(20);
            } else {
                sQLiteStatement.mo213bindText(20, user.getId());
            }
        }
    };

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrIgnoreAsync(final User obj, final Continuation $completion) {
        return insertOrIgnoreAsync2(obj, (Continuation<? super Long>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrIgnoreAsync(final User[] obj, final Continuation $completion) {
        return insertOrIgnoreAsync2(obj, (Continuation<? super List<Long>>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrUpdateAsync(final User[] obj, final Continuation $completion) {
        return insertOrUpdateAsync2(obj, (Continuation<? super Unit>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object updateAsync(final User obj, final Continuation $completion) {
        return updateAsync2(obj, (Continuation<? super Integer>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object updateAsync(final User[] obj, final Continuation $completion) {
        return updateAsync2(obj, (Continuation<? super Integer>) $completion);
    }

    public UserDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public long insert(final User obj) {
        obj.getClass();
        return ((Long) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.UserDao_Impl$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insert$0(obj, (SQLiteConnection) obj2);
            }
        })).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insert$0(User user, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfUser.insertAndReturnId(sQLiteConnection, user));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public List<Long> insert(final User... obj) {
        obj.getClass();
        return (List) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.UserDao_Impl$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insert$1(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insert$1(User[] userArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfUser.insertAndReturnIdsList(sQLiteConnection, userArr);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public long insertOrIgnore(final User obj) {
        obj.getClass();
        return ((Long) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.UserDao_Impl$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnore$2(obj, (SQLiteConnection) obj2);
            }
        })).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insertOrIgnore$2(User user, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfUser_1.insertAndReturnId(sQLiteConnection, user));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public List<Long> insertOrIgnore(final User... obj) {
        obj.getClass();
        return (List) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.UserDao_Impl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnore$3(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertOrIgnore$3(User[] userArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfUser_1.insertAndReturnIdsList(sQLiteConnection, userArr);
    }

    /* JADX INFO: renamed from: insertOrIgnoreAsync, reason: avoid collision after fix types in other method */
    public Object insertOrIgnoreAsync2(final User obj, final Continuation<? super Long> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.UserDao_Impl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnoreAsync$4(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insertOrIgnoreAsync$4(User user, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfUser_1.insertAndReturnId(sQLiteConnection, user));
    }

    /* JADX INFO: renamed from: insertOrIgnoreAsync, reason: avoid collision after fix types in other method */
    public Object insertOrIgnoreAsync2(final User[] obj, final Continuation<? super List<Long>> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.UserDao_Impl$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnoreAsync$5(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertOrIgnoreAsync$5(User[] userArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfUser_1.insertAndReturnIdsList(sQLiteConnection, userArr);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int delete(final User obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.UserDao_Impl$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$delete$6(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$delete$6(User user, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__deleteAdapterOfUser.handle(sQLiteConnection, user));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int delete(final User... obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.UserDao_Impl$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$delete$7(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$delete$7(User[] userArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__deleteAdapterOfUser.handleMultiple(sQLiteConnection, userArr));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int update(final User obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.UserDao_Impl$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$update$8(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$update$8(User user, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfUser.handle(sQLiteConnection, user));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int update(final User... obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.UserDao_Impl$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$update$9(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$update$9(User[] userArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfUser.handleMultiple(sQLiteConnection, userArr));
    }

    /* JADX INFO: renamed from: updateAsync, reason: avoid collision after fix types in other method */
    public Object updateAsync2(final User obj, final Continuation<? super Integer> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.UserDao_Impl$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$updateAsync$10(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateAsync$10(User user, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfUser.handle(sQLiteConnection, user));
    }

    /* JADX INFO: renamed from: updateAsync, reason: avoid collision after fix types in other method */
    public Object updateAsync2(final User[] obj, final Continuation<? super Integer> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.UserDao_Impl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$updateAsync$11(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateAsync$11(User[] userArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfUser.handleMultiple(sQLiteConnection, userArr));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public void insertOrUpdate(final User obj) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.UserDao_Impl$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdate$12(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$insertOrUpdate$12(User user, SQLiteConnection sQLiteConnection) {
        super.insertOrUpdate(user);
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public void insertOrUpdate(final User... obj) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.UserDao_Impl$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdate$13(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$insertOrUpdate$13(User[] userArr, SQLiteConnection sQLiteConnection) {
        super.insertOrUpdate((Object[]) userArr);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: insertOrUpdateAsync, reason: avoid collision after fix types in other method */
    public Object insertOrUpdateAsync2(final User[] obj, final Continuation<? super Unit> $completion) {
        return DBUtil.performInTransactionSuspending(this.__db, new Function1() { // from class: com.piaggio.bike.database.dao.UserDao_Impl$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdateAsync$14(obj, (Continuation) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$insertOrUpdateAsync$14(User[] userArr, Continuation continuation) {
        return super.insertOrUpdateAsync((Object[]) userArr, (Continuation<? super Unit>) continuation);
    }

    @Override // com.piaggio.bike.database.dao.UserDao
    public User getUser(final String id) {
        return (User) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.UserDao_Impl$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserDao_Impl.lambda$getUser$15(id, (SQLiteConnection) obj);
            }
        });
    }

    static /* synthetic */ User lambda$getUser$15(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM user WHERE id = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastName");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "nickname");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "email");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "birthday");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "driverLicense");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "countryCode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "zipCode");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "photoFileName");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "phoneNumber");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isShowVehicleNotificationSetting");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isShowTemperatureNotificationSetting");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isShowFuelNotificationSetting");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isShowBatteryEmptyNotificationSetting");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isShowBatteryHintNotificationSetting");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isShowFindMyVespaNotificationSetting");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hasMarketingConsent");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            User user = null;
            if (sQLiteStatementPrepare.step()) {
                User user2 = new User(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                user2.setName(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                user2.setLastName(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                user2.setNickname(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                user2.setEmail(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                user2.setBirthday(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
                user2.setDriverLicense(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7));
                user2.setCountryCode(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                user2.setZipCode(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                user2.setPhotoFileName(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                user2.setPhoneNumber(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11));
                user2.setShowVehicleNotificationSetting(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12)) != 0);
                user2.setShowTemperatureNotificationSetting(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13)) != 0);
                user2.setShowFuelNotificationSetting(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14)) != 0);
                user2.setShowBatteryEmptyNotificationSetting(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow15)) != 0);
                user2.setShowBatteryHintNotificationSetting(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow16)) != 0);
                user2.setShowFindMyVespaNotificationSetting(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow17)) != 0);
                user2.setHasMarketingConsent(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow18)) != 0);
                user2.setUpdateTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow19));
                user = user2;
            }
            sQLiteStatementPrepare.close();
            return user;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.UserDao
    public LiveData<User> getUserLive(final String id) {
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"user"}, false, new Function1() { // from class: com.piaggio.bike.database.dao.UserDao_Impl$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserDao_Impl.lambda$getUserLive$16(id, (SQLiteConnection) obj);
            }
        });
    }

    static /* synthetic */ User lambda$getUserLive$16(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM user WHERE id = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastName");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "nickname");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "email");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "birthday");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "driverLicense");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "countryCode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "zipCode");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "photoFileName");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "phoneNumber");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isShowVehicleNotificationSetting");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isShowTemperatureNotificationSetting");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isShowFuelNotificationSetting");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isShowBatteryEmptyNotificationSetting");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isShowBatteryHintNotificationSetting");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isShowFindMyVespaNotificationSetting");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hasMarketingConsent");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            User user = null;
            if (sQLiteStatementPrepare.step()) {
                User user2 = new User(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                user2.setName(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                user2.setLastName(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                user2.setNickname(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                user2.setEmail(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                user2.setBirthday(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
                user2.setDriverLicense(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7));
                user2.setCountryCode(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                user2.setZipCode(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                user2.setPhotoFileName(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                user2.setPhoneNumber(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11));
                user2.setShowVehicleNotificationSetting(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12)) != 0);
                user2.setShowTemperatureNotificationSetting(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13)) != 0);
                user2.setShowFuelNotificationSetting(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14)) != 0);
                user2.setShowBatteryEmptyNotificationSetting(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow15)) != 0);
                user2.setShowBatteryHintNotificationSetting(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow16)) != 0);
                user2.setShowFindMyVespaNotificationSetting(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow17)) != 0);
                user2.setHasMarketingConsent(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow18)) != 0);
                user2.setUpdateTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow19));
                user = user2;
            }
            sQLiteStatementPrepare.close();
            return user;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}

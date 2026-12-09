package com.piaggio.bike.database;

import android.content.Context;
import android.database.Cursor;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.piaggio.bike.database.dao.ActivityDao;
import com.piaggio.bike.database.dao.CircuitDao;
import com.piaggio.bike.database.dao.CornerByCornerSettingDao;
import com.piaggio.bike.database.dao.NavigatorLicenseDao;
import com.piaggio.bike.database.dao.ReminderDao;
import com.piaggio.bike.database.dao.ReminderWithVehicleDao;
import com.piaggio.bike.database.dao.RouteDao;
import com.piaggio.bike.database.dao.ServiceDao;
import com.piaggio.bike.database.dao.SosConnectionDao;
import com.piaggio.bike.database.dao.UserDao;
import com.piaggio.bike.database.dao.VehicleDao;
import com.piaggio.bike.database.dao.VehicleLapTimesDao;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: AppDatabase.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0014\u001a\u00020\u0015H&J\b\u0010\u0016\u001a\u00020\u0017H&J\b\u0010\u0018\u001a\u00020\u0019H&J\b\u0010\u001a\u001a\u00020\u001bH&¨\u0006\u001d"}, d2 = {"Lcom/piaggio/bike/database/AppDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "vehicle", "Lcom/piaggio/bike/database/dao/VehicleDao;", "activity", "Lcom/piaggio/bike/database/dao/ActivityDao;", "users", "Lcom/piaggio/bike/database/dao/UserDao;", "reminder", "Lcom/piaggio/bike/database/dao/ReminderDao;", "reminderWithVehicle", "Lcom/piaggio/bike/database/dao/ReminderWithVehicleDao;", "service", "Lcom/piaggio/bike/database/dao/ServiceDao;", "navigatorLicense", "Lcom/piaggio/bike/database/dao/NavigatorLicenseDao;", "route", "Lcom/piaggio/bike/database/dao/RouteDao;", "sosConnection", "Lcom/piaggio/bike/database/dao/SosConnectionDao;", "circuit", "Lcom/piaggio/bike/database/dao/CircuitDao;", "cornerByCornerSetting", "Lcom/piaggio/bike/database/dao/CornerByCornerSettingDao;", "vehicleLapTimes", "Lcom/piaggio/bike/database/dao/VehicleLapTimesDao;", "Companion", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AppDatabase extends RoomDatabase {
    private static final String DATABASE_NAME = "piaggio_db";
    private static AppDatabase INSTANCE;
    private static String databaseAbsolutePath;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AppDatabase$Companion$MIGRATION_1_TO_2$1 MIGRATION_1_TO_2 = new Migration() { // from class: com.piaggio.bike.database.AppDatabase$Companion$MIGRATION_1_TO_2$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("ALTER TABLE Vehicle ADD COLUMN hasNavigator INTEGER DEFAULT null");
        }
    };
    private static final AppDatabase$Companion$MIGRATION_2_TO_3$1 MIGRATION_2_TO_3 = new Migration() { // from class: com.piaggio.bike.database.AppDatabase$Companion$MIGRATION_2_TO_3$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("CREATE TABLE IF NOT EXISTS `Reminder` (\n  `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n  `vehicleId` VARCHAR(256) NOT NULL,\n  `userId` VARCHAR(256) NOT NULL,\n  `type` TEXT NOT NULL,\n  `name` TEXT,\n  `timestamp` BIGINT NOT NULL,\n  `updateTimestamp` BIGINT NOT NULL,\n  `dueDate` BIGINT,\n  `done` INTEGER NOT NULL,\n  CONSTRAINT fk_vehicle FOREIGN KEY(`vehicleId`, `userId`) REFERENCES Vehicle(`serial`, `userId`) ON DELETE CASCADE,\n  CONSTRAINT fk_user FOREIGN KEY(`userId`) REFERENCES User(`id`) ON DELETE CASCADE\n)");
            database.execSQL("CREATE INDEX index_Reminder_userId ON Reminder(userId)");
            database.execSQL("CREATE INDEX index_Reminder_vehicleId_userId ON Reminder(vehicleId, userId)");
            database.execSQL("CREATE INDEX index_Activity_vehicleId_userId ON Activity(vehicleId, userId)");
        }
    };
    private static final AppDatabase$Companion$MIGRATION_3_TO_4$1 MIGRATION_3_TO_4 = new Migration() { // from class: com.piaggio.bike.database.AppDatabase$Companion$MIGRATION_3_TO_4$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("CREATE TABLE IF NOT EXISTS `Reminder2` (\n  `id` VARCHAR(256) PRIMARY KEY NOT NULL,\n  `vehicleId` VARCHAR(256) NOT NULL,\n  `userId` VARCHAR(256) NOT NULL,\n  `type` TEXT NOT NULL,\n  `name` TEXT,\n  `timestamp` BIGINT NOT NULL,\n  `updateTimestamp` BIGINT NOT NULL,\n  `dueDate` BIGINT,\n  `done` INTEGER NOT NULL,\n  CONSTRAINT fk_vehicle FOREIGN KEY(`vehicleId`, `userId`) REFERENCES Vehicle(`serial`, `userId`) ON DELETE CASCADE,\n  CONSTRAINT fk_user FOREIGN KEY(`userId`) REFERENCES User(`id`) ON DELETE CASCADE\n)");
            database.execSQL("CREATE INDEX index_Reminder2_userId ON Reminder2(userId)");
            database.execSQL("CREATE INDEX index_Reminder2_vehicleId_userId ON Reminder2(vehicleId, userId)");
            Cursor cursorQuery = database.query("SELECT id, vehicleId, userId, type, name, timestamp, updateTimestamp, dueDate, done FROM Reminder");
            int columnIndex = cursorQuery.getColumnIndex("vehicleId");
            int columnIndex2 = cursorQuery.getColumnIndex("userId");
            int columnIndex3 = cursorQuery.getColumnIndex("type");
            int columnIndex4 = cursorQuery.getColumnIndex("name");
            int columnIndex5 = cursorQuery.getColumnIndex("timestamp");
            int columnIndex6 = cursorQuery.getColumnIndex("updateTimestamp");
            int columnIndex7 = cursorQuery.getColumnIndex("dueDate");
            int columnIndex8 = cursorQuery.getColumnIndex("done");
            database.beginTransaction();
            while (cursorQuery.moveToNext()) {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                int i = columnIndex;
                int i2 = columnIndex3;
                int i3 = columnIndex5;
                int i4 = columnIndex7;
                database.execSQL("INSERT INTO Reminder2 (id, vehicleId, userId, type, name, timestamp, updateTimestamp, dueDate, done) VALUES ('" + string + "', '" + cursorQuery.getString(columnIndex) + "', '" + cursorQuery.getString(columnIndex2) + "', '" + cursorQuery.getString(columnIndex3) + "', '" + cursorQuery.getString(columnIndex4) + "', " + cursorQuery.getLong(columnIndex5) + ", " + cursorQuery.getLong(columnIndex6) + ", " + cursorQuery.getLong(columnIndex7) + ", " + cursorQuery.getInt(columnIndex8) + Constants.CLOSER);
                columnIndex = i;
                columnIndex2 = columnIndex2;
                columnIndex3 = i2;
                columnIndex4 = columnIndex4;
                columnIndex5 = i3;
                columnIndex6 = columnIndex6;
                columnIndex7 = i4;
                cursorQuery = cursorQuery;
                columnIndex8 = columnIndex8;
            }
            database.setTransactionSuccessful();
            database.endTransaction();
            database.execSQL("DROP TABLE Reminder");
            database.execSQL("ALTER TABLE Reminder2 RENAME TO Reminder");
        }
    };
    private static final AppDatabase$Companion$MIGRATION_4_TO_5$1 MIGRATION_4_TO_5 = new Migration() { // from class: com.piaggio.bike.database.AppDatabase$Companion$MIGRATION_4_TO_5$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("ALTER TABLE Reminder ADD COLUMN notes TEXT DEFAULT null");
        }
    };
    private static final AppDatabase$Companion$MIGRATION_5_TO_6$1 MIGRATION_5_TO_6 = new Migration() { // from class: com.piaggio.bike.database.AppDatabase$Companion$MIGRATION_5_TO_6$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("ALTER TABLE Activity ADD COLUMN tractionControlCounter INTEGER DEFAULT 0");
        }
    };
    private static final AppDatabase$Companion$MIGRATION_6_TO_7$1 MIGRATION_6_TO_7 = new Migration() { // from class: com.piaggio.bike.database.AppDatabase$Companion$MIGRATION_6_TO_7$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("CREATE TABLE IF NOT EXISTS `Service` (\n  `vehicleId` VARCHAR(256) NOT NULL,\n  `planId` VARCHAR(256) NOT NULL,\n  `userId` VARCHAR(256) NOT NULL,\n  `km` BIGINT NOT NULL,\n  `date` BIGINT NOT NULL,\n  `dealerId` TEXT,\n  `dealerName` TEXT,\n  `operations` TEXT NOT NULL,\n  `notes` TEXT,\n  `timestamp` BIGINT NOT NULL,\n  `updateTimestamp` BIGINT NOT NULL,\n  CONSTRAINT fk_vehicle FOREIGN KEY(`vehicleId`, `userId`) REFERENCES Vehicle(`serial`, `userId`) ON DELETE CASCADE,\n  CONSTRAINT fk_user FOREIGN KEY(`userId`) REFERENCES User(`id`) ON DELETE CASCADE,\n  PRIMARY KEY (`vehicleId`, `planId`, `userId`)\n)");
            database.execSQL("CREATE INDEX index_Service_userId ON Service(userId)");
            database.execSQL("CREATE INDEX index_Service_vehicleId_userId ON Service(vehicleId, userId)");
            database.execSQL("ALTER TABLE Vehicle ADD COLUMN batteryCapacity DOUBLE");
        }
    };
    private static final AppDatabase$Companion$MIGRATION_7_TO_8$1 MIGRATION_7_TO_8 = new Migration() { // from class: com.piaggio.bike.database.AppDatabase$Companion$MIGRATION_7_TO_8$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("CREATE TABLE IF NOT EXISTS `tbl_navigator_license` (\n  `_id` VARCHAR(256),\n  `user_id` VARCHAR(256) NOT NULL,\n  `vid` VARCHAR(256) NOT NULL,\n  `ts` BIGINT NOT NULL,\n  `exp` BIGINT NOT NULL,\n  `brand` VARCHAR(256) NOT NULL,\n  `model` VARCHAR(256) NOT NULL,\n  `status` VARCHAR(256) NOT NULL,\n  CONSTRAINT fk_user FOREIGN KEY(`user_id`) REFERENCES User(`id`) ON DELETE CASCADE,\n  CONSTRAINT fk_vehicle FOREIGN KEY(`vid`, `user_id`) REFERENCES Vehicle(`serial`, `userId`) ON DELETE CASCADE,\n  PRIMARY KEY (`vid`, `user_id`)\n)");
            database.execSQL("CREATE INDEX index_tbl_navigator_license_user_id ON tbl_navigator_license(user_id)");
            database.execSQL("CREATE INDEX index_tbl_navigator_license_vid_user_id ON tbl_navigator_license(vid, user_id)");
        }
    };
    private static final AppDatabase$Companion$MIGRATION_8_TO_9$1 MIGRATION_8_TO_9 = new Migration() { // from class: com.piaggio.bike.database.AppDatabase$Companion$MIGRATION_8_TO_9$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("CREATE TABLE IF NOT EXISTS `tbl_route` (\n  `_id` VARCHAR(256) NOT NULL,\n  `user_id` VARCHAR(256) NOT NULL,\n  `title` VARCHAR(256),\n  `waypointCount` INTEGER NOT NULL,\n  `duration` INTEGER NOT NULL,\n  `distance` INTEGER NOT NULL,\n  `thumbnailPath` VARCHAR(256),\n  `gpxPath` VARCHAR(256),\n  `status` INTEGER NOT NULL,\n  `paused_point_index` INTEGER NOT NULL,\n  `display_order_index` INTEGER NOT NULL,\n  `createdAt` BIGINT NOT NULL,\n  CONSTRAINT fk_user FOREIGN KEY(`user_id`) REFERENCES User(`id`) ON DELETE CASCADE,\n  PRIMARY KEY (`_id`)\n)");
            database.execSQL("CREATE INDEX index_tbl_route_user_id ON tbl_route(user_id)");
        }
    };
    private static final AppDatabase$Companion$MIGRATION_9_TO_10$1 MIGRATION_9_TO_10 = new Migration() { // from class: com.piaggio.bike.database.AppDatabase$Companion$MIGRATION_9_TO_10$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("CREATE TABLE IF NOT EXISTS `tbl_sos_connection` (\n  `_id` VARCHAR(256) NOT NULL,\n  `sender_name` VARCHAR(256) NOT NULL,\n  `sender_email` VARCHAR(256) NOT NULL,\n  `recipient_name` VARCHAR(256) NOT NULL,\n  `recipient_email` VARCHAR(256) NOT NULL,\n  `recipient_phone` VARCHAR(256),\n  `recipient_relationship` VARCHAR(256),\n  `status` VARCHAR(256) NOT NULL,\n  `primaryContact` INTEGER DEFAULT 0,\n  PRIMARY KEY (`_id`)\n)");
        }
    };
    private static final AppDatabase$Companion$MIGRATION_10_TO_11$1 MIGRATION_10_TO_11 = new Migration() { // from class: com.piaggio.bike.database.AppDatabase$Companion$MIGRATION_10_TO_11$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("ALTER TABLE Vehicle ADD COLUMN realVin TEXT");
            database.execSQL("ALTER TABLE Vehicle ADD COLUMN dbs INTEGER DEFAULT 0");
        }
    };
    private static final AppDatabase$Companion$MIGRATION_11_TO_12$1 MIGRATION_11_TO_12 = new Migration() { // from class: com.piaggio.bike.database.AppDatabase$Companion$MIGRATION_11_TO_12$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            Cursor cursorQuery = database.query("PRAGMA table_info(Vehicle);");
            boolean z = false;
            if (cursorQuery != null) {
                int columnIndex = cursorQuery.getColumnIndex("name");
                while (cursorQuery.moveToNext()) {
                    if (columnIndex >= 0 && Intrinsics.areEqual(cursorQuery.getString(columnIndex), "realVin")) {
                        z = true;
                        break;
                    }
                }
                cursorQuery.close();
            }
            if (z) {
                return;
            }
            database.execSQL("ALTER TABLE Vehicle ADD COLUMN realVin TEXT DEFAULT ''");
        }
    };
    private static final AppDatabase$Companion$MIGRATION_12_TO_13$1 MIGRATION_12_TO_13 = new Migration() { // from class: com.piaggio.bike.database.AppDatabase$Companion$MIGRATION_12_TO_13$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("CREATE TABLE IF NOT EXISTS `tbl_route_new` (\n  `_id` VARCHAR(256) NOT NULL,\n  `user_id` VARCHAR(256) NOT NULL,\n  `title` VARCHAR(256),\n  `waypointCount` INTEGER NOT NULL,\n  `duration` INTEGER NOT NULL,\n  `distance` INTEGER NOT NULL,\n  `thumbnailPath` VARCHAR(256),\n  `gpxPath` VARCHAR(256),\n  `status` INTEGER NOT NULL,\n  `remaining_points` VARCHAR(256),\n  `display_order_index` INTEGER NOT NULL,\n  `createdAt` BIGINT NOT NULL,\n  CONSTRAINT fk_user FOREIGN KEY(`user_id`) REFERENCES User(`id`) ON DELETE CASCADE,\n  PRIMARY KEY (`_id`)\n)");
            database.execSQL("INSERT INTO tbl_route_new (`_id`, user_id, title, waypointCount, duration, distance, thumbnailPath, gpxPath, status, display_order_index, createdAt) SELECT `_id`, user_id, title, waypointCount, duration, distance, thumbnailPath, gpxPath, status, display_order_index, createdAt FROM tbl_route");
            database.execSQL("DROP TABLE tbl_route");
            database.execSQL("ALTER TABLE tbl_route_new RENAME TO tbl_route");
            database.execSQL("CREATE INDEX index_tbl_route_user_id ON tbl_route(user_id)");
        }
    };
    private static final AppDatabase$Companion$MIGRATION_13_TO_14$1 MIGRATION_13_TO_14 = new Migration() { // from class: com.piaggio.bike.database.AppDatabase$Companion$MIGRATION_13_TO_14$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("CREATE TABLE IF NOT EXISTS tbl_circuit (\n    id TEXT NOT NULL PRIMARY KEY,\n    name TEXT NOT NULL,\n    thumbnail TEXT NOT NULL,\n    country TEXT NOT NULL,\n    latitude REAL NOT NULL,\n    longitude REAL NOT NULL,\n    flag TEXT NOT NULL,\n    last_updated INTEGER NOT NULL,\n    version TEXT NOT NULL,\n    detail_data TEXT NOT NULL\n)");
            database.execSQL("CREATE TABLE IF NOT EXISTS tbl_corner_by_corner_setting (\n    id TEXT NOT NULL PRIMARY KEY,\n    circuit_id TEXT NOT NULL,\n    created_by TEXT NOT NULL,\n    name TEXT NOT NULL,\n    vehicle_vin TEXT NOT NULL,\n    settings TEXT NOT NULL,\n    vehicle_model TEXT NOT NULL,\n    version TEXT NOT NULL,\n    created_at INTEGER NOT NULL,\n    modified_at INTEGER NOT NULL\n)");
            database.execSQL("CREATE TABLE IF NOT EXISTS tbl_vehicle_lap_time (\n    id TEXT NOT NULL PRIMARY KEY,\n    circuit_name TEXT NOT NULL,\n    setting_id TEXT NOT NULL,\n    setting_name TEXT NOT NULL,\n    vin TEXT NOT NULL,\n    lap_time INTEGER NOT NULL,\n    date INTEGER NOT NULL,\n    is_hidden INTEGER NOT NULL CHECK (is_hidden IN (0, 1))\n)");
            database.execSQL("ALTER TABLE Vehicle ADD COLUMN idModelV INTEGER");
            database.execSQL("ALTER TABLE Vehicle ADD COLUMN veicfg2 INTEGER");
            database.execSQL("ALTER TABLE Vehicle ADD COLUMN gpsPresent INTEGER");
        }
    };
    private static final AppDatabase$Companion$MIGRATION_14_TO_15$1 MIGRATION_14_TO_15 = new Migration() { // from class: com.piaggio.bike.database.AppDatabase$Companion$MIGRATION_14_TO_15$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("ALTER TABLE Vehicle ADD COLUMN cbcFlag INTEGER");
        }
    };
    private static final AppDatabase$Companion$MIGRATION_15_TO_16$1 MIGRATION_15_TO_16 = new Migration() { // from class: com.piaggio.bike.database.AppDatabase$Companion$MIGRATION_15_TO_16$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("CREATE TABLE IF NOT EXISTS `tbl_navigator_license2` (\n  `_id` TEXT,\n  `user_id` TEXT NOT NULL,\n  `vid` TEXT NOT NULL,\n  `ts` INTEGER NOT NULL,\n  `exp` INTEGER NOT NULL,\n  `brand` TEXT NOT NULL,\n  `model` TEXT NOT NULL,\n  `status` TEXT NOT NULL,\n  CONSTRAINT fk_user FOREIGN KEY(`user_id`) REFERENCES User(`id`) ON DELETE CASCADE,\n  PRIMARY KEY (`vid`, `user_id`)\n)");
            database.execSQL("INSERT INTO tbl_navigator_license2 (`_id`, user_id, vid, ts, exp, brand, model, status) SELECT `_id`, user_id, vid, ts, exp, brand, model, status FROM tbl_navigator_license");
            database.setTransactionSuccessful();
            database.endTransaction();
            database.execSQL("DROP TABLE tbl_navigator_license");
            database.execSQL("ALTER TABLE tbl_navigator_license2 RENAME TO tbl_navigator_license");
            database.execSQL("CREATE INDEX index_tbl_navigator_license_user_id ON tbl_navigator_license(user_id)");
        }
    };

    public static final AppDatabase getINSTANCE() {
        return INSTANCE.getINSTANCE();
    }

    public abstract ActivityDao activity();

    public abstract CircuitDao circuit();

    public abstract CornerByCornerSettingDao cornerByCornerSetting();

    public abstract NavigatorLicenseDao navigatorLicense();

    public abstract ReminderDao reminder();

    public abstract ReminderWithVehicleDao reminderWithVehicle();

    public abstract RouteDao route();

    public abstract ServiceDao service();

    public abstract SosConnectionDao sosConnection();

    public abstract UserDao users();

    public abstract VehicleDao vehicle();

    public abstract VehicleLapTimesDao vehicleLapTimes();

    /* JADX INFO: compiled from: AppDatabase.kt */
    @Metadata(d1 = {"\u0000u\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003*\u000f\u0013\u0016\u0019\u001c\u001f\"%(+.147:=\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R&\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078\u0006@BX\u0087.¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u0010\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u0010\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001dR\u0010\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010 R\u0010\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0004\n\u0002\u0010#R\u0010\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0004\n\u0002\u0010&R\u0010\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0004\n\u0002\u0010)R\u0010\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0004\n\u0002\u0010,R\u0010\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0004\n\u0002\u0010/R\u0010\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0004\n\u0002\u00102R\u0010\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0004\n\u0002\u00105R\u0010\u00106\u001a\u000207X\u0082\u0004¢\u0006\u0004\n\u0002\u00108R\u0010\u00109\u001a\u00020:X\u0082\u0004¢\u0006\u0004\n\u0002\u0010;R\u0010\u0010<\u001a\u00020=X\u0082\u0004¢\u0006\u0004\n\u0002\u0010>¨\u0006?"}, d2 = {"Lcom/piaggio/bike/database/AppDatabase$Companion;", "", "<init>", "()V", "DATABASE_NAME", "", "value", "Lcom/piaggio/bike/database/AppDatabase;", "INSTANCE", "getINSTANCE$annotations", "getINSTANCE", "()Lcom/piaggio/bike/database/AppDatabase;", "databaseAbsolutePath", "init", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "createInstance", "MIGRATION_1_TO_2", "com/piaggio/bike/database/AppDatabase$Companion$MIGRATION_1_TO_2$1", "Lcom/piaggio/bike/database/AppDatabase$Companion$MIGRATION_1_TO_2$1;", "MIGRATION_2_TO_3", "com/piaggio/bike/database/AppDatabase$Companion$MIGRATION_2_TO_3$1", "Lcom/piaggio/bike/database/AppDatabase$Companion$MIGRATION_2_TO_3$1;", "MIGRATION_3_TO_4", "com/piaggio/bike/database/AppDatabase$Companion$MIGRATION_3_TO_4$1", "Lcom/piaggio/bike/database/AppDatabase$Companion$MIGRATION_3_TO_4$1;", "MIGRATION_4_TO_5", "com/piaggio/bike/database/AppDatabase$Companion$MIGRATION_4_TO_5$1", "Lcom/piaggio/bike/database/AppDatabase$Companion$MIGRATION_4_TO_5$1;", "MIGRATION_5_TO_6", "com/piaggio/bike/database/AppDatabase$Companion$MIGRATION_5_TO_6$1", "Lcom/piaggio/bike/database/AppDatabase$Companion$MIGRATION_5_TO_6$1;", "MIGRATION_6_TO_7", "com/piaggio/bike/database/AppDatabase$Companion$MIGRATION_6_TO_7$1", "Lcom/piaggio/bike/database/AppDatabase$Companion$MIGRATION_6_TO_7$1;", "MIGRATION_7_TO_8", "com/piaggio/bike/database/AppDatabase$Companion$MIGRATION_7_TO_8$1", "Lcom/piaggio/bike/database/AppDatabase$Companion$MIGRATION_7_TO_8$1;", "MIGRATION_8_TO_9", "com/piaggio/bike/database/AppDatabase$Companion$MIGRATION_8_TO_9$1", "Lcom/piaggio/bike/database/AppDatabase$Companion$MIGRATION_8_TO_9$1;", "MIGRATION_9_TO_10", "com/piaggio/bike/database/AppDatabase$Companion$MIGRATION_9_TO_10$1", "Lcom/piaggio/bike/database/AppDatabase$Companion$MIGRATION_9_TO_10$1;", "MIGRATION_10_TO_11", "com/piaggio/bike/database/AppDatabase$Companion$MIGRATION_10_TO_11$1", "Lcom/piaggio/bike/database/AppDatabase$Companion$MIGRATION_10_TO_11$1;", "MIGRATION_11_TO_12", "com/piaggio/bike/database/AppDatabase$Companion$MIGRATION_11_TO_12$1", "Lcom/piaggio/bike/database/AppDatabase$Companion$MIGRATION_11_TO_12$1;", "MIGRATION_12_TO_13", "com/piaggio/bike/database/AppDatabase$Companion$MIGRATION_12_TO_13$1", "Lcom/piaggio/bike/database/AppDatabase$Companion$MIGRATION_12_TO_13$1;", "MIGRATION_13_TO_14", "com/piaggio/bike/database/AppDatabase$Companion$MIGRATION_13_TO_14$1", "Lcom/piaggio/bike/database/AppDatabase$Companion$MIGRATION_13_TO_14$1;", "MIGRATION_14_TO_15", "com/piaggio/bike/database/AppDatabase$Companion$MIGRATION_14_TO_15$1", "Lcom/piaggio/bike/database/AppDatabase$Companion$MIGRATION_14_TO_15$1;", "MIGRATION_15_TO_16", "com/piaggio/bike/database/AppDatabase$Companion$MIGRATION_15_TO_16$1", "Lcom/piaggio/bike/database/AppDatabase$Companion$MIGRATION_15_TO_16$1;", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getINSTANCE$annotations() {
        }

        private Companion() {
        }

        public final AppDatabase getINSTANCE() {
            AppDatabase appDatabase = AppDatabase.INSTANCE;
            if (appDatabase != null) {
                return appDatabase;
            }
            Intrinsics.throwUninitializedPropertyAccessException("INSTANCE");
            return null;
        }

        public final void init(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            AppDatabase.databaseAbsolutePath = AppDatabase.DATABASE_NAME;
            AppDatabase.INSTANCE = createInstance(context);
            getINSTANCE().getOpenHelper().getWritableDatabase();
        }

        private final AppDatabase createInstance(Context context) {
            AppDatabase appDatabase;
            synchronized (Reflection.getOrCreateKotlinClass(AppDatabase.class)) {
                String str = AppDatabase.databaseAbsolutePath;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("databaseAbsolutePath");
                    str = null;
                }
                appDatabase = (AppDatabase) Room.databaseBuilder(context, AppDatabase.class, str).allowMainThreadQueries().fallbackToDestructiveMigration().fallbackToDestructiveMigrationOnDowngrade().addMigrations(AppDatabase.MIGRATION_1_TO_2).addMigrations(AppDatabase.MIGRATION_2_TO_3).addMigrations(AppDatabase.MIGRATION_3_TO_4).addMigrations(AppDatabase.MIGRATION_4_TO_5).addMigrations(AppDatabase.MIGRATION_5_TO_6).addMigrations(AppDatabase.MIGRATION_6_TO_7).addMigrations(AppDatabase.MIGRATION_7_TO_8).addMigrations(AppDatabase.MIGRATION_8_TO_9).addMigrations(AppDatabase.MIGRATION_9_TO_10).addMigrations(AppDatabase.MIGRATION_10_TO_11).addMigrations(AppDatabase.MIGRATION_11_TO_12).addMigrations(AppDatabase.MIGRATION_12_TO_13).addMigrations(AppDatabase.MIGRATION_13_TO_14).addMigrations(AppDatabase.MIGRATION_14_TO_15).addMigrations(AppDatabase.MIGRATION_15_TO_16).build();
            }
            return appDatabase;
        }
    }
}

package com.piaggio.bike.database;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.room.InvalidationTracker;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenDelegate;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.appevents.UserDataStore;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.internal.ServerProtocol;
import com.piaggio.bike.data.service.VehicleService;
import com.piaggio.bike.database.dao.ActivityDao;
import com.piaggio.bike.database.dao.ActivityDao_Impl;
import com.piaggio.bike.database.dao.CircuitDao;
import com.piaggio.bike.database.dao.CircuitDao_Impl;
import com.piaggio.bike.database.dao.CornerByCornerSettingDao;
import com.piaggio.bike.database.dao.CornerByCornerSettingDao_Impl;
import com.piaggio.bike.database.dao.NavigatorLicenseDao;
import com.piaggio.bike.database.dao.NavigatorLicenseDao_Impl;
import com.piaggio.bike.database.dao.ReminderDao;
import com.piaggio.bike.database.dao.ReminderDao_Impl;
import com.piaggio.bike.database.dao.ReminderWithVehicleDao;
import com.piaggio.bike.database.dao.ReminderWithVehicleDao_Impl;
import com.piaggio.bike.database.dao.RouteDao;
import com.piaggio.bike.database.dao.RouteDao_Impl;
import com.piaggio.bike.database.dao.ServiceDao;
import com.piaggio.bike.database.dao.ServiceDao_Impl;
import com.piaggio.bike.database.dao.SosConnectionDao;
import com.piaggio.bike.database.dao.SosConnectionDao_Impl;
import com.piaggio.bike.database.dao.UserDao;
import com.piaggio.bike.database.dao.UserDao_Impl;
import com.piaggio.bike.database.dao.VehicleDao;
import com.piaggio.bike.database.dao.VehicleDao_Impl;
import com.piaggio.bike.database.dao.VehicleLapTimesDao;
import com.piaggio.bike.database.dao.VehicleLapTimesDao_Impl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class AppDatabase_Impl extends AppDatabase {
    private volatile ActivityDao _activityDao;
    private volatile CircuitDao _circuitDao;
    private volatile CornerByCornerSettingDao _cornerByCornerSettingDao;
    private volatile NavigatorLicenseDao _navigatorLicenseDao;
    private volatile ReminderDao _reminderDao;
    private volatile ReminderWithVehicleDao _reminderWithVehicleDao;
    private volatile RouteDao _routeDao;
    private volatile ServiceDao _serviceDao;
    private volatile SosConnectionDao _sosConnectionDao;
    private volatile UserDao _userDao;
    private volatile VehicleDao _vehicleDao;
    private volatile VehicleLapTimesDao _vehicleLapTimesDao;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.room.RoomDatabase
    public RoomOpenDelegate createOpenDelegate() {
        return new RoomOpenDelegate(16, "d3f8f6aaf09b6a75c981ce12b688d861", "9c2aed9ce695fff55c8eb8251da5e5e7") { // from class: com.piaggio.bike.database.AppDatabase_Impl.1
            @Override // androidx.room.RoomOpenDelegate
            public void onCreate(final SQLiteConnection connection) {
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onPostMigrate(final SQLiteConnection connection) {
            }

            @Override // androidx.room.RoomOpenDelegate
            public void createAllTables(final SQLiteConnection connection) {
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `Vehicle` (`serial` TEXT NOT NULL, `userId` TEXT NOT NULL, `isBTPaired` INTEGER NOT NULL, `name` TEXT, `vin` TEXT, `realVin` TEXT, `dbs` INTEGER, `modelYear` TEXT, `lastServiceDate` INTEGER, `lastServiceKm` REAL, `engine` TEXT, `imageFileName` TEXT, `registrationImageFileName` TEXT, `model` TEXT, `modelId` TEXT, `hasNavigator` INTEGER, `idModelV` INTEGER, `veicfg2` INTEGER, `gpsPresent` INTEGER, `cbcFlag` INTEGER, `totalMileage` REAL, `isImperialDistance` INTEGER NOT NULL, `isImperialTemperature` INTEGER NOT NULL, `fuelLevel` INTEGER, `batteryLevel` REAL, `totalEvaluation` REAL, `soc` REAL, `engineAlarm` INTEGER, `chargesNumber` INTEGER, `lastDateForCharge` REAL, `batteryCapacity` REAL, `updateTimestamp` INTEGER NOT NULL, PRIMARY KEY(`serial`, `userId`), FOREIGN KEY(`userId`) REFERENCES `User`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_Vehicle_userId` ON `Vehicle` (`userId`)");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `Activity` (`id` TEXT NOT NULL, `vehicleId` TEXT NOT NULL, `userId` TEXT NOT NULL, `type` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `endTimestamp` INTEGER, `isAlarmOn` INTEGER NOT NULL, `fuelLevel` INTEGER NOT NULL, `startingValue` REAL NOT NULL, `updatedValue` REAL NOT NULL, `avgTripFuelConsumption` REAL NOT NULL, `avgTripEnergyConsumption` REAL NOT NULL, `soc` REAL NOT NULL, `ecoLevelTrip` REAL NOT NULL, `tripEnergyCons` REAL NOT NULL, `tripEarnedKm` REAL NOT NULL, `tripRecoveredEnergy` REAL NOT NULL, `tractionControlCounter` INTEGER, `updateTimestamp` INTEGER NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`vehicleId`, `userId`) REFERENCES `Vehicle`(`serial`, `userId`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`userId`) REFERENCES `User`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_Activity_userId` ON `Activity` (`userId`)");
                SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_Activity_vehicleId_userId` ON `Activity` (`vehicleId`, `userId`)");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `User` (`id` TEXT NOT NULL, `name` TEXT, `lastName` TEXT, `nickname` TEXT, `email` TEXT, `birthday` INTEGER, `driverLicense` TEXT, `countryCode` TEXT, `zipCode` TEXT, `photoFileName` TEXT, `phoneNumber` TEXT, `isShowVehicleNotificationSetting` INTEGER NOT NULL, `isShowTemperatureNotificationSetting` INTEGER NOT NULL, `isShowFuelNotificationSetting` INTEGER NOT NULL, `isShowBatteryEmptyNotificationSetting` INTEGER NOT NULL, `isShowBatteryHintNotificationSetting` INTEGER NOT NULL, `isShowFindMyVespaNotificationSetting` INTEGER NOT NULL, `hasMarketingConsent` INTEGER NOT NULL, `updateTimestamp` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `Reminder` (`id` TEXT NOT NULL, `vehicleId` TEXT NOT NULL, `userId` TEXT NOT NULL, `type` TEXT NOT NULL, `name` TEXT, `notes` TEXT, `dueDate` INTEGER, `done` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, `updateTimestamp` INTEGER NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`vehicleId`, `userId`) REFERENCES `Vehicle`(`serial`, `userId`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`userId`) REFERENCES `User`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_Reminder_userId` ON `Reminder` (`userId`)");
                SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_Reminder_vehicleId_userId` ON `Reminder` (`vehicleId`, `userId`)");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `Service` (`vehicleId` TEXT NOT NULL, `planId` TEXT NOT NULL, `userId` TEXT NOT NULL, `km` INTEGER NOT NULL, `date` INTEGER NOT NULL, `dealerId` TEXT, `dealerName` TEXT, `operations` TEXT NOT NULL, `notes` TEXT, `timestamp` INTEGER NOT NULL, `updateTimestamp` INTEGER NOT NULL, PRIMARY KEY(`vehicleId`, `planId`, `userId`), FOREIGN KEY(`vehicleId`, `userId`) REFERENCES `Vehicle`(`serial`, `userId`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`userId`) REFERENCES `User`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_Service_userId` ON `Service` (`userId`)");
                SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_Service_vehicleId_userId` ON `Service` (`vehicleId`, `userId`)");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `tbl_navigator_license` (`_id` TEXT, `user_id` TEXT NOT NULL, `vid` TEXT NOT NULL, `ts` INTEGER NOT NULL, `exp` INTEGER NOT NULL, `brand` TEXT NOT NULL, `model` TEXT NOT NULL, `status` TEXT NOT NULL, PRIMARY KEY(`vid`, `user_id`), FOREIGN KEY(`user_id`) REFERENCES `User`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_tbl_navigator_license_user_id` ON `tbl_navigator_license` (`user_id`)");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `tbl_route` (`_id` TEXT NOT NULL, `user_id` TEXT NOT NULL, `title` TEXT, `waypointCount` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `distance` INTEGER NOT NULL, `thumbnailPath` TEXT, `gpxPath` TEXT, `status` INTEGER NOT NULL, `remaining_points` TEXT, `display_order_index` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, PRIMARY KEY(`_id`), FOREIGN KEY(`user_id`) REFERENCES `User`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_tbl_route_user_id` ON `tbl_route` (`user_id`)");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `tbl_sos_connection` (`_id` TEXT NOT NULL, `sender_name` TEXT NOT NULL, `sender_email` TEXT NOT NULL, `recipient_name` TEXT NOT NULL, `recipient_email` TEXT NOT NULL, `recipient_phone` TEXT, `recipient_relationship` TEXT, `status` TEXT NOT NULL, `primaryContact` INTEGER, PRIMARY KEY(`_id`))");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `tbl_circuit` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `thumbnail` TEXT NOT NULL, `country` TEXT NOT NULL, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `flag` TEXT NOT NULL, `last_updated` INTEGER NOT NULL, `version` TEXT NOT NULL, `detail_data` TEXT NOT NULL, PRIMARY KEY(`id`))");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `tbl_corner_by_corner_setting` (`id` TEXT NOT NULL, `circuit_id` TEXT NOT NULL, `created_by` TEXT NOT NULL, `name` TEXT NOT NULL, `vehicle_vin` TEXT NOT NULL, `settings` TEXT NOT NULL, `vehicle_model` TEXT NOT NULL, `version` TEXT NOT NULL, `created_at` INTEGER NOT NULL, `modified_at` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `tbl_vehicle_lap_time` (`id` TEXT NOT NULL, `circuit_name` TEXT NOT NULL, `setting_id` TEXT NOT NULL, `setting_name` TEXT NOT NULL, `vin` TEXT NOT NULL, `lap_time` INTEGER NOT NULL, `date` INTEGER NOT NULL, `is_hidden` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                SQLite.execSQL(connection, RoomMasterTable.CREATE_QUERY);
                SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'd3f8f6aaf09b6a75c981ce12b688d861')");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void dropAllTables(final SQLiteConnection connection) {
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `Vehicle`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `Activity`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `User`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `Reminder`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `Service`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `tbl_navigator_license`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `tbl_route`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `tbl_sos_connection`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `tbl_circuit`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `tbl_corner_by_corner_setting`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `tbl_vehicle_lap_time`");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onOpen(final SQLiteConnection connection) {
                SQLite.execSQL(connection, "PRAGMA foreign_keys = ON");
                AppDatabase_Impl.this.internalInitInvalidationTracker(connection);
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onPreMigrate(final SQLiteConnection connection) {
                DBUtil.dropFtsSyncTriggers(connection);
            }

            @Override // androidx.room.RoomOpenDelegate
            public RoomOpenDelegate.ValidationResult onValidateSchema(final SQLiteConnection connection) {
                HashMap map = new HashMap(32);
                map.put(VehicleService.EXTRA_VEHICLE_SERIAL, new TableInfo.Column(VehicleService.EXTRA_VEHICLE_SERIAL, "TEXT", true, 1, null, 1));
                map.put("userId", new TableInfo.Column("userId", "TEXT", true, 2, null, 1));
                map.put("isBTPaired", new TableInfo.Column("isBTPaired", "INTEGER", true, 0, null, 1));
                map.put("name", new TableInfo.Column("name", "TEXT", false, 0, null, 1));
                map.put("vin", new TableInfo.Column("vin", "TEXT", false, 0, null, 1));
                map.put("realVin", new TableInfo.Column("realVin", "TEXT", false, 0, null, 1));
                map.put("dbs", new TableInfo.Column("dbs", "INTEGER", false, 0, null, 1));
                map.put("modelYear", new TableInfo.Column("modelYear", "TEXT", false, 0, null, 1));
                map.put("lastServiceDate", new TableInfo.Column("lastServiceDate", "INTEGER", false, 0, null, 1));
                map.put("lastServiceKm", new TableInfo.Column("lastServiceKm", "REAL", false, 0, null, 1));
                map.put("engine", new TableInfo.Column("engine", "TEXT", false, 0, null, 1));
                map.put("imageFileName", new TableInfo.Column("imageFileName", "TEXT", false, 0, null, 1));
                map.put("registrationImageFileName", new TableInfo.Column("registrationImageFileName", "TEXT", false, 0, null, 1));
                map.put(DeviceRequestsHelper.DEVICE_INFO_MODEL, new TableInfo.Column(DeviceRequestsHelper.DEVICE_INFO_MODEL, "TEXT", false, 0, null, 1));
                map.put("modelId", new TableInfo.Column("modelId", "TEXT", false, 0, null, 1));
                map.put("hasNavigator", new TableInfo.Column("hasNavigator", "INTEGER", false, 0, null, 1));
                map.put("idModelV", new TableInfo.Column("idModelV", "INTEGER", false, 0, null, 1));
                map.put("veicfg2", new TableInfo.Column("veicfg2", "INTEGER", false, 0, null, 1));
                map.put("gpsPresent", new TableInfo.Column("gpsPresent", "INTEGER", false, 0, null, 1));
                map.put("cbcFlag", new TableInfo.Column("cbcFlag", "INTEGER", false, 0, null, 1));
                map.put("totalMileage", new TableInfo.Column("totalMileage", "REAL", false, 0, null, 1));
                map.put("isImperialDistance", new TableInfo.Column("isImperialDistance", "INTEGER", true, 0, null, 1));
                map.put("isImperialTemperature", new TableInfo.Column("isImperialTemperature", "INTEGER", true, 0, null, 1));
                map.put("fuelLevel", new TableInfo.Column("fuelLevel", "INTEGER", false, 0, null, 1));
                map.put("batteryLevel", new TableInfo.Column("batteryLevel", "REAL", false, 0, null, 1));
                map.put("totalEvaluation", new TableInfo.Column("totalEvaluation", "REAL", false, 0, null, 1));
                map.put("soc", new TableInfo.Column("soc", "REAL", false, 0, null, 1));
                map.put("engineAlarm", new TableInfo.Column("engineAlarm", "INTEGER", false, 0, null, 1));
                map.put("chargesNumber", new TableInfo.Column("chargesNumber", "INTEGER", false, 0, null, 1));
                map.put("lastDateForCharge", new TableInfo.Column("lastDateForCharge", "REAL", false, 0, null, 1));
                map.put("batteryCapacity", new TableInfo.Column("batteryCapacity", "REAL", false, 0, null, 1));
                map.put("updateTimestamp", new TableInfo.Column("updateTimestamp", "INTEGER", true, 0, null, 1));
                HashSet hashSet = new HashSet(1);
                hashSet.add(new TableInfo.ForeignKey("User", "CASCADE", "NO ACTION", Arrays.asList("userId"), Arrays.asList("id")));
                HashSet hashSet2 = new HashSet(1);
                hashSet2.add(new TableInfo.Index("index_Vehicle_userId", false, Arrays.asList("userId"), Arrays.asList("ASC")));
                TableInfo tableInfo = new TableInfo("Vehicle", map, hashSet, hashSet2);
                TableInfo tableInfo2 = TableInfo.read(connection, "Vehicle");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenDelegate.ValidationResult(false, "Vehicle(com.piaggio.bike.database.entities.Vehicle).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                HashMap map2 = new HashMap(19);
                map2.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                map2.put("vehicleId", new TableInfo.Column("vehicleId", "TEXT", true, 0, null, 1));
                map2.put("userId", new TableInfo.Column("userId", "TEXT", true, 0, null, 1));
                map2.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, 1));
                map2.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, 1));
                map2.put("endTimestamp", new TableInfo.Column("endTimestamp", "INTEGER", false, 0, null, 1));
                map2.put("isAlarmOn", new TableInfo.Column("isAlarmOn", "INTEGER", true, 0, null, 1));
                map2.put("fuelLevel", new TableInfo.Column("fuelLevel", "INTEGER", true, 0, null, 1));
                map2.put("startingValue", new TableInfo.Column("startingValue", "REAL", true, 0, null, 1));
                map2.put("updatedValue", new TableInfo.Column("updatedValue", "REAL", true, 0, null, 1));
                map2.put("avgTripFuelConsumption", new TableInfo.Column("avgTripFuelConsumption", "REAL", true, 0, null, 1));
                map2.put("avgTripEnergyConsumption", new TableInfo.Column("avgTripEnergyConsumption", "REAL", true, 0, null, 1));
                map2.put("soc", new TableInfo.Column("soc", "REAL", true, 0, null, 1));
                map2.put("ecoLevelTrip", new TableInfo.Column("ecoLevelTrip", "REAL", true, 0, null, 1));
                map2.put("tripEnergyCons", new TableInfo.Column("tripEnergyCons", "REAL", true, 0, null, 1));
                map2.put("tripEarnedKm", new TableInfo.Column("tripEarnedKm", "REAL", true, 0, null, 1));
                map2.put("tripRecoveredEnergy", new TableInfo.Column("tripRecoveredEnergy", "REAL", true, 0, null, 1));
                map2.put("tractionControlCounter", new TableInfo.Column("tractionControlCounter", "INTEGER", false, 0, null, 1));
                map2.put("updateTimestamp", new TableInfo.Column("updateTimestamp", "INTEGER", true, 0, null, 1));
                HashSet hashSet3 = new HashSet(2);
                hashSet3.add(new TableInfo.ForeignKey("Vehicle", "CASCADE", "NO ACTION", Arrays.asList("vehicleId", "userId"), Arrays.asList(VehicleService.EXTRA_VEHICLE_SERIAL, "userId")));
                hashSet3.add(new TableInfo.ForeignKey("User", "CASCADE", "NO ACTION", Arrays.asList("userId"), Arrays.asList("id")));
                HashSet hashSet4 = new HashSet(2);
                hashSet4.add(new TableInfo.Index("index_Activity_userId", false, Arrays.asList("userId"), Arrays.asList("ASC")));
                hashSet4.add(new TableInfo.Index("index_Activity_vehicleId_userId", false, Arrays.asList("vehicleId", "userId"), Arrays.asList("ASC", "ASC")));
                TableInfo tableInfo3 = new TableInfo("Activity", map2, hashSet3, hashSet4);
                TableInfo tableInfo4 = TableInfo.read(connection, "Activity");
                if (!tableInfo3.equals(tableInfo4)) {
                    return new RoomOpenDelegate.ValidationResult(false, "Activity(com.piaggio.bike.database.entities.Activity).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
                }
                HashMap map3 = new HashMap(19);
                map3.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                map3.put("name", new TableInfo.Column("name", "TEXT", false, 0, null, 1));
                map3.put("lastName", new TableInfo.Column("lastName", "TEXT", false, 0, null, 1));
                map3.put("nickname", new TableInfo.Column("nickname", "TEXT", false, 0, null, 1));
                map3.put("email", new TableInfo.Column("email", "TEXT", false, 0, null, 1));
                map3.put("birthday", new TableInfo.Column("birthday", "INTEGER", false, 0, null, 1));
                map3.put("driverLicense", new TableInfo.Column("driverLicense", "TEXT", false, 0, null, 1));
                map3.put("countryCode", new TableInfo.Column("countryCode", "TEXT", false, 0, null, 1));
                map3.put("zipCode", new TableInfo.Column("zipCode", "TEXT", false, 0, null, 1));
                map3.put("photoFileName", new TableInfo.Column("photoFileName", "TEXT", false, 0, null, 1));
                map3.put("phoneNumber", new TableInfo.Column("phoneNumber", "TEXT", false, 0, null, 1));
                map3.put("isShowVehicleNotificationSetting", new TableInfo.Column("isShowVehicleNotificationSetting", "INTEGER", true, 0, null, 1));
                map3.put("isShowTemperatureNotificationSetting", new TableInfo.Column("isShowTemperatureNotificationSetting", "INTEGER", true, 0, null, 1));
                map3.put("isShowFuelNotificationSetting", new TableInfo.Column("isShowFuelNotificationSetting", "INTEGER", true, 0, null, 1));
                map3.put("isShowBatteryEmptyNotificationSetting", new TableInfo.Column("isShowBatteryEmptyNotificationSetting", "INTEGER", true, 0, null, 1));
                map3.put("isShowBatteryHintNotificationSetting", new TableInfo.Column("isShowBatteryHintNotificationSetting", "INTEGER", true, 0, null, 1));
                map3.put("isShowFindMyVespaNotificationSetting", new TableInfo.Column("isShowFindMyVespaNotificationSetting", "INTEGER", true, 0, null, 1));
                map3.put("hasMarketingConsent", new TableInfo.Column("hasMarketingConsent", "INTEGER", true, 0, null, 1));
                map3.put("updateTimestamp", new TableInfo.Column("updateTimestamp", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo5 = new TableInfo("User", map3, new HashSet(0), new HashSet(0));
                TableInfo tableInfo6 = TableInfo.read(connection, "User");
                if (!tableInfo5.equals(tableInfo6)) {
                    return new RoomOpenDelegate.ValidationResult(false, "User(com.piaggio.bike.database.entities.User).\n Expected:\n" + tableInfo5 + "\n Found:\n" + tableInfo6);
                }
                HashMap map4 = new HashMap(10);
                map4.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                map4.put("vehicleId", new TableInfo.Column("vehicleId", "TEXT", true, 0, null, 1));
                map4.put("userId", new TableInfo.Column("userId", "TEXT", true, 0, null, 1));
                map4.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, 1));
                map4.put("name", new TableInfo.Column("name", "TEXT", false, 0, null, 1));
                map4.put("notes", new TableInfo.Column("notes", "TEXT", false, 0, null, 1));
                map4.put("dueDate", new TableInfo.Column("dueDate", "INTEGER", false, 0, null, 1));
                map4.put("done", new TableInfo.Column("done", "INTEGER", true, 0, null, 1));
                map4.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, 1));
                map4.put("updateTimestamp", new TableInfo.Column("updateTimestamp", "INTEGER", true, 0, null, 1));
                HashSet hashSet5 = new HashSet(2);
                hashSet5.add(new TableInfo.ForeignKey("Vehicle", "CASCADE", "NO ACTION", Arrays.asList("vehicleId", "userId"), Arrays.asList(VehicleService.EXTRA_VEHICLE_SERIAL, "userId")));
                hashSet5.add(new TableInfo.ForeignKey("User", "CASCADE", "NO ACTION", Arrays.asList("userId"), Arrays.asList("id")));
                HashSet hashSet6 = new HashSet(2);
                hashSet6.add(new TableInfo.Index("index_Reminder_userId", false, Arrays.asList("userId"), Arrays.asList("ASC")));
                hashSet6.add(new TableInfo.Index("index_Reminder_vehicleId_userId", false, Arrays.asList("vehicleId", "userId"), Arrays.asList("ASC", "ASC")));
                TableInfo tableInfo7 = new TableInfo("Reminder", map4, hashSet5, hashSet6);
                TableInfo tableInfo8 = TableInfo.read(connection, "Reminder");
                if (!tableInfo7.equals(tableInfo8)) {
                    return new RoomOpenDelegate.ValidationResult(false, "Reminder(com.piaggio.bike.database.entities.Reminder).\n Expected:\n" + tableInfo7 + "\n Found:\n" + tableInfo8);
                }
                HashMap map5 = new HashMap(11);
                map5.put("vehicleId", new TableInfo.Column("vehicleId", "TEXT", true, 1, null, 1));
                map5.put("planId", new TableInfo.Column("planId", "TEXT", true, 2, null, 1));
                map5.put("userId", new TableInfo.Column("userId", "TEXT", true, 3, null, 1));
                map5.put("km", new TableInfo.Column("km", "INTEGER", true, 0, null, 1));
                map5.put("date", new TableInfo.Column("date", "INTEGER", true, 0, null, 1));
                map5.put("dealerId", new TableInfo.Column("dealerId", "TEXT", false, 0, null, 1));
                map5.put("dealerName", new TableInfo.Column("dealerName", "TEXT", false, 0, null, 1));
                map5.put("operations", new TableInfo.Column("operations", "TEXT", true, 0, null, 1));
                map5.put("notes", new TableInfo.Column("notes", "TEXT", false, 0, null, 1));
                map5.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, 1));
                map5.put("updateTimestamp", new TableInfo.Column("updateTimestamp", "INTEGER", true, 0, null, 1));
                HashSet hashSet7 = new HashSet(2);
                hashSet7.add(new TableInfo.ForeignKey("Vehicle", "CASCADE", "NO ACTION", Arrays.asList("vehicleId", "userId"), Arrays.asList(VehicleService.EXTRA_VEHICLE_SERIAL, "userId")));
                hashSet7.add(new TableInfo.ForeignKey("User", "CASCADE", "NO ACTION", Arrays.asList("userId"), Arrays.asList("id")));
                HashSet hashSet8 = new HashSet(2);
                hashSet8.add(new TableInfo.Index("index_Service_userId", false, Arrays.asList("userId"), Arrays.asList("ASC")));
                hashSet8.add(new TableInfo.Index("index_Service_vehicleId_userId", false, Arrays.asList("vehicleId", "userId"), Arrays.asList("ASC", "ASC")));
                TableInfo tableInfo9 = new TableInfo("Service", map5, hashSet7, hashSet8);
                TableInfo tableInfo10 = TableInfo.read(connection, "Service");
                if (!tableInfo9.equals(tableInfo10)) {
                    return new RoomOpenDelegate.ValidationResult(false, "Service(com.piaggio.bike.database.entities.Service).\n Expected:\n" + tableInfo9 + "\n Found:\n" + tableInfo10);
                }
                HashMap map6 = new HashMap(8);
                map6.put("_id", new TableInfo.Column("_id", "TEXT", false, 0, null, 1));
                map6.put("user_id", new TableInfo.Column("user_id", "TEXT", true, 2, null, 1));
                map6.put("vid", new TableInfo.Column("vid", "TEXT", true, 1, null, 1));
                map6.put("ts", new TableInfo.Column("ts", "INTEGER", true, 0, null, 1));
                map6.put(AuthenticationTokenClaims.JSON_KEY_EXP, new TableInfo.Column(AuthenticationTokenClaims.JSON_KEY_EXP, "INTEGER", true, 0, null, 1));
                map6.put("brand", new TableInfo.Column("brand", "TEXT", true, 0, null, 1));
                map6.put(DeviceRequestsHelper.DEVICE_INFO_MODEL, new TableInfo.Column(DeviceRequestsHelper.DEVICE_INFO_MODEL, "TEXT", true, 0, null, 1));
                map6.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, 1));
                HashSet hashSet9 = new HashSet(1);
                hashSet9.add(new TableInfo.ForeignKey("User", "CASCADE", "NO ACTION", Arrays.asList("user_id"), Arrays.asList("id")));
                HashSet hashSet10 = new HashSet(1);
                hashSet10.add(new TableInfo.Index("index_tbl_navigator_license_user_id", false, Arrays.asList("user_id"), Arrays.asList("ASC")));
                TableInfo tableInfo11 = new TableInfo("tbl_navigator_license", map6, hashSet9, hashSet10);
                TableInfo tableInfo12 = TableInfo.read(connection, "tbl_navigator_license");
                if (!tableInfo11.equals(tableInfo12)) {
                    return new RoomOpenDelegate.ValidationResult(false, "tbl_navigator_license(com.piaggio.bike.database.entities.NavigatorLicenseEntity).\n Expected:\n" + tableInfo11 + "\n Found:\n" + tableInfo12);
                }
                HashMap map7 = new HashMap(12);
                map7.put("_id", new TableInfo.Column("_id", "TEXT", true, 1, null, 1));
                map7.put("user_id", new TableInfo.Column("user_id", "TEXT", true, 0, null, 1));
                map7.put("title", new TableInfo.Column("title", "TEXT", false, 0, null, 1));
                map7.put("waypointCount", new TableInfo.Column("waypointCount", "INTEGER", true, 0, null, 1));
                map7.put(TypedValues.TransitionType.S_DURATION, new TableInfo.Column(TypedValues.TransitionType.S_DURATION, "INTEGER", true, 0, null, 1));
                map7.put("distance", new TableInfo.Column("distance", "INTEGER", true, 0, null, 1));
                map7.put("thumbnailPath", new TableInfo.Column("thumbnailPath", "TEXT", false, 0, null, 1));
                map7.put("gpxPath", new TableInfo.Column("gpxPath", "TEXT", false, 0, null, 1));
                map7.put("status", new TableInfo.Column("status", "INTEGER", true, 0, null, 1));
                map7.put("remaining_points", new TableInfo.Column("remaining_points", "TEXT", false, 0, null, 1));
                map7.put("display_order_index", new TableInfo.Column("display_order_index", "INTEGER", true, 0, null, 1));
                map7.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, 1));
                HashSet hashSet11 = new HashSet(1);
                hashSet11.add(new TableInfo.ForeignKey("User", "CASCADE", "NO ACTION", Arrays.asList("user_id"), Arrays.asList("id")));
                HashSet hashSet12 = new HashSet(1);
                hashSet12.add(new TableInfo.Index("index_tbl_route_user_id", false, Arrays.asList("user_id"), Arrays.asList("ASC")));
                TableInfo tableInfo13 = new TableInfo("tbl_route", map7, hashSet11, hashSet12);
                TableInfo tableInfo14 = TableInfo.read(connection, "tbl_route");
                if (!tableInfo13.equals(tableInfo14)) {
                    return new RoomOpenDelegate.ValidationResult(false, "tbl_route(com.piaggio.bike.database.entities.RouteEntity).\n Expected:\n" + tableInfo13 + "\n Found:\n" + tableInfo14);
                }
                HashMap map8 = new HashMap(9);
                map8.put("_id", new TableInfo.Column("_id", "TEXT", true, 1, null, 1));
                map8.put("sender_name", new TableInfo.Column("sender_name", "TEXT", true, 0, null, 1));
                map8.put("sender_email", new TableInfo.Column("sender_email", "TEXT", true, 0, null, 1));
                map8.put("recipient_name", new TableInfo.Column("recipient_name", "TEXT", true, 0, null, 1));
                map8.put("recipient_email", new TableInfo.Column("recipient_email", "TEXT", true, 0, null, 1));
                map8.put("recipient_phone", new TableInfo.Column("recipient_phone", "TEXT", false, 0, null, 1));
                map8.put("recipient_relationship", new TableInfo.Column("recipient_relationship", "TEXT", false, 0, null, 1));
                map8.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, 1));
                map8.put("primaryContact", new TableInfo.Column("primaryContact", "INTEGER", false, 0, null, 1));
                TableInfo tableInfo15 = new TableInfo("tbl_sos_connection", map8, new HashSet(0), new HashSet(0));
                TableInfo tableInfo16 = TableInfo.read(connection, "tbl_sos_connection");
                if (!tableInfo15.equals(tableInfo16)) {
                    return new RoomOpenDelegate.ValidationResult(false, "tbl_sos_connection(com.piaggio.bike.database.entities.SosConnectionEntity).\n Expected:\n" + tableInfo15 + "\n Found:\n" + tableInfo16);
                }
                HashMap map9 = new HashMap(10);
                map9.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                map9.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, 1));
                map9.put("thumbnail", new TableInfo.Column("thumbnail", "TEXT", true, 0, null, 1));
                map9.put(UserDataStore.COUNTRY, new TableInfo.Column(UserDataStore.COUNTRY, "TEXT", true, 0, null, 1));
                map9.put("latitude", new TableInfo.Column("latitude", "REAL", true, 0, null, 1));
                map9.put("longitude", new TableInfo.Column("longitude", "REAL", true, 0, null, 1));
                map9.put("flag", new TableInfo.Column("flag", "TEXT", true, 0, null, 1));
                map9.put("last_updated", new TableInfo.Column("last_updated", "INTEGER", true, 0, null, 1));
                map9.put(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, new TableInfo.Column(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, "TEXT", true, 0, null, 1));
                map9.put("detail_data", new TableInfo.Column("detail_data", "TEXT", true, 0, null, 1));
                TableInfo tableInfo17 = new TableInfo("tbl_circuit", map9, new HashSet(0), new HashSet(0));
                TableInfo tableInfo18 = TableInfo.read(connection, "tbl_circuit");
                if (!tableInfo17.equals(tableInfo18)) {
                    return new RoomOpenDelegate.ValidationResult(false, "tbl_circuit(com.piaggio.bike.database.entities.CircuitEntity).\n Expected:\n" + tableInfo17 + "\n Found:\n" + tableInfo18);
                }
                HashMap map10 = new HashMap(10);
                map10.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                map10.put("circuit_id", new TableInfo.Column("circuit_id", "TEXT", true, 0, null, 1));
                map10.put("created_by", new TableInfo.Column("created_by", "TEXT", true, 0, null, 1));
                map10.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, 1));
                map10.put("vehicle_vin", new TableInfo.Column("vehicle_vin", "TEXT", true, 0, null, 1));
                map10.put("settings", new TableInfo.Column("settings", "TEXT", true, 0, null, 1));
                map10.put("vehicle_model", new TableInfo.Column("vehicle_model", "TEXT", true, 0, null, 1));
                map10.put(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, new TableInfo.Column(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, "TEXT", true, 0, null, 1));
                map10.put("created_at", new TableInfo.Column("created_at", "INTEGER", true, 0, null, 1));
                map10.put("modified_at", new TableInfo.Column("modified_at", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo19 = new TableInfo("tbl_corner_by_corner_setting", map10, new HashSet(0), new HashSet(0));
                TableInfo tableInfo20 = TableInfo.read(connection, "tbl_corner_by_corner_setting");
                if (!tableInfo19.equals(tableInfo20)) {
                    return new RoomOpenDelegate.ValidationResult(false, "tbl_corner_by_corner_setting(com.piaggio.bike.database.entities.CornerByCornerSettingEntity).\n Expected:\n" + tableInfo19 + "\n Found:\n" + tableInfo20);
                }
                HashMap map11 = new HashMap(8);
                map11.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                map11.put("circuit_name", new TableInfo.Column("circuit_name", "TEXT", true, 0, null, 1));
                map11.put("setting_id", new TableInfo.Column("setting_id", "TEXT", true, 0, null, 1));
                map11.put("setting_name", new TableInfo.Column("setting_name", "TEXT", true, 0, null, 1));
                map11.put("vin", new TableInfo.Column("vin", "TEXT", true, 0, null, 1));
                map11.put("lap_time", new TableInfo.Column("lap_time", "INTEGER", true, 0, null, 1));
                map11.put("date", new TableInfo.Column("date", "INTEGER", true, 0, null, 1));
                map11.put("is_hidden", new TableInfo.Column("is_hidden", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo21 = new TableInfo("tbl_vehicle_lap_time", map11, new HashSet(0), new HashSet(0));
                TableInfo tableInfo22 = TableInfo.read(connection, "tbl_vehicle_lap_time");
                if (!tableInfo21.equals(tableInfo22)) {
                    return new RoomOpenDelegate.ValidationResult(false, "tbl_vehicle_lap_time(com.piaggio.bike.database.entities.VehicleLapTimeEntity).\n Expected:\n" + tableInfo21 + "\n Found:\n" + tableInfo22);
                }
                return new RoomOpenDelegate.ValidationResult(true, null);
            }
        };
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "Vehicle", "Activity", "User", "Reminder", "Service", "tbl_navigator_license", "tbl_route", "tbl_sos_connection", "tbl_circuit", "tbl_corner_by_corner_setting", "tbl_vehicle_lap_time");
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.performClear(true, "Vehicle", "Activity", "User", "Reminder", "Service", "tbl_navigator_license", "tbl_route", "tbl_sos_connection", "tbl_circuit", "tbl_corner_by_corner_setting", "tbl_vehicle_lap_time");
    }

    @Override // androidx.room.RoomDatabase
    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(VehicleDao.class, VehicleDao_Impl.getRequiredConverters());
        map.put(ActivityDao.class, ActivityDao_Impl.getRequiredConverters());
        map.put(UserDao.class, UserDao_Impl.getRequiredConverters());
        map.put(ReminderDao.class, ReminderDao_Impl.getRequiredConverters());
        map.put(ReminderWithVehicleDao.class, ReminderWithVehicleDao_Impl.getRequiredConverters());
        map.put(ServiceDao.class, ServiceDao_Impl.getRequiredConverters());
        map.put(NavigatorLicenseDao.class, NavigatorLicenseDao_Impl.getRequiredConverters());
        map.put(RouteDao.class, RouteDao_Impl.getRequiredConverters());
        map.put(SosConnectionDao.class, SosConnectionDao_Impl.getRequiredConverters());
        map.put(CircuitDao.class, CircuitDao_Impl.getRequiredConverters());
        map.put(CornerByCornerSettingDao.class, CornerByCornerSettingDao_Impl.getRequiredConverters());
        map.put(VehicleLapTimesDao.class, VehicleLapTimesDao_Impl.getRequiredConverters());
        return map;
    }

    @Override // androidx.room.RoomDatabase
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public List<Migration> getAutoMigrations(final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
        return new ArrayList();
    }

    @Override // com.piaggio.bike.database.AppDatabase
    public VehicleDao vehicle() {
        VehicleDao vehicleDao;
        if (this._vehicleDao != null) {
            return this._vehicleDao;
        }
        synchronized (this) {
            if (this._vehicleDao == null) {
                this._vehicleDao = new VehicleDao_Impl(this);
            }
            vehicleDao = this._vehicleDao;
        }
        return vehicleDao;
    }

    @Override // com.piaggio.bike.database.AppDatabase
    public ActivityDao activity() {
        ActivityDao activityDao;
        if (this._activityDao != null) {
            return this._activityDao;
        }
        synchronized (this) {
            if (this._activityDao == null) {
                this._activityDao = new ActivityDao_Impl(this);
            }
            activityDao = this._activityDao;
        }
        return activityDao;
    }

    @Override // com.piaggio.bike.database.AppDatabase
    public UserDao users() {
        UserDao userDao;
        if (this._userDao != null) {
            return this._userDao;
        }
        synchronized (this) {
            if (this._userDao == null) {
                this._userDao = new UserDao_Impl(this);
            }
            userDao = this._userDao;
        }
        return userDao;
    }

    @Override // com.piaggio.bike.database.AppDatabase
    public ReminderDao reminder() {
        ReminderDao reminderDao;
        if (this._reminderDao != null) {
            return this._reminderDao;
        }
        synchronized (this) {
            if (this._reminderDao == null) {
                this._reminderDao = new ReminderDao_Impl(this);
            }
            reminderDao = this._reminderDao;
        }
        return reminderDao;
    }

    @Override // com.piaggio.bike.database.AppDatabase
    public ReminderWithVehicleDao reminderWithVehicle() {
        ReminderWithVehicleDao reminderWithVehicleDao;
        if (this._reminderWithVehicleDao != null) {
            return this._reminderWithVehicleDao;
        }
        synchronized (this) {
            if (this._reminderWithVehicleDao == null) {
                this._reminderWithVehicleDao = new ReminderWithVehicleDao_Impl(this);
            }
            reminderWithVehicleDao = this._reminderWithVehicleDao;
        }
        return reminderWithVehicleDao;
    }

    @Override // com.piaggio.bike.database.AppDatabase
    public ServiceDao service() {
        ServiceDao serviceDao;
        if (this._serviceDao != null) {
            return this._serviceDao;
        }
        synchronized (this) {
            if (this._serviceDao == null) {
                this._serviceDao = new ServiceDao_Impl(this);
            }
            serviceDao = this._serviceDao;
        }
        return serviceDao;
    }

    @Override // com.piaggio.bike.database.AppDatabase
    public NavigatorLicenseDao navigatorLicense() {
        NavigatorLicenseDao navigatorLicenseDao;
        if (this._navigatorLicenseDao != null) {
            return this._navigatorLicenseDao;
        }
        synchronized (this) {
            if (this._navigatorLicenseDao == null) {
                this._navigatorLicenseDao = new NavigatorLicenseDao_Impl(this);
            }
            navigatorLicenseDao = this._navigatorLicenseDao;
        }
        return navigatorLicenseDao;
    }

    @Override // com.piaggio.bike.database.AppDatabase
    public RouteDao route() {
        RouteDao routeDao;
        if (this._routeDao != null) {
            return this._routeDao;
        }
        synchronized (this) {
            if (this._routeDao == null) {
                this._routeDao = new RouteDao_Impl(this);
            }
            routeDao = this._routeDao;
        }
        return routeDao;
    }

    @Override // com.piaggio.bike.database.AppDatabase
    public SosConnectionDao sosConnection() {
        SosConnectionDao sosConnectionDao;
        if (this._sosConnectionDao != null) {
            return this._sosConnectionDao;
        }
        synchronized (this) {
            if (this._sosConnectionDao == null) {
                this._sosConnectionDao = new SosConnectionDao_Impl(this);
            }
            sosConnectionDao = this._sosConnectionDao;
        }
        return sosConnectionDao;
    }

    @Override // com.piaggio.bike.database.AppDatabase
    public CircuitDao circuit() {
        CircuitDao circuitDao;
        if (this._circuitDao != null) {
            return this._circuitDao;
        }
        synchronized (this) {
            if (this._circuitDao == null) {
                this._circuitDao = new CircuitDao_Impl(this);
            }
            circuitDao = this._circuitDao;
        }
        return circuitDao;
    }

    @Override // com.piaggio.bike.database.AppDatabase
    public CornerByCornerSettingDao cornerByCornerSetting() {
        CornerByCornerSettingDao cornerByCornerSettingDao;
        if (this._cornerByCornerSettingDao != null) {
            return this._cornerByCornerSettingDao;
        }
        synchronized (this) {
            if (this._cornerByCornerSettingDao == null) {
                this._cornerByCornerSettingDao = new CornerByCornerSettingDao_Impl(this);
            }
            cornerByCornerSettingDao = this._cornerByCornerSettingDao;
        }
        return cornerByCornerSettingDao;
    }

    @Override // com.piaggio.bike.database.AppDatabase
    public VehicleLapTimesDao vehicleLapTimes() {
        VehicleLapTimesDao vehicleLapTimesDao;
        if (this._vehicleLapTimesDao != null) {
            return this._vehicleLapTimesDao;
        }
        synchronized (this) {
            if (this._vehicleLapTimesDao == null) {
                this._vehicleLapTimesDao = new VehicleLapTimesDao_Impl(this);
            }
            vehicleLapTimesDao = this._vehicleLapTimesDao;
        }
        return vehicleLapTimesDao;
    }
}

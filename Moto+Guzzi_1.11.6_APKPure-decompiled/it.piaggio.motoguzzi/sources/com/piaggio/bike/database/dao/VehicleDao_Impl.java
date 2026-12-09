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
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.piaggio.bike.data.service.VehicleService;
import com.piaggio.bike.database.entities.Vehicle;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class VehicleDao_Impl extends VehicleDao {
    private final RoomDatabase __db;
    private final EntityInsertAdapter<Vehicle> __insertAdapterOfVehicle = new EntityInsertAdapter<Vehicle>() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl.1
        @Override // androidx.room.EntityInsertAdapter
        protected String createQuery() {
            return "INSERT OR ABORT INTO `Vehicle` (`serial`,`userId`,`isBTPaired`,`name`,`vin`,`realVin`,`dbs`,`modelYear`,`lastServiceDate`,`lastServiceKm`,`engine`,`imageFileName`,`registrationImageFileName`,`model`,`modelId`,`hasNavigator`,`idModelV`,`veicfg2`,`gpsPresent`,`cbcFlag`,`totalMileage`,`isImperialDistance`,`isImperialTemperature`,`fuelLevel`,`batteryLevel`,`totalEvaluation`,`soc`,`engineAlarm`,`chargesNumber`,`lastDateForCharge`,`batteryCapacity`,`updateTimestamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityInsertAdapter
        public void bind(SQLiteStatement sQLiteStatement, Vehicle vehicle) {
            if (vehicle.getSerial() == null) {
                sQLiteStatement.mo212bindNull(1);
            } else {
                sQLiteStatement.mo213bindText(1, vehicle.getSerial());
            }
            if (vehicle.getUserId() == null) {
                sQLiteStatement.mo212bindNull(2);
            } else {
                sQLiteStatement.mo213bindText(2, vehicle.getUserId());
            }
            sQLiteStatement.mo211bindLong(3, vehicle.getIsBTPaired() ? 1L : 0L);
            if (vehicle.getName() == null) {
                sQLiteStatement.mo212bindNull(4);
            } else {
                sQLiteStatement.mo213bindText(4, vehicle.getName());
            }
            if (vehicle.getVin() == null) {
                sQLiteStatement.mo212bindNull(5);
            } else {
                sQLiteStatement.mo213bindText(5, vehicle.getVin());
            }
            if (vehicle.getRealVin() == null) {
                sQLiteStatement.mo212bindNull(6);
            } else {
                sQLiteStatement.mo213bindText(6, vehicle.getRealVin());
            }
            if (vehicle.getDbs() == null) {
                sQLiteStatement.mo212bindNull(7);
            } else {
                sQLiteStatement.mo211bindLong(7, vehicle.getDbs().intValue());
            }
            if (vehicle.getModelYear() == null) {
                sQLiteStatement.mo212bindNull(8);
            } else {
                sQLiteStatement.mo213bindText(8, vehicle.getModelYear());
            }
            if (vehicle.getLastServiceDate() == null) {
                sQLiteStatement.mo212bindNull(9);
            } else {
                sQLiteStatement.mo211bindLong(9, vehicle.getLastServiceDate().longValue());
            }
            if (vehicle.getLastServiceKm() == null) {
                sQLiteStatement.mo212bindNull(10);
            } else {
                sQLiteStatement.mo210bindDouble(10, vehicle.getLastServiceKm().doubleValue());
            }
            if (vehicle.getEngine() == null) {
                sQLiteStatement.mo212bindNull(11);
            } else {
                sQLiteStatement.mo213bindText(11, vehicle.getEngine());
            }
            if (vehicle.getImageFileName() == null) {
                sQLiteStatement.mo212bindNull(12);
            } else {
                sQLiteStatement.mo213bindText(12, vehicle.getImageFileName());
            }
            if (vehicle.getRegistrationImageFileName() == null) {
                sQLiteStatement.mo212bindNull(13);
            } else {
                sQLiteStatement.mo213bindText(13, vehicle.getRegistrationImageFileName());
            }
            if (vehicle.getModel() == null) {
                sQLiteStatement.mo212bindNull(14);
            } else {
                sQLiteStatement.mo213bindText(14, vehicle.getModel());
            }
            if (vehicle.getModelId() == null) {
                sQLiteStatement.mo212bindNull(15);
            } else {
                sQLiteStatement.mo213bindText(15, vehicle.getModelId());
            }
            Integer numValueOf = vehicle.getHasNavigator() == null ? null : Integer.valueOf(vehicle.getHasNavigator().booleanValue() ? 1 : 0);
            if (numValueOf == null) {
                sQLiteStatement.mo212bindNull(16);
            } else {
                sQLiteStatement.mo211bindLong(16, numValueOf.intValue());
            }
            if (vehicle.getIdModelV() == null) {
                sQLiteStatement.mo212bindNull(17);
            } else {
                sQLiteStatement.mo211bindLong(17, vehicle.getIdModelV().intValue());
            }
            if (vehicle.getVeicfg2() == null) {
                sQLiteStatement.mo212bindNull(18);
            } else {
                sQLiteStatement.mo211bindLong(18, vehicle.getVeicfg2().intValue());
            }
            if (vehicle.getGpsPresent() == null) {
                sQLiteStatement.mo212bindNull(19);
            } else {
                sQLiteStatement.mo211bindLong(19, vehicle.getGpsPresent().intValue());
            }
            Integer numValueOf2 = vehicle.getCbcFlag() != null ? Integer.valueOf(vehicle.getCbcFlag().booleanValue() ? 1 : 0) : null;
            if (numValueOf2 == null) {
                sQLiteStatement.mo212bindNull(20);
            } else {
                sQLiteStatement.mo211bindLong(20, numValueOf2.intValue());
            }
            if (vehicle.getTotalMileage() == null) {
                sQLiteStatement.mo212bindNull(21);
            } else {
                sQLiteStatement.mo210bindDouble(21, vehicle.getTotalMileage().doubleValue());
            }
            sQLiteStatement.mo211bindLong(22, vehicle.getIsImperialDistance() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(23, vehicle.getIsImperialTemperature() ? 1L : 0L);
            if (vehicle.getFuelLevel() == null) {
                sQLiteStatement.mo212bindNull(24);
            } else {
                sQLiteStatement.mo211bindLong(24, vehicle.getFuelLevel().intValue());
            }
            if (vehicle.getBatteryLevel() == null) {
                sQLiteStatement.mo212bindNull(25);
            } else {
                sQLiteStatement.mo210bindDouble(25, vehicle.getBatteryLevel().doubleValue());
            }
            if (vehicle.getTotalEvaluation() == null) {
                sQLiteStatement.mo212bindNull(26);
            } else {
                sQLiteStatement.mo210bindDouble(26, vehicle.getTotalEvaluation().doubleValue());
            }
            if (vehicle.getSoc() == null) {
                sQLiteStatement.mo212bindNull(27);
            } else {
                sQLiteStatement.mo210bindDouble(27, vehicle.getSoc().doubleValue());
            }
            if (vehicle.getEngineAlarm() == null) {
                sQLiteStatement.mo212bindNull(28);
            } else {
                sQLiteStatement.mo211bindLong(28, vehicle.getEngineAlarm().intValue());
            }
            if (vehicle.getChargesNumber() == null) {
                sQLiteStatement.mo212bindNull(29);
            } else {
                sQLiteStatement.mo211bindLong(29, vehicle.getChargesNumber().intValue());
            }
            if (vehicle.getLastDateForCharge() == null) {
                sQLiteStatement.mo212bindNull(30);
            } else {
                sQLiteStatement.mo210bindDouble(30, vehicle.getLastDateForCharge().doubleValue());
            }
            if (vehicle.getBatteryCapacity() == null) {
                sQLiteStatement.mo212bindNull(31);
            } else {
                sQLiteStatement.mo210bindDouble(31, vehicle.getBatteryCapacity().doubleValue());
            }
            sQLiteStatement.mo211bindLong(32, vehicle.getUpdateTimestamp());
        }
    };
    private final EntityInsertAdapter<Vehicle> __insertAdapterOfVehicle_1 = new EntityInsertAdapter<Vehicle>() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl.2
        @Override // androidx.room.EntityInsertAdapter
        protected String createQuery() {
            return "INSERT OR IGNORE INTO `Vehicle` (`serial`,`userId`,`isBTPaired`,`name`,`vin`,`realVin`,`dbs`,`modelYear`,`lastServiceDate`,`lastServiceKm`,`engine`,`imageFileName`,`registrationImageFileName`,`model`,`modelId`,`hasNavigator`,`idModelV`,`veicfg2`,`gpsPresent`,`cbcFlag`,`totalMileage`,`isImperialDistance`,`isImperialTemperature`,`fuelLevel`,`batteryLevel`,`totalEvaluation`,`soc`,`engineAlarm`,`chargesNumber`,`lastDateForCharge`,`batteryCapacity`,`updateTimestamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityInsertAdapter
        public void bind(SQLiteStatement sQLiteStatement, Vehicle vehicle) {
            if (vehicle.getSerial() == null) {
                sQLiteStatement.mo212bindNull(1);
            } else {
                sQLiteStatement.mo213bindText(1, vehicle.getSerial());
            }
            if (vehicle.getUserId() == null) {
                sQLiteStatement.mo212bindNull(2);
            } else {
                sQLiteStatement.mo213bindText(2, vehicle.getUserId());
            }
            sQLiteStatement.mo211bindLong(3, vehicle.getIsBTPaired() ? 1L : 0L);
            if (vehicle.getName() == null) {
                sQLiteStatement.mo212bindNull(4);
            } else {
                sQLiteStatement.mo213bindText(4, vehicle.getName());
            }
            if (vehicle.getVin() == null) {
                sQLiteStatement.mo212bindNull(5);
            } else {
                sQLiteStatement.mo213bindText(5, vehicle.getVin());
            }
            if (vehicle.getRealVin() == null) {
                sQLiteStatement.mo212bindNull(6);
            } else {
                sQLiteStatement.mo213bindText(6, vehicle.getRealVin());
            }
            if (vehicle.getDbs() == null) {
                sQLiteStatement.mo212bindNull(7);
            } else {
                sQLiteStatement.mo211bindLong(7, vehicle.getDbs().intValue());
            }
            if (vehicle.getModelYear() == null) {
                sQLiteStatement.mo212bindNull(8);
            } else {
                sQLiteStatement.mo213bindText(8, vehicle.getModelYear());
            }
            if (vehicle.getLastServiceDate() == null) {
                sQLiteStatement.mo212bindNull(9);
            } else {
                sQLiteStatement.mo211bindLong(9, vehicle.getLastServiceDate().longValue());
            }
            if (vehicle.getLastServiceKm() == null) {
                sQLiteStatement.mo212bindNull(10);
            } else {
                sQLiteStatement.mo210bindDouble(10, vehicle.getLastServiceKm().doubleValue());
            }
            if (vehicle.getEngine() == null) {
                sQLiteStatement.mo212bindNull(11);
            } else {
                sQLiteStatement.mo213bindText(11, vehicle.getEngine());
            }
            if (vehicle.getImageFileName() == null) {
                sQLiteStatement.mo212bindNull(12);
            } else {
                sQLiteStatement.mo213bindText(12, vehicle.getImageFileName());
            }
            if (vehicle.getRegistrationImageFileName() == null) {
                sQLiteStatement.mo212bindNull(13);
            } else {
                sQLiteStatement.mo213bindText(13, vehicle.getRegistrationImageFileName());
            }
            if (vehicle.getModel() == null) {
                sQLiteStatement.mo212bindNull(14);
            } else {
                sQLiteStatement.mo213bindText(14, vehicle.getModel());
            }
            if (vehicle.getModelId() == null) {
                sQLiteStatement.mo212bindNull(15);
            } else {
                sQLiteStatement.mo213bindText(15, vehicle.getModelId());
            }
            Integer numValueOf = vehicle.getHasNavigator() == null ? null : Integer.valueOf(vehicle.getHasNavigator().booleanValue() ? 1 : 0);
            if (numValueOf == null) {
                sQLiteStatement.mo212bindNull(16);
            } else {
                sQLiteStatement.mo211bindLong(16, numValueOf.intValue());
            }
            if (vehicle.getIdModelV() == null) {
                sQLiteStatement.mo212bindNull(17);
            } else {
                sQLiteStatement.mo211bindLong(17, vehicle.getIdModelV().intValue());
            }
            if (vehicle.getVeicfg2() == null) {
                sQLiteStatement.mo212bindNull(18);
            } else {
                sQLiteStatement.mo211bindLong(18, vehicle.getVeicfg2().intValue());
            }
            if (vehicle.getGpsPresent() == null) {
                sQLiteStatement.mo212bindNull(19);
            } else {
                sQLiteStatement.mo211bindLong(19, vehicle.getGpsPresent().intValue());
            }
            Integer numValueOf2 = vehicle.getCbcFlag() != null ? Integer.valueOf(vehicle.getCbcFlag().booleanValue() ? 1 : 0) : null;
            if (numValueOf2 == null) {
                sQLiteStatement.mo212bindNull(20);
            } else {
                sQLiteStatement.mo211bindLong(20, numValueOf2.intValue());
            }
            if (vehicle.getTotalMileage() == null) {
                sQLiteStatement.mo212bindNull(21);
            } else {
                sQLiteStatement.mo210bindDouble(21, vehicle.getTotalMileage().doubleValue());
            }
            sQLiteStatement.mo211bindLong(22, vehicle.getIsImperialDistance() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(23, vehicle.getIsImperialTemperature() ? 1L : 0L);
            if (vehicle.getFuelLevel() == null) {
                sQLiteStatement.mo212bindNull(24);
            } else {
                sQLiteStatement.mo211bindLong(24, vehicle.getFuelLevel().intValue());
            }
            if (vehicle.getBatteryLevel() == null) {
                sQLiteStatement.mo212bindNull(25);
            } else {
                sQLiteStatement.mo210bindDouble(25, vehicle.getBatteryLevel().doubleValue());
            }
            if (vehicle.getTotalEvaluation() == null) {
                sQLiteStatement.mo212bindNull(26);
            } else {
                sQLiteStatement.mo210bindDouble(26, vehicle.getTotalEvaluation().doubleValue());
            }
            if (vehicle.getSoc() == null) {
                sQLiteStatement.mo212bindNull(27);
            } else {
                sQLiteStatement.mo210bindDouble(27, vehicle.getSoc().doubleValue());
            }
            if (vehicle.getEngineAlarm() == null) {
                sQLiteStatement.mo212bindNull(28);
            } else {
                sQLiteStatement.mo211bindLong(28, vehicle.getEngineAlarm().intValue());
            }
            if (vehicle.getChargesNumber() == null) {
                sQLiteStatement.mo212bindNull(29);
            } else {
                sQLiteStatement.mo211bindLong(29, vehicle.getChargesNumber().intValue());
            }
            if (vehicle.getLastDateForCharge() == null) {
                sQLiteStatement.mo212bindNull(30);
            } else {
                sQLiteStatement.mo210bindDouble(30, vehicle.getLastDateForCharge().doubleValue());
            }
            if (vehicle.getBatteryCapacity() == null) {
                sQLiteStatement.mo212bindNull(31);
            } else {
                sQLiteStatement.mo210bindDouble(31, vehicle.getBatteryCapacity().doubleValue());
            }
            sQLiteStatement.mo211bindLong(32, vehicle.getUpdateTimestamp());
        }
    };
    private final EntityDeleteOrUpdateAdapter<Vehicle> __deleteAdapterOfVehicle = new EntityDeleteOrUpdateAdapter<Vehicle>() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl.3
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        protected String createQuery() {
            return "DELETE FROM `Vehicle` WHERE `serial` = ? AND `userId` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public void bind(final SQLiteStatement statement, final Vehicle entity) {
            if (entity.getSerial() == null) {
                statement.mo212bindNull(1);
            } else {
                statement.mo213bindText(1, entity.getSerial());
            }
            if (entity.getUserId() == null) {
                statement.mo212bindNull(2);
            } else {
                statement.mo213bindText(2, entity.getUserId());
            }
        }
    };
    private final EntityDeleteOrUpdateAdapter<Vehicle> __updateAdapterOfVehicle = new EntityDeleteOrUpdateAdapter<Vehicle>() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl.4
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        protected String createQuery() {
            return "UPDATE OR ABORT `Vehicle` SET `serial` = ?,`userId` = ?,`isBTPaired` = ?,`name` = ?,`vin` = ?,`realVin` = ?,`dbs` = ?,`modelYear` = ?,`lastServiceDate` = ?,`lastServiceKm` = ?,`engine` = ?,`imageFileName` = ?,`registrationImageFileName` = ?,`model` = ?,`modelId` = ?,`hasNavigator` = ?,`idModelV` = ?,`veicfg2` = ?,`gpsPresent` = ?,`cbcFlag` = ?,`totalMileage` = ?,`isImperialDistance` = ?,`isImperialTemperature` = ?,`fuelLevel` = ?,`batteryLevel` = ?,`totalEvaluation` = ?,`soc` = ?,`engineAlarm` = ?,`chargesNumber` = ?,`lastDateForCharge` = ?,`batteryCapacity` = ?,`updateTimestamp` = ? WHERE `serial` = ? AND `userId` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public void bind(SQLiteStatement sQLiteStatement, Vehicle vehicle) {
            if (vehicle.getSerial() == null) {
                sQLiteStatement.mo212bindNull(1);
            } else {
                sQLiteStatement.mo213bindText(1, vehicle.getSerial());
            }
            if (vehicle.getUserId() == null) {
                sQLiteStatement.mo212bindNull(2);
            } else {
                sQLiteStatement.mo213bindText(2, vehicle.getUserId());
            }
            sQLiteStatement.mo211bindLong(3, vehicle.getIsBTPaired() ? 1L : 0L);
            if (vehicle.getName() == null) {
                sQLiteStatement.mo212bindNull(4);
            } else {
                sQLiteStatement.mo213bindText(4, vehicle.getName());
            }
            if (vehicle.getVin() == null) {
                sQLiteStatement.mo212bindNull(5);
            } else {
                sQLiteStatement.mo213bindText(5, vehicle.getVin());
            }
            if (vehicle.getRealVin() == null) {
                sQLiteStatement.mo212bindNull(6);
            } else {
                sQLiteStatement.mo213bindText(6, vehicle.getRealVin());
            }
            if (vehicle.getDbs() == null) {
                sQLiteStatement.mo212bindNull(7);
            } else {
                sQLiteStatement.mo211bindLong(7, vehicle.getDbs().intValue());
            }
            if (vehicle.getModelYear() == null) {
                sQLiteStatement.mo212bindNull(8);
            } else {
                sQLiteStatement.mo213bindText(8, vehicle.getModelYear());
            }
            if (vehicle.getLastServiceDate() == null) {
                sQLiteStatement.mo212bindNull(9);
            } else {
                sQLiteStatement.mo211bindLong(9, vehicle.getLastServiceDate().longValue());
            }
            if (vehicle.getLastServiceKm() == null) {
                sQLiteStatement.mo212bindNull(10);
            } else {
                sQLiteStatement.mo210bindDouble(10, vehicle.getLastServiceKm().doubleValue());
            }
            if (vehicle.getEngine() == null) {
                sQLiteStatement.mo212bindNull(11);
            } else {
                sQLiteStatement.mo213bindText(11, vehicle.getEngine());
            }
            if (vehicle.getImageFileName() == null) {
                sQLiteStatement.mo212bindNull(12);
            } else {
                sQLiteStatement.mo213bindText(12, vehicle.getImageFileName());
            }
            if (vehicle.getRegistrationImageFileName() == null) {
                sQLiteStatement.mo212bindNull(13);
            } else {
                sQLiteStatement.mo213bindText(13, vehicle.getRegistrationImageFileName());
            }
            if (vehicle.getModel() == null) {
                sQLiteStatement.mo212bindNull(14);
            } else {
                sQLiteStatement.mo213bindText(14, vehicle.getModel());
            }
            if (vehicle.getModelId() == null) {
                sQLiteStatement.mo212bindNull(15);
            } else {
                sQLiteStatement.mo213bindText(15, vehicle.getModelId());
            }
            Integer numValueOf = vehicle.getHasNavigator() == null ? null : Integer.valueOf(vehicle.getHasNavigator().booleanValue() ? 1 : 0);
            if (numValueOf == null) {
                sQLiteStatement.mo212bindNull(16);
            } else {
                sQLiteStatement.mo211bindLong(16, numValueOf.intValue());
            }
            if (vehicle.getIdModelV() == null) {
                sQLiteStatement.mo212bindNull(17);
            } else {
                sQLiteStatement.mo211bindLong(17, vehicle.getIdModelV().intValue());
            }
            if (vehicle.getVeicfg2() == null) {
                sQLiteStatement.mo212bindNull(18);
            } else {
                sQLiteStatement.mo211bindLong(18, vehicle.getVeicfg2().intValue());
            }
            if (vehicle.getGpsPresent() == null) {
                sQLiteStatement.mo212bindNull(19);
            } else {
                sQLiteStatement.mo211bindLong(19, vehicle.getGpsPresent().intValue());
            }
            Integer numValueOf2 = vehicle.getCbcFlag() != null ? Integer.valueOf(vehicle.getCbcFlag().booleanValue() ? 1 : 0) : null;
            if (numValueOf2 == null) {
                sQLiteStatement.mo212bindNull(20);
            } else {
                sQLiteStatement.mo211bindLong(20, numValueOf2.intValue());
            }
            if (vehicle.getTotalMileage() == null) {
                sQLiteStatement.mo212bindNull(21);
            } else {
                sQLiteStatement.mo210bindDouble(21, vehicle.getTotalMileage().doubleValue());
            }
            sQLiteStatement.mo211bindLong(22, vehicle.getIsImperialDistance() ? 1L : 0L);
            sQLiteStatement.mo211bindLong(23, vehicle.getIsImperialTemperature() ? 1L : 0L);
            if (vehicle.getFuelLevel() == null) {
                sQLiteStatement.mo212bindNull(24);
            } else {
                sQLiteStatement.mo211bindLong(24, vehicle.getFuelLevel().intValue());
            }
            if (vehicle.getBatteryLevel() == null) {
                sQLiteStatement.mo212bindNull(25);
            } else {
                sQLiteStatement.mo210bindDouble(25, vehicle.getBatteryLevel().doubleValue());
            }
            if (vehicle.getTotalEvaluation() == null) {
                sQLiteStatement.mo212bindNull(26);
            } else {
                sQLiteStatement.mo210bindDouble(26, vehicle.getTotalEvaluation().doubleValue());
            }
            if (vehicle.getSoc() == null) {
                sQLiteStatement.mo212bindNull(27);
            } else {
                sQLiteStatement.mo210bindDouble(27, vehicle.getSoc().doubleValue());
            }
            if (vehicle.getEngineAlarm() == null) {
                sQLiteStatement.mo212bindNull(28);
            } else {
                sQLiteStatement.mo211bindLong(28, vehicle.getEngineAlarm().intValue());
            }
            if (vehicle.getChargesNumber() == null) {
                sQLiteStatement.mo212bindNull(29);
            } else {
                sQLiteStatement.mo211bindLong(29, vehicle.getChargesNumber().intValue());
            }
            if (vehicle.getLastDateForCharge() == null) {
                sQLiteStatement.mo212bindNull(30);
            } else {
                sQLiteStatement.mo210bindDouble(30, vehicle.getLastDateForCharge().doubleValue());
            }
            if (vehicle.getBatteryCapacity() == null) {
                sQLiteStatement.mo212bindNull(31);
            } else {
                sQLiteStatement.mo210bindDouble(31, vehicle.getBatteryCapacity().doubleValue());
            }
            sQLiteStatement.mo211bindLong(32, vehicle.getUpdateTimestamp());
            if (vehicle.getSerial() == null) {
                sQLiteStatement.mo212bindNull(33);
            } else {
                sQLiteStatement.mo213bindText(33, vehicle.getSerial());
            }
            if (vehicle.getUserId() == null) {
                sQLiteStatement.mo212bindNull(34);
            } else {
                sQLiteStatement.mo213bindText(34, vehicle.getUserId());
            }
        }
    };

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrIgnoreAsync(final Vehicle obj, final Continuation $completion) {
        return insertOrIgnoreAsync2(obj, (Continuation<? super Long>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrIgnoreAsync(final Vehicle[] obj, final Continuation $completion) {
        return insertOrIgnoreAsync2(obj, (Continuation<? super List<Long>>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object insertOrUpdateAsync(final Vehicle[] obj, final Continuation $completion) {
        return insertOrUpdateAsync2(obj, (Continuation<? super Unit>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object updateAsync(final Vehicle obj, final Continuation $completion) {
        return updateAsync2(obj, (Continuation<? super Integer>) $completion);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public /* bridge */ /* synthetic */ Object updateAsync(final Vehicle[] obj, final Continuation $completion) {
        return updateAsync2(obj, (Continuation<? super Integer>) $completion);
    }

    public VehicleDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public long insert(final Vehicle obj) {
        obj.getClass();
        return ((Long) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insert$0(obj, (SQLiteConnection) obj2);
            }
        })).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insert$0(Vehicle vehicle, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfVehicle.insertAndReturnId(sQLiteConnection, vehicle));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public List<Long> insert(final Vehicle... obj) {
        obj.getClass();
        return (List) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insert$1(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insert$1(Vehicle[] vehicleArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfVehicle.insertAndReturnIdsList(sQLiteConnection, vehicleArr);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public long insertOrIgnore(final Vehicle obj) {
        obj.getClass();
        return ((Long) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnore$2(obj, (SQLiteConnection) obj2);
            }
        })).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insertOrIgnore$2(Vehicle vehicle, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfVehicle_1.insertAndReturnId(sQLiteConnection, vehicle));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public List<Long> insertOrIgnore(final Vehicle... obj) {
        obj.getClass();
        return (List) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl$$ExternalSyntheticLambda24
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnore$3(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertOrIgnore$3(Vehicle[] vehicleArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfVehicle_1.insertAndReturnIdsList(sQLiteConnection, vehicleArr);
    }

    /* JADX INFO: renamed from: insertOrIgnoreAsync, reason: avoid collision after fix types in other method */
    public Object insertOrIgnoreAsync2(final Vehicle obj, final Continuation<? super Long> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnoreAsync$4(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insertOrIgnoreAsync$4(Vehicle vehicle, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfVehicle_1.insertAndReturnId(sQLiteConnection, vehicle));
    }

    /* JADX INFO: renamed from: insertOrIgnoreAsync, reason: avoid collision after fix types in other method */
    public Object insertOrIgnoreAsync2(final Vehicle[] obj, final Continuation<? super List<Long>> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrIgnoreAsync$5(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertOrIgnoreAsync$5(Vehicle[] vehicleArr, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfVehicle_1.insertAndReturnIdsList(sQLiteConnection, vehicleArr);
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int delete(final Vehicle obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$delete$6(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$delete$6(Vehicle vehicle, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__deleteAdapterOfVehicle.handle(sQLiteConnection, vehicle));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int delete(final Vehicle... obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$delete$7(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$delete$7(Vehicle[] vehicleArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__deleteAdapterOfVehicle.handleMultiple(sQLiteConnection, vehicleArr));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int update(final Vehicle obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$update$8(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$update$8(Vehicle vehicle, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfVehicle.handle(sQLiteConnection, vehicle));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public int update(final Vehicle... obj) {
        obj.getClass();
        return ((Integer) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$update$9(obj, (SQLiteConnection) obj2);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$update$9(Vehicle[] vehicleArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfVehicle.handleMultiple(sQLiteConnection, vehicleArr));
    }

    /* JADX INFO: renamed from: updateAsync, reason: avoid collision after fix types in other method */
    public Object updateAsync2(final Vehicle obj, final Continuation<? super Integer> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$updateAsync$10(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateAsync$10(Vehicle vehicle, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfVehicle.handle(sQLiteConnection, vehicle));
    }

    /* JADX INFO: renamed from: updateAsync, reason: avoid collision after fix types in other method */
    public Object updateAsync2(final Vehicle[] obj, final Continuation<? super Integer> $completion) {
        obj.getClass();
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$updateAsync$11(obj, (SQLiteConnection) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateAsync$11(Vehicle[] vehicleArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfVehicle.handleMultiple(sQLiteConnection, vehicleArr));
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public void insertOrUpdate(final Vehicle obj) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdate$12(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$insertOrUpdate$12(Vehicle vehicle, SQLiteConnection sQLiteConnection) {
        super.insertOrUpdate(vehicle);
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.database.dao.BaseDao
    public void insertOrUpdate(final Vehicle... obj) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdate$13(obj, (SQLiteConnection) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$insertOrUpdate$13(Vehicle[] vehicleArr, SQLiteConnection sQLiteConnection) {
        super.insertOrUpdate((Object[]) vehicleArr);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: insertOrUpdateAsync, reason: avoid collision after fix types in other method */
    public Object insertOrUpdateAsync2(final Vehicle[] obj, final Continuation<? super Unit> $completion) {
        return DBUtil.performInTransactionSuspending(this.__db, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return this.f$0.lambda$insertOrUpdateAsync$14(obj, (Continuation) obj2);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$insertOrUpdateAsync$14(Vehicle[] vehicleArr, Continuation continuation) {
        return super.insertOrUpdateAsync((Object[]) vehicleArr, (Continuation<? super Unit>) continuation);
    }

    @Override // com.piaggio.bike.database.dao.VehicleDao
    public List<Vehicle> getAll(final String userId) {
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VehicleDao_Impl.lambda$getAll$15(userId, (SQLiteConnection) obj);
            }
        });
    }

    static /* synthetic */ List lambda$getAll$15(String str, SQLiteConnection sQLiteConnection) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM vehicle WHERE userId=?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, VehicleService.EXTRA_VEHICLE_SERIAL);
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "userId");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isBTPaired");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vin");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "realVin");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "dbs");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modelYear");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastServiceDate");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastServiceKm");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "engine");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "imageFileName");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "registrationImageFileName");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DeviceRequestsHelper.DEVICE_INFO_MODEL);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modelId");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hasNavigator");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "idModelV");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "veicfg2");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "gpsPresent");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "cbcFlag");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "totalMileage");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isImperialDistance");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isImperialTemperature");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fuelLevel");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "batteryLevel");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "totalEvaluation");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "soc");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "engineAlarm");
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "chargesNumber");
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastDateForCharge");
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "batteryCapacity");
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                Vehicle vehicle = new Vehicle(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                int i = columnIndexOrThrow13;
                int i2 = columnIndexOrThrow14;
                vehicle.setBTPaired(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3)) != 0);
                vehicle.setName(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                vehicle.setVin(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                vehicle.setRealVin(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                vehicle.setDbs(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)));
                vehicle.setModelYear(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                vehicle.setLastServiceDate(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
                vehicle.setLastServiceKm(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow10)));
                vehicle.setEngine(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11));
                vehicle.setImageFileName(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                vehicle.setRegistrationImageFileName(sQLiteStatementPrepare.isNull(i) ? null : sQLiteStatementPrepare.getText(i));
                vehicle.setModel(sQLiteStatementPrepare.isNull(i2) ? null : sQLiteStatementPrepare.getText(i2));
                int i3 = columnIndexOrThrow15;
                vehicle.setModelId(sQLiteStatementPrepare.isNull(i3) ? null : sQLiteStatementPrepare.getText(i3));
                int i4 = columnIndexOrThrow16;
                Integer numValueOf = sQLiteStatementPrepare.isNull(i4) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i4));
                if (numValueOf == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                vehicle.setHasNavigator(boolValueOf);
                int i5 = columnIndexOrThrow17;
                vehicle.setIdModelV(sQLiteStatementPrepare.isNull(i5) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i5)));
                int i6 = columnIndexOrThrow18;
                vehicle.setVeicfg2(sQLiteStatementPrepare.isNull(i6) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i6)));
                int i7 = columnIndexOrThrow19;
                vehicle.setGpsPresent(sQLiteStatementPrepare.isNull(i7) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i7)));
                int i8 = columnIndexOrThrow20;
                Integer numValueOf2 = sQLiteStatementPrepare.isNull(i8) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i8));
                if (numValueOf2 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf2.intValue() != 0);
                }
                vehicle.setCbcFlag(boolValueOf2);
                int i9 = columnIndexOrThrow21;
                vehicle.setTotalMileage(sQLiteStatementPrepare.isNull(i9) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(i9)));
                int i10 = columnIndexOrThrow22;
                vehicle.setImperialDistance(((int) sQLiteStatementPrepare.getLong(i10)) != 0);
                int i11 = columnIndexOrThrow23;
                vehicle.setImperialTemperature(((int) sQLiteStatementPrepare.getLong(i11)) != 0);
                int i12 = columnIndexOrThrow24;
                vehicle.setFuelLevel(sQLiteStatementPrepare.isNull(i12) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i12)));
                int i13 = columnIndexOrThrow25;
                vehicle.setBatteryLevel(sQLiteStatementPrepare.isNull(i13) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(i13)));
                int i14 = columnIndexOrThrow26;
                vehicle.setTotalEvaluation(sQLiteStatementPrepare.isNull(i14) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(i14)));
                columnIndexOrThrow27 = columnIndexOrThrow27;
                vehicle.setSoc(sQLiteStatementPrepare.isNull(columnIndexOrThrow27) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow27)));
                int i15 = columnIndexOrThrow28;
                vehicle.setEngineAlarm(sQLiteStatementPrepare.isNull(i15) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i15)));
                int i16 = columnIndexOrThrow29;
                vehicle.setChargesNumber(sQLiteStatementPrepare.isNull(i16) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i16)));
                int i17 = columnIndexOrThrow30;
                vehicle.setLastDateForCharge(sQLiteStatementPrepare.isNull(i17) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(i17)));
                int i18 = columnIndexOrThrow31;
                vehicle.setBatteryCapacity(sQLiteStatementPrepare.isNull(i18) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(i18)));
                int i19 = columnIndexOrThrow32;
                vehicle.setUpdateTimestamp(sQLiteStatementPrepare.getLong(i19));
                arrayList2.add(vehicle);
                columnIndexOrThrow26 = i14;
                columnIndexOrThrow5 = columnIndexOrThrow5;
                columnIndexOrThrow18 = i6;
                columnIndexOrThrow19 = i7;
                columnIndexOrThrow20 = i8;
                columnIndexOrThrow21 = i9;
                columnIndexOrThrow22 = i10;
                columnIndexOrThrow23 = i11;
                columnIndexOrThrow24 = i12;
                columnIndexOrThrow32 = i19;
                arrayList = arrayList2;
                columnIndexOrThrow3 = columnIndexOrThrow3;
                columnIndexOrThrow13 = i;
                columnIndexOrThrow25 = i13;
                columnIndexOrThrow28 = i15;
                columnIndexOrThrow29 = i16;
                columnIndexOrThrow30 = i17;
                columnIndexOrThrow = columnIndexOrThrow;
                columnIndexOrThrow2 = columnIndexOrThrow2;
                columnIndexOrThrow31 = i18;
                columnIndexOrThrow4 = columnIndexOrThrow4;
                columnIndexOrThrow17 = i5;
                columnIndexOrThrow15 = i3;
                columnIndexOrThrow16 = i4;
                columnIndexOrThrow14 = i2;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.VehicleDao
    public Object getAllAsync(final String userId, final Continuation<? super List<Vehicle>> $completion) {
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VehicleDao_Impl.lambda$getAllAsync$16(userId, (SQLiteConnection) obj);
            }
        }, $completion);
    }

    static /* synthetic */ List lambda$getAllAsync$16(String str, SQLiteConnection sQLiteConnection) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM vehicle WHERE userId=?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, VehicleService.EXTRA_VEHICLE_SERIAL);
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "userId");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isBTPaired");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vin");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "realVin");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "dbs");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modelYear");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastServiceDate");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastServiceKm");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "engine");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "imageFileName");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "registrationImageFileName");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DeviceRequestsHelper.DEVICE_INFO_MODEL);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modelId");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hasNavigator");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "idModelV");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "veicfg2");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "gpsPresent");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "cbcFlag");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "totalMileage");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isImperialDistance");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isImperialTemperature");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fuelLevel");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "batteryLevel");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "totalEvaluation");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "soc");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "engineAlarm");
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "chargesNumber");
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastDateForCharge");
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "batteryCapacity");
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                Vehicle vehicle = new Vehicle(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                int i = columnIndexOrThrow13;
                int i2 = columnIndexOrThrow14;
                vehicle.setBTPaired(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3)) != 0);
                vehicle.setName(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                vehicle.setVin(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                vehicle.setRealVin(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                vehicle.setDbs(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)));
                vehicle.setModelYear(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                vehicle.setLastServiceDate(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
                vehicle.setLastServiceKm(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow10)));
                vehicle.setEngine(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11));
                vehicle.setImageFileName(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                vehicle.setRegistrationImageFileName(sQLiteStatementPrepare.isNull(i) ? null : sQLiteStatementPrepare.getText(i));
                vehicle.setModel(sQLiteStatementPrepare.isNull(i2) ? null : sQLiteStatementPrepare.getText(i2));
                int i3 = columnIndexOrThrow15;
                vehicle.setModelId(sQLiteStatementPrepare.isNull(i3) ? null : sQLiteStatementPrepare.getText(i3));
                int i4 = columnIndexOrThrow16;
                Integer numValueOf = sQLiteStatementPrepare.isNull(i4) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i4));
                if (numValueOf == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                vehicle.setHasNavigator(boolValueOf);
                int i5 = columnIndexOrThrow17;
                vehicle.setIdModelV(sQLiteStatementPrepare.isNull(i5) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i5)));
                int i6 = columnIndexOrThrow18;
                vehicle.setVeicfg2(sQLiteStatementPrepare.isNull(i6) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i6)));
                int i7 = columnIndexOrThrow19;
                vehicle.setGpsPresent(sQLiteStatementPrepare.isNull(i7) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i7)));
                int i8 = columnIndexOrThrow20;
                Integer numValueOf2 = sQLiteStatementPrepare.isNull(i8) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i8));
                if (numValueOf2 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf2.intValue() != 0);
                }
                vehicle.setCbcFlag(boolValueOf2);
                int i9 = columnIndexOrThrow21;
                vehicle.setTotalMileage(sQLiteStatementPrepare.isNull(i9) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(i9)));
                int i10 = columnIndexOrThrow22;
                vehicle.setImperialDistance(((int) sQLiteStatementPrepare.getLong(i10)) != 0);
                int i11 = columnIndexOrThrow23;
                vehicle.setImperialTemperature(((int) sQLiteStatementPrepare.getLong(i11)) != 0);
                int i12 = columnIndexOrThrow24;
                vehicle.setFuelLevel(sQLiteStatementPrepare.isNull(i12) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i12)));
                int i13 = columnIndexOrThrow25;
                vehicle.setBatteryLevel(sQLiteStatementPrepare.isNull(i13) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(i13)));
                int i14 = columnIndexOrThrow26;
                vehicle.setTotalEvaluation(sQLiteStatementPrepare.isNull(i14) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(i14)));
                columnIndexOrThrow27 = columnIndexOrThrow27;
                vehicle.setSoc(sQLiteStatementPrepare.isNull(columnIndexOrThrow27) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow27)));
                int i15 = columnIndexOrThrow28;
                vehicle.setEngineAlarm(sQLiteStatementPrepare.isNull(i15) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i15)));
                int i16 = columnIndexOrThrow29;
                vehicle.setChargesNumber(sQLiteStatementPrepare.isNull(i16) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i16)));
                int i17 = columnIndexOrThrow30;
                vehicle.setLastDateForCharge(sQLiteStatementPrepare.isNull(i17) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(i17)));
                int i18 = columnIndexOrThrow31;
                vehicle.setBatteryCapacity(sQLiteStatementPrepare.isNull(i18) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(i18)));
                int i19 = columnIndexOrThrow32;
                vehicle.setUpdateTimestamp(sQLiteStatementPrepare.getLong(i19));
                arrayList2.add(vehicle);
                columnIndexOrThrow26 = i14;
                columnIndexOrThrow5 = columnIndexOrThrow5;
                columnIndexOrThrow18 = i6;
                columnIndexOrThrow19 = i7;
                columnIndexOrThrow20 = i8;
                columnIndexOrThrow21 = i9;
                columnIndexOrThrow22 = i10;
                columnIndexOrThrow23 = i11;
                columnIndexOrThrow24 = i12;
                columnIndexOrThrow32 = i19;
                arrayList = arrayList2;
                columnIndexOrThrow3 = columnIndexOrThrow3;
                columnIndexOrThrow13 = i;
                columnIndexOrThrow25 = i13;
                columnIndexOrThrow28 = i15;
                columnIndexOrThrow29 = i16;
                columnIndexOrThrow30 = i17;
                columnIndexOrThrow = columnIndexOrThrow;
                columnIndexOrThrow2 = columnIndexOrThrow2;
                columnIndexOrThrow31 = i18;
                columnIndexOrThrow4 = columnIndexOrThrow4;
                columnIndexOrThrow17 = i5;
                columnIndexOrThrow15 = i3;
                columnIndexOrThrow16 = i4;
                columnIndexOrThrow14 = i2;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.VehicleDao
    public List<String> getAllIds(final String userId) {
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VehicleDao_Impl.lambda$getAllIds$17(userId, (SQLiteConnection) obj);
            }
        });
    }

    static /* synthetic */ List lambda$getAllIds$17(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT serial FROM vehicle WHERE userId=?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0));
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.VehicleDao
    public List<Vehicle> getAllByIds(final String userId, final List<String> vehicleSerialList) {
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM vehicle WHERE userId = ? AND serial IN(");
        StringUtil.appendPlaceholders(sb, vehicleSerialList.size());
        sb.append(Constants.CLOSER);
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VehicleDao_Impl.lambda$getAllByIds$18(string, userId, vehicleSerialList, (SQLiteConnection) obj);
            }
        });
    }

    static /* synthetic */ List lambda$getAllByIds$18(String str, String str2, List list, SQLiteConnection sQLiteConnection) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, VehicleService.EXTRA_VEHICLE_SERIAL);
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "userId");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isBTPaired");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vin");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "realVin");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "dbs");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modelYear");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastServiceDate");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastServiceKm");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "engine");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "imageFileName");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "registrationImageFileName");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DeviceRequestsHelper.DEVICE_INFO_MODEL);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modelId");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hasNavigator");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "idModelV");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "veicfg2");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "gpsPresent");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "cbcFlag");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "totalMileage");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isImperialDistance");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isImperialTemperature");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fuelLevel");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "batteryLevel");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "totalEvaluation");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "soc");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "engineAlarm");
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "chargesNumber");
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastDateForCharge");
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "batteryCapacity");
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                Vehicle vehicle = new Vehicle(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                vehicle.setBTPaired(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3)) != 0);
                vehicle.setName(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                vehicle.setVin(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                vehicle.setRealVin(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                vehicle.setDbs(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)));
                vehicle.setModelYear(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                vehicle.setLastServiceDate(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
                vehicle.setLastServiceKm(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow10)));
                vehicle.setEngine(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11));
                vehicle.setImageFileName(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                vehicle.setRegistrationImageFileName(sQLiteStatementPrepare.isNull(i2) ? null : sQLiteStatementPrepare.getText(i2));
                vehicle.setModel(sQLiteStatementPrepare.isNull(i3) ? null : sQLiteStatementPrepare.getText(i3));
                int i4 = columnIndexOrThrow15;
                vehicle.setModelId(sQLiteStatementPrepare.isNull(i4) ? null : sQLiteStatementPrepare.getText(i4));
                int i5 = columnIndexOrThrow16;
                Integer numValueOf = sQLiteStatementPrepare.isNull(i5) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i5));
                if (numValueOf == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                vehicle.setHasNavigator(boolValueOf);
                int i6 = columnIndexOrThrow17;
                vehicle.setIdModelV(sQLiteStatementPrepare.isNull(i6) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i6)));
                int i7 = columnIndexOrThrow18;
                vehicle.setVeicfg2(sQLiteStatementPrepare.isNull(i7) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i7)));
                int i8 = columnIndexOrThrow19;
                vehicle.setGpsPresent(sQLiteStatementPrepare.isNull(i8) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i8)));
                int i9 = columnIndexOrThrow20;
                Integer numValueOf2 = sQLiteStatementPrepare.isNull(i9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i9));
                if (numValueOf2 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf2.intValue() != 0);
                }
                vehicle.setCbcFlag(boolValueOf2);
                int i10 = columnIndexOrThrow21;
                vehicle.setTotalMileage(sQLiteStatementPrepare.isNull(i10) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(i10)));
                int i11 = columnIndexOrThrow22;
                vehicle.setImperialDistance(((int) sQLiteStatementPrepare.getLong(i11)) != 0);
                int i12 = columnIndexOrThrow23;
                vehicle.setImperialTemperature(((int) sQLiteStatementPrepare.getLong(i12)) != 0);
                int i13 = columnIndexOrThrow24;
                vehicle.setFuelLevel(sQLiteStatementPrepare.isNull(i13) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i13)));
                int i14 = columnIndexOrThrow25;
                vehicle.setBatteryLevel(sQLiteStatementPrepare.isNull(i14) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(i14)));
                int i15 = columnIndexOrThrow26;
                vehicle.setTotalEvaluation(sQLiteStatementPrepare.isNull(i15) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(i15)));
                columnIndexOrThrow27 = columnIndexOrThrow27;
                vehicle.setSoc(sQLiteStatementPrepare.isNull(columnIndexOrThrow27) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow27)));
                int i16 = columnIndexOrThrow28;
                vehicle.setEngineAlarm(sQLiteStatementPrepare.isNull(i16) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i16)));
                int i17 = columnIndexOrThrow29;
                vehicle.setChargesNumber(sQLiteStatementPrepare.isNull(i17) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i17)));
                int i18 = columnIndexOrThrow30;
                vehicle.setLastDateForCharge(sQLiteStatementPrepare.isNull(i18) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(i18)));
                int i19 = columnIndexOrThrow31;
                vehicle.setBatteryCapacity(sQLiteStatementPrepare.isNull(i19) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(i19)));
                int i20 = columnIndexOrThrow32;
                vehicle.setUpdateTimestamp(sQLiteStatementPrepare.getLong(i20));
                arrayList2.add(vehicle);
                columnIndexOrThrow26 = i15;
                columnIndexOrThrow5 = columnIndexOrThrow5;
                columnIndexOrThrow18 = i7;
                columnIndexOrThrow19 = i8;
                columnIndexOrThrow20 = i9;
                columnIndexOrThrow21 = i10;
                columnIndexOrThrow22 = i11;
                columnIndexOrThrow23 = i12;
                columnIndexOrThrow24 = i13;
                columnIndexOrThrow32 = i20;
                arrayList = arrayList2;
                columnIndexOrThrow3 = columnIndexOrThrow3;
                columnIndexOrThrow13 = i2;
                columnIndexOrThrow25 = i14;
                columnIndexOrThrow28 = i16;
                columnIndexOrThrow29 = i17;
                columnIndexOrThrow30 = i18;
                columnIndexOrThrow = columnIndexOrThrow;
                columnIndexOrThrow2 = columnIndexOrThrow2;
                columnIndexOrThrow31 = i19;
                columnIndexOrThrow4 = columnIndexOrThrow4;
                columnIndexOrThrow17 = i6;
                columnIndexOrThrow15 = i4;
                columnIndexOrThrow16 = i5;
                columnIndexOrThrow14 = i3;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.VehicleDao
    public LiveData<List<Vehicle>> getAllLive(final String userId) {
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"vehicle"}, false, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VehicleDao_Impl.lambda$getAllLive$19(userId, (SQLiteConnection) obj);
            }
        });
    }

    static /* synthetic */ List lambda$getAllLive$19(String str, SQLiteConnection sQLiteConnection) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM vehicle WHERE userId=?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, VehicleService.EXTRA_VEHICLE_SERIAL);
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "userId");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isBTPaired");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vin");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "realVin");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "dbs");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modelYear");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastServiceDate");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastServiceKm");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "engine");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "imageFileName");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "registrationImageFileName");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DeviceRequestsHelper.DEVICE_INFO_MODEL);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modelId");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hasNavigator");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "idModelV");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "veicfg2");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "gpsPresent");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "cbcFlag");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "totalMileage");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isImperialDistance");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isImperialTemperature");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fuelLevel");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "batteryLevel");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "totalEvaluation");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "soc");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "engineAlarm");
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "chargesNumber");
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastDateForCharge");
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "batteryCapacity");
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                Vehicle vehicle = new Vehicle(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                int i = columnIndexOrThrow13;
                int i2 = columnIndexOrThrow14;
                vehicle.setBTPaired(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3)) != 0);
                vehicle.setName(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                vehicle.setVin(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                vehicle.setRealVin(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                vehicle.setDbs(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)));
                vehicle.setModelYear(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                vehicle.setLastServiceDate(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
                vehicle.setLastServiceKm(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow10)));
                vehicle.setEngine(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11));
                vehicle.setImageFileName(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                vehicle.setRegistrationImageFileName(sQLiteStatementPrepare.isNull(i) ? null : sQLiteStatementPrepare.getText(i));
                vehicle.setModel(sQLiteStatementPrepare.isNull(i2) ? null : sQLiteStatementPrepare.getText(i2));
                int i3 = columnIndexOrThrow15;
                vehicle.setModelId(sQLiteStatementPrepare.isNull(i3) ? null : sQLiteStatementPrepare.getText(i3));
                int i4 = columnIndexOrThrow16;
                Integer numValueOf = sQLiteStatementPrepare.isNull(i4) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i4));
                if (numValueOf == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                vehicle.setHasNavigator(boolValueOf);
                int i5 = columnIndexOrThrow17;
                vehicle.setIdModelV(sQLiteStatementPrepare.isNull(i5) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i5)));
                int i6 = columnIndexOrThrow18;
                vehicle.setVeicfg2(sQLiteStatementPrepare.isNull(i6) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i6)));
                int i7 = columnIndexOrThrow19;
                vehicle.setGpsPresent(sQLiteStatementPrepare.isNull(i7) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i7)));
                int i8 = columnIndexOrThrow20;
                Integer numValueOf2 = sQLiteStatementPrepare.isNull(i8) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i8));
                if (numValueOf2 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf2.intValue() != 0);
                }
                vehicle.setCbcFlag(boolValueOf2);
                int i9 = columnIndexOrThrow21;
                vehicle.setTotalMileage(sQLiteStatementPrepare.isNull(i9) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(i9)));
                int i10 = columnIndexOrThrow22;
                vehicle.setImperialDistance(((int) sQLiteStatementPrepare.getLong(i10)) != 0);
                int i11 = columnIndexOrThrow23;
                vehicle.setImperialTemperature(((int) sQLiteStatementPrepare.getLong(i11)) != 0);
                int i12 = columnIndexOrThrow24;
                vehicle.setFuelLevel(sQLiteStatementPrepare.isNull(i12) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i12)));
                int i13 = columnIndexOrThrow25;
                vehicle.setBatteryLevel(sQLiteStatementPrepare.isNull(i13) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(i13)));
                int i14 = columnIndexOrThrow26;
                vehicle.setTotalEvaluation(sQLiteStatementPrepare.isNull(i14) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(i14)));
                columnIndexOrThrow27 = columnIndexOrThrow27;
                vehicle.setSoc(sQLiteStatementPrepare.isNull(columnIndexOrThrow27) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow27)));
                int i15 = columnIndexOrThrow28;
                vehicle.setEngineAlarm(sQLiteStatementPrepare.isNull(i15) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i15)));
                int i16 = columnIndexOrThrow29;
                vehicle.setChargesNumber(sQLiteStatementPrepare.isNull(i16) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i16)));
                int i17 = columnIndexOrThrow30;
                vehicle.setLastDateForCharge(sQLiteStatementPrepare.isNull(i17) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(i17)));
                int i18 = columnIndexOrThrow31;
                vehicle.setBatteryCapacity(sQLiteStatementPrepare.isNull(i18) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(i18)));
                int i19 = columnIndexOrThrow32;
                vehicle.setUpdateTimestamp(sQLiteStatementPrepare.getLong(i19));
                arrayList2.add(vehicle);
                columnIndexOrThrow26 = i14;
                columnIndexOrThrow5 = columnIndexOrThrow5;
                columnIndexOrThrow18 = i6;
                columnIndexOrThrow19 = i7;
                columnIndexOrThrow20 = i8;
                columnIndexOrThrow21 = i9;
                columnIndexOrThrow22 = i10;
                columnIndexOrThrow23 = i11;
                columnIndexOrThrow24 = i12;
                columnIndexOrThrow32 = i19;
                arrayList = arrayList2;
                columnIndexOrThrow3 = columnIndexOrThrow3;
                columnIndexOrThrow13 = i;
                columnIndexOrThrow25 = i13;
                columnIndexOrThrow28 = i15;
                columnIndexOrThrow29 = i16;
                columnIndexOrThrow30 = i17;
                columnIndexOrThrow = columnIndexOrThrow;
                columnIndexOrThrow2 = columnIndexOrThrow2;
                columnIndexOrThrow31 = i18;
                columnIndexOrThrow4 = columnIndexOrThrow4;
                columnIndexOrThrow17 = i5;
                columnIndexOrThrow15 = i3;
                columnIndexOrThrow16 = i4;
                columnIndexOrThrow14 = i2;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.VehicleDao
    public Vehicle get(final String serial, final String userId) {
        return (Vehicle) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VehicleDao_Impl.lambda$get$20(serial, userId, (SQLiteConnection) obj);
            }
        });
    }

    static /* synthetic */ Vehicle lambda$get$20(String str, String str2, SQLiteConnection sQLiteConnection) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM vehicle WHERE serial = ? AND userId = ?");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, VehicleService.EXTRA_VEHICLE_SERIAL);
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "userId");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isBTPaired");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vin");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "realVin");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "dbs");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modelYear");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastServiceDate");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastServiceKm");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "engine");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "imageFileName");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "registrationImageFileName");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DeviceRequestsHelper.DEVICE_INFO_MODEL);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modelId");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hasNavigator");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "idModelV");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "veicfg2");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "gpsPresent");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "cbcFlag");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "totalMileage");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isImperialDistance");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isImperialTemperature");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fuelLevel");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "batteryLevel");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "totalEvaluation");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "soc");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "engineAlarm");
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "chargesNumber");
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastDateForCharge");
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "batteryCapacity");
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            Vehicle vehicle = null;
            if (sQLiteStatementPrepare.step()) {
                Vehicle vehicle2 = new Vehicle(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                vehicle2.setBTPaired(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3)) != 0);
                vehicle2.setName(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                vehicle2.setVin(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                vehicle2.setRealVin(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                vehicle2.setDbs(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)));
                vehicle2.setModelYear(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                vehicle2.setLastServiceDate(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
                vehicle2.setLastServiceKm(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow10)));
                vehicle2.setEngine(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11));
                vehicle2.setImageFileName(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                vehicle2.setRegistrationImageFileName(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                vehicle2.setModel(sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14));
                vehicle2.setModelId(sQLiteStatementPrepare.isNull(columnIndexOrThrow15) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow15));
                Integer numValueOf = sQLiteStatementPrepare.isNull(columnIndexOrThrow16) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow16));
                if (numValueOf == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                vehicle2.setHasNavigator(boolValueOf);
                vehicle2.setIdModelV(sQLiteStatementPrepare.isNull(columnIndexOrThrow17) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow17)));
                vehicle2.setVeicfg2(sQLiteStatementPrepare.isNull(columnIndexOrThrow18) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow18)));
                vehicle2.setGpsPresent(sQLiteStatementPrepare.isNull(columnIndexOrThrow19) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow19)));
                Integer numValueOf2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow20) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow20));
                if (numValueOf2 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf2.intValue() != 0);
                }
                vehicle2.setCbcFlag(boolValueOf2);
                vehicle2.setTotalMileage(sQLiteStatementPrepare.isNull(columnIndexOrThrow21) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow21)));
                vehicle2.setImperialDistance(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow22)) != 0);
                vehicle2.setImperialTemperature(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow23)) != 0);
                vehicle2.setFuelLevel(sQLiteStatementPrepare.isNull(columnIndexOrThrow24) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow24)));
                vehicle2.setBatteryLevel(sQLiteStatementPrepare.isNull(columnIndexOrThrow25) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow25)));
                vehicle2.setTotalEvaluation(sQLiteStatementPrepare.isNull(columnIndexOrThrow26) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow26)));
                vehicle2.setSoc(sQLiteStatementPrepare.isNull(columnIndexOrThrow27) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow27)));
                vehicle2.setEngineAlarm(sQLiteStatementPrepare.isNull(columnIndexOrThrow28) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow28)));
                vehicle2.setChargesNumber(sQLiteStatementPrepare.isNull(columnIndexOrThrow29) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow29)));
                vehicle2.setLastDateForCharge(sQLiteStatementPrepare.isNull(columnIndexOrThrow30) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow30)));
                vehicle2.setBatteryCapacity(sQLiteStatementPrepare.isNull(columnIndexOrThrow31) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow31)));
                vehicle2.setUpdateTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow32));
                vehicle = vehicle2;
            }
            sQLiteStatementPrepare.close();
            return vehicle;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.VehicleDao
    public LiveData<Vehicle> getLive(final String serial, final String userId) {
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"vehicle"}, false, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VehicleDao_Impl.lambda$getLive$21(serial, userId, (SQLiteConnection) obj);
            }
        });
    }

    static /* synthetic */ Vehicle lambda$getLive$21(String str, String str2, SQLiteConnection sQLiteConnection) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM vehicle WHERE serial = ? AND userId = ?");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, VehicleService.EXTRA_VEHICLE_SERIAL);
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "userId");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isBTPaired");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vin");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "realVin");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "dbs");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modelYear");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastServiceDate");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastServiceKm");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "engine");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "imageFileName");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "registrationImageFileName");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DeviceRequestsHelper.DEVICE_INFO_MODEL);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modelId");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hasNavigator");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "idModelV");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "veicfg2");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "gpsPresent");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "cbcFlag");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "totalMileage");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isImperialDistance");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isImperialTemperature");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fuelLevel");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "batteryLevel");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "totalEvaluation");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "soc");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "engineAlarm");
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "chargesNumber");
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastDateForCharge");
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "batteryCapacity");
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            Vehicle vehicle = null;
            if (sQLiteStatementPrepare.step()) {
                Vehicle vehicle2 = new Vehicle(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                vehicle2.setBTPaired(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3)) != 0);
                vehicle2.setName(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                vehicle2.setVin(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                vehicle2.setRealVin(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                vehicle2.setDbs(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)));
                vehicle2.setModelYear(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                vehicle2.setLastServiceDate(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
                vehicle2.setLastServiceKm(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow10)));
                vehicle2.setEngine(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11));
                vehicle2.setImageFileName(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                vehicle2.setRegistrationImageFileName(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                vehicle2.setModel(sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14));
                vehicle2.setModelId(sQLiteStatementPrepare.isNull(columnIndexOrThrow15) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow15));
                Integer numValueOf = sQLiteStatementPrepare.isNull(columnIndexOrThrow16) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow16));
                if (numValueOf == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                vehicle2.setHasNavigator(boolValueOf);
                vehicle2.setIdModelV(sQLiteStatementPrepare.isNull(columnIndexOrThrow17) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow17)));
                vehicle2.setVeicfg2(sQLiteStatementPrepare.isNull(columnIndexOrThrow18) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow18)));
                vehicle2.setGpsPresent(sQLiteStatementPrepare.isNull(columnIndexOrThrow19) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow19)));
                Integer numValueOf2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow20) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow20));
                if (numValueOf2 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf2.intValue() != 0);
                }
                vehicle2.setCbcFlag(boolValueOf2);
                vehicle2.setTotalMileage(sQLiteStatementPrepare.isNull(columnIndexOrThrow21) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow21)));
                vehicle2.setImperialDistance(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow22)) != 0);
                vehicle2.setImperialTemperature(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow23)) != 0);
                vehicle2.setFuelLevel(sQLiteStatementPrepare.isNull(columnIndexOrThrow24) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow24)));
                vehicle2.setBatteryLevel(sQLiteStatementPrepare.isNull(columnIndexOrThrow25) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow25)));
                vehicle2.setTotalEvaluation(sQLiteStatementPrepare.isNull(columnIndexOrThrow26) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow26)));
                vehicle2.setSoc(sQLiteStatementPrepare.isNull(columnIndexOrThrow27) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow27)));
                vehicle2.setEngineAlarm(sQLiteStatementPrepare.isNull(columnIndexOrThrow28) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow28)));
                vehicle2.setChargesNumber(sQLiteStatementPrepare.isNull(columnIndexOrThrow29) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow29)));
                vehicle2.setLastDateForCharge(sQLiteStatementPrepare.isNull(columnIndexOrThrow30) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow30)));
                vehicle2.setBatteryCapacity(sQLiteStatementPrepare.isNull(columnIndexOrThrow31) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow31)));
                vehicle2.setUpdateTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow32));
                vehicle = vehicle2;
            }
            sQLiteStatementPrepare.close();
            return vehicle;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.VehicleDao
    public Vehicle getPaired(final String userId) {
        return (Vehicle) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VehicleDao_Impl.lambda$getPaired$22(userId, (SQLiteConnection) obj);
            }
        });
    }

    static /* synthetic */ Vehicle lambda$getPaired$22(String str, SQLiteConnection sQLiteConnection) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM vehicle WHERE isBTPaired AND userId = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, VehicleService.EXTRA_VEHICLE_SERIAL);
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "userId");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isBTPaired");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vin");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "realVin");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "dbs");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modelYear");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastServiceDate");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastServiceKm");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "engine");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "imageFileName");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "registrationImageFileName");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DeviceRequestsHelper.DEVICE_INFO_MODEL);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modelId");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hasNavigator");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "idModelV");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "veicfg2");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "gpsPresent");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "cbcFlag");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "totalMileage");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isImperialDistance");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isImperialTemperature");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fuelLevel");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "batteryLevel");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "totalEvaluation");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "soc");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "engineAlarm");
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "chargesNumber");
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastDateForCharge");
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "batteryCapacity");
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            Vehicle vehicle = null;
            if (sQLiteStatementPrepare.step()) {
                Vehicle vehicle2 = new Vehicle(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                vehicle2.setBTPaired(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3)) != 0);
                vehicle2.setName(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                vehicle2.setVin(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                vehicle2.setRealVin(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                vehicle2.setDbs(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)));
                vehicle2.setModelYear(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                vehicle2.setLastServiceDate(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
                vehicle2.setLastServiceKm(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow10)));
                vehicle2.setEngine(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11));
                vehicle2.setImageFileName(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                vehicle2.setRegistrationImageFileName(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                vehicle2.setModel(sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14));
                vehicle2.setModelId(sQLiteStatementPrepare.isNull(columnIndexOrThrow15) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow15));
                Integer numValueOf = sQLiteStatementPrepare.isNull(columnIndexOrThrow16) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow16));
                if (numValueOf == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                vehicle2.setHasNavigator(boolValueOf);
                vehicle2.setIdModelV(sQLiteStatementPrepare.isNull(columnIndexOrThrow17) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow17)));
                vehicle2.setVeicfg2(sQLiteStatementPrepare.isNull(columnIndexOrThrow18) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow18)));
                vehicle2.setGpsPresent(sQLiteStatementPrepare.isNull(columnIndexOrThrow19) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow19)));
                Integer numValueOf2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow20) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow20));
                if (numValueOf2 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf2.intValue() != 0);
                }
                vehicle2.setCbcFlag(boolValueOf2);
                vehicle2.setTotalMileage(sQLiteStatementPrepare.isNull(columnIndexOrThrow21) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow21)));
                vehicle2.setImperialDistance(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow22)) != 0);
                vehicle2.setImperialTemperature(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow23)) != 0);
                vehicle2.setFuelLevel(sQLiteStatementPrepare.isNull(columnIndexOrThrow24) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow24)));
                vehicle2.setBatteryLevel(sQLiteStatementPrepare.isNull(columnIndexOrThrow25) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow25)));
                vehicle2.setTotalEvaluation(sQLiteStatementPrepare.isNull(columnIndexOrThrow26) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow26)));
                vehicle2.setSoc(sQLiteStatementPrepare.isNull(columnIndexOrThrow27) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow27)));
                vehicle2.setEngineAlarm(sQLiteStatementPrepare.isNull(columnIndexOrThrow28) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow28)));
                vehicle2.setChargesNumber(sQLiteStatementPrepare.isNull(columnIndexOrThrow29) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow29)));
                vehicle2.setLastDateForCharge(sQLiteStatementPrepare.isNull(columnIndexOrThrow30) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow30)));
                vehicle2.setBatteryCapacity(sQLiteStatementPrepare.isNull(columnIndexOrThrow31) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow31)));
                vehicle2.setUpdateTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow32));
                vehicle = vehicle2;
            }
            sQLiteStatementPrepare.close();
            return vehicle;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.VehicleDao
    public LiveData<Vehicle> getPairedLive(final String userId) {
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"vehicle"}, false, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VehicleDao_Impl.lambda$getPairedLive$23(userId, (SQLiteConnection) obj);
            }
        });
    }

    static /* synthetic */ Vehicle lambda$getPairedLive$23(String str, SQLiteConnection sQLiteConnection) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM vehicle WHERE isBTPaired AND userId = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo212bindNull(1);
            } else {
                sQLiteStatementPrepare.mo213bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, VehicleService.EXTRA_VEHICLE_SERIAL);
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "userId");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isBTPaired");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vin");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "realVin");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "dbs");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modelYear");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastServiceDate");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastServiceKm");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "engine");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "imageFileName");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "registrationImageFileName");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DeviceRequestsHelper.DEVICE_INFO_MODEL);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modelId");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hasNavigator");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "idModelV");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "veicfg2");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "gpsPresent");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "cbcFlag");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "totalMileage");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isImperialDistance");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isImperialTemperature");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fuelLevel");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "batteryLevel");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "totalEvaluation");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "soc");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "engineAlarm");
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "chargesNumber");
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "lastDateForCharge");
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "batteryCapacity");
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTimestamp");
            Vehicle vehicle = null;
            if (sQLiteStatementPrepare.step()) {
                Vehicle vehicle2 = new Vehicle(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                vehicle2.setBTPaired(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3)) != 0);
                vehicle2.setName(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                vehicle2.setVin(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                vehicle2.setRealVin(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                vehicle2.setDbs(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)));
                vehicle2.setModelYear(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                vehicle2.setLastServiceDate(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
                vehicle2.setLastServiceKm(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow10)));
                vehicle2.setEngine(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11));
                vehicle2.setImageFileName(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                vehicle2.setRegistrationImageFileName(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                vehicle2.setModel(sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14));
                vehicle2.setModelId(sQLiteStatementPrepare.isNull(columnIndexOrThrow15) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow15));
                Integer numValueOf = sQLiteStatementPrepare.isNull(columnIndexOrThrow16) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow16));
                if (numValueOf == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                vehicle2.setHasNavigator(boolValueOf);
                vehicle2.setIdModelV(sQLiteStatementPrepare.isNull(columnIndexOrThrow17) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow17)));
                vehicle2.setVeicfg2(sQLiteStatementPrepare.isNull(columnIndexOrThrow18) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow18)));
                vehicle2.setGpsPresent(sQLiteStatementPrepare.isNull(columnIndexOrThrow19) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow19)));
                Integer numValueOf2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow20) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow20));
                if (numValueOf2 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf2.intValue() != 0);
                }
                vehicle2.setCbcFlag(boolValueOf2);
                vehicle2.setTotalMileage(sQLiteStatementPrepare.isNull(columnIndexOrThrow21) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow21)));
                vehicle2.setImperialDistance(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow22)) != 0);
                vehicle2.setImperialTemperature(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow23)) != 0);
                vehicle2.setFuelLevel(sQLiteStatementPrepare.isNull(columnIndexOrThrow24) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow24)));
                vehicle2.setBatteryLevel(sQLiteStatementPrepare.isNull(columnIndexOrThrow25) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow25)));
                vehicle2.setTotalEvaluation(sQLiteStatementPrepare.isNull(columnIndexOrThrow26) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow26)));
                vehicle2.setSoc(sQLiteStatementPrepare.isNull(columnIndexOrThrow27) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow27)));
                vehicle2.setEngineAlarm(sQLiteStatementPrepare.isNull(columnIndexOrThrow28) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow28)));
                vehicle2.setChargesNumber(sQLiteStatementPrepare.isNull(columnIndexOrThrow29) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow29)));
                vehicle2.setLastDateForCharge(sQLiteStatementPrepare.isNull(columnIndexOrThrow30) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow30)));
                vehicle2.setBatteryCapacity(sQLiteStatementPrepare.isNull(columnIndexOrThrow31) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow31)));
                vehicle2.setUpdateTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow32));
                vehicle = vehicle2;
            }
            sQLiteStatementPrepare.close();
            return vehicle;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.piaggio.bike.database.dao.VehicleDao
    public void deleteByIds(final String userId, final List<String> ids) {
        StringBuilder sb = new StringBuilder();
        sb.append("DELETE FROM vehicle WHERE userId = ? AND serial IN (");
        StringUtil.appendPlaceholders(sb, ids.size());
        sb.append(Constants.CLOSER);
        final String string = sb.toString();
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.piaggio.bike.database.dao.VehicleDao_Impl$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VehicleDao_Impl.lambda$deleteByIds$24(string, userId, ids, (SQLiteConnection) obj);
            }
        });
    }

    static /* synthetic */ Object lambda$deleteByIds$24(String str, String str2, List list, SQLiteConnection sQLiteConnection) {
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

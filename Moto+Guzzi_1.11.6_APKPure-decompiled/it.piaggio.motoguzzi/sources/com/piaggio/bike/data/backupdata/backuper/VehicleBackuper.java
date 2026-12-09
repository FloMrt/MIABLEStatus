package com.piaggio.bike.data.backupdata.backuper;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.appdoit.utils.image.XRImageUtils;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.backupdata.exception.BackupDataException;
import com.piaggio.bike.data.backupdata.model.BackupStrategy;
import com.piaggio.bike.data.service.VehicleService;
import com.piaggio.bike.data.vehicle.BaseVehicleData;
import com.piaggio.bike.database.dao.VehicleDao;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.database.entities.Vehicle;
import com.piaggio.bike.utils.extension.JsonExtensionKt;
import com.piaggio.bike.utils.manager.FileManager;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.jexl2.parser.ParserConstants;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import timber.log.Timber;

/* JADX INFO: compiled from: VehicleBackuper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000  2\u00020\u0001:\u0001 B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u0018*\u00020\u001b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\f\u0010\u001c\u001a\u00020\u001b*\u00020\u0018H\u0002J\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u0012*\u00020\u001b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u000e\u0010\u001e\u001a\u0004\u0018\u00010\u001f*\u00020\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\f\u0012\n \n*\u0004\u0018\u00010\u00030\u00030\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/piaggio/bike/data/backupdata/backuper/VehicleBackuper;", "Lcom/piaggio/bike/data/backupdata/backuper/Backuper;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "vehicleDao", "Lcom/piaggio/bike/database/dao/VehicleDao;", "<init>", "(Landroid/content/Context;Lcom/piaggio/bike/database/dao/VehicleDao;)V", "wContext", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "isValidateToBackup", "", "backupStrategy", "Lcom/piaggio/bike/data/backupdata/model/BackupStrategy;", "backup", "", "filePath", "", "fileManager", "Lcom/piaggio/bike/utils/manager/FileManager;", "(Ljava/lang/String;Lcom/piaggio/bike/utils/manager/FileManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restore", "restoredJsonObject", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toJson", "Lcom/piaggio/bike/database/entities/Vehicle;", "toVehicle", "getImageFileData", "toImageBitmap", "Landroid/graphics/Bitmap;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehicleBackuper implements Backuper {
    public static final String KEY_VEHICLES = "vehicles";
    private final VehicleDao vehicleDao;
    private final WeakReference<Context> wContext;

    /* JADX INFO: renamed from: com.piaggio.bike.data.backupdata.backuper.VehicleBackuper$backup$1, reason: invalid class name */
    /* JADX INFO: compiled from: VehicleBackuper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.backupdata.backuper.VehicleBackuper", f = "VehicleBackuper.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {41, 55}, m = "backup", n = {"filePath", "fileManager", "userId", "filePath", "fileManager", "userId", "vehicles", JexlScriptEngine.CONTEXT_KEY, "$this$backup_u24lambda_u240_u240", "data", "$i$a$-let-VehicleBackuper$backup$2", "$i$a$-apply-VehicleBackuper$backup$2$1"}, nl = {43, ParserConstants.IDENTIFIER}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "I$0", "I$1"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VehicleBackuper.this.backup(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.backupdata.backuper.VehicleBackuper$restore$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VehicleBackuper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.backupdata.backuper.VehicleBackuper", f = "VehicleBackuper.kt", i = {0, 0, 0}, l = {89}, m = "restore", n = {"restoredJsonObject", "jsonArrayVehicles", "vehicles"}, nl = {90}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class C03901 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C03901(Continuation<? super C03901> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VehicleBackuper.this.restore(null, this);
        }
    }

    @Override // com.piaggio.bike.data.backupdata.backuper.Backuper
    public boolean isValidateToBackup(BackupStrategy backupStrategy) {
        Intrinsics.checkNotNullParameter(backupStrategy, "backupStrategy");
        return true;
    }

    public VehicleBackuper(Context context, VehicleDao vehicleDao) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vehicleDao, "vehicleDao");
        this.vehicleDao = vehicleDao;
        this.wContext = new WeakReference<>(context);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x011d, code lost:
    
        if (r12.appendDataToFile(r11, r10, r0) == r1) goto L35;
     */
    @Override // com.piaggio.bike.data.backupdata.backuper.Backuper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object backup(String str, FileManager fileManager, Continuation<? super Unit> continuation) throws BackupDataException {
        AnonymousClass1 anonymousClass1;
        String id;
        Object allAsync;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            User currentUser = DataManager.INSTANCE.getCurrentUser();
            if (currentUser == null || (id = currentUser.getId()) == null) {
                throw new BackupDataException("Missing userId");
            }
            VehicleDao vehicleDao = this.vehicleDao;
            anonymousClass1.L$0 = str;
            anonymousClass1.L$1 = fileManager;
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(id);
            anonymousClass1.label = 1;
            allAsync = vehicleDao.getAllAsync(id, anonymousClass1);
            if (allAsync != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            String str2 = (String) anonymousClass1.L$2;
            fileManager = (FileManager) anonymousClass1.L$1;
            String str3 = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            id = str2;
            str = str3;
            allAsync = obj;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = anonymousClass1.I$1;
            int i3 = anonymousClass1.I$0;
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        List list = (List) allAsync;
        if (list.isEmpty()) {
            Timber.INSTANCE.d("There is no vehicles to backup", new Object[0]);
            return Unit.INSTANCE;
        }
        Context context = this.wContext.get();
        if (context != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                jSONArray.put(toJson((Vehicle) it2.next(), context));
            }
            String str4 = "\"vehicles\":" + jSONArray + ",";
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(fileManager);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(id);
            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(list);
            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(context);
            anonymousClass1.L$5 = jSONArray;
            anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(jSONArray);
            anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(str4);
            anonymousClass1.I$0 = 0;
            anonymousClass1.I$1 = 0;
            anonymousClass1.label = 2;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.piaggio.bike.data.backupdata.backuper.Backuper
    public Object restore(JSONObject jSONObject, Continuation<? super Unit> continuation) throws JSONException {
        C03901 c03901;
        JSONArray jSONArray;
        if (continuation instanceof C03901) {
            c03901 = (C03901) continuation;
            if ((c03901.label & Integer.MIN_VALUE) != 0) {
                c03901.label -= Integer.MIN_VALUE;
            } else {
                c03901 = new C03901(continuation);
            }
        } else {
            c03901 = new C03901(continuation);
        }
        Object obj = c03901.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03901.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    jSONArray = jSONObject.getJSONArray("vehicles");
                } catch (JSONException e) {
                    Timber.INSTANCE.e(e, "Restore Vehicles fail!", new Object[0]);
                    jSONArray = null;
                }
                if (jSONArray == null || jSONArray.length() == 0) {
                    Timber.INSTANCE.d("There is no vehicles to restore", new Object[0]);
                    return Unit.INSTANCE;
                }
                ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                    Intrinsics.checkNotNull(jSONObject2);
                    String string = JsonExtensionKt.getString(jSONObject2, "imageFilename", null);
                    Bitmap imageBitmap = toImageBitmap(jSONObject2);
                    String str = string;
                    if (str != null && str.length() != 0 && imageBitmap != null) {
                        DataManager dataManager = DataManager.INSTANCE;
                        Intrinsics.checkNotNull(string);
                        dataManager.createVehicleImageFile(string, imageBitmap);
                    }
                    arrayList.add(toVehicle(jSONObject2));
                }
                ArrayList arrayList2 = arrayList;
                VehicleDao vehicleDao = this.vehicleDao;
                Vehicle[] vehicleArr = (Vehicle[]) arrayList2.toArray(new Vehicle[0]);
                Object[] objArrCopyOf = Arrays.copyOf(vehicleArr, vehicleArr.length);
                c03901.L$0 = SpillingKt.nullOutSpilledVariable(jSONObject);
                c03901.L$1 = SpillingKt.nullOutSpilledVariable(jSONArray);
                c03901.L$2 = SpillingKt.nullOutSpilledVariable(arrayList2);
                c03901.label = 1;
                if (vehicleDao.insertOrUpdateAsync(objArrCopyOf, c03901) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e2) {
            Timber.INSTANCE.e(e2);
        }
        return Unit.INSTANCE;
    }

    private final JSONObject toJson(Vehicle vehicle, Context context) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", vehicle.getSerial());
        jSONObject.put(VehicleService.EXTRA_VEHICLE_SERIAL, vehicle.getSerial());
        jSONObject.put("userId", vehicle.getUserId());
        jSONObject.put("isAssociated", vehicle.getIsBTPaired());
        jSONObject.put("name", vehicle.getName());
        String modelYear = vehicle.getModelYear();
        jSONObject.put("modelYear", modelYear != null ? StringsKt.toIntOrNull(modelYear) : null);
        jSONObject.put("lastServiceDate", vehicle.getLastServiceDate());
        Double lastServiceKm = vehicle.getLastServiceKm();
        jSONObject.put("lastServiceOdometer", lastServiceKm != null ? Long.valueOf((long) lastServiceKm.doubleValue()) : null);
        String engine = vehicle.getEngine();
        jSONObject.put("engineSize", engine != null ? Integer.valueOf(Integer.parseInt(engine)) : null);
        jSONObject.put("imageFilename", vehicle.getImageFileName());
        jSONObject.put("imageFileData", getImageFileData(vehicle, context));
        jSONObject.put("registrationImageFilename", vehicle.getRegistrationImageFileName());
        jSONObject.put(DeviceRequestsHelper.DEVICE_INFO_MODEL, vehicle.getModel());
        jSONObject.put("modelId", vehicle.getModelId());
        jSONObject.put("hasNavigator", vehicle.getHasNavigator());
        Double totalMileage = vehicle.getTotalMileage();
        jSONObject.put("totalMileage", totalMileage != null ? Long.valueOf((long) totalMileage.doubleValue()) : null);
        jSONObject.put("isKm", !vehicle.getIsImperialDistance());
        jSONObject.put(BaseVehicleData.DATAKEY_IS_CELSIUS, !vehicle.getIsImperialTemperature());
        jSONObject.put("fuelBars", vehicle.getFuelLevel());
        jSONObject.put("batteryVoltage", vehicle.getBatteryLevel());
        jSONObject.put("totalEvaluation", vehicle.getTotalEvaluation());
        jSONObject.put("SOC", vehicle.getSoc());
        jSONObject.put("engineAlarm", vehicle.getEngineAlarm());
        jSONObject.put("chargesNumber", vehicle.getChargesNumber());
        jSONObject.put("lastDateForCharge", vehicle.getLastDateForCharge());
        jSONObject.put("batteryCapacity", vehicle.getBatteryCapacity());
        jSONObject.put("latestUpdate", vehicle.getUpdateTimestamp() / ((long) 1000));
        return jSONObject;
    }

    private final Vehicle toVehicle(JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString("id");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = jSONObject.getString("userId");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        Vehicle vehicle = new Vehicle(string, string2);
        vehicle.setBTPaired(jSONObject.getBoolean("isAssociated"));
        vehicle.setName(JsonExtensionKt.getString(jSONObject, "name", ""));
        Integer num = JsonExtensionKt.getInt(jSONObject, "modelYear", 0);
        vehicle.setModelYear(num != null ? String.valueOf(num.intValue()) : null);
        vehicle.setLastServiceDate(JsonExtensionKt.getLong(jSONObject, "lastServiceDate", 0L));
        vehicle.setLastServiceKm(JsonExtensionKt.getDouble(jSONObject, "lastServiceOdometer", Double.valueOf(0.0d)));
        vehicle.setEngine(JsonExtensionKt.getString(jSONObject, "engineSize", ""));
        vehicle.setImageFileName(JsonExtensionKt.getString(jSONObject, "imageFilename", null));
        vehicle.setRegistrationImageFileName(JsonExtensionKt.getString(jSONObject, "registrationImageFilename", null));
        vehicle.setModel(JsonExtensionKt.getString(jSONObject, DeviceRequestsHelper.DEVICE_INFO_MODEL, ""));
        vehicle.setModelId(JsonExtensionKt.getString(jSONObject, "modelId", ""));
        vehicle.setHasNavigator(JsonExtensionKt.getBoolean(jSONObject, "hasNavigator", false));
        Long l = JsonExtensionKt.getLong(jSONObject, "totalMileage", 0L);
        vehicle.setTotalMileage(l != null ? Double.valueOf(l.longValue()) : null);
        vehicle.setImperialDistance(!Intrinsics.areEqual((Object) JsonExtensionKt.getBoolean(jSONObject, "isKm", false), (Object) true));
        vehicle.setImperialTemperature(!Intrinsics.areEqual((Object) JsonExtensionKt.getBoolean(jSONObject, BaseVehicleData.DATAKEY_IS_CELSIUS, false), (Object) true));
        vehicle.setFuelLevel(JsonExtensionKt.getInt(jSONObject, "fuelBars", 0));
        vehicle.setBatteryLevel(JsonExtensionKt.getDouble(jSONObject, "batteryVoltage", null));
        vehicle.setTotalEvaluation(JsonExtensionKt.getDouble(jSONObject, "totalEvaluation", Double.valueOf(0.0d)));
        vehicle.setSoc(JsonExtensionKt.getDouble(jSONObject, "SOC", Double.valueOf(0.0d)));
        vehicle.setEngineAlarm(JsonExtensionKt.getInt(jSONObject, "engineAlarm", 0));
        vehicle.setChargesNumber(JsonExtensionKt.getInt(jSONObject, "chargesNumber", 0));
        vehicle.setLastDateForCharge(JsonExtensionKt.getDouble(jSONObject, "lastDateForCharge", Double.valueOf(0.0d)));
        vehicle.setBatteryCapacity(JsonExtensionKt.getDouble(jSONObject, "batteryCapacity", Double.valueOf(0.0d)));
        vehicle.setUpdateTimestamp(jSONObject.getLong("latestUpdate") * ((long) 1000));
        return vehicle;
    }

    private final String getImageFileData(Vehicle vehicle, Context context) {
        File vehiclePhotoFile = DataManager.INSTANCE.getVehiclePhotoFile(vehicle);
        if (vehiclePhotoFile == null) {
            return null;
        }
        return XRImageUtils.INSTANCE.encodeBitmapToBase64(XRImageUtils.createBitmapFromUri$default(XRImageUtils.INSTANCE, context, Uri.fromFile(vehiclePhotoFile), null, null, 12, null));
    }

    private final Bitmap toImageBitmap(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has("imageFileData")) {
            return null;
        }
        return XRImageUtils.INSTANCE.decodeBase64ToBitmap(jSONObject.getString("imageFileData"));
    }
}

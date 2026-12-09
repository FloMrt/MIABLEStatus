package com.piaggio.bike.data.backupdata;

import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.database.dao.VehicleDao;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.database.entities.Vehicle;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import timber.log.Timber;

/* JADX INFO: compiled from: BluetoothConnectionRestorer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/piaggio/bike/data/backupdata/BluetoothConnectionRestorer;", "", "vehicleDao", "Lcom/piaggio/bike/database/dao/VehicleDao;", "<init>", "(Lcom/piaggio/bike/database/dao/VehicleDao;)V", "restore", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BluetoothConnectionRestorer {
    private final VehicleDao vehicleDao;

    /* JADX INFO: renamed from: com.piaggio.bike.data.backupdata.BluetoothConnectionRestorer$restore$1, reason: invalid class name */
    /* JADX INFO: compiled from: BluetoothConnectionRestorer.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.backupdata.BluetoothConnectionRestorer", f = "BluetoothConnectionRestorer.kt", i = {}, l = {14}, m = "restore", n = {}, nl = {15}, s = {}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BluetoothConnectionRestorer.this.restore(this);
        }
    }

    @Inject
    public BluetoothConnectionRestorer(VehicleDao vehicleDao) {
        Intrinsics.checkNotNullParameter(vehicleDao, "vehicleDao");
        this.vehicleDao = vehicleDao;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object restore(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object allAsync = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        Object obj = null;
        if (i == 0) {
            ResultKt.throwOnFailure(allAsync);
            VehicleDao vehicleDao = this.vehicleDao;
            User currentUser = DataManager.INSTANCE.getCurrentUser();
            String id = currentUser != null ? currentUser.getId() : null;
            anonymousClass1.label = 1;
            allAsync = vehicleDao.getAllAsync(id, anonymousClass1);
            if (allAsync == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(allAsync);
        }
        Vehicle vehicle = (Vehicle) CollectionsKt.firstOrNull((List) allAsync);
        if (vehicle == null) {
            Timber.INSTANCE.d("There is no vehicle", new Object[0]);
            return Unit.INSTANCE;
        }
        String strConvertSerialNumberToBluetoothAddress = Vehicle.INSTANCE.convertSerialNumberToBluetoothAddress(vehicle.getSerial());
        for (Object obj2 : DataManager.INSTANCE.getVehicleModelList()) {
            if (Intrinsics.areEqual(((VehicleModel) obj2).getModelId(), vehicle.getModelId())) {
                obj = obj2;
                break;
            }
        }
        Intrinsics.checkNotNull(obj);
        VehicleModel vehicleModel = (VehicleModel) obj;
        Timber.INSTANCE.d("Restore bluetooth connection " + strConvertSerialNumberToBluetoothAddress + " of model " + vehicleModel.getModelId(), new Object[0]);
        if (Intrinsics.areEqual(vehicleModel.isPMP3(), Boxing.boxBoolean(true))) {
            PersistentPreferences.INSTANCE.setPmp3PairedDeviceId(strConvertSerialNumberToBluetoothAddress);
        }
        return Unit.INSTANCE;
    }
}

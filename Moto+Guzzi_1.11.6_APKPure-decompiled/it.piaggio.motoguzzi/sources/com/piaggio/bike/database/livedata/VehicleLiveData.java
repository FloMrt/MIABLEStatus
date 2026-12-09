package com.piaggio.bike.database.livedata;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.piaggio.bike.database.dao.VehicleDao;
import com.piaggio.bike.database.entities.Vehicle;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleLiveData.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fJ$\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\n0\u00072\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fR\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\n0\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/database/livedata/VehicleLiveData;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "vehicle", "Landroidx/lifecycle/LiveData;", "Lcom/piaggio/bike/database/entities/Vehicle;", "vehicleList", "", "getVehicle", "dao", "Lcom/piaggio/bike/database/dao/VehicleDao;", "vehicleSerial", "", "userId", "getAll", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehicleLiveData extends AndroidViewModel {
    private LiveData<Vehicle> vehicle;
    private LiveData<List<Vehicle>> vehicleList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VehicleLiveData(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    public final LiveData<Vehicle> getVehicle(VehicleDao dao, String vehicleSerial, String userId) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        Intrinsics.checkNotNullParameter(vehicleSerial, "vehicleSerial");
        Intrinsics.checkNotNullParameter(userId, "userId");
        if (this.vehicle == null) {
            this.vehicle = dao.getLive(vehicleSerial, userId);
        }
        LiveData<Vehicle> liveData = this.vehicle;
        if (liveData != null) {
            return liveData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vehicle");
        return null;
    }

    public final LiveData<List<Vehicle>> getAll(VehicleDao dao, String userId) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        if (this.vehicle == null) {
            this.vehicleList = dao.getAllLive(userId);
        }
        LiveData<List<Vehicle>> liveData = this.vehicleList;
        if (liveData != null) {
            return liveData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vehicleList");
        return null;
    }
}

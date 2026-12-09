package com.piaggio.bike.database.livedata;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.piaggio.bike.data.backupdata.backuper.ActivityBackuper;
import com.piaggio.bike.database.dao.ActivityDao;
import com.piaggio.bike.database.entities.Activity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityLiveData.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\"\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/database/livedata/ActivityLiveData;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", ActivityBackuper.KEY_ACTIVITY, "Landroidx/lifecycle/LiveData;", "", "Lcom/piaggio/bike/database/entities/Activity;", "last30Activities", "allTripActivities", "getAllActivities", "dao", "Lcom/piaggio/bike/database/dao/ActivityDao;", "vehicleSerial", "", "getAllTripActivities", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ActivityLiveData extends AndroidViewModel {
    private LiveData<List<Activity>> activities;
    private LiveData<List<Activity>> allTripActivities;
    private LiveData<List<Activity>> last30Activities;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityLiveData(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    public final LiveData<List<Activity>> getAllActivities(ActivityDao dao, String vehicleSerial) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        Intrinsics.checkNotNullParameter(vehicleSerial, "vehicleSerial");
        if (this.activities == null) {
            this.activities = dao.getAllByVehicle(vehicleSerial);
        }
        LiveData<List<Activity>> liveData = this.activities;
        if (liveData != null) {
            return liveData;
        }
        Intrinsics.throwUninitializedPropertyAccessException(ActivityBackuper.KEY_ACTIVITY);
        return null;
    }

    public final LiveData<List<Activity>> getAllTripActivities(ActivityDao dao, String vehicleSerial) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        Intrinsics.checkNotNullParameter(vehicleSerial, "vehicleSerial");
        if (this.allTripActivities == null) {
            this.allTripActivities = dao.getAllOfType(vehicleSerial, Activity.Type.TRIP);
        }
        LiveData<List<Activity>> liveData = this.allTripActivities;
        if (liveData != null) {
            return liveData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("allTripActivities");
        return null;
    }
}

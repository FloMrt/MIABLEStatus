package com.piaggio.bike.database.livedata;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.piaggio.bike.database.dao.ReminderWithVehicleDao;
import com.piaggio.bike.database.entities.ReminderWithVehicle;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: ReminderViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r¨\u0006\u000e"}, d2 = {"Lcom/piaggio/bike/database/livedata/ReminderViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "getRemindersFlow", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/piaggio/bike/database/entities/ReminderWithVehicle;", "dao", "Lcom/piaggio/bike/database/dao/ReminderWithVehicleDao;", "userId", "", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReminderViewModel extends AndroidViewModel {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReminderViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    public final Flow<List<ReminderWithVehicle>> getRemindersFlow(ReminderWithVehicleDao dao, String userId) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        return FlowKt.transformLatest(dao.observeAllFlow(userId), new ReminderViewModel$getRemindersFlow$$inlined$flatMapLatest$1(null, dao, userId));
    }
}

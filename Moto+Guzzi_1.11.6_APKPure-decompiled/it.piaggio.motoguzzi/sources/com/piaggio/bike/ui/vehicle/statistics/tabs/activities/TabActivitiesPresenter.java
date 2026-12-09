package com.piaggio.bike.ui.vehicle.statistics.tabs.activities;

import androidx.lifecycle.ViewModelProvider;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.database.AppDatabase;
import com.piaggio.bike.database.entities.Activity;
import com.piaggio.bike.database.livedata.ActivityLiveData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TabActivitiesPresenter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/TabActivitiesPresenter;", "", ViewHierarchyConstants.VIEW_KEY, "Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/TabActivitiesFragment;", "<init>", "(Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/TabActivitiesFragment;)V", "activityProvider", "Lcom/piaggio/bike/database/livedata/ActivityLiveData;", "start", "", "updateActivities", "tripActivityList", "", "Lcom/piaggio/bike/database/entities/Activity;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TabActivitiesPresenter {
    private final ActivityLiveData activityProvider;
    private final TabActivitiesFragment view;

    public TabActivitiesPresenter(TabActivitiesFragment view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        this.activityProvider = (ActivityLiveData) new ViewModelProvider(view).get(ActivityLiveData.class);
    }

    public final void start() {
        String associatedVehicleSerial = DataManager.INSTANCE.getAssociatedVehicleSerial();
        if (associatedVehicleSerial == null) {
            associatedVehicleSerial = "";
        }
        this.activityProvider.getAllActivities(AppDatabase.INSTANCE.getINSTANCE().activity(), associatedVehicleSerial).observe(this.view.getViewLifecycleOwner(), new TabActivitiesPresenter$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.piaggio.bike.ui.vehicle.statistics.tabs.activities.TabActivitiesPresenter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TabActivitiesPresenter.start$lambda$0(this.f$0, (List) obj);
            }
        }));
        this.view.setupViews();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit start$lambda$0(TabActivitiesPresenter tabActivitiesPresenter, List list) {
        Intrinsics.checkNotNull(list);
        tabActivitiesPresenter.updateActivities(list);
        return Unit.INSTANCE;
    }

    private final void updateActivities(List<Activity> tripActivityList) {
        this.view.updateActivities(tripActivityList);
    }
}

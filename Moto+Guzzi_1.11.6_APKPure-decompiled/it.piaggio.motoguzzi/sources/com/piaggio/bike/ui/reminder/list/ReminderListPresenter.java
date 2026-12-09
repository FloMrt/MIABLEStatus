package com.piaggio.bike.ui.reminder.list;

import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.piaggio.bike.R;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.database.AppDatabase;
import com.piaggio.bike.database.dao.ReminderWithVehicleDao;
import com.piaggio.bike.database.dao.VehicleDao;
import com.piaggio.bike.database.entities.Reminder;
import com.piaggio.bike.database.entities.ReminderWithVehicle;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.database.entities.Vehicle;
import com.piaggio.bike.database.livedata.ReminderViewModel;
import com.piaggio.bike.ui.reminder.adapters.Header;
import com.piaggio.bike.ui.reminder.adapters.Item;
import com.piaggio.bike.ui.reminder.adapters.ItemEmpty;
import com.piaggio.bike.ui.reminder.adapters.ItemLock;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import timber.log.Timber;

/* JADX INFO: compiled from: ReminderListPresenter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0013J\u0006\u0010\u0015\u001a\u00020\u0013J\u000e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0013J\u0016\u0010\u001a\u001a\u00020\u00132\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\u0006\u0010\u001c\u001a\u00020\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/piaggio/bike/ui/reminder/list/ReminderListPresenter;", "", ViewHierarchyConstants.VIEW_KEY, "Lcom/piaggio/bike/ui/reminder/list/ReminderListFragment;", "<init>", "(Lcom/piaggio/bike/ui/reminder/list/ReminderListFragment;)V", "nextRemindersHeader", "Lcom/piaggio/bike/ui/reminder/adapters/Header;", "expiredRemindersHeader", "nextRemindersEmpty", "Lcom/piaggio/bike/ui/reminder/adapters/ItemEmpty;", "expiredRemindersEmpty", "reminderDataProvider", "Lcom/piaggio/bike/database/livedata/ReminderViewModel;", "reminderLiveData", "Landroidx/lifecycle/LiveData;", "", "Lcom/piaggio/bike/database/entities/ReminderWithVehicle;", "start", "", "stop", "onNewReminderClick", "onReminderClick", "reminder", "Lcom/piaggio/bike/database/entities/Reminder;", "onServiceReminderClick", "updateList", "reminderList", "vehiclesNotExist", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReminderListPresenter {
    private final ItemEmpty expiredRemindersEmpty;
    private final Header expiredRemindersHeader;
    private final ItemEmpty nextRemindersEmpty;
    private final Header nextRemindersHeader;
    private ReminderViewModel reminderDataProvider;
    private LiveData<List<ReminderWithVehicle>> reminderLiveData;
    private final ReminderListFragment view;

    public final void stop() {
    }

    public ReminderListPresenter(ReminderListFragment view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        String string = view.getString(R.string.reminder_list_next_reminder_list_header);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.nextRemindersHeader = new Header(string);
        String string2 = view.getString(R.string.reminder_list_expired_reminder_list_header);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.expiredRemindersHeader = new Header(string2);
        String string3 = view.getString(R.string.reminder_list_no_pending_content_label);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.nextRemindersEmpty = new ItemEmpty(string3);
        String string4 = view.getString(R.string.reminder_list_no_delivered_content_label);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        this.expiredRemindersEmpty = new ItemEmpty(string4);
    }

    public final void start() {
        ReminderViewModel reminderViewModel = (ReminderViewModel) new ViewModelProvider(this.view).get(ReminderViewModel.class);
        this.reminderDataProvider = reminderViewModel;
        LiveData<List<ReminderWithVehicle>> liveData = null;
        if (reminderViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reminderDataProvider");
            reminderViewModel = null;
        }
        ReminderWithVehicleDao reminderWithVehicleDaoReminderWithVehicle = AppDatabase.INSTANCE.getINSTANCE().reminderWithVehicle();
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        LiveData<List<ReminderWithVehicle>> liveDataAsLiveData$default = FlowLiveDataConversions.asLiveData$default(reminderViewModel.getRemindersFlow(reminderWithVehicleDaoReminderWithVehicle, currentUser != null ? currentUser.getId() : null), (CoroutineContext) null, 0L, 3, (Object) null);
        this.reminderLiveData = liveDataAsLiveData$default;
        if (liveDataAsLiveData$default == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reminderLiveData");
        } else {
            liveData = liveDataAsLiveData$default;
        }
        liveData.observe(this.view.getViewLifecycleOwner(), new ReminderListPresenter$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.piaggio.bike.ui.reminder.list.ReminderListPresenter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReminderListPresenter.start$lambda$0(this.f$0, (List) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit start$lambda$0(ReminderListPresenter reminderListPresenter, List list) {
        Intrinsics.checkNotNull(list);
        reminderListPresenter.updateList(list);
        return Unit.INSTANCE;
    }

    public final void onNewReminderClick() {
        Timber.INSTANCE.d("onNewReminderClick", new Object[0]);
        ReminderListFragment.Listener mListener = this.view.getMListener();
        if (mListener != null) {
            mListener.onNewReminderClick();
        }
    }

    public final void onReminderClick(Reminder reminder) {
        Intrinsics.checkNotNullParameter(reminder, "reminder");
        Timber.INSTANCE.d("onReminderClick", new Object[0]);
        ReminderListFragment.Listener mListener = this.view.getMListener();
        if (mListener != null) {
            mListener.onReminderClick(reminder);
        }
    }

    public final void onServiceReminderClick() {
        Timber.INSTANCE.d("onServiceReminderClick", new Object[0]);
        ReminderListFragment.Listener mListener = this.view.getMListener();
        if (mListener != null) {
            mListener.onServiceReminderClick();
        }
    }

    private final void updateList(List<ReminderWithVehicle> reminderList) {
        String str;
        boolean z;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (ReminderWithVehicle reminderWithVehicle : reminderList) {
            Item item = new Item(reminderWithVehicle.getReminder(), reminderWithVehicle.getVehicleName());
            if (item.getReminder().isExpired()) {
                arrayList2.add(item);
            } else {
                arrayList.add(item);
            }
        }
        Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        if (associatedVehicle != null && associatedVehicleModel != null && associatedVehicleModel.getTotalMileageFromOdometer()) {
            Double kilometersToNextService = DataManager.INSTANCE.getVehicleDataManager().getKilometersToNextService(associatedVehicle, associatedVehicleModel);
            double dDistanceFromMetricToCurrentUnit = DataManager.INSTANCE.getVehicleDataManager().distanceFromMetricToCurrentUnit(kilometersToNextService != null ? kilometersToNextService.doubleValue() : 0.0d);
            if (dDistanceFromMetricToCurrentUnit > 0.0d) {
                str = MathKt.roundToInt(dDistanceFromMetricToCurrentUnit) + " " + DataManager.INSTANCE.getVehicleDataManager().getDistanceUnit().getSymbol();
                z = false;
            } else {
                str = "0 " + DataManager.INSTANCE.getVehicleDataManager().getDistanceUnit().getSymbol();
                z = true;
            }
            String str2 = str;
            boolean z2 = z;
            int i = R.drawable.ic_maintenance;
            String string = this.view.getString(R.string.reminder_service_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String name = associatedVehicle.getName();
            if (name == null) {
                name = "";
            }
            arrayList.add(new ItemLock(i, string, name, str2, z2));
        }
        this.view.updateList$app_motoguzziRelease(this.nextRemindersHeader, this.nextRemindersEmpty, arrayList, this.expiredRemindersHeader, this.expiredRemindersEmpty, arrayList2);
    }

    public final boolean vehiclesNotExist() {
        VehicleDao vehicleDaoVehicle = AppDatabase.INSTANCE.getINSTANCE().vehicle();
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        return vehicleDaoVehicle.getAll(currentUser != null ? currentUser.getId() : null).isEmpty();
    }
}

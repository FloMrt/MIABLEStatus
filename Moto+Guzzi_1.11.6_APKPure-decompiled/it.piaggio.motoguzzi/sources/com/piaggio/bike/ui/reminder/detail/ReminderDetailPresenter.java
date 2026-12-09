package com.piaggio.bike.ui.reminder.detail;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.gigya.android.sdk.ui.plugin.GigyaPluginEvent;
import com.piaggio.bike.R;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.service.VehicleService;
import com.piaggio.bike.database.AppDatabase;
import com.piaggio.bike.database.dao.VehicleDao;
import com.piaggio.bike.database.entities.Reminder;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.database.entities.Vehicle;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReminderDetailPresenter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u000eJ\u0006\u0010(\u001a\u00020&J\u0006\u0010)\u001a\u00020&J\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00170+J\b\u0010,\u001a\u0004\u0018\u00010-J\u001c\u0010.\u001a\u0004\u0018\u00010\u00172\b\u0010/\u001a\u0004\u0018\u00010-2\b\u00100\u001a\u0004\u0018\u00010-J\u0017\u00101\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u00010\u001d¢\u0006\u0002\u00104J\u001e\u00105\u001a\u00020&2\u0006\u00106\u001a\u00020-2\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020-J\u0006\u0010:\u001a\u00020&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010@FX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R(\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u000f\u001a\u0004\u0018\u00010\u0017@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u000f\u001a\u0004\u0018\u00010\u001d@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailPresenter;", "", ViewHierarchyConstants.VIEW_KEY, "Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailFragment;", "<init>", "(Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailFragment;)V", "reminderTypeList", "", "Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailFragment$Item;", "getReminderTypeList", "()[Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailFragment$Item;", "reminderTypeList$delegate", "Lkotlin/Lazy;", "mReminder", "Lcom/piaggio/bike/database/entities/Reminder;", "value", "", "mEventTime", "getMEventTime", "()Ljava/lang/Long;", "setMEventTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "Lcom/piaggio/bike/database/entities/Vehicle;", "mSelectedVehicle", "getMSelectedVehicle", "()Lcom/piaggio/bike/database/entities/Vehicle;", "setMSelectedVehicle", "(Lcom/piaggio/bike/database/entities/Vehicle;)V", "Lcom/piaggio/bike/database/entities/Reminder$Type;", "mSelectedEventType", "getMSelectedEventType", "()Lcom/piaggio/bike/database/entities/Reminder$Type;", "setMSelectedEventType", "(Lcom/piaggio/bike/database/entities/Reminder$Type;)V", "mEventTimeFormatter", "Ljava/text/SimpleDateFormat;", "start", "", "reminder", "updateView", "stop", "getVehicleList", "", "getCurrentUserId", "", "getVehicle", VehicleService.EXTRA_VEHICLE_SERIAL, "userId", "getReminderTypePosition", "", "reminderType", "(Lcom/piaggio/bike/database/entities/Reminder$Type;)Ljava/lang/Integer;", "actionSaveReminder", GigyaPluginEvent.EVENT_NAME, "eventDone", "", "note", "actionDeleteReminder", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReminderDetailPresenter {
    private Long mEventTime;
    private final SimpleDateFormat mEventTimeFormatter;
    private Reminder mReminder;
    private Reminder.Type mSelectedEventType;
    private Vehicle mSelectedVehicle;

    /* JADX INFO: renamed from: reminderTypeList$delegate, reason: from kotlin metadata */
    private final Lazy reminderTypeList;
    private final ReminderDetailFragment view;

    public final void stop() {
    }

    public ReminderDetailPresenter(ReminderDetailFragment view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        this.reminderTypeList = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.ui.reminder.detail.ReminderDetailPresenter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReminderDetailPresenter.reminderTypeList_delegate$lambda$0(this.f$0);
            }
        });
        this.mEventTimeFormatter = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());
    }

    public final ReminderDetailFragment.Item[] getReminderTypeList() {
        return (ReminderDetailFragment.Item[]) this.reminderTypeList.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReminderDetailFragment.Item[] reminderTypeList_delegate$lambda$0(ReminderDetailPresenter reminderDetailPresenter) {
        int i = R.drawable.ic_insurance;
        String string = reminderDetailPresenter.view.getString(R.string.reminder_type_insurance);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int i2 = R.drawable.ic_maintenance;
        String string2 = reminderDetailPresenter.view.getString(R.string.reminder_type_maintenance);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        int i3 = R.drawable.ic_tax;
        String string3 = reminderDetailPresenter.view.getString(R.string.reminder_type_tax);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        int i4 = R.drawable.ic_other;
        String string4 = reminderDetailPresenter.view.getString(R.string.reminder_type_other);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return new ReminderDetailFragment.Item[]{new ReminderDetailFragment.Item(i, string, Reminder.Type.INSURANCE), new ReminderDetailFragment.Item(i2, string2, Reminder.Type.MAINTENANCE), new ReminderDetailFragment.Item(i3, string3, Reminder.Type.TAX), new ReminderDetailFragment.Item(i4, string4, Reminder.Type.OTHER)};
    }

    public final Long getMEventTime() {
        return this.mEventTime;
    }

    public final void setMEventTime(Long l) {
        this.mEventTime = l;
        if (l != null) {
            ReminderDetailFragment reminderDetailFragment = this.view;
            SimpleDateFormat simpleDateFormat = this.mEventTimeFormatter;
            Date date = new Date();
            date.setTime(l.longValue());
            Unit unit = Unit.INSTANCE;
            reminderDetailFragment.onUpdateDueDate(simpleDateFormat.format(date));
        }
    }

    public final Vehicle getMSelectedVehicle() {
        return this.mSelectedVehicle;
    }

    public final void setMSelectedVehicle(Vehicle vehicle) {
        this.mSelectedVehicle = vehicle;
        this.view.onUpdateSelectedVehicleName(vehicle != null ? vehicle.getName() : null);
    }

    public final Reminder.Type getMSelectedEventType() {
        return this.mSelectedEventType;
    }

    public final void setMSelectedEventType(Reminder.Type type) {
        this.mSelectedEventType = type;
        this.view.onUpdateReminderTypePosition(getReminderTypePosition(type));
    }

    public final void start(Reminder reminder) {
        this.mReminder = reminder;
    }

    public final void updateView() {
        ReminderDetailFragment reminderDetailFragment = this.view;
        Reminder reminder = this.mReminder;
        reminderDetailFragment.onUpdateName(reminder != null ? reminder.getName() : null);
        ReminderDetailFragment reminderDetailFragment2 = this.view;
        Reminder reminder2 = this.mReminder;
        reminderDetailFragment2.onUpdateNotes(reminder2 != null ? reminder2.getNotes() : null);
        ReminderDetailFragment reminderDetailFragment3 = this.view;
        Reminder reminder3 = this.mReminder;
        reminderDetailFragment3.onUpdateDoneSwitch(reminder3 != null ? Boolean.valueOf(reminder3.getDone()) : null);
        Reminder reminder4 = this.mReminder;
        setMEventTime(reminder4 != null ? reminder4.getDueDate() : null);
        Reminder reminder5 = this.mReminder;
        String vehicleId = reminder5 != null ? reminder5.getVehicleId() : null;
        Reminder reminder6 = this.mReminder;
        setMSelectedVehicle(getVehicle(vehicleId, reminder6 != null ? reminder6.getUserId() : null));
        Reminder reminder7 = this.mReminder;
        setMSelectedEventType(reminder7 != null ? reminder7.getType() : null);
    }

    public final List<Vehicle> getVehicleList() {
        VehicleDao vehicleDaoVehicle = AppDatabase.INSTANCE.getINSTANCE().vehicle();
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        return vehicleDaoVehicle.getAll(currentUser != null ? currentUser.getId() : null);
    }

    public final String getCurrentUserId() {
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        if (currentUser != null) {
            return currentUser.getId();
        }
        return null;
    }

    public final Vehicle getVehicle(String serial, String userId) {
        return AppDatabase.INSTANCE.getINSTANCE().vehicle().get(serial, userId);
    }

    public final Integer getReminderTypePosition(Reminder.Type reminderType) {
        ReminderDetailFragment.Item[] reminderTypeList = getReminderTypeList();
        int length = reminderTypeList.length;
        for (int i = 0; i < length; i++) {
            if (reminderTypeList[i].getType() == reminderType) {
                return Integer.valueOf(i);
            }
        }
        return null;
    }

    public final void actionSaveReminder(String eventName, boolean eventDone, String note) {
        String currentUserId;
        Reminder.Type type;
        Long l;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(note, "note");
        Vehicle vehicle = this.mSelectedVehicle;
        if (vehicle == null || (currentUserId = getCurrentUserId()) == null || (type = this.mSelectedEventType) == null || (l = this.mEventTime) == null) {
            return;
        }
        l.longValue();
        Reminder reminder = this.mReminder;
        if (reminder != null) {
            reminder.setVehicleId(vehicle.getSerial());
            reminder.setType(type);
        } else {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            reminder = new Reminder(string, vehicle.getSerial(), currentUserId, type);
        }
        reminder.setDueDate(l);
        reminder.setName(eventName);
        reminder.setDone(eventDone);
        reminder.setType(type);
        reminder.setNotes(note);
        DataManager.INSTANCE.insertOrUpdateReminder(reminder, vehicle);
        ReminderDetailFragment.Listener listener = this.view.getListener();
        if (listener != null) {
            listener.onReminderSaved();
        }
    }

    public final void actionDeleteReminder() {
        Reminder reminder = this.mReminder;
        if (reminder != null) {
            DataManager.INSTANCE.deleteReminder(reminder);
            ReminderDetailFragment.Listener listener = this.view.getListener();
            if (listener != null) {
                listener.onReminderDeleted();
            }
        }
    }
}

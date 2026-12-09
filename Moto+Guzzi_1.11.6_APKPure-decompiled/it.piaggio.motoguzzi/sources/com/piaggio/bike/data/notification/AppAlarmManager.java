package com.piaggio.bike.data.notification;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.appdoit.utils.resources.XRResourcesUtils;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.here.posclient.PositionEstimate;
import com.piaggio.bike.R;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.entities.AutoReminder;
import com.piaggio.bike.data.entities.Country;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.database.entities.Reminder;
import com.piaggio.bike.database.entities.Vehicle;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: AppAlarmManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/piaggio/bike/data/notification/AppAlarmManager;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", SDKConstants.PARAM_INTENT, "Landroid/content/Intent;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppAlarmManager extends BroadcastReceiver {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<Gson> mMapper$delegate = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.data.notification.AppAlarmManager$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AppAlarmManager.mMapper_delegate$lambda$0();
        }
    });
    private static final String TAG = AppAlarmManager.class.getName();
    private static final String EXTRA_REMINDER_ID = "reminderId";
    private static final String EXTRA_REMINDER_TITLE = "reminderTitle";
    private static final String EXTRA_REMINDER_DESCRIPTION = "reminderDescription";
    private static final String EXTRA_REMINDER_FULL_DESCRIPTION = "reminderFullDescription";

    /* JADX INFO: compiled from: AppAlarmManager.kt */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\fJ\u0016\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\"\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ*\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0#2\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0%H\u0002J\u001e\u0010&\u001a\u00020\u00122\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\f0%2\u0006\u0010(\u001a\u00020\fH\u0002J\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010\u0013\u001a\u00020\u0014R#\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\n \u0006*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/piaggio/bike/data/notification/AppAlarmManager$Companion;", "", "<init>", "()V", "mMapper", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "getMMapper", "()Lcom/google/gson/Gson;", "mMapper$delegate", "Lkotlin/Lazy;", "TAG", "", "EXTRA_REMINDER_ID", "EXTRA_REMINDER_TITLE", "EXTRA_REMINDER_DESCRIPTION", "EXTRA_REMINDER_FULL_DESCRIPTION", "setReminderAlarm", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "reminder", "Lcom/piaggio/bike/database/entities/Reminder;", "vehicleName", "deleteReminderAlarm", "tryToScheduleAutoReminders", "associatedVehicle", "Lcom/piaggio/bike/database/entities/Vehicle;", "userCountryCode", "Lcom/piaggio/bike/data/entities/Country;", "tryToScheduleReminder", "autoReminder", "Lcom/piaggio/bike/data/entities/AutoReminder;", "vehicle", "getAutoReminderList", "", "getScheduledAutoReminderIdSet", "", "saveScheduledAutoReminderId", "currentSet", "autoReminderId", "checkAlarmPermission", "", "alarmManager", "Landroid/app/AlarmManager;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final Gson getMMapper() {
            return (Gson) AppAlarmManager.mMapper$delegate.getValue();
        }

        public final void setReminderAlarm(Context context, Reminder reminder, String vehicleName) {
            Long dueDate;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(reminder, "reminder");
            Intrinsics.checkNotNullParameter(vehicleName, "vehicleName");
            Object systemService = context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
            AlarmManager alarmManager = (AlarmManager) systemService;
            if (!checkAlarmPermission(alarmManager, context) || (dueDate = reminder.getDueDate()) == null) {
                return;
            }
            long jLongValue = dueDate.longValue();
            String str = SimpleDateFormat.getDateTimeInstance(0, 0).format(dueDate);
            String name = reminder.getName();
            String notes = reminder.getNotes();
            Intent intent = new Intent(context, (Class<?>) AppAlarmManager.class);
            intent.putExtra(AppAlarmManager.EXTRA_REMINDER_ID, reminder.getId());
            intent.putExtra(AppAlarmManager.EXTRA_REMINDER_TITLE, vehicleName);
            intent.putExtra(AppAlarmManager.EXTRA_REMINDER_DESCRIPTION, name);
            intent.putExtra(AppAlarmManager.EXTRA_REMINDER_FULL_DESCRIPTION, notes);
            intent.setData(Uri.parse("myalarms://" + reminder.getId()));
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 222, intent, 201326592);
            Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
            alarmManager.cancel(broadcast);
            alarmManager.setExact(0, jLongValue, broadcast);
            Timber.INSTANCE.d("setReminderAlarm at " + str, new Object[0]);
        }

        public final void deleteReminderAlarm(Context context, Reminder reminder) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(reminder, "reminder");
            Intent intent = new Intent(context, (Class<?>) AppAlarmManager.class);
            intent.setData(Uri.parse("myalarms://" + reminder.getId()));
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 222, intent, 201326592);
            Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
            Object systemService = context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
            ((AlarmManager) systemService).cancel(broadcast);
            Log.d(AppAlarmManager.TAG, "cancelReminderAlarm");
        }

        public final void tryToScheduleAutoReminders(Context context, Vehicle associatedVehicle, Country userCountryCode) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (associatedVehicle == null) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AppAlarmManager$Companion$tryToScheduleAutoReminders$1(context, associatedVehicle, userCountryCode, null), 3, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void tryToScheduleReminder(Context context, AutoReminder autoReminder, Vehicle vehicle, Country userCountryCode) {
            Set<String> scheduledAutoReminderIdSet = getScheduledAutoReminderIdSet();
            if (scheduledAutoReminderIdSet.contains(autoReminder.getId())) {
                return;
            }
            List<String> vehicleModelIds = autoReminder.getVehicleModelIds();
            if (vehicleModelIds == null || CollectionsKt.contains(vehicleModelIds, vehicle.getModelId())) {
                List<String> countryFilterList = autoReminder.getCountryFilterList();
                if (countryFilterList != null) {
                    if (!CollectionsKt.contains(countryFilterList, userCountryCode != null ? userCountryCode.getCode() : null)) {
                        return;
                    }
                }
                Log.d(AppAlarmManager.TAG, "MinMileage " + autoReminder.getMinMileage() + ", totalMileage: " + vehicle.getTotalMileage());
                Integer minMileage = autoReminder.getMinMileage();
                if (minMileage != null) {
                    int iIntValue = minMileage.intValue();
                    Double totalMileage = vehicle.getTotalMileage();
                    if (iIntValue > (totalMileage != null ? (int) totalMileage.doubleValue() : 0)) {
                        return;
                    }
                }
                Reminder reminder = new Reminder(autoReminder.getId(), vehicle.getSerial(), vehicle.getUserId(), Reminder.Type.valueOf(autoReminder.getType()));
                reminder.setName(XRResourcesUtils.INSTANCE.getStringResourceByName(context, autoReminder.getName(), ""));
                reminder.setNotes(XRResourcesUtils.INSTANCE.getStringResourceByName(context, autoReminder.getNotes(), ""));
                reminder.setDueDate(Long.valueOf(autoReminder.calculateDueDate()));
                DataManager.INSTANCE.insertOrIgnoreReminder(reminder, vehicle);
                AppAlarmManager.INSTANCE.saveScheduledAutoReminderId(scheduledAutoReminderIdSet, autoReminder.getId());
            }
        }

        public final List<AutoReminder> getAutoReminderList(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(R.raw.auto_reminders);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
            Reader inputStreamReader = new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                String text = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                Gson mMapper = getMMapper();
                Intrinsics.checkNotNullExpressionValue(mMapper, "<get-mMapper>(...)");
                Object objFromJson = mMapper.fromJson(text, new TypeToken<List<? extends AutoReminder>>() { // from class: com.piaggio.bike.data.notification.AppAlarmManager$Companion$getAutoReminderList$$inlined$fromJson$1
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                return (List) objFromJson;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        }

        private final Set<String> getScheduledAutoReminderIdSet() {
            return PersistentPreferences.INSTANCE.getScheduledAutoReminderIdList();
        }

        private final void saveScheduledAutoReminderId(Set<String> currentSet, String autoReminderId) {
            currentSet.add(autoReminderId);
            PersistentPreferences.INSTANCE.setScheduledAutoReminderIdList(currentSet);
        }

        public final boolean checkAlarmPermission(AlarmManager alarmManager, Context context) {
            Intrinsics.checkNotNullParameter(alarmManager, "alarmManager");
            Intrinsics.checkNotNullParameter(context, "context");
            if (Build.VERSION.SDK_INT < 31 || alarmManager.canScheduleExactAlarms()) {
                return true;
            }
            Intent intent = new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
            intent.setFlags(PositionEstimate.Value.GNSS_QUALITY);
            context.startActivity(intent);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Gson mMapper_delegate$lambda$0() {
        return new GsonBuilder().create();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String stringExtra;
        String stringExtra2;
        Log.d(TAG, "onReceive");
        if (context == null) {
            return;
        }
        String stringExtra3 = intent != null ? intent.getStringExtra(EXTRA_REMINDER_ID) : null;
        String str = "";
        if (intent == null || (stringExtra = intent.getStringExtra(EXTRA_REMINDER_TITLE)) == null) {
            stringExtra = "";
        }
        if (intent != null && (stringExtra2 = intent.getStringExtra(EXTRA_REMINDER_DESCRIPTION)) != null) {
            str = stringExtra2;
        }
        String stringExtra4 = intent != null ? intent.getStringExtra(EXTRA_REMINDER_FULL_DESCRIPTION) : null;
        if (stringExtra3 != null) {
            AppNotificationManager.INSTANCE.showReminderNotification(context, stringExtra, str, stringExtra4);
        }
    }
}

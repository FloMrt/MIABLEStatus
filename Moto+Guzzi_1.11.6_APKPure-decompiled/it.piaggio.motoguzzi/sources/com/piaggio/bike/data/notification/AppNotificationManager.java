package com.piaggio.bike.data.notification;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.media.RingtoneManager;
import androidx.collection.ArrayMap;
import androidx.core.app.NotificationCompat;
import com.appdoit.utils.date.XRDateUtils;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.RemoteMessage;
import com.onesignal.location.internal.common.LocationConstants;
import com.piaggio.bike.R;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.data.sos.model.SosNotification;
import com.piaggio.bike.ui.splash.SplashActivity;
import com.piaggio.bike.utils.extension.ContextExtensionKt;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: AppNotificationManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 J\u0010\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#H\u0007J*\u0010$\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#2\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00052\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0005J\u0016\u0010(\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#2\u0006\u0010)\u001a\u00020*J\f\u0010+\u001a\u00020\u0005*\u00020*H\u0002J\u000e\u0010,\u001a\u0004\u0018\u00010\u0005*\u00020*H\u0002J\u0018\u0010-\u001a\u0004\u0018\u00010\u0005*\u00020*2\b\u0010.\u001a\u0004\u0018\u00010/H\u0002J(\u00100\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u00101\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001a¨\u00064"}, d2 = {"Lcom/piaggio/bike/data/notification/AppNotificationManager;", "", "<init>", "()V", "CHANNEL_ID_FCM", "", "CHANNEL_NAME_FCM", "CHANNEL_DESCRIPTION_FCM", "CHANNEL_ID_FIND_MY_BIKE", "CHANNEL_NAME_FIND_MY_BIKE", "CHANNEL_DESCRIPTION_FIND_MY_BIKE", "CHANNEL_ID_REMINDER", "CHANNEL_NAME_REMINDER", "CHANNEL_DESCRIPTION_REMINDER", "CHANNEL_ID_SOS", "CHANNEL_NAME_SOS", "CHANNEL_DESCRIPTION_SOS", "NOTIFICATION_ID_FIND_MY_BIKE", "", "HYBRIS_EXTRA_TRACKING_URL", AppNotificationManager.EXTRA_FROM_NOTIFICATION_SERVICE, AppNotificationManager.EXTRA_TRACKING_URL, AppNotificationManager.EXTRA_SOS_NOTIFICATION, "notifyIdGenerator", "Ljava/util/concurrent/atomic/AtomicInteger;", "getNotifyIdGenerator", "()Ljava/util/concurrent/atomic/AtomicInteger;", "notifyIdGenerator$delegate", "Lkotlin/Lazy;", "createNotificationChannels", "", "notificationManager", "Landroid/app/NotificationManager;", "showFindMyBikeNotification", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "showReminderNotification", "title", "description", "fullDescription", "showFcmNotification", "remoteMessage", "Lcom/google/firebase/messaging/RemoteMessage;", "getTrackingUrl", "getTitle", "getBody", "sosNotification", "Lcom/piaggio/bike/data/sos/model/SosNotification;", "createNotificationChannel", "channelId", "channelName", "channelDescription", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppNotificationManager {
    private static final String CHANNEL_DESCRIPTION_FCM = "FCM notification";
    private static final String CHANNEL_DESCRIPTION_FIND_MY_BIKE = "Find My Bike Notification";
    private static final String CHANNEL_DESCRIPTION_REMINDER = "Reminder Notification";
    public static final String CHANNEL_DESCRIPTION_SOS = "SOS notifications";
    private static final String CHANNEL_ID_FCM = "idMain";
    private static final String CHANNEL_ID_FIND_MY_BIKE = "findMyBikeNotificationChannelId";
    private static final String CHANNEL_ID_REMINDER = "reminderNotificationChannelId";
    public static final String CHANNEL_ID_SOS = "sosNotificationChannelId";
    private static final String CHANNEL_NAME_FCM = "FCM notification";
    private static final String CHANNEL_NAME_FIND_MY_BIKE = "Find My Bike";
    private static final String CHANNEL_NAME_REMINDER = "Reminder";
    public static final String CHANNEL_NAME_SOS = "SOS";
    public static final String EXTRA_FROM_NOTIFICATION_SERVICE = "EXTRA_FROM_NOTIFICATION_SERVICE";
    public static final String EXTRA_SOS_NOTIFICATION = "EXTRA_SOS_NOTIFICATION";
    public static final String EXTRA_TRACKING_URL = "EXTRA_TRACKING_URL";
    private static final String HYBRIS_EXTRA_TRACKING_URL = "trackingURL";
    private static final int NOTIFICATION_ID_FIND_MY_BIKE = 20;
    public static final AppNotificationManager INSTANCE = new AppNotificationManager();

    /* JADX INFO: renamed from: notifyIdGenerator$delegate, reason: from kotlin metadata */
    private static final Lazy notifyIdGenerator = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.data.notification.AppNotificationManager$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AppNotificationManager.notifyIdGenerator_delegate$lambda$0();
        }
    });

    private AppNotificationManager() {
    }

    private final AtomicInteger getNotifyIdGenerator() {
        return (AtomicInteger) notifyIdGenerator.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AtomicInteger notifyIdGenerator_delegate$lambda$0() {
        return new AtomicInteger(0);
    }

    public final void createNotificationChannels(NotificationManager notificationManager) {
        Intrinsics.checkNotNullParameter(notificationManager, "notificationManager");
        createNotificationChannel(notificationManager, CHANNEL_ID_FCM, "FCM notification", "FCM notification");
        createNotificationChannel(notificationManager, CHANNEL_ID_REMINDER, CHANNEL_NAME_REMINDER, CHANNEL_DESCRIPTION_REMINDER);
        createNotificationChannel(notificationManager, CHANNEL_ID_FIND_MY_BIKE, CHANNEL_NAME_FIND_MY_BIKE, CHANNEL_DESCRIPTION_FIND_MY_BIKE);
        createNotificationChannel(notificationManager, CHANNEL_ID_SOS, CHANNEL_NAME_SOS, CHANNEL_DESCRIPTION_SOS);
    }

    public final void showFindMyBikeNotification(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (PersistentPreferences.INSTANCE.getNotificationFindMyBikeEnabled() && ContextExtensionKt.isPermissionGranted(context, LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING)) {
            LocationServices.getFusedLocationProviderClient(context).getLastLocation().addOnCompleteListener(new OnCompleteListener() { // from class: com.piaggio.bike.data.notification.AppNotificationManager$$ExternalSyntheticLambda0
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    AppNotificationManager.showFindMyBikeNotification$lambda$0(context, task);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showFindMyBikeNotification$lambda$0(Context context, Task task) {
        Location location;
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isSuccessful() && (location = (Location) task.getResult()) != null) {
            double latitude = location.getLatitude();
            Location location2 = (Location) task.getResult();
            if (location2 != null) {
                double longitude = location2.getLongitude();
                Timber.INSTANCE.d("Position acquired: " + latitude + " - " + longitude, new Object[0]);
                PersistentPreferences.INSTANCE.setLastPositionLatitude(latitude);
                PersistentPreferences.INSTANCE.setLastPositionLongitude(longitude);
                PersistentPreferences.INSTANCE.setLastPositionTimeMillis(System.currentTimeMillis());
                Date date = new Date();
                date.setTime(System.currentTimeMillis());
                String dateHour = XRDateUtils.INSTANCE.formatDateHour(date);
                NotificationManager notificationManager = ContextExtensionKt.getNotificationManager(context);
                NotificationCompat.Builder category = new NotificationCompat.Builder(context, CHANNEL_ID_FIND_MY_BIKE).setSmallIcon(R.drawable.ic_stat_notify).setContentTitle(context.getString(R.string.find_my_vespa_notification_saved_parking_title)).setContentText(context.getString(R.string.find_my_vespa_notification_saved_parking_message, dateHour)).setSound(RingtoneManager.getDefaultUri(2)).setAutoCancel(true).setPriority(2).setVisibility(1).setVibrate(new long[0]).setCategory("msg");
                Intrinsics.checkNotNullExpressionValue(category, "setCategory(...)");
                notificationManager.notify(20, category.build());
            }
        }
    }

    public static /* synthetic */ void showReminderNotification$default(AppNotificationManager appNotificationManager, Context context, String str, String str2, String str3, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        appNotificationManager.showReminderNotification(context, str, str2, str3);
    }

    public final void showReminderNotification(Context context, String title, String description, String fullDescription) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        NotificationManager notificationManager = ContextExtensionKt.getNotificationManager(context);
        NotificationCompat.Builder category = new NotificationCompat.Builder(context, CHANNEL_ID_REMINDER).setSmallIcon(R.drawable.ic_stat_notify).setContentTitle(title).setContentText(description).setSound(RingtoneManager.getDefaultUri(2)).setAutoCancel(true).setPriority(2).setVisibility(1).setVibrate(new long[0]).setCategory("msg");
        Intrinsics.checkNotNullExpressionValue(category, "setCategory(...)");
        if (fullDescription != null) {
            category.setStyle(new NotificationCompat.BigTextStyle().bigText(fullDescription));
        }
        notificationManager.notify(getNotifyIdGenerator().getAndIncrement(), category.build());
    }

    public final void showFcmNotification(Context context, RemoteMessage remoteMessage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
        SosNotificationHelper sosNotificationHelper = SosNotificationHelper.INSTANCE;
        RemoteMessage.Notification notification = remoteMessage.getNotification();
        SosNotification sosNotification = sosNotificationHelper.getSosNotification(notification != null ? notification.getBody() : null);
        String title = getTitle(remoteMessage);
        String body = getBody(remoteMessage, sosNotification);
        String trackingUrl = getTrackingUrl(remoteMessage);
        if (title == null && body == null) {
            Timber.INSTANCE.d("Missing notification info", new Object[0]);
            return;
        }
        Intent intent = new Intent(context, (Class<?>) SplashActivity.class);
        intent.setFlags(872415232);
        intent.putExtra(EXTRA_FROM_NOTIFICATION_SERVICE, true);
        intent.putExtra(EXTRA_TRACKING_URL, trackingUrl);
        intent.putExtra(EXTRA_SOS_NOTIFICATION, sosNotification);
        PendingIntent activity = PendingIntent.getActivity(context, 1, intent, 335544320);
        NotificationManager notificationManager = ContextExtensionKt.getNotificationManager(context);
        NotificationCompat.Builder contentIntent = new NotificationCompat.Builder(context, CHANNEL_ID_FCM).setSmallIcon(R.mipmap.ic_launcher).setContentIntent(activity);
        Intrinsics.checkNotNullExpressionValue(contentIntent, "setContentIntent(...)");
        if (title != null) {
            contentIntent.setContentTitle(title);
        }
        if (body != null) {
            String str = body;
            contentIntent.setContentText(str).setAutoCancel(true).setStyle(new NotificationCompat.BigTextStyle().bigText(str));
        }
        notificationManager.notify(getNotifyIdGenerator().getAndIncrement(), contentIntent.build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String getTrackingUrl(RemoteMessage remoteMessage) {
        if (remoteMessage.getData().isEmpty()) {
            return "";
        }
        Map<String, String> data = remoteMessage.getData();
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type androidx.collection.ArrayMap<@[FlexibleNullability] kotlin.String?, @[FlexibleNullability] kotlin.String?>");
        V orDefault = ((ArrayMap) data).getOrDefault("trackingURL", "");
        Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
        return (String) orDefault;
    }

    private final String getTitle(RemoteMessage remoteMessage) {
        RemoteMessage.Notification notification = remoteMessage.getNotification();
        String title = null;
        String title2 = notification != null ? notification.getTitle() : null;
        if (title2 != null && title2.length() != 0) {
            Timber.Companion forest = Timber.INSTANCE;
            RemoteMessage.Notification notification2 = remoteMessage.getNotification();
            forest.d("Received notification title: " + (notification2 != null ? notification2.getTitle() : null), new Object[0]);
            RemoteMessage.Notification notification3 = remoteMessage.getNotification();
            title = notification3 != null ? notification3.getTitle() : null;
            Intrinsics.checkNotNull(title);
        }
        return title;
    }

    private final String getBody(RemoteMessage remoteMessage, SosNotification sosNotification) {
        String body;
        SosNotification.Type type;
        RemoteMessage.Notification notification = remoteMessage.getNotification();
        String body2 = null;
        String body3 = notification != null ? notification.getBody() : null;
        if (body3 != null && body3.length() != 0) {
            Timber.Companion forest = Timber.INSTANCE;
            RemoteMessage.Notification notification2 = remoteMessage.getNotification();
            forest.d("Received notification body: " + (notification2 != null ? notification2.getBody() : null), new Object[0]);
            if (sosNotification != null) {
                RemoteMessage.Notification notification3 = remoteMessage.getNotification();
                if (notification3 == null || (body = notification3.getBody()) == null) {
                    return null;
                }
                String value = (sosNotification == null || (type = sosNotification.getType()) == null) ? null : type.getValue();
                Intrinsics.checkNotNull(value);
                return StringsKt.substringBefore$default(body, value, (String) null, 2, (Object) null);
            }
            RemoteMessage.Notification notification4 = remoteMessage.getNotification();
            body2 = notification4 != null ? notification4.getBody() : null;
            Intrinsics.checkNotNull(body2);
        }
        return body2;
    }

    private final void createNotificationChannel(NotificationManager notificationManager, String channelId, String channelName, String channelDescription) {
        if (notificationManager.getNotificationChannel(channelId) != null) {
            return;
        }
        NotificationChannel notificationChannel = new NotificationChannel(channelId, channelName, 4);
        notificationChannel.setDescription(channelDescription);
        notificationManager.createNotificationChannel(notificationChannel);
    }
}

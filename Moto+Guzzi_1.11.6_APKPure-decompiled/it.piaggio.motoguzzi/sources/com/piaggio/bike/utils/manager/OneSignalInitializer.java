package com.piaggio.bike.utils.manager;

import android.content.Intent;
import androidx.core.app.NotificationCompat;
import com.here.posclient.PositionEstimate;
import com.onesignal.OneSignal;
import com.onesignal.debug.LogLevel;
import com.onesignal.notifications.INotificationClickEvent;
import com.onesignal.notifications.INotificationClickListener;
import com.onesignal.notifications.INotificationLifecycleListener;
import com.onesignal.notifications.INotificationWillDisplayEvent;
import com.piaggio.bike.BuildConfig;
import com.piaggio.bike.PiaggioApplication;
import com.piaggio.bike.data.sos.model.SosNotificationType;
import com.piaggio.bike.ui.sos.SosContactActivity;
import com.piaggio.bike.ui.sos.SosEventActivity;
import com.piaggio.bike.ui.sos.model.SosEvent;
import com.piaggio.bike.ui.sos.model.SosSafeEvent;
import com.piaggio.bike.utils.extension.JsonExtensionKt;
import java.util.Date;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.olingo.odata2.api.edm.Edm;
import org.json.JSONObject;
import timber.log.Timber;

/* JADX INFO: compiled from: AppInitializeManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0007H\u0086\u0002J\u001c\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/piaggio/bike/utils/manager/OneSignalInitializer;", "", Edm.PREFIX_APP, "Lcom/piaggio/bike/PiaggioApplication;", "<init>", "(Lcom/piaggio/bike/PiaggioApplication;)V", "invoke", "", "handleNotificationEvent", "additionalData", "Lorg/json/JSONObject;", NotificationCompat.CATEGORY_EVENT, "Lcom/onesignal/notifications/INotificationWillDisplayEvent;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class OneSignalInitializer {
    private final PiaggioApplication app;

    public OneSignalInitializer(PiaggioApplication app) {
        Intrinsics.checkNotNullParameter(app, "app");
        this.app = app;
    }

    public final void invoke() {
        OneSignal.getDebug().setLogLevel(LogLevel.VERBOSE);
        OneSignal.initWithContext(this.app, BuildConfig.ONESIGNAL_APP_ID);
        OneSignal.getNotifications().mo868addClickListener(new INotificationClickListener() { // from class: com.piaggio.bike.utils.manager.OneSignalInitializer.invoke.1
            @Override // com.onesignal.notifications.INotificationClickListener
            public void onClick(INotificationClickEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                JSONObject additionalData = event.getNotification().getAdditionalData();
                if (additionalData != null) {
                    OneSignalInitializer.handleNotificationEvent$default(OneSignalInitializer.this, additionalData, null, 2, null);
                }
            }
        });
        OneSignal.getNotifications().mo869addForegroundLifecycleListener(new INotificationLifecycleListener() { // from class: com.piaggio.bike.utils.manager.OneSignalInitializer.invoke.2
            @Override // com.onesignal.notifications.INotificationLifecycleListener
            public void onWillDisplay(INotificationWillDisplayEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                JSONObject additionalData = event.getNotification().getAdditionalData();
                if (additionalData != null) {
                    OneSignalInitializer.this.handleNotificationEvent(additionalData, event);
                }
            }
        });
    }

    static /* synthetic */ void handleNotificationEvent$default(OneSignalInitializer oneSignalInitializer, JSONObject jSONObject, INotificationWillDisplayEvent iNotificationWillDisplayEvent, int i, Object obj) {
        if ((i & 2) != 0) {
            iNotificationWillDisplayEvent = null;
        }
        oneSignalInitializer.handleNotificationEvent(jSONObject, iNotificationWillDisplayEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleNotificationEvent(JSONObject additionalData, INotificationWillDisplayEvent event) {
        String string = JsonExtensionKt.getString(additionalData, "type", "");
        if (string == null) {
            string = "";
        }
        String string2 = JsonExtensionKt.getString(additionalData, "sender_fullname", "");
        if (string2 == null) {
            string2 = "";
        }
        String string3 = JsonExtensionKt.getString(additionalData, "sender_email", "");
        if (string3 == null) {
            string3 = "";
        }
        String string4 = JsonExtensionKt.getString(additionalData, "alert_id", "");
        if (string4 == null) {
            string4 = "";
        }
        String string5 = JsonExtensionKt.getString(additionalData, "sender_id", "");
        if (string5 == null) {
            string5 = "";
        }
        Double d = JsonExtensionKt.getDouble(additionalData, "latitude", Double.valueOf(0.0d));
        double dDoubleValue = d != null ? d.doubleValue() : 0.0d;
        Double d2 = JsonExtensionKt.getDouble(additionalData, "longitude", Double.valueOf(0.0d));
        double dDoubleValue2 = d2 != null ? d2.doubleValue() : 0.0d;
        Long l = JsonExtensionKt.getLong(additionalData, "timestamp", 0L);
        SosSafeEvent sosSafeEvent = new SosSafeEvent(string2, string3, string4, string5, dDoubleValue, dDoubleValue2, new Date(l != null ? l.longValue() : 0L));
        String string6 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string6, "toString(...)");
        String string7 = JsonExtensionKt.getString(additionalData, "sender_name", "");
        String string8 = JsonExtensionKt.getString(additionalData, "sender_email_address", "");
        String string9 = JsonExtensionKt.getString(additionalData, "sender_phone", "");
        Double d3 = JsonExtensionKt.getDouble(additionalData, "latitude", Double.valueOf(0.0d));
        double dDoubleValue3 = d3 != null ? d3.doubleValue() : 0.0d;
        Double d4 = JsonExtensionKt.getDouble(additionalData, "longitude", Double.valueOf(0.0d));
        double dDoubleValue4 = d4 != null ? d4.doubleValue() : 0.0d;
        Long l2 = JsonExtensionKt.getLong(additionalData, "timestamp", 0L);
        SosEvent sosEvent = new SosEvent(string6, string7, string8, string9, dDoubleValue3, dDoubleValue4, new Date(l2 != null ? l2.longValue() : 0L));
        Timber.INSTANCE.e("handleNotificationEvent:\n " + string + " \n " + sosSafeEvent + " \n " + sosEvent, new Object[0]);
        if (Intrinsics.areEqual(string, SosNotificationType.SOS_CREATE_CONNECTION) || Intrinsics.areEqual(string, SosNotificationType.SOS_REFUSE_CONNECTION) || Intrinsics.areEqual(string, SosNotificationType.SOS_ACCEPT_CONNECTION) || Intrinsics.areEqual(string, SosNotificationType.SOS_USER_DELETE_CONNECTION) || Intrinsics.areEqual(string, SosNotificationType.SOS_EC_DELETE_CONNECTION)) {
            if (event != null) {
                event.preventDefault();
            }
            Intent intentCreateSosContactIntent = SosContactActivity.INSTANCE.createSosContactIntent(this.app, string);
            intentCreateSosContactIntent.setFlags(809500672);
            this.app.startActivity(intentCreateSosContactIntent);
            return;
        }
        if (Intrinsics.areEqual(string, SosNotificationType.SOS_REPORT_SAFE) && sosSafeEvent.isValidSafeEvent()) {
            if (event != null) {
                event.preventDefault();
            }
            this.app.getSosObserverManager().ignoreSosReceivingEvent(sosSafeEvent.getSenderEmail());
            Intent intentCreateSosSafeEventIntent = SosEventActivity.INSTANCE.createSosSafeEventIntent(this.app, sosSafeEvent.toSosEvent(), string);
            intentCreateSosSafeEventIntent.setFlags(PositionEstimate.Value.GNSS_QUALITY);
            this.app.startActivity(intentCreateSosSafeEventIntent);
            return;
        }
        if (Intrinsics.areEqual(string, SosNotificationType.SOS_REPORT_FALL) && sosEvent.isValidSosEvent()) {
            if (event != null) {
                event.preventDefault();
            }
            Intent intentCreateSosReceivingEventIntent = SosEventActivity.INSTANCE.createSosReceivingEventIntent(this.app, sosEvent);
            intentCreateSosReceivingEventIntent.setFlags(PositionEstimate.Value.GNSS_QUALITY);
            this.app.startActivity(intentCreateSosReceivingEventIntent);
        }
    }
}

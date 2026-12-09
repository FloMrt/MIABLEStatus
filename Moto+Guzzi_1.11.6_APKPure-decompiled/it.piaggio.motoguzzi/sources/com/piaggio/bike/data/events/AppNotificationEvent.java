package com.piaggio.bike.data.events;

import com.piaggio.bike.data.notification.AppAlertManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppNotificationEvent.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/piaggio/bike/data/events/AppNotificationEvent;", "", "<init>", "()V", "Event", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppNotificationEvent {

    /* JADX INFO: compiled from: AppNotificationEvent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/data/events/AppNotificationEvent$Event;", "", "type", "Lcom/piaggio/bike/data/notification/AppAlertManager$NotificationType;", "<init>", "(Lcom/piaggio/bike/data/notification/AppAlertManager$NotificationType;)V", "getType", "()Lcom/piaggio/bike/data/notification/AppAlertManager$NotificationType;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Event {
        private final AppAlertManager.NotificationType type;

        public Event(AppAlertManager.NotificationType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
        }

        public final AppAlertManager.NotificationType getType() {
            return this.type;
        }
    }
}

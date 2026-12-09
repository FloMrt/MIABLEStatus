package com.piaggio.bike.data.sos;

import kotlin.Metadata;

/* JADX INFO: compiled from: SosNotificationManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/sos/SosNotificationManager;", "", "observeSosSendingEvent", "", "showSosSendingEventNotification", "isSentEvent", "", "showSosSendFailedEventNotification", "throwable", "", "clearSosSendingEventNotification", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SosNotificationManager {
    void clearSosSendingEventNotification();

    void observeSosSendingEvent();

    void showSosSendFailedEventNotification(Throwable throwable);

    void showSosSendingEventNotification(boolean isSentEvent);
}

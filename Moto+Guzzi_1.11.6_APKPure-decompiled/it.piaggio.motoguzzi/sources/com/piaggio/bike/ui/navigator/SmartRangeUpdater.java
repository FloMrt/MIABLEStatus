package com.piaggio.bike.ui.navigator;

import androidx.core.app.NotificationCompat;
import com.piaggio.bike.data.events.VehicleManagerEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SmartRangeUpdater.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/SmartRangeUpdater;", "", "<init>", "()V", "onDataReceived", "", NotificationCompat.CATEGORY_EVENT, "Lcom/piaggio/bike/data/events/VehicleManagerEvent$OnLowLatencyDataUpdated;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SmartRangeUpdater {
    public static final SmartRangeUpdater INSTANCE = new SmartRangeUpdater();

    public final void onDataReceived(VehicleManagerEvent.OnLowLatencyDataUpdated event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    private SmartRangeUpdater() {
    }
}

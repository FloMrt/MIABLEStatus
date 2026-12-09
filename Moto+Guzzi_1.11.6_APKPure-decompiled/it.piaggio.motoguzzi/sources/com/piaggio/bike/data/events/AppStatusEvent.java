package com.piaggio.bike.data.events;

import com.piaggio.bike.data.DataManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppStatusEvent.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/data/events/AppStatusEvent;", "", "appStatus", "Lcom/piaggio/bike/data/DataManager$AppStatus;", "<init>", "(Lcom/piaggio/bike/data/DataManager$AppStatus;)V", "getAppStatus", "()Lcom/piaggio/bike/data/DataManager$AppStatus;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppStatusEvent {
    private final DataManager.AppStatus appStatus;

    public AppStatusEvent(DataManager.AppStatus appStatus) {
        Intrinsics.checkNotNullParameter(appStatus, "appStatus");
        this.appStatus = appStatus;
    }

    public final DataManager.AppStatus getAppStatus() {
        return this.appStatus;
    }
}

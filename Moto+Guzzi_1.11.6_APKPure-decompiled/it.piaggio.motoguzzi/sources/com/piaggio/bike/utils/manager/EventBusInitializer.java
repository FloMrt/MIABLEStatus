package com.piaggio.bike.utils.manager;

import com.piaggio.bike.MyEventBusIndex;
import kotlin.Metadata;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: compiled from: AppInitializeManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/utils/manager/EventBusInitializer;", "", "<init>", "()V", "run", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class EventBusInitializer {
    public final void run() {
        EventBus.builder().addIndex(new MyEventBusIndex()).logNoSubscriberMessages(false).installDefaultEventBus();
    }
}

package com.piaggio.bike.data.events;

import kotlin.Metadata;

/* JADX INFO: compiled from: HomeTabEvent.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/events/HomeTabsEvent;", "", "OpenHomeTab", "Lcom/piaggio/bike/data/events/HomeTabsEvent$OpenHomeTab;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface HomeTabsEvent {

    /* JADX INFO: compiled from: HomeTabEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/data/events/HomeTabsEvent$OpenHomeTab;", "Lcom/piaggio/bike/data/events/HomeTabsEvent;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OpenHomeTab implements HomeTabsEvent {
        public static final OpenHomeTab INSTANCE = new OpenHomeTab();

        private OpenHomeTab() {
        }
    }
}

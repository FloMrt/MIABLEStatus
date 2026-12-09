package com.piaggio.bike.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: NetworkObserver.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0005J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/utils/NetworkObserver;", "", "observe", "Lkotlinx/coroutines/flow/Flow;", "Lcom/piaggio/bike/utils/NetworkObserver$Status;", "Status", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NetworkObserver {

    /* JADX INFO: compiled from: NetworkObserver.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/utils/NetworkObserver$Status;", "", "<init>", "(Ljava/lang/String;I)V", "Available", "Unavailable", "Losing", "Lost", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Status {
        Available,
        Unavailable,
        Losing,
        Lost;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }
    }

    Flow<Status> observe();
}

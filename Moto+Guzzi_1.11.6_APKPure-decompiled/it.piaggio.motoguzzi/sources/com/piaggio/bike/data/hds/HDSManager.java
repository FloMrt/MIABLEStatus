package com.piaggio.bike.data.hds;

import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: HDSManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/hds/HDSManager;", "", "createContact", "Lkotlinx/coroutines/flow/Flow;", "", "createAppInstalledInteraction", "createNotificationViewedInteraction", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface HDSManager {
    Flow<Boolean> createAppInstalledInteraction();

    Flow<Boolean> createContact();

    Flow<Boolean> createNotificationViewedInteraction();
}

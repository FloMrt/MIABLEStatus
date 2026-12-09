package com.here.sdk.navigation;

import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
interface WallClock {
    Date now();

    static WallClock getDefault() {
        return WallClockImpl.getDefault();
    }
}

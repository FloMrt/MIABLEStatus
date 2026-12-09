package com.here.sdk.location;

import com.here.sdk.core.Location;
import com.here.sdk.core.LocationListener;

/* JADX INFO: loaded from: classes4.dex */
public interface LocationEngineBase {
    void addLocationIssueListener(LocationIssueListener locationIssueListener);

    void addLocationListener(LocationListener locationListener);

    void addLocationStatusListener(LocationStatusListener locationStatusListener);

    ConfirmationStatus confirmHEREPrivacyNoticeException();

    ConfirmationStatus confirmHEREPrivacyNoticeInclusion();

    Location getLastKnownLocation();

    boolean isStarted();

    void removeLocationIssueListener(LocationIssueListener locationIssueListener);

    void removeLocationListener(LocationListener locationListener);

    void removeLocationStatusListener(LocationStatusListener locationStatusListener);

    void setCallListenerFromMainThreadEnabled(boolean z);

    LocationEngineStatus setLastKnownLocationPersistent(boolean z);

    LocationEngineStatus start(LocationAccuracy locationAccuracy);

    LocationEngineStatus start(LocationOptions locationOptions);

    void stop();

    LocationEngineStatus updateLocationAccuracy(LocationAccuracy locationAccuracy);

    LocationEngineStatus updateLocationOptions(LocationOptions locationOptions);
}

package com.here.sdk.location;

import com.here.NativeBase;
import com.here.sdk.core.Location;
import com.here.sdk.core.LocationListener;

/* JADX INFO: loaded from: classes4.dex */
class LocationEngineBaseImpl extends NativeBase implements LocationEngineBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.location.LocationEngineBase
    public native void addLocationIssueListener(LocationIssueListener locationIssueListener);

    @Override // com.here.sdk.location.LocationEngineBase
    public native void addLocationListener(LocationListener locationListener);

    @Override // com.here.sdk.location.LocationEngineBase
    public native void addLocationStatusListener(LocationStatusListener locationStatusListener);

    @Override // com.here.sdk.location.LocationEngineBase
    public native ConfirmationStatus confirmHEREPrivacyNoticeException();

    @Override // com.here.sdk.location.LocationEngineBase
    public native ConfirmationStatus confirmHEREPrivacyNoticeInclusion();

    @Override // com.here.sdk.location.LocationEngineBase
    public native Location getLastKnownLocation();

    @Override // com.here.sdk.location.LocationEngineBase
    public native boolean isStarted();

    @Override // com.here.sdk.location.LocationEngineBase
    public native void removeLocationIssueListener(LocationIssueListener locationIssueListener);

    @Override // com.here.sdk.location.LocationEngineBase
    public native void removeLocationListener(LocationListener locationListener);

    @Override // com.here.sdk.location.LocationEngineBase
    public native void removeLocationStatusListener(LocationStatusListener locationStatusListener);

    @Override // com.here.sdk.location.LocationEngineBase
    public native void setCallListenerFromMainThreadEnabled(boolean z);

    @Override // com.here.sdk.location.LocationEngineBase
    public native LocationEngineStatus setLastKnownLocationPersistent(boolean z);

    @Override // com.here.sdk.location.LocationEngineBase
    public native LocationEngineStatus start(LocationAccuracy locationAccuracy);

    @Override // com.here.sdk.location.LocationEngineBase
    public native LocationEngineStatus start(LocationOptions locationOptions);

    @Override // com.here.sdk.location.LocationEngineBase
    public native void stop();

    @Override // com.here.sdk.location.LocationEngineBase
    public native LocationEngineStatus updateLocationAccuracy(LocationAccuracy locationAccuracy);

    @Override // com.here.sdk.location.LocationEngineBase
    public native LocationEngineStatus updateLocationOptions(LocationOptions locationOptions);

    protected LocationEngineBaseImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.location.LocationEngineBaseImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                LocationEngineBaseImpl.disposeNativeHandle(j2);
            }
        });
    }
}

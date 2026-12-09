package com.here.sdk.location;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class LocationIssueListenerImpl extends NativeBase implements LocationIssueListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.location.LocationIssueListener
    public native void onLocationIssueChanged(List<LocationIssueType> list);

    protected LocationIssueListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.location.LocationIssueListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                LocationIssueListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}

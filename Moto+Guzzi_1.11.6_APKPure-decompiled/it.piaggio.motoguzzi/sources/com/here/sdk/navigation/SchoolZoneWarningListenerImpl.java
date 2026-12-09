package com.here.sdk.navigation;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class SchoolZoneWarningListenerImpl extends NativeBase implements SchoolZoneWarningListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.SchoolZoneWarningListener
    public native void onSchoolZoneWarningUpdated(List<SchoolZoneWarning> list);

    protected SchoolZoneWarningListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.SchoolZoneWarningListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                SchoolZoneWarningListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}

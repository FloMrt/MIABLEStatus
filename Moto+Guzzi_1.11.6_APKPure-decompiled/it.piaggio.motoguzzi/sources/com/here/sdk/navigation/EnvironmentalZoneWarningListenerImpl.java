package com.here.sdk.navigation;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class EnvironmentalZoneWarningListenerImpl extends NativeBase implements EnvironmentalZoneWarningListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.EnvironmentalZoneWarningListener
    public native void onEnvironmentalZoneWarningsUpdated(List<EnvironmentalZoneWarning> list);

    protected EnvironmentalZoneWarningListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.EnvironmentalZoneWarningListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                EnvironmentalZoneWarningListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}

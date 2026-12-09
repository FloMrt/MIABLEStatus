package com.here.sdk.traffic;

import com.here.NativeBase;
import com.here.sdk.core.LocalizedText;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
class TrafficIncidentBaseImpl extends NativeBase implements TrafficIncidentBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.traffic.TrafficIncidentBase
    public native LocalizedText getDescription();

    @Override // com.here.sdk.traffic.TrafficIncidentBase
    public native Date getEndTime();

    @Override // com.here.sdk.traffic.TrafficIncidentBase
    public native TrafficIncidentImpact getImpact();

    @Override // com.here.sdk.traffic.TrafficIncidentBase
    public native Date getStartTime();

    @Override // com.here.sdk.traffic.TrafficIncidentBase
    public native TrafficIncidentType getType();

    protected TrafficIncidentBaseImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.traffic.TrafficIncidentBaseImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                TrafficIncidentBaseImpl.disposeNativeHandle(j2);
            }
        });
    }
}

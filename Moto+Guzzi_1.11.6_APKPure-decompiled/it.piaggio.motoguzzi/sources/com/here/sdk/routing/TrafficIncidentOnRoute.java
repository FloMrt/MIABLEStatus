package com.here.sdk.routing;

import com.here.NativeBase;
import com.here.sdk.core.LocalizedText;
import com.here.sdk.traffic.TrafficIncidentBase;
import com.here.sdk.traffic.TrafficIncidentImpact;
import com.here.sdk.traffic.TrafficIncidentType;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public final class TrafficIncidentOnRoute extends NativeBase implements TrafficIncidentBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.traffic.TrafficIncidentBase
    public native LocalizedText getDescription();

    @Override // com.here.sdk.traffic.TrafficIncidentBase
    public native Date getEndTime();

    public native String getId();

    @Override // com.here.sdk.traffic.TrafficIncidentBase
    public native TrafficIncidentImpact getImpact();

    @Override // com.here.sdk.traffic.TrafficIncidentBase
    public native Date getStartTime();

    @Override // com.here.sdk.traffic.TrafficIncidentBase
    public native TrafficIncidentType getType();

    protected TrafficIncidentOnRoute(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.routing.TrafficIncidentOnRoute.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                TrafficIncidentOnRoute.disposeNativeHandle(j2);
            }
        });
    }
}

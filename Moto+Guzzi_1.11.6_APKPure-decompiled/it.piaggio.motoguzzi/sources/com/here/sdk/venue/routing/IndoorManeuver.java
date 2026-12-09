package com.here.sdk.venue.routing;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class IndoorManeuver extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    static native IndoorFeatures toIndoorFeature(String str);

    public native IndoorSpaceAction getEnterAction();

    public native IndoorSpaceAction getLeaveAction();

    public native IndoorLevelChangeAction getLevelChangeAction();

    protected IndoorManeuver(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.routing.IndoorManeuver.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                IndoorManeuver.disposeNativeHandle(j2);
            }
        });
    }
}

package com.here.sdk.navigation;

import com.here.NativeBase;
import com.here.sdk.core.Location;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class GPXTrack extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native String getDescription();

    public native List<Location> getLocations();

    public native String getName();

    public native void setDescription(String str);

    public native void setName(String str);

    protected GPXTrack(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.GPXTrack.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                GPXTrack.disposeNativeHandle(j2);
            }
        });
    }
}

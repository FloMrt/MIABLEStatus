package com.here.sdk.venue.data;

import com.here.NativeBase;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class SpaceGroupInfo extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native Set<String> getRelatedSpaces(String str);

    protected SpaceGroupInfo(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.data.SpaceGroupInfo.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                SpaceGroupInfo.disposeNativeHandle(j2);
            }
        });
    }
}

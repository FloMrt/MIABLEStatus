package com.here.sdk.venue.style;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
final class NavCost extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    native float getMultiplier();

    native float getOffset();

    native float getZLevelMultiplier();

    protected NavCost(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.style.NavCost.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                NavCost.disposeNativeHandle(j2);
            }
        });
    }
}

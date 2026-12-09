package com.here.sdk.search;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class EVSearchCallbackInternalImpl extends NativeBase implements EVSearchCallbackInternal {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.search.EVSearchCallbackInternal
    public native void apply(EVSearchErrorInternal eVSearchErrorInternal, List<EVChargingLocationInternal> list);

    protected EVSearchCallbackInternalImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.search.EVSearchCallbackInternalImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                EVSearchCallbackInternalImpl.disposeNativeHandle(j2);
            }
        });
    }
}

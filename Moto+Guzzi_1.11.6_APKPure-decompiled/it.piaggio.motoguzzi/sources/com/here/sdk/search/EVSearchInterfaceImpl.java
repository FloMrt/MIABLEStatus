package com.here.sdk.search;

import com.here.NativeBase;
import com.here.sdk.core.threading.TaskHandle;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class EVSearchInterfaceImpl extends NativeBase implements EVSearchInterface {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.search.EVSearchInterface
    public native TaskHandle search(List<String> list, EVSearchCallbackInternal eVSearchCallbackInternal);

    protected EVSearchInterfaceImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.search.EVSearchInterfaceImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                EVSearchInterfaceImpl.disposeNativeHandle(j2);
            }
        });
    }
}

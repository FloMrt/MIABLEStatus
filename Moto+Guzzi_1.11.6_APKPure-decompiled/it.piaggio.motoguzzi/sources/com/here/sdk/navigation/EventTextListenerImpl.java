package com.here.sdk.navigation;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class EventTextListenerImpl extends NativeBase implements EventTextListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.EventTextListener
    public native void onEventTextUpdated(EventText eventText);

    protected EventTextListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.EventTextListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                EventTextListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}

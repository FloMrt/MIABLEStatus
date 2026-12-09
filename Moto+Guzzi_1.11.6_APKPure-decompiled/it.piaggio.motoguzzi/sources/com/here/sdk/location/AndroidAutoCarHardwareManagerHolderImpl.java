package com.here.sdk.location;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class AndroidAutoCarHardwareManagerHolderImpl extends NativeBase implements AndroidAutoCarHardwareManagerHolder {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    protected AndroidAutoCarHardwareManagerHolderImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.location.AndroidAutoCarHardwareManagerHolderImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                AndroidAutoCarHardwareManagerHolderImpl.disposeNativeHandle(j2);
            }
        });
    }
}

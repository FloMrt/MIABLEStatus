package com.here.sdk.core.threading;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class OnTaskCompletedImpl extends NativeBase implements OnTaskCompleted {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.core.threading.OnTaskCompleted
    public native void onTaskCompleted(TaskOutcome taskOutcome);

    protected OnTaskCompletedImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.threading.OnTaskCompletedImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                OnTaskCompletedImpl.disposeNativeHandle(j2);
            }
        });
    }
}

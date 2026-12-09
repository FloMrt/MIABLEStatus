package com.here.sdk.maploader;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class RepairPersistentMapCallbackImpl extends NativeBase implements RepairPersistentMapCallback {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.maploader.RepairPersistentMapCallback
    public native void onCompleted(PersistentMapRepairError persistentMapRepairError);

    protected RepairPersistentMapCallbackImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.maploader.RepairPersistentMapCallbackImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                RepairPersistentMapCallbackImpl.disposeNativeHandle(j2);
            }
        });
    }
}

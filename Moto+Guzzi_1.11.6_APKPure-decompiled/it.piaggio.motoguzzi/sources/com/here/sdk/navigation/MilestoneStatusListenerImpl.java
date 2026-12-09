package com.here.sdk.navigation;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class MilestoneStatusListenerImpl extends NativeBase implements MilestoneStatusListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.MilestoneStatusListener
    public native void onMilestoneStatusUpdated(Milestone milestone, MilestoneStatus milestoneStatus);

    protected MilestoneStatusListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.MilestoneStatusListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MilestoneStatusListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}

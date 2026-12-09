package com.here.sdk.navigation;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class CurrentSituationLaneAssistanceViewListenerImpl extends NativeBase implements CurrentSituationLaneAssistanceViewListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.CurrentSituationLaneAssistanceViewListener
    public native void onCurrentSituationLaneAssistanceViewUpdate(CurrentSituationLaneAssistanceView currentSituationLaneAssistanceView);

    protected CurrentSituationLaneAssistanceViewListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.CurrentSituationLaneAssistanceViewListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                CurrentSituationLaneAssistanceViewListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}

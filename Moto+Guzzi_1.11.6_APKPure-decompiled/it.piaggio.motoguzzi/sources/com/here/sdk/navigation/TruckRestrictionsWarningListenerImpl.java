package com.here.sdk.navigation;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class TruckRestrictionsWarningListenerImpl extends NativeBase implements TruckRestrictionsWarningListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.TruckRestrictionsWarningListener
    public native void onTruckRestrictionsWarningUpdated(List<TruckRestrictionWarning> list);

    protected TruckRestrictionsWarningListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.TruckRestrictionsWarningListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                TruckRestrictionsWarningListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}

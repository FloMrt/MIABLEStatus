package com.here.sdk.venue.style;

import com.here.NativeBase;
import com.here.sdk.venue.data.Property;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class NavProperties extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    native NavCost getCost(Map<String, Property> map);

    native NavName getName(Map<String, Property> map);

    protected NavProperties(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.style.NavProperties.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                NavProperties.disposeNativeHandle(j2);
            }
        });
    }
}

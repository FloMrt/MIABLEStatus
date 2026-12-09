package com.here.sdk.mapview;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class MapContext extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native void freeResource(ResourceType resourceType, FreeResourceSeverity freeResourceSeverity);

    public enum ResourceType {
        MEMORY(0);

        public final int value;

        ResourceType(int i) {
            this.value = i;
        }
    }

    public enum FreeResourceSeverity {
        MODERATE(0),
        CRITICAL(1);

        public final int value;

        FreeResourceSeverity(int i) {
            this.value = i;
        }
    }

    protected MapContext(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapContext.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapContext.disposeNativeHandle(j2);
            }
        });
    }
}

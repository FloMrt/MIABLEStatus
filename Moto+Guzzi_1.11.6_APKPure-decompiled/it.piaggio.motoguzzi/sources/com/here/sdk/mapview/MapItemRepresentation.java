package com.here.sdk.mapview;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public class MapItemRepresentation extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    native Impl getImpl();

    static final class Impl extends NativeBase {
        /* JADX INFO: Access modifiers changed from: private */
        public static native void disposeNativeHandle(long j);

        protected Impl(long j, Object obj) {
            super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapItemRepresentation.Impl.1
                @Override // com.here.NativeBase.Disposer
                public void disposeNative(long j2) {
                    Impl.disposeNativeHandle(j2);
                }
            });
        }
    }

    protected MapItemRepresentation(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapItemRepresentation.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapItemRepresentation.disposeNativeHandle(j2);
            }
        });
    }
}

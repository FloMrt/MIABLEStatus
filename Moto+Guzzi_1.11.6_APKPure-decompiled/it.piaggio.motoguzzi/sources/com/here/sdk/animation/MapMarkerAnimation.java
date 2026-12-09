package com.here.sdk.animation;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class MapMarkerAnimation extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make(MapItemKeyFrameTrack mapItemKeyFrameTrack) throws InstantiationException;

    public enum InstantiationErrorCode {
        INCOMPATIBLE_TRACK(0);

        public final int value;

        InstantiationErrorCode(int i) {
            this.value = i;
        }
    }

    public static final class InstantiationException extends Exception {
        public final InstantiationErrorCode error;

        public InstantiationException(InstantiationErrorCode instantiationErrorCode) {
            super(instantiationErrorCode.toString());
            this.error = instantiationErrorCode;
        }
    }

    public MapMarkerAnimation(MapItemKeyFrameTrack mapItemKeyFrameTrack) throws InstantiationException {
        this(make(mapItemKeyFrameTrack), null);
        cacheThisInstance();
    }

    protected MapMarkerAnimation(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.animation.MapMarkerAnimation.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapMarkerAnimation.disposeNativeHandle(j2);
            }
        });
    }
}

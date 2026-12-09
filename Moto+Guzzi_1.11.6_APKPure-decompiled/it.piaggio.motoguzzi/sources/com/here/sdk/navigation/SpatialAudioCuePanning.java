package com.here.sdk.navigation;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class SpatialAudioCuePanning extends NativeBase {

    @FunctionalInterface
    public interface SpatialAzimuthCallback {
        void onSpatialAzimuthStarted(SpatialTrajectoryData spatialTrajectoryData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native void startAngularPanning(CustomPanningData customPanningData, SpatialAzimuthCallback spatialAzimuthCallback);

    static class SpatialAzimuthCallbackImpl extends NativeBase implements SpatialAzimuthCallback {
        /* JADX INFO: Access modifiers changed from: private */
        public static native void disposeNativeHandle(long j);

        @Override // com.here.sdk.navigation.SpatialAudioCuePanning.SpatialAzimuthCallback
        public native void onSpatialAzimuthStarted(SpatialTrajectoryData spatialTrajectoryData);

        protected SpatialAzimuthCallbackImpl(long j, Object obj) {
            super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.SpatialAudioCuePanning.SpatialAzimuthCallbackImpl.1
                @Override // com.here.NativeBase.Disposer
                public void disposeNative(long j2) {
                    SpatialAzimuthCallbackImpl.disposeNativeHandle(j2);
                }
            });
        }
    }

    protected SpatialAudioCuePanning(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.SpatialAudioCuePanning.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                SpatialAudioCuePanning.disposeNativeHandle(j2);
            }
        });
    }
}

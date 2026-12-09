package com.here.sdk.mapview;

import com.here.NativeBase;
import com.here.sdk.animation.Anchor2DKeyframe;
import com.here.sdk.animation.Easing;
import com.here.sdk.animation.GeoCoordinatesKeyframe;
import com.here.sdk.animation.GeoOrientationKeyframe;
import com.here.sdk.animation.KeyframeInterpolationMode;
import com.here.sdk.animation.Point2DKeyframe;
import com.here.sdk.animation.ScalarKeyframe;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class MapCameraKeyframeTrack extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public static native MapCameraKeyframeTrack fieldOfView(List<ScalarKeyframe> list, Easing easing, KeyframeInterpolationMode keyframeInterpolationMode) throws InstantiationException;

    public static native MapCameraKeyframeTrack lookAtDistance(List<ScalarKeyframe> list, Easing easing, KeyframeInterpolationMode keyframeInterpolationMode) throws InstantiationException;

    public static native MapCameraKeyframeTrack lookAtOrientation(List<GeoOrientationKeyframe> list, Easing easing, KeyframeInterpolationMode keyframeInterpolationMode) throws InstantiationException;

    public static native MapCameraKeyframeTrack lookAtTarget(List<GeoCoordinatesKeyframe> list, Easing easing, KeyframeInterpolationMode keyframeInterpolationMode) throws InstantiationException;

    public static native MapCameraKeyframeTrack normalizedPrincipalPoint(List<Anchor2DKeyframe> list, Easing easing, KeyframeInterpolationMode keyframeInterpolationMode) throws InstantiationException;

    public static native MapCameraKeyframeTrack principalPoint(List<Point2DKeyframe> list, Easing easing, KeyframeInterpolationMode keyframeInterpolationMode) throws InstantiationException;

    public native List<Anchor2DKeyframe> getAnchor2DKeyframes();

    public native List<GeoCoordinatesKeyframe> getGeoCoordinatesKeyframes();

    public native List<GeoOrientationKeyframe> getGeoOrientationKeyframes();

    public native KeyframeInterpolationMode getInterpolationMode();

    public native List<Point2DKeyframe> getPoint2DKeyframes();

    public native List<ScalarKeyframe> getScalarKeyframes();

    public enum InstantiationErrorCode {
        EMPTY_KEYFRAME_LIST(1),
        INVALID_KEYFRAME_DURATION(2);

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

    protected MapCameraKeyframeTrack(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapCameraKeyframeTrack.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapCameraKeyframeTrack.disposeNativeHandle(j2);
            }
        });
    }
}

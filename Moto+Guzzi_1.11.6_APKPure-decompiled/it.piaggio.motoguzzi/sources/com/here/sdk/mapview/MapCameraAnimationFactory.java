package com.here.sdk.mapview;

import com.here.NativeBase;
import com.here.sdk.animation.Easing;
import com.here.sdk.core.GeoCoordinatesUpdate;
import com.here.sdk.core.GeoOrientationUpdate;
import com.here.time.Duration;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class MapCameraAnimationFactory extends NativeBase {
    public static native MapCameraAnimation createAnimation(MapCameraKeyframeTrack mapCameraKeyframeTrack);

    public static native MapCameraAnimation createAnimation(MapCameraUpdate mapCameraUpdate, Duration duration, Easing easing);

    public static native MapCameraAnimation createAnimation(List<MapCameraKeyframeTrack> list) throws MapCameraAnimation.InstantiationException;

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public static native MapCameraAnimation flyTo(GeoCoordinatesUpdate geoCoordinatesUpdate, double d, Duration duration);

    public static native MapCameraAnimation flyTo(GeoCoordinatesUpdate geoCoordinatesUpdate, GeoOrientationUpdate geoOrientationUpdate, double d, Duration duration);

    public static native MapCameraAnimation flyTo(GeoCoordinatesUpdate geoCoordinatesUpdate, GeoOrientationUpdate geoOrientationUpdate, MapMeasure mapMeasure, double d, Duration duration);

    public static native MapCameraAnimation flyTo(GeoCoordinatesUpdate geoCoordinatesUpdate, MapMeasure mapMeasure, double d, Duration duration);

    protected MapCameraAnimationFactory(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapCameraAnimationFactory.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapCameraAnimationFactory.disposeNativeHandle(j2);
            }
        });
    }
}

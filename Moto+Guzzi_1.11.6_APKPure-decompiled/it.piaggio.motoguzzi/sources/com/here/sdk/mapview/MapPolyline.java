package com.here.sdk.mapview;

import com.here.NativeBase;
import com.here.sdk.animation.AnimationListener;
import com.here.sdk.animation.MapPolylineAnimation;
import com.here.sdk.core.Color;
import com.here.sdk.core.GeoPolyline;
import com.here.sdk.core.Metadata;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class MapPolyline extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make(GeoPolyline geoPolyline, Representation representation);

    public native void cancelAnimation(MapPolylineAnimation mapPolylineAnimation);

    public native int getDrawOrder();

    public native DrawOrderType getDrawOrderType();

    public native GeoPolyline getGeometry();

    public native List<MapContentCategory> getMapContentCategoriesToBlock();

    public native Metadata getMetadata();

    public native double getProgress();

    public native Color getProgressColor();

    public native MapMeasureDependentRenderSize getProgressGradientLength();

    public native Color getProgressOutlineColor();

    public native List<MapMeasureRange> getVisibilityRanges();

    public native void setDrawOrder(int i);

    public native void setDrawOrderType(DrawOrderType drawOrderType);

    public native void setGeometry(GeoPolyline geoPolyline);

    public native void setMapContentCategoriesToBlock(List<MapContentCategory> list);

    public native void setMetadata(Metadata metadata);

    public native void setProgress(double d);

    public native void setProgressColor(Color color);

    public native void setProgressGradientLength(MapMeasureDependentRenderSize mapMeasureDependentRenderSize);

    public native void setProgressOutlineColor(Color color);

    public native void setRepresentation(Representation representation);

    public native void setVisibilityRanges(List<MapMeasureRange> list);

    public native void startAnimation(MapPolylineAnimation mapPolylineAnimation, AnimationListener animationListener);

    public static class Representation extends MapItemRepresentation {

        public enum InstantiationErrorCode {
            ILLEGAL_ARGUMENTS(1);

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

        protected Representation(long j, Object obj) {
            super(j, obj);
        }
    }

    public static final class DashImageRepresentation extends Representation {
        private native void cacheThisInstance();

        private static native long make(MapMeasureDependentRenderSize mapMeasureDependentRenderSize, MapMeasureDependentRenderSize mapMeasureDependentRenderSize2, MapImage mapImage) throws Representation.InstantiationException;

        private static native long make(MapMeasureDependentRenderSize mapMeasureDependentRenderSize, MapMeasureDependentRenderSize mapMeasureDependentRenderSize2, MapMeasureDependentRenderSize mapMeasureDependentRenderSize3, MapImage mapImage) throws Representation.InstantiationException;

        public native MapImage getDashImage();

        public native MapMeasureDependentRenderSize getDashLength();

        public native MapMeasureDependentRenderSize getDashWidth();

        public native MapMeasureDependentRenderSize getGapLength();

        public DashImageRepresentation(MapMeasureDependentRenderSize mapMeasureDependentRenderSize, MapMeasureDependentRenderSize mapMeasureDependentRenderSize2, MapImage mapImage) throws Representation.InstantiationException {
            this(make(mapMeasureDependentRenderSize, mapMeasureDependentRenderSize2, mapImage), null);
            cacheThisInstance();
        }

        public DashImageRepresentation(MapMeasureDependentRenderSize mapMeasureDependentRenderSize, MapMeasureDependentRenderSize mapMeasureDependentRenderSize2, MapMeasureDependentRenderSize mapMeasureDependentRenderSize3, MapImage mapImage) throws Representation.InstantiationException {
            this(make(mapMeasureDependentRenderSize, mapMeasureDependentRenderSize2, mapMeasureDependentRenderSize3, mapImage), null);
            cacheThisInstance();
        }

        protected DashImageRepresentation(long j, Object obj) {
            super(j, obj);
        }
    }

    public static final class SolidRepresentation extends Representation {
        private native void cacheThisInstance();

        private static native long make(MapMeasureDependentRenderSize mapMeasureDependentRenderSize, Color color, LineCap lineCap) throws Representation.InstantiationException;

        private static native long make(MapMeasureDependentRenderSize mapMeasureDependentRenderSize, Color color, MapMeasureDependentRenderSize mapMeasureDependentRenderSize2, Color color2, LineCap lineCap) throws Representation.InstantiationException;

        public native LineCap getCapShape();

        public native Color getLineColor();

        public native MapMeasureDependentRenderSize getLineWidth();

        public native Color getOutlineColor();

        public native MapMeasureDependentRenderSize getOutlineWidth();

        public SolidRepresentation(MapMeasureDependentRenderSize mapMeasureDependentRenderSize, Color color, LineCap lineCap) throws Representation.InstantiationException {
            this(make(mapMeasureDependentRenderSize, color, lineCap), null);
            cacheThisInstance();
        }

        public SolidRepresentation(MapMeasureDependentRenderSize mapMeasureDependentRenderSize, Color color, MapMeasureDependentRenderSize mapMeasureDependentRenderSize2, Color color2, LineCap lineCap) throws Representation.InstantiationException {
            this(make(mapMeasureDependentRenderSize, color, mapMeasureDependentRenderSize2, color2, lineCap), null);
            cacheThisInstance();
        }

        protected SolidRepresentation(long j, Object obj) {
            super(j, obj);
        }
    }

    public static final class DashRepresentation extends Representation {
        private native void cacheThisInstance();

        private static native long make(MapMeasureDependentRenderSize mapMeasureDependentRenderSize, MapMeasureDependentRenderSize mapMeasureDependentRenderSize2, MapMeasureDependentRenderSize mapMeasureDependentRenderSize3, Color color) throws Representation.InstantiationException;

        private static native long make(MapMeasureDependentRenderSize mapMeasureDependentRenderSize, MapMeasureDependentRenderSize mapMeasureDependentRenderSize2, MapMeasureDependentRenderSize mapMeasureDependentRenderSize3, Color color, Color color2) throws Representation.InstantiationException;

        public native Color getDashColor();

        public native MapMeasureDependentRenderSize getDashLength();

        public native Color getGapColor();

        public native MapMeasureDependentRenderSize getGapLength();

        public native MapMeasureDependentRenderSize getLineWidth();

        public DashRepresentation(MapMeasureDependentRenderSize mapMeasureDependentRenderSize, MapMeasureDependentRenderSize mapMeasureDependentRenderSize2, MapMeasureDependentRenderSize mapMeasureDependentRenderSize3, Color color) throws Representation.InstantiationException {
            this(make(mapMeasureDependentRenderSize, mapMeasureDependentRenderSize2, mapMeasureDependentRenderSize3, color), null);
            cacheThisInstance();
        }

        public DashRepresentation(MapMeasureDependentRenderSize mapMeasureDependentRenderSize, MapMeasureDependentRenderSize mapMeasureDependentRenderSize2, MapMeasureDependentRenderSize mapMeasureDependentRenderSize3, Color color, Color color2) throws Representation.InstantiationException {
            this(make(mapMeasureDependentRenderSize, mapMeasureDependentRenderSize2, mapMeasureDependentRenderSize3, color, color2), null);
            cacheThisInstance();
        }

        protected DashRepresentation(long j, Object obj) {
            super(j, obj);
        }
    }

    public MapPolyline(GeoPolyline geoPolyline, Representation representation) {
        this(make(geoPolyline, representation), (Object) null);
        cacheThisInstance();
    }

    protected MapPolyline(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapPolyline.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapPolyline.disposeNativeHandle(j2);
            }
        });
    }
}

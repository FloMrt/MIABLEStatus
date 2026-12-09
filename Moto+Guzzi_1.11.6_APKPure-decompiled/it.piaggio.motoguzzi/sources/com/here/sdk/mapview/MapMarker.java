package com.here.sdk.mapview;

import com.here.NativeBase;
import com.here.sdk.animation.AnimationListener;
import com.here.sdk.animation.MapMarkerAnimation;
import com.here.sdk.core.Anchor2D;
import com.here.sdk.core.Color;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.Metadata;
import com.here.time.Duration;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class MapMarker extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make(GeoCoordinates geoCoordinates, MapImage mapImage);

    private static native long make(GeoCoordinates geoCoordinates, MapImage mapImage, Anchor2D anchor2D);

    private static native long make(GeoCoordinates geoCoordinates, MapImage mapImage, String str);

    public native void cancelAnimation(MapMarkerAnimation mapMarkerAnimation);

    public native Anchor2D getAnchor();

    public native GeoCoordinates getCoordinates();

    public native int getDrawOrder();

    public native Duration getFadeDuration();

    public native MapImage getImage();

    public native Metadata getMetadata();

    public native double getOpacity();

    public native String getText();

    public native TextStyle getTextStyle();

    public native List<MapMeasureRange> getVisibilityRanges();

    public native boolean isOverlapAllowed();

    public native void setAnchor(Anchor2D anchor2D);

    public native void setCoordinates(GeoCoordinates geoCoordinates);

    public native void setDrawOrder(int i);

    public native void setFadeDuration(Duration duration);

    public native void setImage(MapImage mapImage);

    public native void setMetadata(Metadata metadata);

    public native void setOpacity(double d);

    public native void setOverlapAllowed(boolean z);

    public native void setText(String str);

    public native void setTextStyle(TextStyle textStyle);

    public native void setVisibilityRanges(List<MapMeasureRange> list);

    public native void startAnimation(MapMarkerAnimation mapMarkerAnimation, AnimationListener animationListener);

    public static final class TextStyle extends NativeBase {
        private native void cacheThisInstance();

        /* JADX INFO: Access modifiers changed from: private */
        public static native void disposeNativeHandle(long j);

        private static native long make();

        private static native long make(double d, Color color, double d2, Color color2, List<Placement> list) throws InstantiationException;

        private static native long make(double d, Color color, double d2, Color color2, List<Placement> list, String str) throws InstantiationException;

        public native String getFontName();

        public native List<Placement> getPlacements();

        public native Color getTextColor();

        public native Color getTextOutlineColor();

        public native double getTextOutlineSize();

        public native double getTextSize();

        public enum InstantiationErrorCode {
            NON_POSITIVE_TEXT_SIZE(1),
            NEGATIVE_TEXT_OUTLINE_SIZE(2),
            EMPTY_TEXT_PLACEMENT_LIST(3),
            DUPLICATE_TEXT_PLACEMENT_VALUES(4);

            public final int value;

            InstantiationErrorCode(int i) {
                this.value = i;
            }
        }

        public enum Placement {
            CENTER(0),
            TOP(1),
            TOP_RIGHT(2),
            RIGHT(3),
            BOTTOM_RIGHT(4),
            BOTTOM(5),
            BOTTOM_LEFT(6),
            LEFT(7),
            TOP_LEFT(8);

            public final int value;

            Placement(int i) {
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

        public TextStyle() {
            this(make(), null);
            cacheThisInstance();
        }

        public TextStyle(double d, Color color, double d2, Color color2, List<Placement> list) throws InstantiationException {
            this(make(d, color, d2, color2, list), null);
            cacheThisInstance();
        }

        public TextStyle(double d, Color color, double d2, Color color2, List<Placement> list, String str) throws InstantiationException {
            this(make(d, color, d2, color2, list, str), null);
            cacheThisInstance();
        }

        protected TextStyle(long j, Object obj) {
            super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapMarker.TextStyle.1
                @Override // com.here.NativeBase.Disposer
                public void disposeNative(long j2) {
                    TextStyle.disposeNativeHandle(j2);
                }
            });
        }
    }

    public MapMarker(GeoCoordinates geoCoordinates, MapImage mapImage) {
        this(make(geoCoordinates, mapImage), (Object) null);
        cacheThisInstance();
    }

    public MapMarker(GeoCoordinates geoCoordinates, MapImage mapImage, String str) {
        this(make(geoCoordinates, mapImage, str), (Object) null);
        cacheThisInstance();
    }

    public MapMarker(GeoCoordinates geoCoordinates, MapImage mapImage, Anchor2D anchor2D) {
        this(make(geoCoordinates, mapImage, anchor2D), (Object) null);
        cacheThisInstance();
    }

    protected MapMarker(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapMarker.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapMarker.disposeNativeHandle(j2);
            }
        });
    }
}

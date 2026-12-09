package com.here.sdk.mapview;

import com.here.NativeBase;
import com.here.sdk.core.Anchor2D;
import com.here.sdk.core.Color;
import com.here.sdk.core.NamedColor;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class MapMarkerCluster extends NativeBase {

    public static final class CounterStyle {
        public Color textColor = NamedColor.WHITE;
        public double fontSize = 20.0d;
        public Anchor2D textAnchor = new Anchor2D();
        public int maxCountNumber = 99;
        public String aboveMaxText = "+99";
    }

    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make(ImageStyle imageStyle);

    private static native long make(ImageStyle imageStyle, CounterStyle counterStyle);

    public native void addMapMarker(MapMarker mapMarker);

    public native void addMapMarkers(List<MapMarker> list);

    public native List<MapMarker> getMarkers();

    public native double getOpacity();

    public native void removeAllMapMarkers();

    public native void removeMapMarker(MapMarker mapMarker);

    public native void removeMapMarkers(List<MapMarker> list);

    public native void setOpacity(double d);

    public static final class Grouping {
        public List<MapMarker> markers;
        public MapMarkerCluster parent;

        public Grouping(List<MapMarker> list, MapMarkerCluster mapMarkerCluster) {
            this.markers = list;
            this.parent = mapMarkerCluster;
        }
    }

    public static final class ImageStyle {
        public final Anchor2D anchor;
        public final MapImage image;

        private static native ImageStyle make(MapImage mapImage);

        private static native ImageStyle make(MapImage mapImage, Anchor2D anchor2D);

        public ImageStyle(MapImage mapImage, Anchor2D anchor2D) {
            ImageStyle imageStyleMake = make(mapImage, anchor2D);
            this.image = imageStyleMake.image;
            this.anchor = imageStyleMake.anchor;
        }

        public ImageStyle(MapImage mapImage) {
            ImageStyle imageStyleMake = make(mapImage);
            this.image = imageStyleMake.image;
            this.anchor = imageStyleMake.anchor;
        }
    }

    public MapMarkerCluster(ImageStyle imageStyle) {
        this(make(imageStyle), (Object) null);
        cacheThisInstance();
    }

    public MapMarkerCluster(ImageStyle imageStyle, CounterStyle counterStyle) {
        this(make(imageStyle, counterStyle), (Object) null);
        cacheThisInstance();
    }

    protected MapMarkerCluster(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapMarkerCluster.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapMarkerCluster.disposeNativeHandle(j2);
            }
        });
    }
}

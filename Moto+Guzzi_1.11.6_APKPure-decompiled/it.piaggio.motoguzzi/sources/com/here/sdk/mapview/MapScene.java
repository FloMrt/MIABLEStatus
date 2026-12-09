package com.here.sdk.mapview;

import com.here.NativeBase;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class MapScene extends NativeBase {

    @FunctionalInterface
    interface GetLayersInfoCallback {
        void onMapSceneLayersInfoResult(Map<String, VisibilityState> map);
    }

    @FunctionalInterface
    public interface LoadSceneCallback {
        void onLoadScene(MapError mapError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native void addMapArrow(MapArrow mapArrow);

    public native void addMapImageOverlay(MapImageOverlay mapImageOverlay);

    public native void addMapMarker(MapMarker mapMarker);

    public native void addMapMarker3d(MapMarker3D mapMarker3D);

    public native void addMapMarkerCluster(MapMarkerCluster mapMarkerCluster);

    public native void addMapMarkers(List<MapMarker> list);

    public native void addMapPolygon(MapPolygon mapPolygon);

    public native void addMapPolyline(MapPolyline mapPolyline);

    public native void addMapPolylines(List<MapPolyline> list);

    native void addMapSceneConfigurationChangeListener(MapSceneConfigurationChangeListener mapSceneConfigurationChangeListener);

    public native void disableFeatures(List<String> list);

    public native void enableFeatures(Map<String, String> map);

    public native Map<String, String> getActiveFeatures();

    native void getLayersInfo(GetLayersInfoCallback getLayersInfoCallback);

    public native MapSceneLights getLights();

    public native Map<String, List<String>> getSupportedFeatures();

    public native void loadScene(MapScheme mapScheme, LoadSceneCallback loadSceneCallback);

    public native void loadScene(String str, LoadSceneCallback loadSceneCallback);

    public native void loadScene(String str, WatermarkStyle watermarkStyle, LoadSceneCallback loadSceneCallback);

    public native void reloadScene();

    public native void removeMapArrow(MapArrow mapArrow);

    public native void removeMapImageOverlay(MapImageOverlay mapImageOverlay);

    public native void removeMapMarker(MapMarker mapMarker);

    public native void removeMapMarker3d(MapMarker3D mapMarker3D);

    public native void removeMapMarkerCluster(MapMarkerCluster mapMarkerCluster);

    public native void removeMapMarkers(List<MapMarker> list);

    public native void removeMapPolygon(MapPolygon mapPolygon);

    public native void removeMapPolyline(MapPolyline mapPolyline);

    public native void removeMapPolylines(List<MapPolyline> list);

    native void removeMapSceneConfigurationChangeListener(MapSceneConfigurationChangeListener mapSceneConfigurationChangeListener);

    public native void setLayerVisibility(String str, VisibilityState visibilityState);

    public static final class MapPickFilter extends NativeBase {
        private native void cacheThisInstance();

        /* JADX INFO: Access modifiers changed from: private */
        public static native void disposeNativeHandle(long j);

        private static native long make(List<ContentType> list);

        public enum ContentType {
            MAP_ITEMS(0),
            MAP_CONTENT(1),
            CUSTOM_LAYER_DATA(2);

            public final int value;

            ContentType(int i) {
                this.value = i;
            }
        }

        public MapPickFilter(List<ContentType> list) {
            this(make(list), null);
            cacheThisInstance();
        }

        protected MapPickFilter(long j, Object obj) {
            super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapScene.MapPickFilter.1
                @Override // com.here.NativeBase.Disposer
                public void disposeNative(long j2) {
                    MapPickFilter.disposeNativeHandle(j2);
                }
            });
        }
    }

    static class LoadSceneCallbackImpl extends NativeBase implements LoadSceneCallback {
        /* JADX INFO: Access modifiers changed from: private */
        public static native void disposeNativeHandle(long j);

        @Override // com.here.sdk.mapview.MapScene.LoadSceneCallback
        public native void onLoadScene(MapError mapError);

        protected LoadSceneCallbackImpl(long j, Object obj) {
            super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapScene.LoadSceneCallbackImpl.1
                @Override // com.here.NativeBase.Disposer
                public void disposeNative(long j2) {
                    LoadSceneCallbackImpl.disposeNativeHandle(j2);
                }
            });
        }
    }

    static class GetLayersInfoCallbackImpl extends NativeBase implements GetLayersInfoCallback {
        /* JADX INFO: Access modifiers changed from: private */
        public static native void disposeNativeHandle(long j);

        @Override // com.here.sdk.mapview.MapScene.GetLayersInfoCallback
        public native void onMapSceneLayersInfoResult(Map<String, VisibilityState> map);

        protected GetLayersInfoCallbackImpl(long j, Object obj) {
            super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapScene.GetLayersInfoCallbackImpl.1
                @Override // com.here.NativeBase.Disposer
                public void disposeNative(long j2) {
                    GetLayersInfoCallbackImpl.disposeNativeHandle(j2);
                }
            });
        }
    }

    protected MapScene(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapScene.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapScene.disposeNativeHandle(j2);
            }
        });
    }
}

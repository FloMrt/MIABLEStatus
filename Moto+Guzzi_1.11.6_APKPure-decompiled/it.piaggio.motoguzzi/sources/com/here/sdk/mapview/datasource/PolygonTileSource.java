package com.here.sdk.mapview.datasource;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface PolygonTileSource extends TileSource {

    public interface LoadResultHandler {
        void failed(TileKey tileKey);

        void loaded(TileKey tileKey, List<PolygonData> list, TileSource.TileMetadata tileMetadata);
    }

    TileSource.LoadTileRequestHandle loadTile(TileKey tileKey, LoadResultHandler loadResultHandler);

    public static class LoadResultHandlerImpl extends NativeBase implements LoadResultHandler {
        /* JADX INFO: Access modifiers changed from: private */
        public static native void disposeNativeHandle(long j);

        @Override // com.here.sdk.mapview.datasource.PolygonTileSource.LoadResultHandler
        public native void failed(TileKey tileKey);

        @Override // com.here.sdk.mapview.datasource.PolygonTileSource.LoadResultHandler
        public native void loaded(TileKey tileKey, List<PolygonData> list, TileSource.TileMetadata tileMetadata);

        protected LoadResultHandlerImpl(long j, Object obj) {
            super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.PolygonTileSource.LoadResultHandlerImpl.1
                @Override // com.here.NativeBase.Disposer
                public void disposeNative(long j2) {
                    LoadResultHandlerImpl.disposeNativeHandle(j2);
                }
            });
        }
    }
}

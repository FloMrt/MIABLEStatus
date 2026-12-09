package com.here.sdk.mapview.datasource;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public interface RasterTileSource extends TileSource {

    public interface LoadResultHandler {
        void failed(TileKey tileKey);

        void loaded(TileKey tileKey, byte[] bArr, TileSource.TileMetadata tileMetadata);
    }

    TileSource.LoadTileRequestHandle loadTile(TileKey tileKey, LoadResultHandler loadResultHandler);

    public static class LoadResultHandlerImpl extends NativeBase implements LoadResultHandler {
        /* JADX INFO: Access modifiers changed from: private */
        public static native void disposeNativeHandle(long j);

        @Override // com.here.sdk.mapview.datasource.RasterTileSource.LoadResultHandler
        public native void failed(TileKey tileKey);

        @Override // com.here.sdk.mapview.datasource.RasterTileSource.LoadResultHandler
        public native void loaded(TileKey tileKey, byte[] bArr, TileSource.TileMetadata tileMetadata);

        protected LoadResultHandlerImpl(long j, Object obj) {
            super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.RasterTileSource.LoadResultHandlerImpl.1
                @Override // com.here.NativeBase.Disposer
                public void disposeNative(long j2) {
                    LoadResultHandlerImpl.disposeNativeHandle(j2);
                }
            });
        }
    }
}

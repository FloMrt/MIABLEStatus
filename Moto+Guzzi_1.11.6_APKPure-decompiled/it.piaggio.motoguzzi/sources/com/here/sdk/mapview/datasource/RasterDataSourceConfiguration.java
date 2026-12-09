package com.here.sdk.mapview.datasource;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class RasterDataSourceConfiguration {
    public Cache cache;
    public boolean ignoreExpiredData;
    public String name;
    public Provider provider;

    public static final class Provider {
        public boolean hasAlphaChannel;
        public Map<String, String> headers;
        public List<Integer> storageLevels;
        public TilingScheme tilingScheme;
        public TileUrlProviderCallback urlProvider;

        public Provider(TileUrlProviderCallback tileUrlProviderCallback, TilingScheme tilingScheme, List<Integer> list, boolean z, Map<String, String> map) {
            this.urlProvider = tileUrlProviderCallback;
            this.tilingScheme = tilingScheme;
            this.storageLevels = list;
            this.hasAlphaChannel = z;
            this.headers = map;
        }

        public Provider(TileUrlProviderCallback tileUrlProviderCallback, TilingScheme tilingScheme, List<Integer> list) {
            this.urlProvider = tileUrlProviderCallback;
            this.tilingScheme = tilingScheme;
            this.storageLevels = list;
            this.hasAlphaChannel = false;
            this.headers = null;
        }
    }

    public static final class Cache {
        public long diskSize;
        public String path;

        public Cache(String str) {
            this.path = str;
            this.diskSize = 33554432L;
        }

        public Cache(String str, long j) {
            this.path = str;
            this.diskSize = j;
        }
    }

    public RasterDataSourceConfiguration(String str, Provider provider, Cache cache) {
        this.name = str;
        this.provider = provider;
        this.cache = cache;
        this.ignoreExpiredData = false;
    }

    public RasterDataSourceConfiguration(String str, Provider provider, Cache cache, boolean z) {
        this.name = str;
        this.provider = provider;
        this.cache = cache;
        this.ignoreExpiredData = z;
    }
}

package com.here.sdk.mapview.datasource;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class RasterDataSourceConfigurationUpdate {
    public Long cacheDiskSize;
    public Boolean ignoreExpiredData;
    public Map<String, String> providerHeaders;

    public RasterDataSourceConfigurationUpdate(Map<String, String> map, Boolean bool, Long l) {
        this.providerHeaders = map;
        this.ignoreExpiredData = bool;
        this.cacheDiskSize = l;
    }
}

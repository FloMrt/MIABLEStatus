package com.here.sdk.maploader.remote.connection;

/* JADX INFO: loaded from: classes4.dex */
public enum ExternalMapDataSourceErrorCode {
    INTERNAL_ERROR(1),
    ADD_CATALOG_ERROR(2),
    INVALID_CREDENTIALS(3),
    SERVICE_REGISTER_ERROR(4),
    CLIENT_DISPOSED_ERROR(5),
    SERVER_UNAVAILABLE(6);

    public final int value;

    ExternalMapDataSourceErrorCode(int i) {
        this.value = i;
    }
}

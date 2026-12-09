package com.here.sdk.maploader.remote.connection;

/* JADX INFO: loaded from: classes4.dex */
public final class ExternalMapDataSourceException extends Exception {
    public final ExternalMapDataSourceErrorCode error;

    public ExternalMapDataSourceException(ExternalMapDataSourceErrorCode externalMapDataSourceErrorCode) {
        super(externalMapDataSourceErrorCode.toString());
        this.error = externalMapDataSourceErrorCode;
    }
}

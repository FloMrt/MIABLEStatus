package com.here.sdk.search;

/* JADX INFO: loaded from: classes4.dex */
public enum W3WSearchError {
    BAD_WORDS(0),
    BAD_LANGUAGE(1),
    MISSING_WORDS(2),
    PARSING_ERROR(3),
    INTERNAL_ERROR(4),
    SERVER_UNREACHABLE(5),
    HTTP_ERROR(6),
    AUTHENTICATION_FAILED(7),
    EXCEEDED_USAGE_LIMIT(8),
    TIMED_OUT(9),
    OFFLINE(10),
    OPERATION_CANCELLED(11),
    PROXY_AUTHENTICATION_FAILED(12),
    PROXY_SERVER_UNREACHABLE(13),
    UNKNOWN(14);

    public final int value;

    W3WSearchError(int i) {
        this.value = i;
    }
}

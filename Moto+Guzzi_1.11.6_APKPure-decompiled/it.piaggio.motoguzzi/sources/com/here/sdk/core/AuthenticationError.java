package com.here.sdk.core;

/* JADX INFO: loaded from: classes4.dex */
public enum AuthenticationError {
    INVALID_PARAMETER(1),
    AUTHENTICATION_FAILED(2),
    NO_CONNECTION(3),
    OPERATION_AFTER_DISPOSE(4);

    public final int value;

    AuthenticationError(int i) {
        this.value = i;
    }
}

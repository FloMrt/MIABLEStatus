package com.here.sdk.core;

/* JADX INFO: loaded from: classes4.dex */
public final class AuthenticationException extends Exception {
    public final AuthenticationError error;

    public AuthenticationException(AuthenticationError authenticationError) {
        super(authenticationError.toString());
        this.error = authenticationError;
    }
}

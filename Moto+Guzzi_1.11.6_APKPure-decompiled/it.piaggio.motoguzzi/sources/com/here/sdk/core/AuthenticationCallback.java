package com.here.sdk.core;

/* JADX INFO: loaded from: classes4.dex */
@FunctionalInterface
public interface AuthenticationCallback {
    void onTokenReceived(AuthenticationError authenticationError, AuthenticationData authenticationData);
}

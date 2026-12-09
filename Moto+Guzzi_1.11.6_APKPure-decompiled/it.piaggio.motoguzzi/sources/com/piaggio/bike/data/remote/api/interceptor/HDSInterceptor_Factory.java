package com.piaggio.bike.data.remote.api.interceptor;

import com.piaggio.bike.data.remote.api.authenticator.HDSTokenProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class HDSInterceptor_Factory implements Factory<HDSInterceptor> {
    private final Provider<HDSTokenProvider> tokenProvider;

    private HDSInterceptor_Factory(Provider<HDSTokenProvider> tokenProvider) {
        this.tokenProvider = tokenProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public HDSInterceptor get() {
        return newInstance(this.tokenProvider.get());
    }

    public static HDSInterceptor_Factory create(Provider<HDSTokenProvider> tokenProvider) {
        return new HDSInterceptor_Factory(tokenProvider);
    }

    public static HDSInterceptor newInstance(HDSTokenProvider tokenProvider) {
        return new HDSInterceptor(tokenProvider);
    }
}

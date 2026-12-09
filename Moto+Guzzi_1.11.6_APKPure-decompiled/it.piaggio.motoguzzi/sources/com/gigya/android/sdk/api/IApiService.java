package com.gigya.android.sdk.api;

/* JADX INFO: loaded from: classes3.dex */
public interface IApiService {
    void cancel(String str);

    void getSdkConfig(ApiService.IApiServiceResponse iApiServiceResponse);

    void release();

    void send(GigyaApiRequest gigyaApiRequest, ApiService.IApiServiceResponse iApiServiceResponse);

    void send(GigyaApiRequest gigyaApiRequest, boolean z, ApiService.IApiServiceResponse iApiServiceResponse);
}

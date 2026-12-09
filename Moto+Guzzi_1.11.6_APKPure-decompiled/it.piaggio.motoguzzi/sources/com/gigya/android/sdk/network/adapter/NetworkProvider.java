package com.gigya.android.sdk.network.adapter;

import com.gigya.android.sdk.api.GigyaApiRequest;
import com.gigya.android.sdk.api.IApiRequestFactory;

/* JADX INFO: loaded from: classes3.dex */
public abstract class NetworkProvider {
    public boolean _blocked = false;
    public IApiRequestFactory _requestFactory;

    public abstract void addToQueue(GigyaApiRequest gigyaApiRequest, IRestAdapterCallback iRestAdapterCallback);

    public abstract void addToQueueUnsigned(GigyaApiRequest gigyaApiRequest, IRestAdapterCallback iRestAdapterCallback);

    public abstract void cancel(String str);

    public abstract void sendBlocking(GigyaApiRequest gigyaApiRequest, IRestAdapterCallback iRestAdapterCallback);

    public NetworkProvider(IApiRequestFactory iApiRequestFactory) {
        this._requestFactory = iApiRequestFactory;
    }

    public void block() {
        this._blocked = true;
    }

    public void release() {
        this._blocked = false;
    }
}

package com.gigya.android.sdk.network.adapter;

import android.content.Context;
import com.gigya.android.sdk.api.GigyaApiRequest;
import com.gigya.android.sdk.api.IApiRequestFactory;

/* JADX INFO: loaded from: classes3.dex */
public class RestAdapter implements IRestAdapter {
    public static final int GET = HttpMethod.GET.intValue();
    public static final int POST = HttpMethod.POST.intValue();
    private NetworkProvider _networkProvider;

    public enum HttpMethod {
        GET(0),
        POST(1);

        private final int method;

        HttpMethod(int i) {
            this.method = i;
        }

        public int intValue() {
            return this.method;
        }

        public static HttpMethod fromInt(int i) {
            if (i == 1) {
                return POST;
            }
            return GET;
        }
    }

    public RestAdapter(Context context, IApiRequestFactory iApiRequestFactory) {
        if (VolleyNetworkProvider.isAvailable()) {
            this._networkProvider = new VolleyNetworkProvider(iApiRequestFactory, context);
        } else if (OkHttpNetworkAdapter.INSTANCE.isAvailable()) {
            this._networkProvider = new OkHttpNetworkAdapter(iApiRequestFactory);
        } else {
            this._networkProvider = new HttpNetworkProvider(iApiRequestFactory);
        }
    }

    @Override // com.gigya.android.sdk.network.adapter.IRestAdapter
    public void forceDefaultRestAdapter(IApiRequestFactory iApiRequestFactory) {
        this._networkProvider = null;
        this._networkProvider = new HttpNetworkProvider(iApiRequestFactory);
    }

    @Override // com.gigya.android.sdk.network.adapter.IRestAdapter
    public void send(GigyaApiRequest gigyaApiRequest, boolean z, IRestAdapterCallback iRestAdapterCallback) {
        if (z) {
            sendBlocking(gigyaApiRequest, iRestAdapterCallback);
        } else {
            this._networkProvider.addToQueue(gigyaApiRequest, iRestAdapterCallback);
        }
    }

    @Override // com.gigya.android.sdk.network.adapter.IRestAdapter
    public void sendUnsigned(GigyaApiRequest gigyaApiRequest, IRestAdapterCallback iRestAdapterCallback) {
        this._networkProvider.addToQueueUnsigned(gigyaApiRequest, iRestAdapterCallback);
    }

    @Override // com.gigya.android.sdk.network.adapter.IRestAdapter
    public void sendBlocking(GigyaApiRequest gigyaApiRequest, IRestAdapterCallback iRestAdapterCallback) {
        this._networkProvider.sendBlocking(gigyaApiRequest, iRestAdapterCallback);
    }

    @Override // com.gigya.android.sdk.network.adapter.IRestAdapter
    public void block() {
        this._networkProvider.block();
    }

    @Override // com.gigya.android.sdk.network.adapter.IRestAdapter
    public void release() {
        this._networkProvider.release();
    }

    @Override // com.gigya.android.sdk.network.adapter.IRestAdapter
    public void cancel(String str) {
        this._networkProvider.cancel(str);
    }

    @Override // com.gigya.android.sdk.network.adapter.IRestAdapter
    public String getProviderType() {
        try {
            return this._networkProvider.getClass().getSimpleName();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

package com.gigya.android.sdk.interruption.tfa;

import com.gigya.android.sdk.GigyaLoginCallback;
import com.gigya.android.sdk.api.GigyaApiResponse;
import com.gigya.android.sdk.containers.IoCContainer;

/* JADX INFO: loaded from: classes3.dex */
public class TFAResolverFactory {
    private final IoCContainer _container;
    private final GigyaApiResponse _interruption;
    private final GigyaLoginCallback _loginCallback;

    public TFAResolverFactory(IoCContainer ioCContainer, GigyaLoginCallback gigyaLoginCallback, GigyaApiResponse gigyaApiResponse) {
        this._container = ioCContainer;
        this._loginCallback = gigyaLoginCallback;
        this._interruption = gigyaApiResponse;
    }

    public <T extends TFAResolver> T getResolverFor(Class<T> cls) {
        IoCContainer ioCContainerM629clone = this._container.m629clone();
        ioCContainerM629clone.bind(GigyaLoginCallback.class, this._loginCallback).bind(GigyaApiResponse.class, this._interruption);
        try {
            return (T) ioCContainerM629clone.createInstance(cls, true);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            ioCContainerM629clone.dispose();
        }
    }
}

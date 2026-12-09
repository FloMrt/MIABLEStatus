package it.dtales.aprilia.navigator.gpx;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class GpxRouteParserImpl_Factory implements Factory<GpxRouteParserImpl> {
    private final Provider<Context> contextProvider;

    private GpxRouteParserImpl_Factory(Provider<Context> contextProvider) {
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public GpxRouteParserImpl get() {
        return newInstance(this.contextProvider.get());
    }

    public static GpxRouteParserImpl_Factory create(Provider<Context> contextProvider) {
        return new GpxRouteParserImpl_Factory(contextProvider);
    }

    public static GpxRouteParserImpl newInstance(Context context) {
        return new GpxRouteParserImpl(context);
    }
}

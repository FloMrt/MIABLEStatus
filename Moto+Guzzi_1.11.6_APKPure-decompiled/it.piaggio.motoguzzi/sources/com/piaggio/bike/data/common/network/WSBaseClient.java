package com.piaggio.bike.data.common.network;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cache;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: WSBaseClient.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#H\u0002J\u001e\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010\u0002\u001a\u00020\u00032\n\u0010'\u001a\u0006\u0012\u0002\b\u00030(H\u0002J$\u0010)\u001a\u00020*2\u0006\u0010\u0002\u001a\u00020\u00032\n\u0010'\u001a\u0006\u0012\u0002\b\u00030(2\u0006\u0010+\u001a\u00020,H\u0002J \u0010%\u001a\b\u0012\u0004\u0012\u0002H.0-\"\u0004\b\u0000\u0010.2\f\u0010'\u001a\b\u0012\u0004\u0012\u0002H.0(J8\u0010)\u001a\u00020*\"\b\b\u0000\u0010.*\u00020\u00012\f\u0010'\u001a\b\u0012\u0004\u0012\u0002H.0(2\u0018\u0010/\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H.0-\u0012\u0004\u0012\u00020*00J*\u00101\u001a\u00020*\"\u0004\b\u0000\u0010.2\f\u00102\u001a\b\u0012\u0004\u0012\u0002H.0(2\f\u00103\u001a\b\u0012\u0004\u0012\u0002H.0-H\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\n \u000b*\u0004\u0018\u00010\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0012X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u0012X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/piaggio/bike/data/common/network/WSBaseClient;", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "baseUrl", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "getBaseUrl", "()Ljava/lang/String;", "TAG", "kotlin.jvm.PlatformType", "getTAG", "mHttpClient", "Lokhttp3/OkHttpClient;", "getMHttpClient", "()Lokhttp3/OkHttpClient;", "cacheSize", "", "getCacheSize", "()J", "connectTimeout", "getConnectTimeout", "readTimeout", "getReadTimeout", "cache", "Lokhttp3/Cache;", "getCache", "()Lokhttp3/Cache;", "mContext", "getMContext", "()Landroid/content/Context;", "mMainHandler", "Landroid/os/Handler;", "setupClient", "Lokhttp3/OkHttpClient$Builder;", "client", "executeSync", "Lokhttp3/Response;", "wsRequest", "Lcom/piaggio/bike/data/common/network/WSRequest;", "executeAsync", "", "callback", "Lokhttp3/Callback;", "Lcom/piaggio/bike/data/common/network/WSResult;", ExifInterface.GPS_DIRECTION_TRUE, "onResult", "Lkotlin/Function1;", "interceptResult", "request", "result", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class WSBaseClient {
    private final String TAG;
    private final String baseUrl;
    private final Cache cache;
    private final long cacheSize;
    private final long connectTimeout;
    private final Context mContext;
    private final OkHttpClient mHttpClient;
    private Handler mMainHandler;
    private final long readTimeout;

    private final OkHttpClient.Builder setupClient(OkHttpClient.Builder client) {
        return client;
    }

    protected <T> void interceptResult(WSRequest<T> request, WSResult<T> result) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(result, "result");
    }

    public WSBaseClient(Context context, String baseUrl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        this.baseUrl = baseUrl;
        this.TAG = WSBaseClient.class.getName();
        this.cacheSize = 10485760L;
        this.connectTimeout = 30L;
        this.readTimeout = 30L;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.mContext = applicationContext;
        this.mHttpClient = setupClient(new OkHttpClient.Builder().connectTimeout(30L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).connectionPool(new ConnectionPool()).followRedirects(true).followSslRedirects(true).retryOnConnectionFailure(true)).build();
        File cacheDir = context.getCacheDir();
        Intrinsics.checkNotNullExpressionValue(cacheDir, "getCacheDir(...)");
        this.cache = new Cache(cacheDir, 10485760L);
        this.mMainHandler = new Handler(Looper.getMainLooper());
    }

    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final OkHttpClient getMHttpClient() {
        return this.mHttpClient;
    }

    public final long getCacheSize() {
        return this.cacheSize;
    }

    public final long getConnectTimeout() {
        return this.connectTimeout;
    }

    public final long getReadTimeout() {
        return this.readTimeout;
    }

    public final Cache getCache() {
        return this.cache;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    private final Response executeSync(Context context, WSRequest<?> wsRequest) {
        try {
            Call callNewCall = wsRequest.customizeHttpClient(this.mHttpClient).newCall(wsRequest.createRequest(context, this.baseUrl));
            wsRequest.setCall(callNewCall);
            return callNewCall.execute();
        } catch (IOException e) {
            Log.e(this.TAG, "Exception: " + e);
            return null;
        }
    }

    private final void executeAsync(Context context, WSRequest<?> wsRequest, Callback callback) {
        Call callNewCall = wsRequest.customizeHttpClient(this.mHttpClient).newCall(wsRequest.createRequest(context, this.baseUrl));
        wsRequest.setCall(callNewCall);
        callNewCall.enqueue(callback);
    }

    public final <T> WSResult<T> executeSync(WSRequest<T> wsRequest) {
        WSRequest<T> wSRequest;
        Intrinsics.checkNotNullParameter(wsRequest, "wsRequest");
        if (wsRequest.getUseCache()) {
            T cachedData = wsRequest.getCachedData(this.mContext);
            if (cachedData != null) {
                Log.w(this.TAG, "Cache hit for request " + wsRequest.getTAG() + "!");
                WSResult<T> wSResult = new WSResult<>(wsRequest, cachedData, true, null, null, 24, null);
                wSResult.setDataFromCache(true);
                return wSResult;
            }
            wSRequest = wsRequest;
            Log.w(this.TAG, "Cache miss for request " + wSRequest.getTAG() + "!");
        } else {
            wSRequest = wsRequest;
        }
        WSResult<T> response = wSRequest.parseResponse(this.mContext, executeSync(this.mContext, wSRequest));
        interceptResult(wSRequest, response);
        return response;
    }

    public final <T> void executeAsync(WSRequest<T> wsRequest, Function1<? super WSResult<T>, Unit> onResult) {
        WSRequest<T> wSRequest;
        Intrinsics.checkNotNullParameter(wsRequest, "wsRequest");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        if (wsRequest.getUseCache()) {
            T cachedData = wsRequest.getCachedData(this.mContext);
            if (cachedData != null) {
                Log.w(this.TAG, "Cache hit for request " + wsRequest.getTAG() + "!");
                WSResult wSResult = new WSResult(wsRequest, cachedData, true, null, null, 24, null);
                wSResult.setDataFromCache(true);
                onResult.invoke(wSResult);
                return;
            }
            wSRequest = wsRequest;
            Log.w(this.TAG, "Cache miss for request " + wSRequest.getTAG() + "!");
        } else {
            wSRequest = wsRequest;
        }
        executeAsync(this.mContext, wSRequest, new AnonymousClass1(wSRequest, onResult));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.common.network.WSBaseClient$executeAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: WSBaseClient.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/piaggio/bike/data/common/network/WSBaseClient$executeAsync$1", "Lokhttp3/Callback;", "onResponse", "", NotificationCompat.CATEGORY_CALL, "Lokhttp3/Call;", "response", "Lokhttp3/Response;", "onFailure", "e", "Ljava/io/IOException;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AnonymousClass1 implements Callback {
        final /* synthetic */ Function1<WSResult<T>, Unit> $onResult;
        final /* synthetic */ WSRequest<T> $wsRequest;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(WSRequest<T> wSRequest, Function1<? super WSResult<T>, Unit> function1) {
            this.$wsRequest = wSRequest;
            this.$onResult = function1;
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, final Response response) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            Handler handler = WSBaseClient.this.mMainHandler;
            if (handler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMainHandler");
                handler = null;
            }
            final WSRequest<T> wSRequest = this.$wsRequest;
            final WSBaseClient wSBaseClient = WSBaseClient.this;
            final Function1<WSResult<T>, Unit> function1 = this.$onResult;
            handler.post(new Runnable() { // from class: com.piaggio.bike.data.common.network.WSBaseClient$executeAsync$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    WSBaseClient.AnonymousClass1.onResponse$lambda$0(wSRequest, wSBaseClient, response, function1);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onResponse$lambda$0(WSRequest wSRequest, WSBaseClient wSBaseClient, Response response, Function1 function1) {
            WSResult response2 = wSRequest.parseResponse(wSBaseClient.getMContext(), response);
            wSBaseClient.interceptResult(wSRequest, response2);
            function1.invoke(response2);
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(e, "e");
            Handler handler = WSBaseClient.this.mMainHandler;
            if (handler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMainHandler");
                handler = null;
            }
            final WSRequest<T> wSRequest = this.$wsRequest;
            final WSBaseClient wSBaseClient = WSBaseClient.this;
            final Function1<WSResult<T>, Unit> function1 = this.$onResult;
            handler.post(new Runnable() { // from class: com.piaggio.bike.data.common.network.WSBaseClient$executeAsync$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    WSBaseClient.AnonymousClass1.onFailure$lambda$1(wSRequest, wSBaseClient, function1);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onFailure$lambda$1(WSRequest wSRequest, WSBaseClient wSBaseClient, Function1 function1) {
            function1.invoke(wSRequest.parseResponse(wSBaseClient.getMContext(), null));
        }
    }
}

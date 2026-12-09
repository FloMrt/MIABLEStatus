package com.gigya.android.sdk.network.adapter;

import android.os.Handler;
import android.os.Looper;
import com.gigya.android.sdk.GigyaLogger;
import com.gigya.android.sdk.api.GigyaApiHttpRequest;
import com.gigya.android.sdk.network.GigyaError;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: OkHttpNetworkAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010J\n\u0010\u0013\u001a\u0004\u0018\u00010\fH\u0002J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u000eH\u0002J\b\u0010\u0016\u001a\u00020\u0012H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/gigya/android/sdk/network/adapter/OkHttpAsyncTask;", "", "callback", "Lcom/gigya/android/sdk/network/adapter/IRestAdapterCallback;", "client", "Lcom/gigya/android/sdk/network/adapter/NetworkClient;", "(Lcom/gigya/android/sdk/network/adapter/IRestAdapterCallback;Lcom/gigya/android/sdk/network/adapter/NetworkClient;)V", "getCallback", "()Lcom/gigya/android/sdk/network/adapter/IRestAdapterCallback;", "executor", "Ljava/util/concurrent/ExecutorService;", "handler", "Landroid/os/Handler;", "doInBackground", "Lcom/gigya/android/sdk/network/adapter/Result;", "request", "Lcom/gigya/android/sdk/api/GigyaApiHttpRequest;", "execute", "", "getHandler", "onPostExecute", "result", "shutDown", "Companion", "gigya-android-sdk-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class OkHttpAsyncTask {
    public static final String LOG_TAG = "OkHttpAsyncTask";
    public static final String REQUEST_CONTENT_TYPE = "application/x-www-form-urlencoded";
    private final IRestAdapterCallback callback;
    private final NetworkClient client;
    private ExecutorService executor;
    private Handler handler;

    public OkHttpAsyncTask(IRestAdapterCallback callback, NetworkClient client) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(client, "client");
        this.callback = callback;
        this.client = client;
        this.executor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.gigya.android.sdk.network.adapter.OkHttpAsyncTask$$ExternalSyntheticLambda2
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return OkHttpAsyncTask.m632_init_$lambda0(runnable);
            }
        });
    }

    public final IRestAdapterCallback getCallback() {
        return this.callback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-0, reason: not valid java name */
    public static final Thread m632_init_$lambda0(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setDaemon(true);
        return thread;
    }

    private final Handler getHandler() {
        if (this.handler == null) {
            synchronized (OkHttpAsyncTask.class) {
                this.handler = new Handler(Looper.getMainLooper());
                Unit unit = Unit.INSTANCE;
            }
        }
        return this.handler;
    }

    public final void execute(final GigyaApiHttpRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        ExecutorService executorService = this.executor;
        if (executorService != null) {
            executorService.execute(new Runnable() { // from class: com.gigya.android.sdk.network.adapter.OkHttpAsyncTask$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    OkHttpAsyncTask.m633execute$lambda4(request, this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: execute$lambda-4, reason: not valid java name */
    public static final void m633execute$lambda4(final GigyaApiHttpRequest request, final OkHttpAsyncTask this$0) {
        Intrinsics.checkNotNullParameter(request, "$request");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        GigyaLogger.debug(LOG_TAG, "Executor: execute request with " + request.getUrl());
        final Result resultDoInBackground = this$0.doInBackground(request);
        Handler handler = this$0.getHandler();
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.gigya.android.sdk.network.adapter.OkHttpAsyncTask$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    OkHttpAsyncTask.m634execute$lambda4$lambda3(request, resultDoInBackground, this$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: execute$lambda-4$lambda-3, reason: not valid java name */
    public static final void m634execute$lambda4$lambda3(GigyaApiHttpRequest request, Result result, OkHttpAsyncTask this$0) {
        Intrinsics.checkNotNullParameter(request, "$request");
        Intrinsics.checkNotNullParameter(result, "$result");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        GigyaLogger.debug(LOG_TAG, "Executor: post execute request with " + request.getUrl());
        this$0.onPostExecute(result);
        this$0.shutDown();
    }

    private final Result doInBackground(GigyaApiHttpRequest request) {
        Request.Builder builder = new Request.Builder();
        String url = request.getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "request.url");
        builder.url(url);
        HashMap<String, String> headers = request.getHeaders();
        if (headers != null) {
            builder.headers(Headers.INSTANCE.of(headers));
        }
        String encodedParams = request.getEncodedParams();
        if (encodedParams != null) {
            byte[] bytes = encodedParams.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            builder.post(RequestBody.Companion.create$default(RequestBody.INSTANCE, bytes, (MediaType) null, 0, 0, 7, (Object) null));
        }
        builder.header("Content-Type", "application/x-www-form-urlencoded");
        try {
            Response responseExecute = this.client.newCall(builder.build()).execute();
            int iCode = responseExecute.code();
            ResponseBody responseBodyBody = responseExecute.body();
            return new Result(iCode, responseBodyBody != null ? responseBodyBody.string() : null, responseExecute.headers().get("date"));
        } catch (Exception e) {
            e.printStackTrace();
            GigyaLogger.error(LOG_TAG, "Call execution exception with " + e.getMessage());
            return new Result(400106, null, null);
        }
    }

    private final void onPostExecute(Result result) {
        if (result.getCode() >= 400) {
            if (result.getCode() == 400106) {
                GigyaError gigyaError = new GigyaError(400106, "User is not connected to the required network or to any network", null);
                GigyaLogger.debug("GigyaApiResponse", "No network error");
                this.callback.onError(gigyaError);
                return;
            } else {
                int code = result.getCode();
                String result2 = result.getResult();
                Intrinsics.checkNotNull(result2);
                this.callback.onError(new GigyaError(code, result2, null));
                return;
            }
        }
        this.callback.onResponse(result.getResult(), result.getDate());
    }

    private final void shutDown() {
        ExecutorService executorService = this.executor;
        if (executorService != null) {
            Intrinsics.checkNotNull(executorService);
            executorService.shutdownNow();
        }
    }
}

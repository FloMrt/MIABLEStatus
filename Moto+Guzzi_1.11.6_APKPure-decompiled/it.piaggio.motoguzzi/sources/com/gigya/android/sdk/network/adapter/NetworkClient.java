package com.gigya.android.sdk.network.adapter;

import com.gigya.android.sdk.GigyaLogger;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.logging.HttpLoggingInterceptor;

/* JADX INFO: compiled from: OkHttpNetworkAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/gigya/android/sdk/network/adapter/NetworkClient;", "", "()V", "okHttpClient", "Lokhttp3/OkHttpClient;", "newCall", "Lokhttp3/Call;", "request", "Lokhttp3/Request;", "Companion", "gigya-android-sdk-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NetworkClient {
    public static final int DEFAULT_TIMEOUT = 30;
    private final OkHttpClient okHttpClient;

    /* JADX WARN: Multi-variable type inference failed */
    public NetworkClient() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.connectTimeout(30L, TimeUnit.SECONDS);
        builder.readTimeout(30L, TimeUnit.SECONDS);
        if (GigyaLogger.isDebug()) {
            builder.addInterceptor(new HttpLoggingInterceptor(null, 1, 0 == true ? 1 : 0).setLevel(HttpLoggingInterceptor.Level.BODY));
        }
        this.okHttpClient = builder.build();
    }

    public final Call newCall(Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.okHttpClient.newCall(request);
    }
}

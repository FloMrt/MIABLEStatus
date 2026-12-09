package com.piaggio.bike.data.remote.api.authenticator;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.gson.Gson;
import com.piaggio.bike.BuildConfig;
import com.piaggio.bike.data.remote.entity.response.OAuthTokenResponse;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import timber.log.Timber;

/* JADX INFO: compiled from: HDSTokenProvider.kt */
/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u0004\u0018\u00010\tJ\u0010\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\tJ\n\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/data/remote/api/authenticator/HDSTokenProvider;", "", "<init>", "()V", "gson", "Lcom/google/gson/Gson;", "client", "Lokhttp3/OkHttpClient;", SDKConstants.PARAM_ACCESS_TOKEN, "", "expiresAtMillis", "", "getToken", "renewToken", "rejectedToken", "requestNewToken", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HDSTokenProvider {
    private static final long EXPIRY_MARGIN_SECONDS = 60;
    private String accessToken;
    private long expiresAtMillis;
    private final Gson gson = new Gson();
    private final OkHttpClient client = new OkHttpClient();

    @Inject
    public HDSTokenProvider() {
    }

    public final synchronized String getToken() {
        String str = this.accessToken;
        if (str != null && System.currentTimeMillis() < this.expiresAtMillis) {
            return str;
        }
        return requestNewToken();
    }

    public final synchronized String renewToken(String rejectedToken) {
        Intrinsics.checkNotNullParameter(rejectedToken, "rejectedToken");
        String str = this.accessToken;
        if (str != null && !Intrinsics.areEqual(str, rejectedToken)) {
            Timber.INSTANCE.d("API40 token already renewed by another call, reusing it", new Object[0]);
            return str;
        }
        return requestNewToken();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String requestNewToken() {
        Long expiresIn;
        this.accessToken = null;
        this.expiresAtMillis = 0L;
        try {
            Response responseExecute = this.client.newCall(new Request.Builder().url(BuildConfig.HDS_OAUTH_TOKEN_URL).post(new FormBody.Builder(null, 1, 0 == true ? 1 : 0).add("grant_type", "client_credentials").add("client_id", BuildConfig.HDS_OAUTH_CLIENT_ID).add("client_secret", BuildConfig.HDS_OAUTH_CLIENT_SECRET).add("resource", BuildConfig.HDS_OAUTH_RESOURCE).build()).build()).execute();
            try {
                Response response = responseExecute;
                if (!response.isSuccessful()) {
                    Timber.INSTANCE.e("API40 token request failed: " + response.code() + " " + response.message(), new Object[0]);
                    CloseableKt.closeFinally(responseExecute, null);
                    return null;
                }
                Gson gson = this.gson;
                ResponseBody responseBodyBody = response.body();
                OAuthTokenResponse oAuthTokenResponse = (OAuthTokenResponse) gson.fromJson(responseBodyBody != null ? responseBodyBody.string() : null, OAuthTokenResponse.class);
                long jCoerceAtLeast = RangesKt.coerceAtLeast(((oAuthTokenResponse == null || (expiresIn = oAuthTokenResponse.getExpiresIn()) == null) ? 0L : expiresIn.longValue()) - EXPIRY_MARGIN_SECONDS, 0L);
                this.accessToken = oAuthTokenResponse != null ? oAuthTokenResponse.getAccessToken() : null;
                this.expiresAtMillis = System.currentTimeMillis() + (((long) 1000) * jCoerceAtLeast);
                Timber.INSTANCE.d("API40 token obtained, valid for " + jCoerceAtLeast + " seconds", new Object[0]);
                String str = this.accessToken;
                CloseableKt.closeFinally(responseExecute, null);
                return str;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(responseExecute, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            Timber.INSTANCE.e(e, "API40 token request failed", new Object[0]);
            return null;
        }
    }
}

package com.piaggio.bike.data.common.network;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.gigya.android.sdk.GigyaDefinitions;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: WSRequest.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0006H&J \u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH&J\u0017\u0010\u001e\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0017\u001a\u00020\u0018H\u0016¢\u0006\u0002\u0010\u001fJ\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!H\u0016J\u0006\u0010#\u001a\u00020$J\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b2\u0006\u0010&\u001a\u00020'R\u0012\u0010\u0005\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006("}, d2 = {"Lcom/piaggio/bike/data/common/network/WSRequest;", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/io/Serializable;", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", NotificationCompat.CATEGORY_CALL, "Lokhttp3/Call;", "getCall", "()Lokhttp3/Call;", "setCall", "(Lokhttp3/Call;)V", "useCache", "", "getUseCache", "()Z", "setUseCache", "(Z)V", "createRequest", "Lokhttp3/Request;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "baseUrl", "parseResponse", "Lcom/piaggio/bike/data/common/network/WSResult;", "response", "Lokhttp3/Response;", "getCachedData", "(Landroid/content/Context;)Ljava/lang/Object;", "customizeHttpClient", "Lokhttp3/OkHttpClient;", "okHttpClient", GigyaDefinitions.PushMode.CANCEL, "", "execute", "wsBaseClient", "Lcom/piaggio/bike/data/common/network/WSBaseClient;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WSRequest<T> implements Serializable {
    private Call call;
    private boolean useCache;

    public abstract Request createRequest(Context context, String baseUrl);

    public OkHttpClient customizeHttpClient(OkHttpClient okHttpClient) {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        return okHttpClient;
    }

    public T getCachedData(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public abstract String getTAG();

    public abstract WSResult<T> parseResponse(Context context, Response response);

    public final Call getCall() {
        return this.call;
    }

    public final void setCall(Call call) {
        this.call = call;
    }

    public boolean getUseCache() {
        return this.useCache;
    }

    public void setUseCache(boolean z) {
        this.useCache = z;
    }

    public final void cancel() {
        Call call = this.call;
        if (call != null) {
            call.cancel();
        }
    }

    public final WSResult<T> execute(WSBaseClient wsBaseClient) {
        Intrinsics.checkNotNullParameter(wsBaseClient, "wsBaseClient");
        return wsBaseClient.executeSync(this);
    }
}

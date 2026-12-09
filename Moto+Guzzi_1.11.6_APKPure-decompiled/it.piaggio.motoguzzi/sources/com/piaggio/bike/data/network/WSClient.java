package com.piaggio.bike.data.network;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import com.piaggio.bike.data.common.network.WSBaseClient;
import com.piaggio.bike.data.common.network.WSRequest;
import com.piaggio.bike.data.common.network.WSResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: WSClient.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\b\u001a\u00020\t\"\u0004\b\u0000\u0010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\n0\u000eH\u0014¨\u0006\u000f"}, d2 = {"Lcom/piaggio/bike/data/network/WSClient;", "Lcom/piaggio/bike/data/common/network/WSBaseClient;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "baseUrl", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "interceptResult", "", ExifInterface.GPS_DIRECTION_TRUE, "request", "Lcom/piaggio/bike/data/common/network/WSRequest;", "result", "Lcom/piaggio/bike/data/common/network/WSResult;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WSClient extends WSBaseClient {
    @Override // com.piaggio.bike.data.common.network.WSBaseClient
    protected <T> void interceptResult(WSRequest<T> request, WSResult<T> result) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(result, "result");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WSClient(Context context, String baseUrl) {
        super(context, baseUrl);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
    }
}

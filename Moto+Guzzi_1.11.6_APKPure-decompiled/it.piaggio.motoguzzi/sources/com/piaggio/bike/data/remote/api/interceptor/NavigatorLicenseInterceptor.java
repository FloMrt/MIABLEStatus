package com.piaggio.bike.data.remote.api.interceptor;

import com.piaggio.bike.data.remote.entity.exception.NavigatorLicenseNotFoundException;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.apache.olingo.odata2.core.ep.util.FormatXml;

/* JADX INFO: compiled from: NavigatorLicenseInterceptor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/data/remote/api/interceptor/NavigatorLicenseInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigatorLicenseInterceptor implements Interceptor {
    @Inject
    public NavigatorLicenseInterceptor() {
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        builderNewBuilder.header("cache-control", "no-cache");
        builderNewBuilder.header(FormatXml.APP_ACCEPT, "application/json");
        Response responseProceed = chain.proceed(builderNewBuilder.build());
        if (responseProceed.isSuccessful() || !StringsKt.contentEquals(responseProceed.peekBody(2048L).string(), "Vehicle ID not found", true)) {
            return responseProceed;
        }
        throw new NavigatorLicenseNotFoundException(null, 1, null);
    }
}

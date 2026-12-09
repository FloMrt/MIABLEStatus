package com.piaggio.bike.data.remote.api.interceptor;

import com.piaggio.bike.core.di.qualifier.Brand;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.data.sos.exception.ReportFallException;
import javax.inject.Inject;
import javax.inject.Singleton;
import javax.ws.rs.HttpMethod;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: SosInterceptor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\tH\u0002J\f\u0010\u000e\u001a\u00020\u000f*\u00020\u0010H\u0002J\f\u0010\u0011\u001a\u00020\u000f*\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/piaggio/bike/data/remote/api/interceptor/SosInterceptor;", "Lokhttp3/Interceptor;", "brand", "", "<init>", "(Ljava/lang/String;)V", "retryCount", "", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "retryCreateSOSProfile", "response", "isReportFallRequest", "", "Lokhttp3/Request;", "isCreateOrUpdateSOSProfileRequest", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SosInterceptor implements Interceptor {
    private static final long DELAY_AFTER_FAIL = 250;
    private static final int MAX_ATTEMPT_CREATE_SOS_PROFILE = 3;
    private final String brand;
    private int retryCount;

    @Inject
    public SosInterceptor(@Brand String brand) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        this.brand = brand;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws ReportFallException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        Request requestBuild = request.newBuilder().header("Authorization", "Bearer " + PersistentPreferences.INSTANCE.getSosAuthToken()).build();
        try {
            Response responseProceed = chain.proceed(requestBuild);
            if (isCreateOrUpdateSOSProfileRequest(request) && responseProceed.isSuccessful()) {
                PersistentPreferences.INSTANCE.setCreateUpdateSOSProfileFail(false);
            }
            if (isReportFallRequest(request) && !responseProceed.isSuccessful()) {
                throw new ReportFallException();
            }
            return (!isCreateOrUpdateSOSProfileRequest(request) || responseProceed.isSuccessful()) ? responseProceed : retryCreateSOSProfile(chain, responseProceed);
        } catch (Exception e) {
            Response.Builder builderCode = new Response.Builder().request(requestBuild).protocol(Protocol.HTTP_1_1).code(599);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            Response.Builder builderMessage = builderCode.message(message);
            String message2 = e.getMessage();
            Response responseBuild = builderMessage.body(message2 != null ? ResponseBody.INSTANCE.create(message2, (MediaType) null) : null).build();
            if (isReportFallRequest(request)) {
                throw new ReportFallException();
            }
            return isCreateOrUpdateSOSProfileRequest(request) ? retryCreateSOSProfile(chain, responseBuild) : responseBuild;
        }
    }

    private final Response retryCreateSOSProfile(Interceptor.Chain chain, Response response) throws InterruptedException {
        int i = this.retryCount;
        if (i < 3) {
            Thread.sleep(((long) i) * DELAY_AFTER_FAIL);
            this.retryCount++;
            response.close();
            return chain.call().clone().execute();
        }
        PersistentPreferences.INSTANCE.setCreateUpdateSOSProfileFail(true);
        this.retryCount = 0;
        return response;
    }

    private final boolean isReportFallRequest(Request request) {
        return Intrinsics.areEqual(request.method(), HttpMethod.POST) && StringsKt.endsWith$default(request.url().getUrl(), "/falls", false, 2, (Object) null);
    }

    private final boolean isCreateOrUpdateSOSProfileRequest(Request request) {
        if (Intrinsics.areEqual(request.method(), HttpMethod.POST)) {
            if (StringsKt.endsWith$default(request.url().getUrl(), this.brand + "/me", false, 2, (Object) null)) {
                return true;
            }
        }
        if (Intrinsics.areEqual(request.method(), "PATCH")) {
            if (StringsKt.endsWith$default(request.url().getUrl(), this.brand + "/me", false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }
}

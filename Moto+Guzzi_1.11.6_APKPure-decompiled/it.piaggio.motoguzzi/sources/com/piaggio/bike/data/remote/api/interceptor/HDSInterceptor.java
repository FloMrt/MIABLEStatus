package com.piaggio.bike.data.remote.api.interceptor;

import com.google.gson.Gson;
import com.piaggio.bike.BuildConfig;
import com.piaggio.bike.data.remote.api.authenticator.HDSTokenProvider;
import com.piaggio.bike.data.remote.entity.exception.HDSException;
import com.piaggio.bike.data.remote.entity.response.ApiErrorResponse;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import timber.log.Timber;

/* JADX INFO: compiled from: HDSInterceptor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0014\u0010\n\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\f\u0010\u000e\u001a\u00020\u000f*\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/data/remote/api/interceptor/HDSInterceptor;", "Lokhttp3/Interceptor;", "tokenProvider", "Lcom/piaggio/bike/data/remote/api/authenticator/HDSTokenProvider;", "<init>", "(Lcom/piaggio/bike/data/remote/api/authenticator/HDSTokenProvider;)V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "withCredentials", "Lokhttp3/Request;", "token", "", "toHDSException", "Lcom/piaggio/bike/data/remote/entity/exception/HDSException;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HDSInterceptor implements Interceptor {
    private static final String API_SOURCE = "API40";
    private final HDSTokenProvider tokenProvider;

    @Inject
    public HDSInterceptor(HDSTokenProvider tokenProvider) {
        Intrinsics.checkNotNullParameter(tokenProvider, "tokenProvider");
        this.tokenProvider = tokenProvider;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        String token = this.tokenProvider.getToken();
        if (token == null) {
            throw new HDSException(null, null, null, "API40 call not sent: no OAuth token available", 7, null);
        }
        Response responseProceed = chain.proceed(withCredentials(chain.request(), token));
        if (responseProceed.code() == 401) {
            String strRenewToken = this.tokenProvider.renewToken(token);
            if (strRenewToken != null && !Intrinsics.areEqual(strRenewToken, token)) {
                Timber.INSTANCE.d("API40 token rejected, replaying the call with the renewed one", new Object[0]);
                responseProceed.close();
                responseProceed = chain.proceed(withCredentials(chain.request(), strRenewToken));
            } else {
                Timber.INSTANCE.e("API40 token rejected and could not be renewed", new Object[0]);
            }
        }
        if (responseProceed.isSuccessful()) {
            return responseProceed;
        }
        throw toHDSException(responseProceed);
    }

    private final Request withCredentials(Request request, String str) {
        return request.newBuilder().header("Authorization", "Bearer " + str).header("APIKey", BuildConfig.HANA_ONDEMAND_API_KEY).header("X-Api-Source", API_SOURCE).build();
    }

    private final HDSException toHDSException(Response response) {
        Object objM1373constructorimpl;
        String strMessage;
        try {
            Result.Companion companion = Result.INSTANCE;
            Gson gson = new Gson();
            ResponseBody responseBodyBody = response.body();
            objM1373constructorimpl = Result.m1373constructorimpl((ApiErrorResponse) gson.fromJson(responseBodyBody != null ? responseBodyBody.string() : null, ApiErrorResponse.class));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1373constructorimpl = Result.m1373constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1379isFailureimpl(objM1373constructorimpl)) {
            objM1373constructorimpl = null;
        }
        ApiErrorResponse apiErrorResponse = (ApiErrorResponse) objM1373constructorimpl;
        response.close();
        Timber.INSTANCE.e("API40 call failed: " + response.code() + " " + (apiErrorResponse != null ? apiErrorResponse.getCode() : null) + " " + (apiErrorResponse != null ? apiErrorResponse.getMessage() : null) + " traceId: " + (apiErrorResponse != null ? apiErrorResponse.getTraceId() : null), new Object[0]);
        Integer numValueOf = Integer.valueOf(response.code());
        String code = apiErrorResponse != null ? apiErrorResponse.getCode() : null;
        String traceId = apiErrorResponse != null ? apiErrorResponse.getTraceId() : null;
        if (apiErrorResponse == null || (strMessage = apiErrorResponse.getMessage()) == null) {
            strMessage = response.message();
        }
        return new HDSException(numValueOf, code, traceId, strMessage);
    }
}

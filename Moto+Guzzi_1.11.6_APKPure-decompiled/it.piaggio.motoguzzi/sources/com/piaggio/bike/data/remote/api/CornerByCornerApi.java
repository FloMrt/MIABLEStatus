package com.piaggio.bike.data.remote.api;

import com.piaggio.bike.data.model.response.FetchCircuitDetailResponse;
import com.piaggio.bike.data.model.response.FetchCircuitsResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: compiled from: CornerByCornerApi.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005H§@¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/remote/api/CornerByCornerApi;", "", "fetchCircuits", "Lcom/piaggio/bike/data/model/response/FetchCircuitsResponse;", "countryCode", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchCircuitDetail", "Lcom/piaggio/bike/data/model/response/FetchCircuitDetailResponse;", "circuitId", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CornerByCornerApi {
    @GET("circuit/{circuit_id}")
    Object fetchCircuitDetail(@Path("circuit_id") String str, Continuation<? super FetchCircuitDetailResponse> continuation);

    @GET("circuit")
    Object fetchCircuits(@Query("country_code") String str, Continuation<? super FetchCircuitsResponse> continuation);
}

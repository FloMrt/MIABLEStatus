package com.piaggio.bike.data.remote.api;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.data.model.request.CheckDashboardStatusRequest;
import com.piaggio.bike.data.model.request.RequestKeyRequest;
import com.piaggio.bike.data.model.request.ValidateReceiptRequest;
import com.piaggio.bike.data.model.response.CheckDashboardStatusResponse;
import com.piaggio.bike.data.model.response.RequestKeyResponse;
import com.piaggio.bike.data.model.response.ValidateReceiptResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: compiled from: UnlockApi.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\"\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u0004\u001a\u00020\u000bH§@¢\u0006\u0002\u0010\fJ\u0018\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u0004\u001a\u00020\u000fH§@¢\u0006\u0002\u0010\u0010¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/remote/api/UnlockApi;", "", "checkDashboardStatus", "Lcom/piaggio/bike/data/model/response/CheckDashboardStatusResponse;", "request", "Lcom/piaggio/bike/data/model/request/CheckDashboardStatusRequest;", "(Lcom/piaggio/bike/data/model/request/CheckDashboardStatusRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestKey", "Lcom/piaggio/bike/data/model/response/RequestKeyResponse;", "userId", "", "Lcom/piaggio/bike/data/model/request/RequestKeyRequest;", "(Ljava/lang/String;Lcom/piaggio/bike/data/model/request/RequestKeyRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateReceipt", "Lcom/piaggio/bike/data/model/response/ValidateReceiptResponse;", "Lcom/piaggio/bike/data/model/request/ValidateReceiptRequest;", "(Lcom/piaggio/bike/data/model/request/ValidateReceiptRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface UnlockApi {
    @POST("check")
    Object checkDashboardStatus(@Body CheckDashboardStatusRequest checkDashboardStatusRequest, Continuation<? super CheckDashboardStatusResponse> continuation);

    @POST("change-status")
    Object requestKey(@Query("user-id") String str, @Body RequestKeyRequest requestKeyRequest, Continuation<? super RequestKeyResponse> continuation);

    @POST(FirebaseAnalytics.Event.PURCHASE)
    Object validateReceipt(@Body ValidateReceiptRequest validateReceiptRequest, Continuation<? super ValidateReceiptResponse> continuation);
}

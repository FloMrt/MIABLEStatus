package com.piaggio.bike.data.remote.api;

import com.piaggio.bike.data.remote.entity.request.CreateNavigatorLicenseRequest;
import com.piaggio.bike.data.remote.entity.request.RenewNavigatorLicenseRequest;
import com.piaggio.bike.data.remote.entity.response.CreateNavigatorLicenseResponse;
import com.piaggio.bike.data.remote.entity.response.GetNavigatorLicenseResponse;
import com.piaggio.bike.data.remote.entity.response.RenewNavigatorLicenseResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: compiled from: NavigatorApi.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\bJ,\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u0007\u001a\u00020\u00052\b\b\u0001\u0010\u000b\u001a\u00020\u00052\b\b\u0001\u0010\f\u001a\u00020\rH§@¢\u0006\u0002\u0010\u000eJ,\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u00052\b\b\u0001\u0010\u0011\u001a\u00020\u0012H§@¢\u0006\u0002\u0010\u0013¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/remote/api/NavigatorApi;", "", "getNavigatorLicense", "Lcom/piaggio/bike/data/remote/entity/response/GetNavigatorLicenseResponse;", "vid", "", "brand", "userId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createNavigatorLicense", "Lcom/piaggio/bike/data/remote/entity/response/CreateNavigatorLicenseResponse;", "brandId", "request", "Lcom/piaggio/bike/data/remote/entity/request/CreateNavigatorLicenseRequest;", "(Ljava/lang/String;Ljava/lang/String;Lcom/piaggio/bike/data/remote/entity/request/CreateNavigatorLicenseRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "renewNavigatorLicense", "Lcom/piaggio/bike/data/remote/entity/response/RenewNavigatorLicenseResponse;", "renewNavigatorLicenseRequest", "Lcom/piaggio/bike/data/remote/entity/request/RenewNavigatorLicenseRequest;", "(Ljava/lang/String;Ljava/lang/String;Lcom/piaggio/bike/data/remote/entity/request/RenewNavigatorLicenseRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NavigatorApi {
    @POST("/license")
    Object createNavigatorLicense(@Query("user-id") String str, @Query("brand") String str2, @Body CreateNavigatorLicenseRequest createNavigatorLicenseRequest, Continuation<? super CreateNavigatorLicenseResponse> continuation);

    @GET("/license/{vid}")
    Object getNavigatorLicense(@Path("vid") String str, @Query("brand") String str2, @Query("user-id") String str3, Continuation<? super GetNavigatorLicenseResponse> continuation);

    @POST("/license/in_app")
    Object renewNavigatorLicense(@Query("brand") String str, @Query("user-id") String str2, @Body RenewNavigatorLicenseRequest renewNavigatorLicenseRequest, Continuation<? super RenewNavigatorLicenseResponse> continuation);
}

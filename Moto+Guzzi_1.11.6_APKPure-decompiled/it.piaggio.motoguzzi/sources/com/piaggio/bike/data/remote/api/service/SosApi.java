package com.piaggio.bike.data.remote.api.service;

import com.gigya.android.sdk.ui.plugin.PluginAuthEventDef;
import com.piaggio.bike.data.remote.entity.request.CreateSosConnectionRequest;
import com.piaggio.bike.data.remote.entity.request.CreateSosUserProfileRequest;
import com.piaggio.bike.data.remote.entity.request.LogoutSosUserProfileRequest;
import com.piaggio.bike.data.remote.entity.request.ReportFallRequest;
import com.piaggio.bike.data.remote.entity.request.TogglePrimaryConnectionRequest;
import com.piaggio.bike.data.remote.entity.response.SosConnectionEntity;
import com.piaggio.bike.data.remote.entity.response.SosEventEntity;
import com.piaggio.bike.ui.sos.model.SosUserProfile;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* JADX INFO: compiled from: SosApi.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\"\u0010\b\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\nJ\"\u0010\u000b\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\f\u001a\u00020\rH§@¢\u0006\u0002\u0010\u000eJ(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\nJ(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\nJ(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\nJ2\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\u00062\b\b\u0001\u0010\f\u001a\u00020\u0015H§@¢\u0006\u0002\u0010\u0016J(\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\f\u001a\u00020\u0019H§@¢\u0006\u0002\u0010\u001aJ(\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u001c\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\nJ\u0018\u0010\u001d\u001a\u00020\u001e2\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\"\u0010\u001f\u001a\u00020\u001e2\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\f\u001a\u00020 H§@¢\u0006\u0002\u0010!J\"\u0010\"\u001a\u00020\u001e2\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\f\u001a\u00020 H§@¢\u0006\u0002\u0010!J\"\u0010#\u001a\u00020\u001e2\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\f\u001a\u00020$H§@¢\u0006\u0002\u0010%¨\u0006&À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/remote/api/service/SosApi;", "", "getConnections", "", "Lcom/piaggio/bike/data/remote/entity/response/SosConnectionEntity;", "brand", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getConnection", "connectionId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createConnection", "request", "Lcom/piaggio/bike/data/remote/entity/request/CreateSosConnectionRequest;", "(Ljava/lang/String;Lcom/piaggio/bike/data/remote/entity/request/CreateSosConnectionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteConnection", "Lretrofit2/Response;", "", "acceptConnection", "declineConnection", "togglePrimaryConnection", "Lcom/piaggio/bike/data/remote/entity/request/TogglePrimaryConnectionRequest;", "(Ljava/lang/String;Ljava/lang/String;Lcom/piaggio/bike/data/remote/entity/request/TogglePrimaryConnectionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reportFall", "Lcom/piaggio/bike/data/remote/entity/response/SosEventEntity;", "Lcom/piaggio/bike/data/remote/entity/request/ReportFallRequest;", "(Ljava/lang/String;Lcom/piaggio/bike/data/remote/entity/request/ReportFallRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markSafe", "fallId", "getSosUserProfile", "Lcom/piaggio/bike/ui/sos/model/SosUserProfile;", "createSosUserProfile", "Lcom/piaggio/bike/data/remote/entity/request/CreateSosUserProfileRequest;", "(Ljava/lang/String;Lcom/piaggio/bike/data/remote/entity/request/CreateSosUserProfileRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSosUserProfile", PluginAuthEventDef.LOGOUT, "Lcom/piaggio/bike/data/remote/entity/request/LogoutSosUserProfileRequest;", "(Ljava/lang/String;Lcom/piaggio/bike/data/remote/entity/request/LogoutSosUserProfileRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SosApi {
    @POST("{brand}/connections/{connectionId}/accept")
    Object acceptConnection(@Path("brand") String str, @Path("connectionId") String str2, Continuation<? super Response<Unit>> continuation);

    @POST("{brand}/connections")
    Object createConnection(@Path("brand") String str, @Body CreateSosConnectionRequest createSosConnectionRequest, Continuation<? super SosConnectionEntity> continuation);

    @POST("{brand}/me")
    Object createSosUserProfile(@Path("brand") String str, @Body CreateSosUserProfileRequest createSosUserProfileRequest, Continuation<? super SosUserProfile> continuation);

    @POST("{brand}/connections/{connectionId}/decline")
    Object declineConnection(@Path("brand") String str, @Path("connectionId") String str2, Continuation<? super Response<Unit>> continuation);

    @DELETE("{brand}/connections/{connectionId}")
    Object deleteConnection(@Path("brand") String str, @Path("connectionId") String str2, Continuation<? super Response<Unit>> continuation);

    @GET("{brand}/connections/{connectionId}")
    Object getConnection(@Path("brand") String str, @Path("connectionId") String str2, Continuation<? super SosConnectionEntity> continuation);

    @GET("{brand}/connections")
    Object getConnections(@Path("brand") String str, Continuation<? super List<SosConnectionEntity>> continuation);

    @GET("{brand}/me")
    Object getSosUserProfile(@Path("brand") String str, Continuation<? super SosUserProfile> continuation);

    @POST("{brand}/me/logout")
    Object logout(@Path("brand") String str, @Body LogoutSosUserProfileRequest logoutSosUserProfileRequest, Continuation<? super SosUserProfile> continuation);

    @POST("{brand}/falls/{fallId}/safe")
    Object markSafe(@Path("brand") String str, @Path("fallId") String str2, Continuation<? super Response<Unit>> continuation);

    @POST("{brand}/falls")
    Object reportFall(@Path("brand") String str, @Body ReportFallRequest reportFallRequest, Continuation<? super List<SosEventEntity>> continuation);

    @POST("{brand}/connections/{connectionId}/toggle")
    Object togglePrimaryConnection(@Path("brand") String str, @Path("connectionId") String str2, @Body TogglePrimaryConnectionRequest togglePrimaryConnectionRequest, Continuation<? super List<SosConnectionEntity>> continuation);

    @PATCH("{brand}/me")
    Object updateSosUserProfile(@Path("brand") String str, @Body CreateSosUserProfileRequest createSosUserProfileRequest, Continuation<? super SosUserProfile> continuation);
}

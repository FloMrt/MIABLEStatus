package com.piaggio.bike.data.remote.api;

import com.piaggio.bike.data.remote.entity.request.CreateContactRequest;
import com.piaggio.bike.data.remote.entity.request.CreateInteractionRequest;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

/* JADX INFO: compiled from: HDSApi.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\tH§@¢\u0006\u0002\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/remote/api/HDSApi;", "", "createContact", "Lretrofit2/Response;", "", "request", "Lcom/piaggio/bike/data/remote/entity/request/CreateContactRequest;", "(Lcom/piaggio/bike/data/remote/entity/request/CreateContactRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createInteraction", "Lcom/piaggio/bike/data/remote/entity/request/CreateInteractionRequest;", "(Lcom/piaggio/bike/data/remote/entity/request/CreateInteractionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface HDSApi {
    @Headers({"Content-Type: application/json"})
    @POST("v1/piaggio/inbound")
    Object createContact(@Body CreateContactRequest createContactRequest, Continuation<? super Response<Unit>> continuation);

    @Headers({"Content-Type: application/json"})
    @POST("v1/piaggio/inbound")
    Object createInteraction(@Body CreateInteractionRequest createInteractionRequest, Continuation<? super Response<Unit>> continuation);
}

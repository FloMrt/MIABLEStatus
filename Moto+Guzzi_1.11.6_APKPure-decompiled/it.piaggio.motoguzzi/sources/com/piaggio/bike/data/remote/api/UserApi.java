package com.piaggio.bike.data.remote.api;

import com.piaggio.bike.data.remote.entity.response.DeleteAccountResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.DELETE;
import retrofit2.http.Query;

/* JADX INFO: compiled from: UserApi.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/remote/api/UserApi;", "", "callDeleteUser", "Lcom/piaggio/bike/data/remote/entity/response/DeleteAccountResponse;", "brand", "", "email", "user_id", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface UserApi {
    @DELETE("/license")
    Object callDeleteUser(@Query("brand") String str, @Query("email") String str2, @Query("user-id") String str3, Continuation<? super DeleteAccountResponse> continuation);
}

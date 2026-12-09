package com.piaggio.bike.data.remote.api.authenticator;

import com.google.gson.Gson;
import com.piaggio.bike.BuildConfig;
import com.piaggio.bike.core.di.qualifier.Brand;
import com.piaggio.bike.data.authentication.GigyaManager;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.data.remote.entity.request.AuthenticationSosRequest;
import com.piaggio.bike.data.remote.entity.response.AuthenticationSosResponse;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import okhttp3.Authenticator;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.Route;
import okhttp3.logging.HttpLoggingInterceptor;
import timber.log.Timber;

/* JADX INFO: compiled from: SosAuthenticator.kt */
/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\n\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\u000f\u001a\u00020\u0010*\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/piaggio/bike/data/remote/api/authenticator/SosAuthenticator;", "Lokhttp3/Authenticator;", "brand", "", "<init>", "(Ljava/lang/String;)V", "getBrand", "()Ljava/lang/String;", "authenticate", "Lokhttp3/Request;", "route", "Lokhttp3/Route;", "response", "Lokhttp3/Response;", "getNewToken", "responseCount", "", "getResponseCount", "(Lokhttp3/Response;)I", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SosAuthenticator implements Authenticator {
    private final String brand;

    @Inject
    public SosAuthenticator(@Brand String brand) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        this.brand = brand;
    }

    public final String getBrand() {
        return this.brand;
    }

    @Override // okhttp3.Authenticator
    public Request authenticate(Route route, Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (getResponseCount(response) > 2) {
            return null;
        }
        String newToken = getNewToken();
        PersistentPreferences.INSTANCE.setSosAuthToken(newToken);
        return response.request().newBuilder().header("Authorization", "Bearer " + newToken).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String getNewToken() {
        Gson gson = new Gson();
        GigyaManager.PiaggioGigyaAccount accountData = GigyaManager.INSTANCE.getAccountData();
        HttpLoggingInterceptor.Logger logger = null;
        Object[] objArr = 0;
        if (accountData == null) {
            return null;
        }
        AuthenticationSosRequest authenticationSosRequestCreate = AuthenticationSosRequest.INSTANCE.create(accountData.getUID(), accountData.getUIDSignature(), accountData.getSignatureTimestamp());
        Request.Builder builderUrl = new Request.Builder().url(BuildConfig.BASE_SOS_API_URL + this.brand + "/auth");
        RequestBody.Companion companion = RequestBody.INSTANCE;
        String json = gson.toJson(authenticationSosRequestCreate);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        try {
            Response responseExecute = new OkHttpClient().newBuilder().addInterceptor(new HttpLoggingInterceptor(logger, 1, objArr == true ? 1 : 0).setLevel(HttpLoggingInterceptor.Level.BODY)).build().newCall(builderUrl.post(companion.create(json, MediaType.INSTANCE.parse("application/json"))).build()).execute();
            try {
                Response response = responseExecute;
                if (response.isSuccessful()) {
                    ResponseBody responseBodyBody = response.body();
                    String token = ((AuthenticationSosResponse) gson.fromJson(responseBodyBody != null ? responseBodyBody.string() : null, AuthenticationSosResponse.class)).getToken();
                    CloseableKt.closeFinally(responseExecute, null);
                    return token;
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(responseExecute, null);
                return null;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(responseExecute, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            Timber.INSTANCE.e(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Response _get_responseCount_$lambda$0(Response it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.priorResponse();
    }

    private final int getResponseCount(Response response) {
        return SequencesKt.count(SequencesKt.generateSequence(response, (Function1<? super Response, ? extends Response>) new Function1() { // from class: com.piaggio.bike.data.remote.api.authenticator.SosAuthenticator$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SosAuthenticator._get_responseCount_$lambda$0((Response) obj);
            }
        }));
    }
}

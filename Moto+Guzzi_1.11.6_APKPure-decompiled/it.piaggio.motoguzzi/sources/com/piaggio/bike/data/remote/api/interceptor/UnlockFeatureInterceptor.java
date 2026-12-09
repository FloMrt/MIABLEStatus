package com.piaggio.bike.data.remote.api.interceptor;

import com.gigya.android.sdk.network.GigyaError;
import com.google.gson.Gson;
import com.piaggio.bike.core.di.qualifier.Brand;
import com.piaggio.bike.data.authentication.GigyaManager;
import com.piaggio.bike.data.model.request.DefaultAuthRequest;
import com.piaggio.bike.data.model.response.DefaultAuthResponse;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.logging.HttpLoggingInterceptor;
import timber.log.Timber;

/* JADX INFO: compiled from: UnlockFeatureInterceptor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/piaggio/bike/data/remote/api/interceptor/UnlockFeatureInterceptor;", "Lokhttp3/Interceptor;", "brand", "", "<init>", "(Ljava/lang/String;)V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "getNewToken", "shouldRetry", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UnlockFeatureInterceptor implements Interceptor {
    private final String brand;

    @Inject
    public UnlockFeatureInterceptor(@Brand String brand) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        this.brand = brand;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        Timber.INSTANCE.d("UnlockFeatureInterceptor original token " + PersistentPreferences.INSTANCE.getLockUnlockToken(), new Object[0]);
        Request requestBuild = request.newBuilder().header("Authorization", "Bearer " + PersistentPreferences.INSTANCE.getLockUnlockToken()).build();
        try {
            Response responseProceed = chain.proceed(requestBuild);
            if (responseProceed.code() != 403 || StringsKt.contains$default((CharSequence) request.url().getUrl(), (CharSequence) "auth", false, 2, (Object) null)) {
                return responseProceed;
            }
            responseProceed.close();
            String newToken$default = getNewToken$default(this, false, 1, null);
            Timber.INSTANCE.d("UnlockFeatureInterceptor new token " + newToken$default, new Object[0]);
            PersistentPreferences.INSTANCE.setLockUnlockToken(newToken$default == null ? "" : newToken$default);
            return chain.proceed(responseProceed.request().newBuilder().header("Authorization", "Bearer " + newToken$default).build());
        } catch (Exception e) {
            Response.Builder builderCode = new Response.Builder().request(requestBuild).protocol(Protocol.HTTP_1_1).code(599);
            String message = e.getMessage();
            if (message == null) {
                message = "Error!";
            }
            Response.Builder builderMessage = builderCode.message(message);
            ResponseBody.Companion companion = ResponseBody.INSTANCE;
            String message2 = e.getMessage();
            Intrinsics.checkNotNull(message2);
            return builderMessage.body(companion.create(message2, (MediaType) null)).build();
        }
    }

    public static /* synthetic */ String getNewToken$default(UnlockFeatureInterceptor unlockFeatureInterceptor, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return unlockFeatureInterceptor.getNewToken(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getNewToken(boolean shouldRetry) {
        Gson gson = new Gson();
        GigyaManager.PiaggioGigyaAccount accountData = GigyaManager.INSTANCE.getAccountData();
        HttpLoggingInterceptor.Logger logger = null;
        Object[] objArr = 0;
        if (accountData == null) {
            return null;
        }
        String uid = accountData.getUID();
        if (uid == null) {
            uid = "";
        }
        String uIDSignature = accountData.getUIDSignature();
        String str = uIDSignature != null ? uIDSignature : "";
        String strValueOf = String.valueOf(accountData.getSignatureTimestamp());
        String lowerCase = this.brand.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        DefaultAuthRequest defaultAuthRequest = new DefaultAuthRequest(lowerCase, uid, new DefaultAuthRequest.Claim(str, strValueOf));
        Request.Builder builderUrl = new Request.Builder().url("https://prd-features.digital01.link/auth");
        RequestBody.Companion companion = RequestBody.INSTANCE;
        String json = gson.toJson(defaultAuthRequest);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        try {
            Response responseExecute = new OkHttpClient().newBuilder().addInterceptor(new HttpLoggingInterceptor(logger, 1, objArr == true ? 1 : 0).setLevel(HttpLoggingInterceptor.Level.BODY)).build().newCall(builderUrl.post(companion.create(json, MediaType.INSTANCE.parse("application/json"))).build()).execute();
            try {
                Response response = responseExecute;
                if (response.isSuccessful()) {
                    ResponseBody responseBodyBody = response.body();
                    String token = ((DefaultAuthResponse) gson.fromJson(responseBodyBody != null ? responseBodyBody.string() : null, DefaultAuthResponse.class)).getToken();
                    CloseableKt.closeFinally(responseExecute, null);
                    return token;
                }
                if (shouldRetry && response.code() == 403) {
                    GigyaManager.INSTANCE.getUserAccountDetails(new GigyaManager.OnUserAccountInfoResult() { // from class: com.piaggio.bike.data.remote.api.interceptor.UnlockFeatureInterceptor$getNewToken$1$1
                        @Override // com.piaggio.bike.data.authentication.GigyaManager.OnUserAccountInfoResult
                        public void onSuccess(GigyaManager.PiaggioGigyaAccount response2) {
                            this.this$0.getNewToken(false);
                        }

                        @Override // com.piaggio.bike.data.authentication.GigyaManager.OnUserAccountInfoResult
                        public void onError(GigyaError response2) {
                            Timber.INSTANCE.e("Error getting Gigya account: " + (response2 != null ? Integer.valueOf(response2.getErrorCode()) : null) + " " + (response2 != null ? response2.getLocalizedMessage() : null), new Object[0]);
                        }

                        @Override // com.piaggio.bike.data.authentication.GigyaManager.OnUserAccountInfoResult
                        public void onNoValidSessionFound() {
                            Timber.INSTANCE.e("No Gigya session found", new Object[0]);
                        }
                    });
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
}

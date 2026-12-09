package com.piaggio.bike.data.synchronization;

import android.content.Context;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.piaggio.bike.data.backupdata.backuper.ActivityBackuper;
import com.piaggio.bike.data.common.network.WSBaseClient;
import com.piaggio.bike.data.common.network.WSRequest;
import com.piaggio.bike.data.common.network.WSResult;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: SyncWSClient.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000 \b2\u00020\u0001:\u000b\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/piaggio/bike/data/synchronization/SyncWSClient;", "Lcom/piaggio/bike/data/common/network/WSBaseClient;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "baseUrl", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "Companion", "AuthenticationRequestObj", "AuthenticationResponseObj", "AuthenticationRequest", "FetchRequestObj", "FetchResponseObj", "FetchRequest", "PostRequestObj", "PostRequest", "DeleteRequestObj", "DeleteRequest", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SyncWSClient extends WSBaseClient {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String COLLECTION_VEHICLES = "vehicles";
    private static final String COLLECTION_ACTIVITIES = ActivityBackuper.KEY_ACTIVITY;
    private static final String COLLECTION_REMINDERS = "scheduledEvents";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncWSClient(Context context, String baseUrl) {
        super(context, baseUrl);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
    }

    /* JADX INFO: compiled from: SyncWSClient.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/data/synchronization/SyncWSClient$Companion;", "", "<init>", "()V", "COLLECTION_VEHICLES", "", "getCOLLECTION_VEHICLES", "()Ljava/lang/String;", "COLLECTION_ACTIVITIES", "getCOLLECTION_ACTIVITIES", "COLLECTION_REMINDERS", "getCOLLECTION_REMINDERS", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getCOLLECTION_VEHICLES() {
            return SyncWSClient.COLLECTION_VEHICLES;
        }

        public final String getCOLLECTION_ACTIVITIES() {
            return SyncWSClient.COLLECTION_ACTIVITIES;
        }

        public final String getCOLLECTION_REMINDERS() {
            return SyncWSClient.COLLECTION_REMINDERS;
        }
    }

    /* JADX INFO: compiled from: SyncWSClient.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/piaggio/bike/data/synchronization/SyncWSClient$AuthenticationRequestObj;", "", SDKConstants.PARAM_USER_ID, "", "claim", "Lcom/piaggio/bike/data/synchronization/SyncWSClient$AuthenticationRequestObj$Claim;", "<init>", "(Ljava/lang/String;Lcom/piaggio/bike/data/synchronization/SyncWSClient$AuthenticationRequestObj$Claim;)V", "getUserID", "()Ljava/lang/String;", "getClaim", "()Lcom/piaggio/bike/data/synchronization/SyncWSClient$AuthenticationRequestObj$Claim;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Claim", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AuthenticationRequestObj {
        private final Claim claim;
        private final String userID;

        public static /* synthetic */ AuthenticationRequestObj copy$default(AuthenticationRequestObj authenticationRequestObj, String str, Claim claim, int i, Object obj) {
            if ((i & 1) != 0) {
                str = authenticationRequestObj.userID;
            }
            if ((i & 2) != 0) {
                claim = authenticationRequestObj.claim;
            }
            return authenticationRequestObj.copy(str, claim);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUserID() {
            return this.userID;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Claim getClaim() {
            return this.claim;
        }

        public final AuthenticationRequestObj copy(String userID, Claim claim) {
            Intrinsics.checkNotNullParameter(userID, "userID");
            Intrinsics.checkNotNullParameter(claim, "claim");
            return new AuthenticationRequestObj(userID, claim);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AuthenticationRequestObj)) {
                return false;
            }
            AuthenticationRequestObj authenticationRequestObj = (AuthenticationRequestObj) other;
            return Intrinsics.areEqual(this.userID, authenticationRequestObj.userID) && Intrinsics.areEqual(this.claim, authenticationRequestObj.claim);
        }

        public int hashCode() {
            return (this.userID.hashCode() * 31) + this.claim.hashCode();
        }

        public String toString() {
            return "AuthenticationRequestObj(userID=" + this.userID + ", claim=" + this.claim + Constants.CLOSER;
        }

        public AuthenticationRequestObj(String userID, Claim claim) {
            Intrinsics.checkNotNullParameter(userID, "userID");
            Intrinsics.checkNotNullParameter(claim, "claim");
            this.userID = userID;
            this.claim = claim;
        }

        public final String getUserID() {
            return this.userID;
        }

        public final Claim getClaim() {
            return this.claim;
        }

        /* JADX INFO: compiled from: SyncWSClient.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/piaggio/bike/data/synchronization/SyncWSClient$AuthenticationRequestObj$Claim;", "", "sig", "", "ts", "", "<init>", "(Ljava/lang/String;J)V", "getSig", "()Ljava/lang/String;", "getTs", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Claim {
            private final String sig;
            private final long ts;

            public static /* synthetic */ Claim copy$default(Claim claim, String str, long j, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = claim.sig;
                }
                if ((i & 2) != 0) {
                    j = claim.ts;
                }
                return claim.copy(str, j);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSig() {
                return this.sig;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final long getTs() {
                return this.ts;
            }

            public final Claim copy(String sig, long ts) {
                Intrinsics.checkNotNullParameter(sig, "sig");
                return new Claim(sig, ts);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Claim)) {
                    return false;
                }
                Claim claim = (Claim) other;
                return Intrinsics.areEqual(this.sig, claim.sig) && this.ts == claim.ts;
            }

            public int hashCode() {
                return (this.sig.hashCode() * 31) + Long.hashCode(this.ts);
            }

            public String toString() {
                return "Claim(sig=" + this.sig + ", ts=" + this.ts + Constants.CLOSER;
            }

            public Claim(String sig, long j) {
                Intrinsics.checkNotNullParameter(sig, "sig");
                this.sig = sig;
                this.ts = j;
            }

            public final String getSig() {
                return this.sig;
            }

            public final long getTs() {
                return this.ts;
            }
        }
    }

    /* JADX INFO: compiled from: SyncWSClient.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/data/synchronization/SyncWSClient$AuthenticationResponseObj;", "", "token", "", "<init>", "(Ljava/lang/String;)V", "getToken", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AuthenticationResponseObj {
        private final String token;

        public static /* synthetic */ AuthenticationResponseObj copy$default(AuthenticationResponseObj authenticationResponseObj, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = authenticationResponseObj.token;
            }
            return authenticationResponseObj.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public final AuthenticationResponseObj copy(String token) {
            Intrinsics.checkNotNullParameter(token, "token");
            return new AuthenticationResponseObj(token);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AuthenticationResponseObj) && Intrinsics.areEqual(this.token, ((AuthenticationResponseObj) other).token);
        }

        public int hashCode() {
            return this.token.hashCode();
        }

        public String toString() {
            return "AuthenticationResponseObj(token=" + this.token + Constants.CLOSER;
        }

        public AuthenticationResponseObj(String token) {
            Intrinsics.checkNotNullParameter(token, "token");
            this.token = token;
        }

        public final String getToken() {
            return this.token;
        }
    }

    /* JADX INFO: compiled from: SyncWSClient.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000eH\u0016J \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/piaggio/bike/data/synchronization/SyncWSClient$AuthenticationRequest;", "Lcom/piaggio/bike/data/common/network/WSRequest;", "Lcom/piaggio/bike/data/synchronization/SyncWSClient$AuthenticationResponseObj;", "mapper", "Lcom/google/gson/Gson;", "authenticationRequestObj", "Lcom/piaggio/bike/data/synchronization/SyncWSClient$AuthenticationRequestObj;", "<init>", "(Lcom/google/gson/Gson;Lcom/piaggio/bike/data/synchronization/SyncWSClient$AuthenticationRequestObj;)V", "getMapper", "()Lcom/google/gson/Gson;", "getAuthenticationRequestObj", "()Lcom/piaggio/bike/data/synchronization/SyncWSClient$AuthenticationRequestObj;", "TAG", "", "getTAG", "()Ljava/lang/String;", "createRequest", "Lokhttp3/Request;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "baseUrl", "parseResponse", "Lcom/piaggio/bike/data/common/network/WSResult;", "response", "Lokhttp3/Response;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AuthenticationRequest extends WSRequest<AuthenticationResponseObj> {
        private final String TAG;
        private final AuthenticationRequestObj authenticationRequestObj;
        private final Gson mapper;

        public AuthenticationRequest(Gson mapper, AuthenticationRequestObj authenticationRequestObj) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            Intrinsics.checkNotNullParameter(authenticationRequestObj, "authenticationRequestObj");
            this.mapper = mapper;
            this.authenticationRequestObj = authenticationRequestObj;
            String simpleName = AuthenticationRequest.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            this.TAG = simpleName;
        }

        public final AuthenticationRequestObj getAuthenticationRequestObj() {
            return this.authenticationRequestObj;
        }

        public final Gson getMapper() {
            return this.mapper;
        }

        @Override // com.piaggio.bike.data.common.network.WSRequest
        public String getTAG() {
            return this.TAG;
        }

        @Override // com.piaggio.bike.data.common.network.WSRequest
        public Request createRequest(Context context, String baseUrl) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            Request.Builder builderUrl = new Request.Builder().url("http://52.166.78.245:8081/datasync/v1/VESPA/auth");
            RequestBody.Companion companion = RequestBody.INSTANCE;
            String json = this.mapper.toJson(this.authenticationRequestObj);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            Request requestBuild = builderUrl.post(companion.create(json, MediaType.INSTANCE.parse("application/json"))).build();
            Timber.INSTANCE.d("AuthenticationRequest: " + requestBuild, new Object[0]);
            return requestBuild;
        }

        @Override // com.piaggio.bike.data.common.network.WSRequest
        public WSResult<AuthenticationResponseObj> parseResponse(Context context, Response response) {
            String strString;
            Intrinsics.checkNotNullParameter(context, "context");
            WSResult<AuthenticationResponseObj> wSResult = new WSResult<>(this, null, false, null, null, 30, null);
            if (response != null) {
                wSResult.setCode(Integer.valueOf(response.code()));
                ResponseBody responseBodyBody = response.body();
                strString = responseBodyBody != null ? responseBodyBody.string() : null;
                if (response.isSuccessful() && strString != null) {
                    Object objFromJson = this.mapper.fromJson(strString, new TypeToken<AuthenticationResponseObj>() { // from class: com.piaggio.bike.data.synchronization.SyncWSClient$AuthenticationRequest$parseResponse$lambda$0$$inlined$fromJson$1
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    wSResult.setData((AuthenticationResponseObj) objFromJson);
                    wSResult.setSuccess(response.isSuccessful());
                }
            } else {
                strString = null;
            }
            Timber.INSTANCE.v("AuthenticationRequest response. code: " + (response != null ? Integer.valueOf(response.code()) : null) + ", body: " + strString, new Object[0]);
            return wSResult;
        }
    }

    /* JADX INFO: compiled from: SyncWSClient.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/piaggio/bike/data/synchronization/SyncWSClient$FetchRequestObj;", "", "token", "", "documentCollection", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getToken", "()Ljava/lang/String;", "getDocumentCollection", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FetchRequestObj {
        private final String documentCollection;
        private final String token;

        public static /* synthetic */ FetchRequestObj copy$default(FetchRequestObj fetchRequestObj, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fetchRequestObj.token;
            }
            if ((i & 2) != 0) {
                str2 = fetchRequestObj.documentCollection;
            }
            return fetchRequestObj.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDocumentCollection() {
            return this.documentCollection;
        }

        public final FetchRequestObj copy(String token, String documentCollection) {
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(documentCollection, "documentCollection");
            return new FetchRequestObj(token, documentCollection);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FetchRequestObj)) {
                return false;
            }
            FetchRequestObj fetchRequestObj = (FetchRequestObj) other;
            return Intrinsics.areEqual(this.token, fetchRequestObj.token) && Intrinsics.areEqual(this.documentCollection, fetchRequestObj.documentCollection);
        }

        public int hashCode() {
            return (this.token.hashCode() * 31) + this.documentCollection.hashCode();
        }

        public String toString() {
            return "FetchRequestObj(token=" + this.token + ", documentCollection=" + this.documentCollection + Constants.CLOSER;
        }

        public FetchRequestObj(String token, String documentCollection) {
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(documentCollection, "documentCollection");
            this.token = token;
            this.documentCollection = documentCollection;
        }

        public final String getToken() {
            return this.token;
        }

        public final String getDocumentCollection() {
            return this.documentCollection;
        }
    }

    /* JADX INFO: compiled from: SyncWSClient.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/data/synchronization/SyncWSClient$FetchResponseObj;", "", "rawJSON", "", "<init>", "(Ljava/lang/String;)V", "getRawJSON", "()Ljava/lang/String;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FetchResponseObj {
        private final String rawJSON;

        public FetchResponseObj(String rawJSON) {
            Intrinsics.checkNotNullParameter(rawJSON, "rawJSON");
            this.rawJSON = rawJSON;
        }

        public final String getRawJSON() {
            return this.rawJSON;
        }
    }

    /* JADX INFO: compiled from: SyncWSClient.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nH\u0016J \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/piaggio/bike/data/synchronization/SyncWSClient$FetchRequest;", "Lcom/piaggio/bike/data/common/network/WSRequest;", "Lcom/piaggio/bike/data/synchronization/SyncWSClient$FetchResponseObj;", "fetchRequestObj", "Lcom/piaggio/bike/data/synchronization/SyncWSClient$FetchRequestObj;", "<init>", "(Lcom/piaggio/bike/data/synchronization/SyncWSClient$FetchRequestObj;)V", "getFetchRequestObj", "()Lcom/piaggio/bike/data/synchronization/SyncWSClient$FetchRequestObj;", "TAG", "", "getTAG", "()Ljava/lang/String;", "createRequest", "Lokhttp3/Request;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "baseUrl", "parseResponse", "Lcom/piaggio/bike/data/common/network/WSResult;", "response", "Lokhttp3/Response;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FetchRequest extends WSRequest<FetchResponseObj> {
        private final String TAG;
        private final FetchRequestObj fetchRequestObj;

        public FetchRequest(FetchRequestObj fetchRequestObj) {
            Intrinsics.checkNotNullParameter(fetchRequestObj, "fetchRequestObj");
            this.fetchRequestObj = fetchRequestObj;
            String simpleName = FetchRequest.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            this.TAG = simpleName;
        }

        public final FetchRequestObj getFetchRequestObj() {
            return this.fetchRequestObj;
        }

        @Override // com.piaggio.bike.data.common.network.WSRequest
        public String getTAG() {
            return this.TAG;
        }

        @Override // com.piaggio.bike.data.common.network.WSRequest
        public Request createRequest(Context context, String baseUrl) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            Request requestBuild = new Request.Builder().url("http://52.166.78.245:8081/datasync/v1/VESPA/" + this.fetchRequestObj.getDocumentCollection()).header("Authorization", "Bearer " + this.fetchRequestObj.getToken()).build();
            Timber.INSTANCE.d("FetchRequest: " + requestBuild, new Object[0]);
            return requestBuild;
        }

        @Override // com.piaggio.bike.data.common.network.WSRequest
        public WSResult<FetchResponseObj> parseResponse(Context context, Response response) {
            String strString;
            Intrinsics.checkNotNullParameter(context, "context");
            WSResult<FetchResponseObj> wSResult = new WSResult<>(this, null, false, null, null, 30, null);
            if (response != null) {
                wSResult.setCode(Integer.valueOf(response.code()));
                ResponseBody responseBodyBody = response.body();
                strString = responseBodyBody != null ? responseBodyBody.string() : null;
                if (response.isSuccessful() && strString != null) {
                    wSResult.setData(new FetchResponseObj(strString));
                    wSResult.setSuccess(response.isSuccessful());
                }
            } else {
                strString = null;
            }
            Timber.INSTANCE.v("FetchRequest response. code: " + (response != null ? Integer.valueOf(response.code()) : null) + ", body: " + strString, new Object[0]);
            return wSResult;
        }
    }

    /* JADX INFO: compiled from: SyncWSClient.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/piaggio/bike/data/synchronization/SyncWSClient$PostRequestObj;", "", "token", "", "timestampSec", "", "documentId", "documentCollection", "properties", "Lcom/google/gson/JsonObject;", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonObject;)V", "getToken", "()Ljava/lang/String;", "getTimestampSec", "()J", "getDocumentId", "getDocumentCollection", "getProperties", "()Lcom/google/gson/JsonObject;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PostRequestObj {
        private final String documentCollection;
        private final String documentId;
        private final JsonObject properties;
        private final long timestampSec;
        private final String token;

        public static /* synthetic */ PostRequestObj copy$default(PostRequestObj postRequestObj, String str, long j, String str2, String str3, JsonObject jsonObject, int i, Object obj) {
            if ((i & 1) != 0) {
                str = postRequestObj.token;
            }
            if ((i & 2) != 0) {
                j = postRequestObj.timestampSec;
            }
            if ((i & 4) != 0) {
                str2 = postRequestObj.documentId;
            }
            if ((i & 8) != 0) {
                str3 = postRequestObj.documentCollection;
            }
            if ((i & 16) != 0) {
                jsonObject = postRequestObj.properties;
            }
            JsonObject jsonObject2 = jsonObject;
            String str4 = str2;
            return postRequestObj.copy(str, j, str4, str3, jsonObject2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getTimestampSec() {
            return this.timestampSec;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDocumentId() {
            return this.documentId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDocumentCollection() {
            return this.documentCollection;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final JsonObject getProperties() {
            return this.properties;
        }

        public final PostRequestObj copy(String token, long timestampSec, String documentId, String documentCollection, JsonObject properties) {
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(documentId, "documentId");
            Intrinsics.checkNotNullParameter(documentCollection, "documentCollection");
            Intrinsics.checkNotNullParameter(properties, "properties");
            return new PostRequestObj(token, timestampSec, documentId, documentCollection, properties);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PostRequestObj)) {
                return false;
            }
            PostRequestObj postRequestObj = (PostRequestObj) other;
            return Intrinsics.areEqual(this.token, postRequestObj.token) && this.timestampSec == postRequestObj.timestampSec && Intrinsics.areEqual(this.documentId, postRequestObj.documentId) && Intrinsics.areEqual(this.documentCollection, postRequestObj.documentCollection) && Intrinsics.areEqual(this.properties, postRequestObj.properties);
        }

        public int hashCode() {
            return (((((((this.token.hashCode() * 31) + Long.hashCode(this.timestampSec)) * 31) + this.documentId.hashCode()) * 31) + this.documentCollection.hashCode()) * 31) + this.properties.hashCode();
        }

        public String toString() {
            return "PostRequestObj(token=" + this.token + ", timestampSec=" + this.timestampSec + ", documentId=" + this.documentId + ", documentCollection=" + this.documentCollection + ", properties=" + this.properties + Constants.CLOSER;
        }

        public PostRequestObj(String token, long j, String documentId, String documentCollection, JsonObject properties) {
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(documentId, "documentId");
            Intrinsics.checkNotNullParameter(documentCollection, "documentCollection");
            Intrinsics.checkNotNullParameter(properties, "properties");
            this.token = token;
            this.timestampSec = j;
            this.documentId = documentId;
            this.documentCollection = documentCollection;
            this.properties = properties;
        }

        public final String getToken() {
            return this.token;
        }

        public final long getTimestampSec() {
            return this.timestampSec;
        }

        public final String getDocumentId() {
            return this.documentId;
        }

        public final String getDocumentCollection() {
            return this.documentCollection;
        }

        public final JsonObject getProperties() {
            return this.properties;
        }
    }

    /* JADX INFO: compiled from: SyncWSClient.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000eH\u0016J \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/piaggio/bike/data/synchronization/SyncWSClient$PostRequest;", "Lcom/piaggio/bike/data/common/network/WSRequest;", "", "mapper", "Lcom/google/gson/Gson;", "postRequestObj", "Lcom/piaggio/bike/data/synchronization/SyncWSClient$PostRequestObj;", "<init>", "(Lcom/google/gson/Gson;Lcom/piaggio/bike/data/synchronization/SyncWSClient$PostRequestObj;)V", "getMapper", "()Lcom/google/gson/Gson;", "getPostRequestObj", "()Lcom/piaggio/bike/data/synchronization/SyncWSClient$PostRequestObj;", "TAG", "", "getTAG", "()Ljava/lang/String;", "createRequest", "Lokhttp3/Request;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "baseUrl", "parseResponse", "Lcom/piaggio/bike/data/common/network/WSResult;", "response", "Lokhttp3/Response;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PostRequest extends WSRequest {
        private final String TAG;
        private final Gson mapper;
        private final PostRequestObj postRequestObj;

        public PostRequest(Gson mapper, PostRequestObj postRequestObj) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            Intrinsics.checkNotNullParameter(postRequestObj, "postRequestObj");
            this.mapper = mapper;
            this.postRequestObj = postRequestObj;
            String simpleName = PostRequest.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            this.TAG = simpleName;
        }

        public final Gson getMapper() {
            return this.mapper;
        }

        public final PostRequestObj getPostRequestObj() {
            return this.postRequestObj;
        }

        @Override // com.piaggio.bike.data.common.network.WSRequest
        public String getTAG() {
            return this.TAG;
        }

        @Override // com.piaggio.bike.data.common.network.WSRequest
        public Request createRequest(Context context, String baseUrl) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            Request.Builder builderUrl = new Request.Builder().url("http://52.166.78.245:8081/datasync/v1/VESPA/" + this.postRequestObj.getDocumentCollection() + "/" + this.postRequestObj.getDocumentId() + "/" + this.postRequestObj.getTimestampSec());
            String token = this.postRequestObj.getToken();
            StringBuilder sb = new StringBuilder("Bearer ");
            sb.append(token);
            Request.Builder builderHeader = builderUrl.header("Authorization", sb.toString());
            RequestBody.Companion companion = RequestBody.INSTANCE;
            String json = this.mapper.toJson((JsonElement) this.postRequestObj.getProperties());
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            Request requestBuild = builderHeader.post(companion.create(json, MediaType.INSTANCE.parse("application/json"))).build();
            Timber.INSTANCE.d("PostRequest: " + requestBuild, new Object[0]);
            return requestBuild;
        }

        @Override // com.piaggio.bike.data.common.network.WSRequest
        public WSResult parseResponse(Context context, Response response) {
            Intrinsics.checkNotNullParameter(context, "context");
            WSResult wSResult = new WSResult(this, null, false, null, null, 30, null);
            if (response != null) {
                wSResult.setCode(Integer.valueOf(response.code()));
                wSResult.setSuccess(response.isSuccessful());
            }
            Timber.INSTANCE.v("PostRequest response. code: " + (response != null ? Integer.valueOf(response.code()) : null), new Object[0]);
            return wSResult;
        }
    }

    /* JADX INFO: compiled from: SyncWSClient.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/piaggio/bike/data/synchronization/SyncWSClient$DeleteRequestObj;", "", "token", "", "timestampSec", "", "documentId", "documentCollection", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "getToken", "()Ljava/lang/String;", "getTimestampSec", "()J", "getDocumentId", "getDocumentCollection", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DeleteRequestObj {
        private final String documentCollection;
        private final String documentId;
        private final long timestampSec;
        private final String token;

        public static /* synthetic */ DeleteRequestObj copy$default(DeleteRequestObj deleteRequestObj, String str, long j, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = deleteRequestObj.token;
            }
            if ((i & 2) != 0) {
                j = deleteRequestObj.timestampSec;
            }
            if ((i & 4) != 0) {
                str2 = deleteRequestObj.documentId;
            }
            if ((i & 8) != 0) {
                str3 = deleteRequestObj.documentCollection;
            }
            return deleteRequestObj.copy(str, j, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getTimestampSec() {
            return this.timestampSec;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDocumentId() {
            return this.documentId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDocumentCollection() {
            return this.documentCollection;
        }

        public final DeleteRequestObj copy(String token, long timestampSec, String documentId, String documentCollection) {
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(documentId, "documentId");
            Intrinsics.checkNotNullParameter(documentCollection, "documentCollection");
            return new DeleteRequestObj(token, timestampSec, documentId, documentCollection);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeleteRequestObj)) {
                return false;
            }
            DeleteRequestObj deleteRequestObj = (DeleteRequestObj) other;
            return Intrinsics.areEqual(this.token, deleteRequestObj.token) && this.timestampSec == deleteRequestObj.timestampSec && Intrinsics.areEqual(this.documentId, deleteRequestObj.documentId) && Intrinsics.areEqual(this.documentCollection, deleteRequestObj.documentCollection);
        }

        public int hashCode() {
            return (((((this.token.hashCode() * 31) + Long.hashCode(this.timestampSec)) * 31) + this.documentId.hashCode()) * 31) + this.documentCollection.hashCode();
        }

        public String toString() {
            return "DeleteRequestObj(token=" + this.token + ", timestampSec=" + this.timestampSec + ", documentId=" + this.documentId + ", documentCollection=" + this.documentCollection + Constants.CLOSER;
        }

        public DeleteRequestObj(String token, long j, String documentId, String documentCollection) {
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(documentId, "documentId");
            Intrinsics.checkNotNullParameter(documentCollection, "documentCollection");
            this.token = token;
            this.timestampSec = j;
            this.documentId = documentId;
            this.documentCollection = documentCollection;
        }

        public final String getToken() {
            return this.token;
        }

        public final long getTimestampSec() {
            return this.timestampSec;
        }

        public final String getDocumentId() {
            return this.documentId;
        }

        public final String getDocumentCollection() {
            return this.documentCollection;
        }
    }

    /* JADX INFO: compiled from: SyncWSClient.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nH\u0016J \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/piaggio/bike/data/synchronization/SyncWSClient$DeleteRequest;", "Lcom/piaggio/bike/data/common/network/WSRequest;", "", "deleteRequestObj", "Lcom/piaggio/bike/data/synchronization/SyncWSClient$DeleteRequestObj;", "<init>", "(Lcom/piaggio/bike/data/synchronization/SyncWSClient$DeleteRequestObj;)V", "getDeleteRequestObj", "()Lcom/piaggio/bike/data/synchronization/SyncWSClient$DeleteRequestObj;", "TAG", "", "getTAG", "()Ljava/lang/String;", "createRequest", "Lokhttp3/Request;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "baseUrl", "parseResponse", "Lcom/piaggio/bike/data/common/network/WSResult;", "response", "Lokhttp3/Response;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DeleteRequest extends WSRequest {
        private final String TAG;
        private final DeleteRequestObj deleteRequestObj;

        public DeleteRequest(DeleteRequestObj deleteRequestObj) {
            Intrinsics.checkNotNullParameter(deleteRequestObj, "deleteRequestObj");
            this.deleteRequestObj = deleteRequestObj;
            String simpleName = DeleteRequest.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            this.TAG = simpleName;
        }

        public final DeleteRequestObj getDeleteRequestObj() {
            return this.deleteRequestObj;
        }

        @Override // com.piaggio.bike.data.common.network.WSRequest
        public String getTAG() {
            return this.TAG;
        }

        @Override // com.piaggio.bike.data.common.network.WSRequest
        public Request createRequest(Context context, String baseUrl) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            Request.Builder builderUrl = new Request.Builder().url("http://52.166.78.245:8081/datasync/v1/VESPA/" + this.deleteRequestObj.getDocumentCollection() + "/" + this.deleteRequestObj.getDocumentId() + "/" + this.deleteRequestObj.getTimestampSec());
            String token = this.deleteRequestObj.getToken();
            StringBuilder sb = new StringBuilder("Bearer ");
            sb.append(token);
            Request requestBuild = builderUrl.header("Authorization", sb.toString()).delete(RequestBody.Companion.create$default(RequestBody.INSTANCE, MediaType.INSTANCE.parse("application/json"), new byte[0], 0, 0, 12, (Object) null)).build();
            Timber.INSTANCE.d("DeleteRequest: " + requestBuild, new Object[0]);
            return requestBuild;
        }

        @Override // com.piaggio.bike.data.common.network.WSRequest
        public WSResult parseResponse(Context context, Response response) {
            Intrinsics.checkNotNullParameter(context, "context");
            WSResult wSResult = new WSResult(this, null, false, null, null, 30, null);
            if (response != null) {
                wSResult.setCode(Integer.valueOf(response.code()));
                wSResult.setSuccess(response.isSuccessful());
            }
            Timber.INSTANCE.v("DeleteRequest response. code: " + (response != null ? Integer.valueOf(response.code()) : null), new Object[0]);
            return wSResult;
        }
    }
}

package com.gigya.android.sdk.api;

import com.gigya.android.sdk.GigyaLogger;
import com.gigya.android.sdk.utils.AccountGSONDeserializer;
import com.gigya.android.sdk.utils.ObjectUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.onesignal.session.internal.influence.impl.InfluenceConstants;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class GigyaApiResponse {
    public static final int INVALID_VALUE = -1;
    private static final String LOG_TAG = "GigyaApiResponse";
    public static final int OK = 200;
    private Gson gson = new Gson();
    private String json;
    private Map<String, Object> mapped;

    public Gson getGson() {
        return this.gson;
    }

    public GigyaApiResponse(String str) {
        this.json = str;
        try {
            this.mapped = ObjectUtils.toMap(new JSONObject(str));
            GigyaLogger.debug(LOG_TAG, "json mapped!");
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public String asJson() {
        return this.json;
    }

    public Map<String, Object> asMap() {
        return this.mapped;
    }

    public <T> T parseTo(Class<T> cls) {
        try {
            return (T) getGson().fromJson(asJson(), (Class) cls);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public <A> A parseAccountTo(Class<A> cls) {
        try {
            return (A) new GsonBuilder().registerTypeAdapter(cls, new AccountGSONDeserializer()).create().fromJson(asJson(), (Class) cls);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean contains(String str) {
        return this.mapped.containsKey(str);
    }

    public boolean containsNested(String str) {
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length == 1) {
            return this.mapped.containsKey(str);
        }
        Map<String, Object> map = this.mapped;
        for (int i = 0; i < strArrSplit.length; i++) {
            Object obj = map.get(strArrSplit[i]);
            if (obj == null) {
                return false;
            }
            if (obj instanceof Map) {
                map = (Map) obj;
            } else if (i < strArrSplit.length - 1) {
                return false;
            }
        }
        return true;
    }

    public <T> T getField(String str, Class<T> cls) {
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length == 1 && this.mapped.containsKey(str)) {
            return (T) this.gson.fromJson(this.gson.toJson(this.mapped.get(str)), (Class) cls);
        }
        if (containsNested(str)) {
            Map<String, Object> map = this.mapped;
            Map<String, Object> map2 = (T) null;
            for (int i = 0; i < strArrSplit.length; i++) {
                map2 = (T) map.get(strArrSplit[i]);
                if (i < strArrSplit.length - 1) {
                    map = map2;
                }
            }
            if (map2 != null && map2.getClass() == cls) {
                return (T) map2;
            }
        }
        return null;
    }

    public int getStatusCode() {
        Map<String, Object> map = this.mapped;
        if (map == null) {
            return -1;
        }
        try {
            return ((Integer) map.get("statusCode")).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public int getErrorCode() {
        Map<String, Object> map = this.mapped;
        if (map == null) {
            return -1;
        }
        try {
            return ((Integer) map.get("errorCode")).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public String getErrorDetails() {
        Map<String, Object> map = this.mapped;
        if (map == null) {
            return null;
        }
        try {
            if (map.containsKey("errorDetails")) {
                return (String) this.mapped.get("errorDetails");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public String getStatusReason() {
        Map<String, Object> map = this.mapped;
        if (map == null) {
            return null;
        }
        try {
            if (map.containsKey("statusReason")) {
                return (String) this.mapped.get("statusReason");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public String getCallId() {
        Map<String, Object> map = this.mapped;
        if (map == null) {
            return null;
        }
        try {
            if (map.containsKey("callId")) {
                return (String) this.mapped.get("callId");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public String getTime() {
        Map<String, Object> map = this.mapped;
        if (map == null) {
            return null;
        }
        try {
            if (map.containsKey(InfluenceConstants.TIME)) {
                return (String) this.mapped.get(InfluenceConstants.TIME);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}

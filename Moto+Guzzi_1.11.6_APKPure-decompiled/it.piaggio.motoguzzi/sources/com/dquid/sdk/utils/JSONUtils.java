package com.dquid.sdk.utils;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JSONUtils {
    private static final String TAG = "JSONUtils";

    public static JSONArray obtainJSONArrayFromJSONObject(JSONObject jSONObject, String str) {
        if (jSONObject.getClass() != JSONObject.class) {
            DQLog.e(TAG, "getJSONArrayFromJSONObjectCreateIfNeeded: wrong input parameter received (not a JSONObject), returning null..", new Object[0]);
            return null;
        }
        try {
            try {
                return jSONObject.getJSONArray(str);
            } catch (JSONException unused) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                DQLog.i(TAG, "obtainJSONArrayFromJSONObject: '" + str + "' is an object, putting it into an array..", new Object[0]);
                return new JSONArray().put(jSONObject2);
            }
        } catch (JSONException unused2) {
            DQLog.i(TAG, "obtainJSONArrayFromJSONObject: '" + str + "' array does not exist, returning null..", new Object[0]);
            return null;
        }
    }

    public static String getStringFromJSONNullIfNotPresent(JSONObject jSONObject, String str) {
        if (jSONObject.getClass() != JSONObject.class) {
            DQLog.e(TAG, "getStringFromJSONNullIFNotPresent: wrong input parameter received (not a JSONObject), returning null..", new Object[0]);
            return null;
        }
        try {
            return jSONObject.getString(str);
        } catch (JSONException unused) {
            DQLog.i(TAG, "getStringFromJSONNullIFNotPresent: No '" + str + "' field found in sourceObject ", new Object[0]);
            return null;
        }
    }

    public static String getStringFromJSONEmptyIfNotPresent(JSONObject jSONObject, String str) {
        if (jSONObject.getClass() != JSONObject.class) {
            DQLog.e(TAG, "getStringFromJSONEmptyIfNotPresent: wrong input parameter received (not a JSONObject), returning null..", new Object[0]);
            return null;
        }
        try {
            return jSONObject.getString(str);
        } catch (JSONException unused) {
            DQLog.i(TAG, "getStringFromJSONEmptyIfNotPresent: No '" + str + "' field found in sourceObject ", new Object[0]);
            return "";
        }
    }
}

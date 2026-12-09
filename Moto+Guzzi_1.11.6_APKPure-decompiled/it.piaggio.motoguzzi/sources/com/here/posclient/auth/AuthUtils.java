package com.here.posclient.auth;

import android.os.Bundle;
import com.here.odnp.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class AuthUtils {
    private static final String KEY_AUTH_DATA_ACCESS_KEY_ID = "auth.data.access.key.id";
    private static final String KEY_AUTH_DATA_ACCESS_KEY_SECRET = "auth.data.access.key.secret";
    private static final String KEY_AUTH_DATA_EXPIRY_TIME = "auth.data.expiry.time";
    private static final String KEY_AUTH_DATA_TOKEN = "auth.data.token";
    private static final String TAG = "AuthUtils";

    public static void authDataToBundle(Bundle bundle, AuthData authData) {
        if (authData == null) {
            return;
        }
        Log.v(TAG, "authDataToBundle: auth data:" + authData.toString(), new Object[0]);
        if (authData.accessToken != null) {
            bundle.putString(KEY_AUTH_DATA_TOKEN, authData.accessToken);
            bundle.putLong(KEY_AUTH_DATA_EXPIRY_TIME, authData.expiryTime);
        }
        if (authData.accessKeyId == null || authData.accessKeySecret == null) {
            return;
        }
        bundle.putString(KEY_AUTH_DATA_ACCESS_KEY_ID, authData.accessKeyId);
        bundle.putString(KEY_AUTH_DATA_ACCESS_KEY_SECRET, authData.accessKeySecret);
    }

    public static AuthData authDataFromBundle(Bundle bundle) {
        AuthData authData;
        if (bundle == null) {
            return null;
        }
        if (bundle.containsKey(KEY_AUTH_DATA_TOKEN) && bundle.containsKey(KEY_AUTH_DATA_EXPIRY_TIME)) {
            authData = new AuthData(bundle.getString(KEY_AUTH_DATA_TOKEN), bundle.getLong(KEY_AUTH_DATA_EXPIRY_TIME));
        } else if (bundle.containsKey(KEY_AUTH_DATA_ACCESS_KEY_ID) && bundle.containsKey(KEY_AUTH_DATA_ACCESS_KEY_SECRET)) {
            authData = new AuthData(bundle.getString(KEY_AUTH_DATA_ACCESS_KEY_ID), bundle.getString(KEY_AUTH_DATA_ACCESS_KEY_SECRET));
        } else {
            authData = new AuthData();
        }
        Log.v(TAG, "authDataFromBundle: auth data:" + authData.toString(), new Object[0]);
        return authData;
    }
}

package com.appdoit.utils.preferences;

import android.content.SharedPreferences;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.gigya.android.sdk.GigyaDefinitions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BasePreferenceManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000e\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tJ\u001a\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0004J\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000fH\u0004J\u0018\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0011H\u0004J\u0018\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0013H\u0004J\u0018\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0015H\u0004J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\fH\u0004J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\fH\u0004J\u0018\u0010\u0017\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\fH\u0004J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\fH\u0004J\u0018\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u000fH\u0004J\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\fH\u0004¢\u0006\u0002\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0013H\u0004J\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000b\u001a\u00020\fH\u0004¢\u0006\u0002\u0010\u001fJ\u0018\u0010 \u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0015H\u0004J\u0017\u0010!\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000b\u001a\u00020\fH\u0004¢\u0006\u0002\u0010\"R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006#"}, d2 = {"Lcom/appdoit/utils/preferences/BasePreferenceManager;", "", "<init>", "()V", GigyaDefinitions.AccountIncludes.PREFERENCES, "Landroid/content/SharedPreferences;", "getPreferences", "()Landroid/content/SharedPreferences;", "clearAll", "", "setStringPreference", SDKConstants.PARAM_KEY, "", "value", "setLongPreference", "", "setIntPreference", "", "setBooleanPreference", "", "setDoublePreference", "", "getIntPreference", "getStringPreference", "defaultValue", "getStringPreferenceOrNull", "getLongPreference", "getLongPreferenceOrNull", "(Ljava/lang/String;)Ljava/lang/Long;", "getBooleanPreference", "getBooleanPreferenceOrNull", "(Ljava/lang/String;)Ljava/lang/Boolean;", "getDoublePreference", "getDoublePreferenceOrNull", "(Ljava/lang/String;)Ljava/lang/Double;", "appdoitUtils_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BasePreferenceManager {
    public abstract SharedPreferences getPreferences();

    public final void clearAll() {
        getPreferences().edit().clear().apply();
    }

    protected final void setStringPreference(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        getPreferences().edit().putString(key, value).apply();
    }

    protected final void setLongPreference(String key, long value) {
        Intrinsics.checkNotNullParameter(key, "key");
        getPreferences().edit().putLong(key, value).apply();
    }

    protected final void setIntPreference(String key, int value) {
        Intrinsics.checkNotNullParameter(key, "key");
        getPreferences().edit().putInt(key, value).apply();
    }

    protected final void setBooleanPreference(String key, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        getPreferences().edit().putBoolean(key, value).apply();
    }

    protected final void setDoublePreference(String key, double value) {
        Intrinsics.checkNotNullParameter(key, "key");
        setLongPreference(key, Double.doubleToRawLongBits(value));
    }

    protected final int getIntPreference(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getPreferences().getInt(key, 0);
    }

    protected final String getStringPreference(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getPreferences().getString(key, null);
    }

    protected final String getStringPreference(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String string = getPreferences().getString(key, defaultValue);
        Intrinsics.checkNotNull(string);
        return string;
    }

    protected final String getStringPreferenceOrNull(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getPreferences().getString(key, null);
    }

    protected final long getLongPreference(String key, long defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getPreferences().getLong(key, defaultValue);
    }

    protected final Long getLongPreferenceOrNull(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (getPreferences().contains(key)) {
            return Long.valueOf(getPreferences().getLong(key, 0L));
        }
        return null;
    }

    protected final boolean getBooleanPreference(String key, boolean defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getPreferences().getBoolean(key, defaultValue);
    }

    protected final Boolean getBooleanPreferenceOrNull(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (getPreferences().contains(key)) {
            return Boolean.valueOf(getPreferences().getBoolean(key, false));
        }
        return null;
    }

    protected final double getDoublePreference(String key, double defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return Double.longBitsToDouble(getLongPreference(key, Double.doubleToLongBits(defaultValue)));
    }

    protected final Double getDoublePreferenceOrNull(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (getPreferences().contains(key)) {
            return Double.valueOf(Double.longBitsToDouble(getLongPreference(key, Double.doubleToLongBits(0.0d))));
        }
        return null;
    }
}

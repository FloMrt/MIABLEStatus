package com.piaggio.bike.utils.extension;

import androidx.exifinterface.media.ExifInterface;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import timber.log.Timber;

/* JADX INFO: compiled from: JsonExtension.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a;\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\u001d\u0010\u0004\u001a\u0019\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\u00020\u0005¢\u0006\u0002\b\u0007H\u0086\bø\u0001\u0000\u001a\u001e\u0010\b\u001a\u0004\u0018\u00010\t*\u00020\n2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\t\u001a#\u0010\r\u001a\u0004\u0018\u00010\u000e*\u00020\n2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000f\u001a#\u0010\u0010\u001a\u0004\u0018\u00010\u0011*\u00020\n2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012\u001a#\u0010\u0013\u001a\u0004\u0018\u00010\u0006*\u00020\n2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0014\u001a#\u0010\u0015\u001a\u0004\u0018\u00010\u0016*\u00020\n2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010\u0017\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0018"}, d2 = {"map", "", ExifInterface.GPS_DIRECTION_TRUE, "Lorg/json/JSONArray;", "block", "Lkotlin/Function2;", "", "Lkotlin/ExtensionFunctionType;", "getString", "", "Lorg/json/JSONObject;", SDKConstants.PARAM_KEY, "defaultValue", "getLong", "", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Long;)Ljava/lang/Long;", "getDouble", "", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Double;)Ljava/lang/Double;", "getInt", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Integer;)Ljava/lang/Integer;", "getBoolean", "", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Boolean;", "app_motoguzziRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class JsonExtensionKt {
    public static final <T> List<T> map(JSONArray jSONArray, Function2<? super JSONArray, ? super Integer, ? extends T> block) {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            arrayList.add(block.invoke(jSONArray, Integer.valueOf(i)));
        }
        return arrayList;
    }

    public static final String getString(JSONObject jSONObject, String key, String str) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return jSONObject.getString(key);
        } catch (JSONException unused) {
            Timber.INSTANCE.e("Missing value of key = " + key, new Object[0]);
            return str;
        }
    }

    public static final Long getLong(JSONObject jSONObject, String key, Long l) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return Long.valueOf(jSONObject.getLong(key));
        } catch (JSONException unused) {
            Timber.INSTANCE.e("Missing value of key = " + key, new Object[0]);
            return l;
        }
    }

    public static final Double getDouble(JSONObject jSONObject, String key, Double d) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return Double.valueOf(jSONObject.getDouble(key));
        } catch (JSONException unused) {
            Timber.INSTANCE.e("Missing value of key = " + key, new Object[0]);
            return d;
        }
    }

    public static final Integer getInt(JSONObject jSONObject, String key, Integer num) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return Integer.valueOf(jSONObject.getInt(key));
        } catch (JSONException unused) {
            Timber.INSTANCE.e("Missing value of key = " + key, new Object[0]);
            return num;
        }
    }

    public static final Boolean getBoolean(JSONObject jSONObject, String key, Boolean bool) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return Boolean.valueOf(jSONObject.getBoolean(key));
        } catch (JSONException unused) {
            Timber.INSTANCE.e("Missing value of key = " + key, new Object[0]);
            return bool;
        }
    }
}

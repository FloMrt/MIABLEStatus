package com.gigya.android.sdk.utils;

import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ObjectUtils {
    public static <T> T firstNonNull(T t, T t2) {
        return t != null ? t : t2;
    }

    public static <T, V> boolean safeEquals(T t, V v) {
        if (t == null || v == null) {
            return false;
        }
        return t.equals(v);
    }

    public static <T, V> boolean nullAllowedEquals(T t, V v) {
        if (t == null || v == null) {
            return t == null && v == null;
        }
        return t.equals(v);
    }

    public static Map<String, Object> toMap(JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object map2 = jSONObject.get(next);
            if (map2 instanceof JSONArray) {
                map2 = toList((JSONArray) map2);
            } else if (map2 instanceof JSONObject) {
                map2 = toMap((JSONObject) map2);
            }
            map.put(next, map2);
        }
        return map;
    }

    private static List<Object> toList(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object map = jSONArray.get(i);
            if (map instanceof JSONArray) {
                map = toList((JSONArray) map);
            } else if (map instanceof JSONObject) {
                map = toMap((JSONObject) map);
            }
            arrayList.add(map);
        }
        return arrayList;
    }

    public static Map<String, Object> objectDifference(Map<String, Object> map, Map<String, Object> map2) {
        HashMap map3 = new HashMap();
        if (map != null && map2 != null) {
            Set<Map.Entry<String, Object>> setEntrySet = map.entrySet();
            for (Map.Entry<String, Object> entry : map2.entrySet()) {
                if (!setEntrySet.contains(entry)) {
                    map3.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : map3.entrySet()) {
                String str = (String) entry2.getKey();
                if ((entry2.getValue() instanceof Map) && map2.get(str) != null && map.get(str) != null) {
                    map3.put(str, objectDifference((Map) map.get(str), (Map) map2.get(str)));
                }
            }
        }
        return map3;
    }

    public static List<String> mergeRemovingDuplicates(List<String> list, List<String> list2) {
        HashSet hashSet = new HashSet(list);
        hashSet.addAll(list2);
        return new ArrayList(hashSet);
    }

    public static <T> T deepCopy(Gson gson, T t, Class<T> cls) {
        return (T) gson.fromJson(gson.toJson(t), (Class) cls);
    }

    public static String commaConcat(String[] strArr) {
        if (strArr.length > 0) {
            StringBuilder sb = new StringBuilder();
            for (String str : strArr) {
                sb.append(str);
                sb.append(",");
            }
            sb.deleteCharAt(sb.length() - 1);
            return sb.toString();
        }
        return "";
    }
}

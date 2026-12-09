package com.sap.cec.marketing.ymkt.mobile.lookup.cache;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class CacheManager {
    private static CacheManager instance;
    private Map<String, Object> cache = Collections.synchronizedMap(new HashMap());

    private CacheManager() {
    }

    public static CacheManager getInstance() {
        if (instance == null) {
            synchronized (CacheManager.class) {
                if (instance == null) {
                    instance = new CacheManager();
                }
            }
        }
        return instance;
    }

    public void put(String str, Object obj) {
        this.cache.put(str, obj);
    }

    public Object get(String str) {
        return this.cache.get(str);
    }

    public void clear(String str) {
        this.cache.put(str, null);
    }

    public void clear() {
        this.cache.clear();
    }
}

package com.gigya.android.sdk.account;

import com.gigya.android.sdk.Config;
import com.gigya.android.sdk.account.models.GigyaAccount;
import com.gigya.android.sdk.utils.AccountGSONDeserializer;
import com.gigya.android.sdk.utils.CustomGSONDeserializer;
import com.gigya.android.sdk.utils.ObjectUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class accountCacheService<A extends GigyaAccount> implements IAccountService<A> {
    private long _accountInvalidationTimestamp = 0;
    private boolean _accountOverrideCache = false;
    private Class<A> _accountScheme;
    private String _cachedAccount;
    private final Config _config;

    public accountCacheService(Config config, GigyaAccountClass<A> gigyaAccountClass) {
        this._config = config;
        this._accountScheme = (Class<A>) gigyaAccountClass.getAccountClass();
    }

    @Override // com.gigya.android.sdk.account.IAccountService
    public void setAccountScheme(Class<A> cls) {
        this._accountScheme = cls;
    }

    @Override // com.gigya.android.sdk.account.IAccountService
    public Class<A> getAccountSchema() {
        return this._accountScheme;
    }

    @Override // com.gigya.android.sdk.account.IAccountService
    public void setAccount(String str) {
        this._cachedAccount = str;
        nextAccountInvalidationTimestamp();
    }

    @Override // com.gigya.android.sdk.account.IAccountService
    public void invalidateAccount() {
        this._cachedAccount = null;
    }

    @Override // com.gigya.android.sdk.account.IAccountService
    public A getAccount() {
        return (A) new GsonBuilder().registerTypeAdapter(this._accountScheme, new AccountGSONDeserializer()).create().fromJson(this._cachedAccount, (Class) this._accountScheme);
    }

    @Override // com.gigya.android.sdk.account.IAccountService
    public boolean isCachedAccount() {
        String str;
        if (this._accountOverrideCache || (str = this._cachedAccount) == null) {
            return false;
        }
        return str == null || System.currentTimeMillis() <= this._accountInvalidationTimestamp;
    }

    @Override // com.gigya.android.sdk.account.IAccountService
    public void nextAccountInvalidationTimestamp() {
        if (this._cachedAccount == null) {
            return;
        }
        int accountCacheTime = this._config.getAccountCacheTime();
        if (this._accountOverrideCache || accountCacheTime <= 0) {
            return;
        }
        this._accountInvalidationTimestamp = System.currentTimeMillis() + TimeUnit.MINUTES.toMillis(accountCacheTime);
    }

    @Override // com.gigya.android.sdk.account.IAccountService
    public long getNextInvalidationTimestamp() {
        return this._accountInvalidationTimestamp;
    }

    @Override // com.gigya.android.sdk.account.IAccountService
    public void setAccountOverrideCache(boolean z) {
        this._accountOverrideCache = z;
    }

    @Override // com.gigya.android.sdk.account.IAccountService
    public Map<String, Object> calculateDiff(A a, A a2) {
        Gson gsonCreate = new GsonBuilder().registerTypeAdapter(new TypeToken<Map<String, Object>>() { // from class: com.gigya.android.sdk.account.accountCacheService.1
        }.getType(), new CustomGSONDeserializer()).create();
        Map map = (Map) gsonCreate.fromJson(gsonCreate.toJson(a2), new TypeToken<Map<String, Object>>() { // from class: com.gigya.android.sdk.account.accountCacheService.2
        }.getType());
        Map<String, Object> mapObjectDifference = ObjectUtils.objectDifference((Map) gsonCreate.fromJson(gsonCreate.toJson(a), new TypeToken<Map<String, Object>>() { // from class: com.gigya.android.sdk.account.accountCacheService.3
        }.getType()), map);
        if (map.containsKey("UID")) {
            mapObjectDifference.put("UID", map.get("UID"));
        } else if (map.containsKey("regToken")) {
            mapObjectDifference.put("regToken", map.get("regToken"));
        }
        serializeObjectFields(gsonCreate, mapObjectDifference);
        return mapObjectDifference;
    }

    public static void serializeObjectFields(Gson gson, Map<String, Object> map) {
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry.getValue() instanceof Map) {
                map.put(entry.getKey(), gson.toJson(entry.getValue()));
            }
        }
    }
}

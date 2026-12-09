package com.gigya.android.sdk;

import com.gigya.android.sdk.account.GigyaAccountConfig;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes3.dex */
public class Config {

    @Deprecated
    private int accountCacheTime;
    private String apiDomain;
    private String apiKey;
    private String cname;

    @SerializedName("account")
    private GigyaAccountConfig gigyaAccountConfig;
    private String gmid;
    private Long serverOffset;
    private String ucid;
    private boolean interruptionsEnabled = true;
    private int sessionVerificationInterval = 0;
    private boolean secureActivityWindow = false;
    private boolean cnameEnabled = false;

    public Config updateWith(String str, String str2) {
        this.apiKey = str;
        this.apiDomain = str2;
        return this;
    }

    public Config updateWith(String str, String str2, String str3) {
        this.apiKey = str;
        this.apiDomain = str2;
        this.cname = str3;
        return this;
    }

    public Config updateWith(String str, String str2, int i, int i2) {
        this.apiKey = str;
        this.apiDomain = str2;
        this.accountCacheTime = i;
        this.sessionVerificationInterval = i2;
        return this;
    }

    public Config updateWith(Config config) {
        if (config != null) {
            updateWith(config.getApiKey(), config.getApiDomain(), config.getAccountCacheTime(), config.getSessionVerificationInterval());
            if (config.getGmid() != null) {
                this.gmid = config.getGmid();
            }
            if (config.getUcid() != null) {
                this.ucid = config.getUcid();
            }
            if (config.getGigyaAccountConfig() != null) {
                this.gigyaAccountConfig = config.getGigyaAccountConfig();
            }
            if (config.getCname() != null) {
                this.cname = config.getCname();
            }
        }
        return this;
    }

    public String getApiKey() {
        return this.apiKey;
    }

    public void setApiKey(String str) {
        this.apiKey = str;
    }

    public String getApiDomain() {
        return this.apiDomain;
    }

    public void setApiDomain(String str) {
        this.apiDomain = str;
    }

    public String getGmid() {
        return this.gmid;
    }

    public void setGmid(String str) {
        this.gmid = str;
    }

    public String getUcid() {
        return this.ucid;
    }

    public void setUcid(String str) {
        this.ucid = str;
    }

    public int getAccountCacheTime() {
        GigyaAccountConfig gigyaAccountConfig = this.gigyaAccountConfig;
        if (gigyaAccountConfig != null) {
            return gigyaAccountConfig.getCacheTime();
        }
        return this.accountCacheTime;
    }

    @Deprecated
    public void setAccountCacheTime(int i) {
        this.accountCacheTime = i;
    }

    public boolean isInterruptionsEnabled() {
        return this.interruptionsEnabled;
    }

    public void setInterruptionsEnabled(boolean z) {
        this.interruptionsEnabled = z;
    }

    public int getSessionVerificationInterval() {
        return this.sessionVerificationInterval;
    }

    public void setSessionVerificationInterval(int i) {
        this.sessionVerificationInterval = i;
    }

    public Long getServerOffset() {
        return this.serverOffset;
    }

    public void setServerOffset(Long l) {
        this.serverOffset = l;
    }

    public boolean isSecureActivities() {
        return this.secureActivityWindow;
    }

    public void setSecureActivities(boolean z) {
        this.secureActivityWindow = z;
    }

    public GigyaAccountConfig getGigyaAccountConfig() {
        return this.gigyaAccountConfig;
    }

    public void setGigyaAccountConfig(GigyaAccountConfig gigyaAccountConfig) {
        this.gigyaAccountConfig = gigyaAccountConfig;
    }

    public String getCname() {
        return this.cname;
    }

    public void setCname(String str) {
        this.cname = str;
    }

    public boolean isCnameEnabled() {
        return this.cname != null;
    }

    public void setCnameEnabled(boolean z) {
        this.cnameEnabled = z;
    }
}

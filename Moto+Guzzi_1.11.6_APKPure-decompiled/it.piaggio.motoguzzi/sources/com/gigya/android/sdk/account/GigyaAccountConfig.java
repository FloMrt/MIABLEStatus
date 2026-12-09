package com.gigya.android.sdk.account;

/* JADX INFO: loaded from: classes3.dex */
public class GigyaAccountConfig {
    private int cacheTime = 0;
    private String[] extraProfileFields;
    private String[] include;

    public int getCacheTime() {
        return this.cacheTime;
    }

    public void setCacheTime(int i) {
        this.cacheTime = i;
    }

    public String[] getInclude() {
        return this.include;
    }

    public void setInclude(String[] strArr) {
        this.include = strArr;
    }

    public String[] getExtraProfileFields() {
        return this.extraProfileFields;
    }

    public void setExtraProfileFields(String[] strArr) {
        this.extraProfileFields = strArr;
    }
}

package com.gigya.android.sdk;

/* JADX INFO: loaded from: classes3.dex */
public abstract class GigyaInterceptor {
    private final String name;

    public abstract void intercept();

    protected GigyaInterceptor(String str) {
        this.name = str;
    }

    public String getName() {
        return this.name;
    }
}

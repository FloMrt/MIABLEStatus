package com.gigya.android.sdk.account;

import com.gigya.android.sdk.account.models.GigyaAccount;

/* JADX INFO: loaded from: classes3.dex */
public class GigyaAccountClass<T extends GigyaAccount> {
    public static final GigyaAccountClass<GigyaAccount> Default = new GigyaAccountClass<>(GigyaAccount.class);
    private Class<T> _accountClass;

    public Class<T> getAccountClass() {
        return this._accountClass;
    }

    public GigyaAccountClass(Class<T> cls) {
        this._accountClass = cls;
    }
}

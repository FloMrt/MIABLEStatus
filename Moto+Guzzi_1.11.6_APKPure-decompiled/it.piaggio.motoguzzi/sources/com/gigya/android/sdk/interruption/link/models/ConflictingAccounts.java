package com.gigya.android.sdk.interruption.link.models;

import com.gigya.android.sdk.network.GigyaResponseModel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class ConflictingAccounts extends GigyaResponseModel {
    private String loginID;
    private ArrayList<String> loginProviders = new ArrayList<>();

    public ArrayList<String> getLoginProviders() {
        return this.loginProviders;
    }

    public String getLoginID() {
        return this.loginID;
    }
}

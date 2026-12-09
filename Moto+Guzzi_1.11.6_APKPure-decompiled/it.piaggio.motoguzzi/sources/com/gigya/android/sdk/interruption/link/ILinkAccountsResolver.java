package com.gigya.android.sdk.interruption.link;

import com.gigya.android.sdk.interruption.link.models.ConflictingAccounts;

/* JADX INFO: loaded from: classes3.dex */
public interface ILinkAccountsResolver {
    ConflictingAccounts getConflictingAccounts();

    void linkToSite(String str, String str2);

    void linkToSocial(String str);

    void requestConflictingAccounts();
}

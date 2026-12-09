package com.gigya.android.sdk;

import com.gigya.android.sdk.api.GigyaApiResponse;
import com.gigya.android.sdk.interruption.IPendingRegistrationResolver;
import com.gigya.android.sdk.interruption.link.ILinkAccountsResolver;
import com.gigya.android.sdk.interruption.tfa.TFAResolverFactory;
import com.gigya.android.sdk.interruption.tfa.models.TFAProviderModel;
import com.gigya.android.sdk.network.GigyaError;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class GigyaLoginCallback<A> extends GigyaCallback<A> {
    public void onPendingVerification(GigyaApiResponse gigyaApiResponse, String str) {
        onError(GigyaError.fromResponse(gigyaApiResponse));
    }

    public void onPendingRegistration(GigyaApiResponse gigyaApiResponse, IPendingRegistrationResolver iPendingRegistrationResolver) {
        onError(GigyaError.fromResponse(gigyaApiResponse));
    }

    public void onConflictingAccounts(GigyaApiResponse gigyaApiResponse, ILinkAccountsResolver iLinkAccountsResolver) {
        onError(GigyaError.fromResponse(gigyaApiResponse));
    }

    public void onPendingPasswordChange(GigyaApiResponse gigyaApiResponse) {
        onError(GigyaError.fromResponse(gigyaApiResponse));
    }

    public void onPendingTwoFactorRegistration(GigyaApiResponse gigyaApiResponse, List<TFAProviderModel> list, TFAResolverFactory tFAResolverFactory) {
        onError(GigyaError.fromResponse(gigyaApiResponse));
    }

    public void onPendingTwoFactorVerification(GigyaApiResponse gigyaApiResponse, List<TFAProviderModel> list, TFAResolverFactory tFAResolverFactory) {
        onError(GigyaError.fromResponse(gigyaApiResponse));
    }
}

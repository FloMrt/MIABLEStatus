package com.gigya.android.sdk;

import com.gigya.android.sdk.network.GigyaError;

/* JADX INFO: loaded from: classes3.dex */
public abstract class GigyaCallback<T> {
    public abstract void onError(GigyaError gigyaError);

    public void onIntermediateLoad() {
    }

    public void onOperationCanceled() {
    }

    public abstract void onSuccess(T t);
}

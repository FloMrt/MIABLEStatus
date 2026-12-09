package com.gigya.android.sdk.providers.external;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public class ProviderWrapper {
    protected String pId;

    public ProviderWrapper(Context context, int i) {
        this.pId = context.getString(i);
    }

    public String providerIdFromMetaData(Context context, String str) {
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle.get(str) instanceof String) {
                return (String) bundle.get(str);
            }
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}

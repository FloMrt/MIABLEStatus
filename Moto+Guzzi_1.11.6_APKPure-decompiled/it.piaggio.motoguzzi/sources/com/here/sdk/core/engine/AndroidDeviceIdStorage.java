package com.here.sdk.core.engine;

import android.content.Context;
import android.provider.Settings;

/* JADX INFO: loaded from: classes4.dex */
class AndroidDeviceIdStorage implements DeviceIdStorage {
    private static final String BUGGY_ID = "9774d56d682e549c";

    @Override // com.here.sdk.core.engine.DeviceIdStorage
    public void store(String str) {
    }

    AndroidDeviceIdStorage() {
    }

    @Override // com.here.sdk.core.engine.DeviceIdStorage
    public String retrieve() {
        Context androidContext = PlatformUtils.getAndroidContext();
        String string = Settings.Secure.getString(androidContext.getApplicationContext().getContentResolver(), "android_id");
        if (BUGGY_ID.equals(string)) {
            return "";
        }
        return string + androidContext.getPackageName();
    }
}

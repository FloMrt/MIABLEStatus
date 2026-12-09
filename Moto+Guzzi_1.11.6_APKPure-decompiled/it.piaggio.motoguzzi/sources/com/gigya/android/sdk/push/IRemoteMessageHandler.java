package com.gigya.android.sdk.push;

import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public interface IRemoteMessageHandler {
    void handleRemoteMessage(HashMap<String, String> map);

    void setPushCustomizer(IGigyaPushCustomizer iGigyaPushCustomizer);
}

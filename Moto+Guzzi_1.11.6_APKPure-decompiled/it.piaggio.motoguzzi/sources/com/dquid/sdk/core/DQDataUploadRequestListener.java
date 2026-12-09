package com.dquid.sdk.core;

import org.apache.http.HttpResponse;

/* JADX INFO: loaded from: classes.dex */
public interface DQDataUploadRequestListener {
    void onRequestFailed(String str, String str2);

    void onResponseReceived(String str, HttpResponse httpResponse);
}

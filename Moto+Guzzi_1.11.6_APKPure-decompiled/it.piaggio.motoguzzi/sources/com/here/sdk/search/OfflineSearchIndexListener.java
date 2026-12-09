package com.here.sdk.search;

/* JADX INFO: loaded from: classes4.dex */
public interface OfflineSearchIndexListener {
    void onComplete(OfflineSearchIndex.Error error);

    void onProgress(int i);

    void onStarted(OfflineSearchIndex.Operation operation);
}

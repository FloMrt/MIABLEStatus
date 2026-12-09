package com.here.posclient.upload;

/* JADX INFO: loaded from: classes4.dex */
public interface UploadListener {
    void onUploadDataAvailable(int i);

    void onUploadFailed();

    void onUploaded();
}

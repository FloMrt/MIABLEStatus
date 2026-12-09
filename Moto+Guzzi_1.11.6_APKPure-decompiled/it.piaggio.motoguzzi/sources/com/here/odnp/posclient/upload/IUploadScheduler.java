package com.here.odnp.posclient.upload;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public interface IUploadScheduler {
    void close();

    void dataUploaded(Context context);

    void schedule(Context context, int i);
}

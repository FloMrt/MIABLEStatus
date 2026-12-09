package com.here.posclient.ext;

import com.here.posclient.upload.UploadListener;
import com.here.posclient.upload.UploadOptions;

/* JADX INFO: loaded from: classes4.dex */
public class Upload {
    public static native void cancelUpload();

    public static native int subscribe(UploadListener uploadListener);

    public static native void unsubscribe();

    public static native int upload(UploadOptions uploadOptions);

    private Upload() {
    }
}

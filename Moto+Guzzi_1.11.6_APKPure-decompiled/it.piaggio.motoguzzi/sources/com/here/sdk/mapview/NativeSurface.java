package com.here.sdk.mapview;

import android.view.Surface;

/* JADX INFO: loaded from: classes4.dex */
class NativeSurface {
    static native long getNativeSurface(Surface surface);

    static native void releaseNativeSurface(long j);

    NativeSurface() {
    }
}

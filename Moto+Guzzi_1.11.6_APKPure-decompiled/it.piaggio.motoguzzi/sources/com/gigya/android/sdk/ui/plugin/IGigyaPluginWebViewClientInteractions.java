package com.gigya.android.sdk.ui.plugin;

import android.net.Uri;

/* JADX INFO: compiled from: GigyaPluginWebViewClient.java */
/* JADX INFO: loaded from: classes3.dex */
interface IGigyaPluginWebViewClientInteractions {
    void onBrowserIntent(Uri uri);

    void onPageError(GigyaPluginEvent gigyaPluginEvent);

    void onPageStarted();

    boolean onUrlInvoke(String str);
}

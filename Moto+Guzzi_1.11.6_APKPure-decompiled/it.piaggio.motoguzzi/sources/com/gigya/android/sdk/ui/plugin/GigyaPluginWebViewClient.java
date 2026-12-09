package com.gigya.android.sdk.ui.plugin;

import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.gigya.android.sdk.GigyaLogger;
import com.gigya.android.sdk.ui.Presenter;
import com.gigya.android.sdk.utils.ObjectUtils;
import com.gigya.android.sdk.utils.UrlUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class GigyaPluginWebViewClient extends WebViewClient {
    private static final String LOG_TAG = "GigyaPluginWebViewClient";
    private final IGigyaPluginWebViewClientInteractions _interactions;

    public GigyaPluginWebViewClient(IGigyaPluginWebViewClientInteractions iGigyaPluginWebViewClientInteractions) {
        this._interactions = iGigyaPluginWebViewClientInteractions;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        overrideUrlLoad(webResourceRequest.getUrl());
        return true;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        overrideUrlLoad(Uri.parse(str));
        return true;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this._interactions.onPageStarted();
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        HashMap map = new HashMap();
        map.put(GigyaPluginEvent.EVENT_NAME, "error");
        map.put("errorCode", Integer.valueOf(webResourceError.getErrorCode()));
        map.put("description", webResourceError.getDescription());
        map.put("dismiss", true);
        GigyaLogger.debug(LOG_TAG, "onReceivedError: " + map.toString());
    }

    private void overrideUrlLoad(Uri uri) {
        HashMap map = new HashMap();
        String string = uri.toString();
        if (isJSLoadError(uri)) {
            map.put(GigyaPluginEvent.EVENT_NAME, "error");
            map.put("description", "Failed loading socialize.js");
            map.put("errorCode", 500032);
            map.put("dismiss", true);
            this._interactions.onPageError(new GigyaPluginEvent(map));
            return;
        }
        if (isJSException(uri)) {
            map.put(GigyaPluginEvent.EVENT_NAME, "error");
            map.put("errorCode", 405001);
            map.put("description", "Javascript error while loading plugin. Please make sure the plugin name is correct.");
            map.put("dismiss", true);
            this._interactions.onPageError(new GigyaPluginEvent(map));
            return;
        }
        if (this._interactions.onUrlInvoke(string)) {
            return;
        }
        this._interactions.onBrowserIntent(uri);
    }

    private boolean isJSLoadError(Uri uri) {
        return UrlUtils.isGigyaScheme(uri.getScheme()) && ObjectUtils.safeEquals(uri.getHost(), Presenter.Consts.ON_JS_LOAD_ERROR);
    }

    private boolean isJSException(Uri uri) {
        return UrlUtils.isGigyaScheme(uri.getScheme()) && ObjectUtils.safeEquals(uri.getHost(), Presenter.Consts.ON_JS_EXCEPTION);
    }
}

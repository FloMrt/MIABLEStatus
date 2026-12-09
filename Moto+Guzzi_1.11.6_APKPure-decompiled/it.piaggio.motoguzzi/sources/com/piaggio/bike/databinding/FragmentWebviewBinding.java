package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentWebviewBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final SwipeRefreshLayout swipeRefreshLayout;
    public final WebView webview;
    public final ProgressBar webviewLoading;

    private FragmentWebviewBinding(FrameLayout rootView, SwipeRefreshLayout swipeRefreshLayout, WebView webview, ProgressBar webviewLoading) {
        this.rootView = rootView;
        this.swipeRefreshLayout = swipeRefreshLayout;
        this.webview = webview;
        this.webviewLoading = webviewLoading;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static FragmentWebviewBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentWebviewBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_webview, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentWebviewBinding bind(View rootView) {
        int i = R.id.swipe_refresh_layout;
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) ViewBindings.findChildViewById(rootView, i);
        if (swipeRefreshLayout != null) {
            i = R.id.webview;
            WebView webView = (WebView) ViewBindings.findChildViewById(rootView, i);
            if (webView != null) {
                i = R.id.webview_loading;
                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, i);
                if (progressBar != null) {
                    return new FragmentWebviewBinding((FrameLayout) rootView, swipeRefreshLayout, webView, progressBar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

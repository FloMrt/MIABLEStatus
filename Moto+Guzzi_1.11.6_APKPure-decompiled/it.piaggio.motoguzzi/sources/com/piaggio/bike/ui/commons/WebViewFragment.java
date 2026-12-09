package com.piaggio.bike.ui.commons;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.webkit.ClientCertRequest;
import android.webkit.ConsoleMessage;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import androidx.core.os.BundleKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.appdoit.utils.intent.CommonIntentsKt;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.core.extension.ViewExt;
import com.piaggio.bike.databinding.FragmentWebviewBinding;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import timber.log.Timber;

/* JADX INFO: compiled from: WebViewFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0015\u0016\u0017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0017J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0002J\u000e\u0010\u0011\u001a\u00020\u0012H\u0082@¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010\u0013R\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/piaggio/bike/ui/commons/WebViewFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentWebviewBinding;", "<init>", "()V", "mWebSite", "", "getMWebSite", "()Ljava/lang/String;", "mWebSite$delegate", "Lkotlin/Lazy;", "waitForContentJob", "Lkotlinx/coroutines/Job;", "bindView", "", "onDestroyView", "hideLoaderWhenContentVisible", "hasVisibleContent", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitVisualState", "Companion", "MyWebChromeClient", "MyWebViewClient", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WebViewFragment extends BaseViewBindingFragment<FragmentWebviewBinding> {
    private static final long CONTENT_POLL_INTERVAL_MS = 200;
    private static final int CONTENT_POLL_MAX_ATTEMPTS = 50;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String EXTRA_KEY_URL = "url";
    private static final long VISUAL_STATE_TIMEOUT_MS = 1000;

    /* JADX INFO: renamed from: mWebSite$delegate, reason: from kotlin metadata */
    private final Lazy mWebSite;
    private Job waitForContentJob;

    @JvmStatic
    public static final WebViewFragment newInstance(String str) {
        return INSTANCE.newInstance(str);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.commons.WebViewFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebViewFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentWebviewBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentWebviewBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentWebviewBinding;", 0);
        }

        public final FragmentWebviewBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentWebviewBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentWebviewBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public static final /* synthetic */ FragmentWebviewBinding access$getViewBinding(WebViewFragment webViewFragment) {
        return webViewFragment.getViewBinding();
    }

    public WebViewFragment() {
        super(AnonymousClass1.INSTANCE);
        this.mWebSite = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.ui.commons.WebViewFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WebViewFragment.mWebSite_delegate$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: compiled from: WebViewFragment.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/piaggio/bike/ui/commons/WebViewFragment$Companion;", "", "<init>", "()V", "EXTRA_KEY_URL", "", "CONTENT_POLL_INTERVAL_MS", "", "CONTENT_POLL_MAX_ATTEMPTS", "", "VISUAL_STATE_TIMEOUT_MS", "newInstance", "Lcom/piaggio/bike/ui/commons/WebViewFragment;", "webSite", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final WebViewFragment newInstance(String webSite) {
            Intrinsics.checkNotNullParameter(webSite, "webSite");
            WebViewFragment webViewFragment = new WebViewFragment();
            webViewFragment.setArguments(BundleKt.bundleOf(TuplesKt.to("url", webSite)));
            return webViewFragment;
        }
    }

    private final String getMWebSite() {
        return (String) this.mWebSite.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String mWebSite_delegate$lambda$0(WebViewFragment webViewFragment) {
        Bundle arguments = webViewFragment.getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("url") : null;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        return null;
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        super.bindView();
        getViewBinding().webview.resumeTimers();
        WebSettings settings = getViewBinding().webview.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setGeolocationEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        settings.setCacheMode(2);
        getViewBinding().webview.setWebViewClient(new MyWebViewClient());
        getViewBinding().webview.setWebChromeClient(new MyWebChromeClient());
        getViewBinding().swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.piaggio.bike.ui.commons.WebViewFragment$$ExternalSyntheticLambda1
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                WebViewFragment.bindView$lambda$1(this.f$0);
            }
        });
        String mWebSite = getMWebSite();
        if (mWebSite != null) {
            Timber.INSTANCE.d("load url: " + mWebSite, new Object[0]);
            getViewBinding().webview.loadUrl(mWebSite);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$1(WebViewFragment webViewFragment) {
        webViewFragment.getViewBinding().webview.reload();
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        Job job = this.waitForContentJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        WebView webview = getViewBinding().webview;
        Intrinsics.checkNotNullExpressionValue(webview, "webview");
        ViewExt.destroyView(webview);
        super.onDestroyView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideLoaderWhenContentVisible() {
        LifecycleOwner value = getViewLifecycleOwnerLiveData().getValue();
        if (value == null) {
            return;
        }
        Job job = this.waitForContentJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.waitForContentJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(value), null, null, new C04661(null), 3, null);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.commons.WebViewFragment$hideLoaderWhenContentVisible$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebViewFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.commons.WebViewFragment$hideLoaderWhenContentVisible$1", f = "WebViewFragment.kt", i = {0, 1}, l = {94, 95, 98}, m = "invokeSuspend", n = {"attempt", "attempt"}, nl = {95, 93, 99}, s = {"I$0", "I$0"}, v = 2)
    static final class C04661 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        int label;

        C04661(Continuation<? super C04661> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebViewFragment.this.new C04661(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04661) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0031  */
        /* JADX WARN: Code duplicated, block: B:18:0x0041  */
        /* JADX WARN: Code duplicated, block: B:21:0x004c  */
        /* JADX WARN: Code duplicated, block: B:25:0x005f  */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0059, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(200, r8) == r0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0074, code lost:
        
            if (kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(1000, new com.piaggio.bike.ui.commons.WebViewFragment.C04661.C00821(r8.this$0, null), r8) == r0) goto L27;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0059 -> B:24:0x005c). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            int i;
            int i2;
            Object objHasVisibleContent;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                i = 1;
                if (i < 51) {
                    this.I$0 = i;
                    this.label = 1;
                    objHasVisibleContent = WebViewFragment.this.hasVisibleContent(this);
                    if (objHasVisibleContent != coroutine_suspended) {
                        i2 = i;
                        obj = objHasVisibleContent;
                        if (((Boolean) obj).booleanValue()) {
                            this.label = 3;
                        } else {
                            this.I$0 = i2;
                            this.label = 2;
                        }
                    }
                } else {
                    this.label = 3;
                }
                return coroutine_suspended;
            }
            if (i3 == 1) {
                i2 = this.I$0;
                ResultKt.throwOnFailure(obj);
                if (((Boolean) obj).booleanValue()) {
                    this.I$0 = i2;
                    this.label = 2;
                } else {
                    this.label = 3;
                }
                return coroutine_suspended;
            }
            if (i3 == 2) {
                i2 = this.I$0;
                ResultKt.throwOnFailure(obj);
                i = i2 + 1;
                if (i < 51) {
                    this.I$0 = i;
                    this.label = 1;
                    objHasVisibleContent = WebViewFragment.this.hasVisibleContent(this);
                    if (objHasVisibleContent != coroutine_suspended) {
                        i2 = i;
                        obj = objHasVisibleContent;
                        if (((Boolean) obj).booleanValue()) {
                            this.I$0 = i2;
                            this.label = 2;
                        } else {
                            this.label = 3;
                        }
                    }
                } else {
                    this.label = 3;
                }
                return coroutine_suspended;
            }
            if (i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ProgressBar webviewLoading = WebViewFragment.access$getViewBinding(WebViewFragment.this).webviewLoading;
            Intrinsics.checkNotNullExpressionValue(webviewLoading, "webviewLoading");
            webviewLoading.setVisibility(8);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.piaggio.bike.ui.commons.WebViewFragment$hideLoaderWhenContentVisible$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: WebViewFragment.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.piaggio.bike.ui.commons.WebViewFragment$hideLoaderWhenContentVisible$1$1", f = "WebViewFragment.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
        static final class C00821 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ WebViewFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00821(WebViewFragment webViewFragment, Continuation<? super C00821> continuation) {
                super(2, continuation);
                this.this$0 = webViewFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00821(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C00821) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.this$0.awaitVisualState(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: compiled from: WebViewFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/commons/WebViewFragment$MyWebChromeClient;", "Landroid/webkit/WebChromeClient;", "<init>", "(Lcom/piaggio/bike/ui/commons/WebViewFragment;)V", "onConsoleMessage", "", "consoleMessage", "Landroid/webkit/ConsoleMessage;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class MyWebChromeClient extends WebChromeClient {
        public MyWebChromeClient() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            Timber.INSTANCE.w("onConsoleMessage: " + (consoleMessage != null ? consoleMessage.message() : null), new Object[0]);
            return super.onConsoleMessage(consoleMessage);
        }
    }

    /* JADX INFO: compiled from: WebViewFragment.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u001c\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0017J\u001a\u0010\u0010\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u001c\u0010\u0015\u001a\u00020\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0017H\u0016J&\u0010\u0018\u001a\u00020\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J&\u0010\u001b\u001a\u00020\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001eH\u0016J&\u0010\u001f\u001a\u00020\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u001c\u0010\"\u001a\u00020\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0016R\u0019\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006#"}, d2 = {"Lcom/piaggio/bike/ui/commons/WebViewFragment$MyWebViewClient;", "Landroid/webkit/WebViewClient;", "<init>", "(Lcom/piaggio/bike/ui/commons/WebViewFragment;)V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "shouldOverrideUrlLoading", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/webkit/WebView;", "request", "Landroid/webkit/WebResourceRequest;", "url", "handleShouldOverrideUrlLoading", "uri", "Landroid/net/Uri;", "shouldInterceptRequest", "Landroid/webkit/WebResourceResponse;", "onReceivedClientCertRequest", "", "Landroid/webkit/ClientCertRequest;", "onReceivedError", "error", "Landroid/webkit/WebResourceError;", "onReceivedSslError", "handler", "Landroid/webkit/SslErrorHandler;", "Landroid/net/http/SslError;", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "onPageFinished", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class MyWebViewClient extends WebViewClient {
        private final String TAG = MyWebViewClient.class.getSimpleName();

        public MyWebViewClient() {
        }

        public final String getTAG() {
            return this.TAG;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            Timber.INSTANCE.d("shouldOverrideUrlLoading: " + (request != null ? request.getUrl() : null), new Object[0]);
            if (view == null) {
                return true;
            }
            view.loadUrl(String.valueOf(request != null ? request.getUrl() : null));
            return true;
        }

        @Override // android.webkit.WebViewClient
        @Deprecated(message = "Deprecated in Java")
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            Timber.INSTANCE.d("shouldOverrideUrlLoading: " + url, new Object[0]);
            if (url == null) {
                return true;
            }
            Uri.parse(url);
            if (view == null) {
                return true;
            }
            view.loadUrl(url);
            Unit unit = Unit.INSTANCE;
            return true;
        }

        public final boolean handleShouldOverrideUrlLoading(WebView view, Uri uri) {
            String scheme = uri != null ? uri.getScheme() : null;
            if (scheme == null) {
                return false;
            }
            int iHashCode = scheme.hashCode();
            if (iHashCode == -1081572750) {
                if (!scheme.equals("mailto")) {
                    return false;
                }
                Context contextRequireContext = WebViewFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                CommonIntentsKt.launchMailIntent(contextRequireContext, uri);
                return true;
            }
            if (iHashCode != 114715 || !scheme.equals("tel")) {
                return false;
            }
            Context contextRequireContext2 = WebViewFragment.this.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            CommonIntentsKt.launchCallIntent(contextRequireContext2, uri);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
            Timber.INSTANCE.d("shouldInterceptRequest: " + (request != null ? request.getUrl() : null), new Object[0]);
            return super.shouldInterceptRequest(view, request);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedClientCertRequest(WebView view, ClientCertRequest request) {
            Timber.INSTANCE.d("onReceivedClientCertRequest: " + request, new Object[0]);
            super.onReceivedClientCertRequest(view, request);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
            Uri url;
            Timber.INSTANCE.w("onReceivedError: " + ((request == null || (url = request.getUrl()) == null) ? null : url.toString()) + ", error: " + error, new Object[0]);
            super.onReceivedError(view, request, error);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
            Timber.INSTANCE.w("onReceivedSslError: " + error, new Object[0]);
            super.onReceivedSslError(view, handler, error);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
            Job job = WebViewFragment.this.waitForContentJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            ProgressBar webviewLoading = WebViewFragment.access$getViewBinding(WebViewFragment.this).webviewLoading;
            Intrinsics.checkNotNullExpressionValue(webviewLoading, "webviewLoading");
            webviewLoading.setVisibility(!WebViewFragment.access$getViewBinding(WebViewFragment.this).swipeRefreshLayout.isRefreshing() ? 0 : 8);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
            WebViewFragment.access$getViewBinding(WebViewFragment.this).swipeRefreshLayout.setRefreshing(false);
            WebViewFragment.this.hideLoaderWhenContentVisible();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object hasVisibleContent(Continuation<? super Boolean> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        access$getViewBinding(this).webview.evaluateJavascript("!!document.body && document.body.innerText.trim().length > 0", new ValueCallback() { // from class: com.piaggio.bike.ui.commons.WebViewFragment$hasVisibleContent$2$1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(String str) {
                if (cancellableContinuationImpl2.isActive()) {
                    CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl2;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m1373constructorimpl(Boolean.valueOf(Intrinsics.areEqual(str, "true"))));
                }
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object awaitVisualState(Continuation<? super Unit> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        access$getViewBinding(this).webview.postVisualStateCallback(0L, new WebView.VisualStateCallback() { // from class: com.piaggio.bike.ui.commons.WebViewFragment$awaitVisualState$2$1
            @Override // android.webkit.WebView.VisualStateCallback
            public void onComplete(long requestId) {
                if (cancellableContinuationImpl2.isActive()) {
                    CancellableContinuation<Unit> cancellableContinuation = cancellableContinuationImpl2;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m1373constructorimpl(Unit.INSTANCE));
                }
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }
}

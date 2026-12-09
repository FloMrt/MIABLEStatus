package com.gigya.android.sdk.network.adapter;

import com.gigya.android.sdk.GigyaDefinitions;
import com.gigya.android.sdk.api.GigyaApiHttpRequest;
import com.gigya.android.sdk.api.GigyaApiRequest;
import com.gigya.android.sdk.api.IApiRequestFactory;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OkHttpNetworkAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u000bH\u0016J\u0018\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/gigya/android/sdk/network/adapter/OkHttpNetworkAdapter;", "Lcom/gigya/android/sdk/network/adapter/NetworkProvider;", "requestFactory", "Lcom/gigya/android/sdk/api/IApiRequestFactory;", "(Lcom/gigya/android/sdk/api/IApiRequestFactory;)V", "_queue", "Ljava/util/Queue;", "Lcom/gigya/android/sdk/network/adapter/OkHttpTask;", "client", "Lcom/gigya/android/sdk/network/adapter/NetworkClient;", "addToQueue", "", "request", "Lcom/gigya/android/sdk/api/GigyaApiRequest;", "networkCallbacks", "Lcom/gigya/android/sdk/network/adapter/IRestAdapterCallback;", "addToQueueUnsigned", GigyaDefinitions.PushMode.CANCEL, "tag", "", "release", "sendBlocking", "Companion", "gigya-android-sdk-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OkHttpNetworkAdapter extends NetworkProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Queue<OkHttpTask> _queue;
    private final NetworkClient client;

    public OkHttpNetworkAdapter(IApiRequestFactory iApiRequestFactory) {
        super(iApiRequestFactory);
        this._queue = new ConcurrentLinkedQueue();
        this.client = new NetworkClient();
    }

    /* JADX INFO: compiled from: OkHttpNetworkAdapter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/gigya/android/sdk/network/adapter/OkHttpNetworkAdapter$Companion;", "", "()V", "isAvailable", "", "gigya-android-sdk-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isAvailable() {
            try {
                Class.forName("okhttp3.OkHttpClient");
                return true;
            } catch (Exception unused) {
                return false;
            }
        }
    }

    @Override // com.gigya.android.sdk.network.adapter.NetworkProvider
    public void addToQueue(GigyaApiRequest request, IRestAdapterCallback networkCallbacks) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(networkCallbacks, "networkCallbacks");
        if (this._blocked) {
            this._queue.add(new OkHttpTask(new OkHttpAsyncTask(networkCallbacks, this.client), request));
            return;
        }
        GigyaApiHttpRequest signedRequest = this._requestFactory.sign(request);
        OkHttpAsyncTask okHttpAsyncTask = new OkHttpAsyncTask(networkCallbacks, this.client);
        Intrinsics.checkNotNullExpressionValue(signedRequest, "signedRequest");
        okHttpAsyncTask.execute(signedRequest);
    }

    @Override // com.gigya.android.sdk.network.adapter.NetworkProvider
    public void addToQueueUnsigned(GigyaApiRequest request, IRestAdapterCallback networkCallbacks) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(networkCallbacks, "networkCallbacks");
        GigyaApiHttpRequest unsignedRequest = this._requestFactory.unsigned(request);
        OkHttpAsyncTask okHttpAsyncTask = new OkHttpAsyncTask(networkCallbacks, this.client);
        Intrinsics.checkNotNullExpressionValue(unsignedRequest, "unsignedRequest");
        okHttpAsyncTask.execute(unsignedRequest);
    }

    @Override // com.gigya.android.sdk.network.adapter.NetworkProvider
    public void sendBlocking(GigyaApiRequest request, IRestAdapterCallback networkCallbacks) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(networkCallbacks, "networkCallbacks");
        GigyaApiHttpRequest signedRequest = this._requestFactory.sign(request);
        OkHttpAsyncTask okHttpAsyncTask = new OkHttpAsyncTask(networkCallbacks, this.client);
        Intrinsics.checkNotNullExpressionValue(signedRequest, "signedRequest");
        okHttpAsyncTask.execute(signedRequest);
        this._blocked = true;
    }

    @Override // com.gigya.android.sdk.network.adapter.NetworkProvider
    public void cancel(String tag) {
        if (tag == null) {
            this._queue.clear();
        }
        if (this._queue.isEmpty()) {
            return;
        }
        Iterator<OkHttpTask> it2 = this._queue.iterator();
        while (it2.hasNext()) {
            OkHttpTask next = it2.next();
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.gigya.android.sdk.network.adapter.OkHttpTask");
            String tag2 = next.getRequest().getTag();
            Intrinsics.checkNotNullExpressionValue(tag2, "task.request.tag");
            if (Intrinsics.areEqual(tag2, tag)) {
                it2.remove();
            }
        }
    }

    @Override // com.gigya.android.sdk.network.adapter.NetworkProvider
    public void release() {
        super.release();
        if (this._queue.isEmpty()) {
            return;
        }
        while (!this._queue.isEmpty()) {
            OkHttpTask okHttpTaskPoll = this._queue.poll();
            Intrinsics.checkNotNull(okHttpTaskPoll, "null cannot be cast to non-null type com.gigya.android.sdk.network.adapter.OkHttpTask");
            OkHttpTask okHttpTask = okHttpTaskPoll;
            GigyaApiHttpRequest signedRequest = this._requestFactory.sign(okHttpTask.getRequest());
            OkHttpAsyncTask task = okHttpTask.getTask();
            Intrinsics.checkNotNullExpressionValue(signedRequest, "signedRequest");
            task.execute(signedRequest);
        }
    }
}

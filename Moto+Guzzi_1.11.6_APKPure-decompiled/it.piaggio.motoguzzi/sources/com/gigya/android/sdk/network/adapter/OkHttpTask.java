package com.gigya.android.sdk.network.adapter;

import com.gigya.android.sdk.api.GigyaApiRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OkHttpNetworkAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/gigya/android/sdk/network/adapter/OkHttpTask;", "", "task", "Lcom/gigya/android/sdk/network/adapter/OkHttpAsyncTask;", "request", "Lcom/gigya/android/sdk/api/GigyaApiRequest;", "(Lcom/gigya/android/sdk/network/adapter/OkHttpAsyncTask;Lcom/gigya/android/sdk/api/GigyaApiRequest;)V", "getRequest", "()Lcom/gigya/android/sdk/api/GigyaApiRequest;", "setRequest", "(Lcom/gigya/android/sdk/api/GigyaApiRequest;)V", "getTask", "()Lcom/gigya/android/sdk/network/adapter/OkHttpAsyncTask;", "setTask", "(Lcom/gigya/android/sdk/network/adapter/OkHttpAsyncTask;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "gigya-android-sdk-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class OkHttpTask {
    private GigyaApiRequest request;
    private OkHttpAsyncTask task;

    public static /* synthetic */ OkHttpTask copy$default(OkHttpTask okHttpTask, OkHttpAsyncTask okHttpAsyncTask, GigyaApiRequest gigyaApiRequest, int i, Object obj) {
        if ((i & 1) != 0) {
            okHttpAsyncTask = okHttpTask.task;
        }
        if ((i & 2) != 0) {
            gigyaApiRequest = okHttpTask.request;
        }
        return okHttpTask.copy(okHttpAsyncTask, gigyaApiRequest);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OkHttpAsyncTask getTask() {
        return this.task;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GigyaApiRequest getRequest() {
        return this.request;
    }

    public final OkHttpTask copy(OkHttpAsyncTask task, GigyaApiRequest request) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(request, "request");
        return new OkHttpTask(task, request);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OkHttpTask)) {
            return false;
        }
        OkHttpTask okHttpTask = (OkHttpTask) other;
        return Intrinsics.areEqual(this.task, okHttpTask.task) && Intrinsics.areEqual(this.request, okHttpTask.request);
    }

    public int hashCode() {
        return (this.task.hashCode() * 31) + this.request.hashCode();
    }

    public String toString() {
        return "OkHttpTask(task=" + this.task + ", request=" + this.request + ')';
    }

    public OkHttpTask(OkHttpAsyncTask task, GigyaApiRequest request) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(request, "request");
        this.task = task;
        this.request = request;
    }

    public final OkHttpAsyncTask getTask() {
        return this.task;
    }

    public final void setTask(OkHttpAsyncTask okHttpAsyncTask) {
        Intrinsics.checkNotNullParameter(okHttpAsyncTask, "<set-?>");
        this.task = okHttpAsyncTask;
    }

    public final GigyaApiRequest getRequest() {
        return this.request;
    }

    public final void setRequest(GigyaApiRequest gigyaApiRequest) {
        Intrinsics.checkNotNullParameter(gigyaApiRequest, "<set-?>");
        this.request = gigyaApiRequest;
    }
}

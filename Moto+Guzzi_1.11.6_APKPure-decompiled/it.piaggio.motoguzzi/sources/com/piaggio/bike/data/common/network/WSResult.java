package com.piaggio.bike.data.common.network;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WSResult.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u001a\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BC\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u0000\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\n\u0010$\u001a\u00020\tH\u0096\u0080\u0004R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0005\u001a\u0004\u0018\u00018\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0016\"\u0004\b#\u0010\u0018¨\u0006%"}, d2 = {"Lcom/piaggio/bike/data/common/network/WSResult;", ExifInterface.GPS_DIRECTION_TRUE, "", "request", "Lcom/piaggio/bike/data/common/network/WSRequest;", "data", "success", "", "message", "", "code", "", "<init>", "(Lcom/piaggio/bike/data/common/network/WSRequest;Ljava/lang/Object;ZLjava/lang/String;Ljava/lang/Integer;)V", "getRequest", "()Lcom/piaggio/bike/data/common/network/WSRequest;", "getData", "()Ljava/lang/Object;", "setData", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "getSuccess", "()Z", "setSuccess", "(Z)V", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "getCode", "()Ljava/lang/Integer;", "setCode", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "isDataFromCache", "setDataFromCache", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WSResult<T> {
    private Integer code;
    private T data;
    private boolean isDataFromCache;
    private String message;
    private final WSRequest<T> request;
    private boolean success;

    public WSResult(WSRequest<T> request, T t, boolean z, String str, Integer num) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.request = request;
        this.data = t;
        this.success = z;
        this.message = str;
        this.code = num;
    }

    public /* synthetic */ WSResult(WSRequest wSRequest, Object obj, boolean z, String str, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(wSRequest, (i & 2) != 0 ? null : obj, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : num);
    }

    public final Integer getCode() {
        return this.code;
    }

    public final T getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final WSRequest<T> getRequest() {
        return this.request;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final void setCode(Integer num) {
        this.code = num;
    }

    public final void setData(T t) {
        this.data = t;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setSuccess(boolean z) {
        this.success = z;
    }

    /* JADX INFO: renamed from: isDataFromCache, reason: from getter */
    public final boolean getIsDataFromCache() {
        return this.isDataFromCache;
    }

    public final void setDataFromCache(boolean z) {
        this.isDataFromCache = z;
    }

    public String toString() {
        return "ResponseCode: " + this.code + ", success: " + this.success + ", isDataFromCache: " + this.isDataFromCache;
    }
}

package com.piaggio.bike.data.model.response;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchCircuitsResponse.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003JK\u0010\u001f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nHÆ\u0001J\u0014\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\nHÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0006HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016¨\u0006$"}, d2 = {"Lcom/piaggio/bike/data/model/response/FetchCircuitsResponse;", "", "circuits", "", "Lcom/piaggio/bike/data/model/response/CircuitItemResponse;", "message", "", "success", "", "limit", "", "skip", "total", "<init>", "(Ljava/util/List;Ljava/lang/String;ZIII)V", "getCircuits", "()Ljava/util/List;", "getMessage", "()Ljava/lang/String;", "getSuccess", "()Z", "getLimit", "()I", "getSkip", "getTotal", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FetchCircuitsResponse {
    private final List<CircuitItemResponse> circuits;
    private final int limit;
    private final String message;
    private final int skip;
    private final boolean success;
    private final int total;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FetchCircuitsResponse copy$default(FetchCircuitsResponse fetchCircuitsResponse, List list, String str, boolean z, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            list = fetchCircuitsResponse.circuits;
        }
        if ((i4 & 2) != 0) {
            str = fetchCircuitsResponse.message;
        }
        if ((i4 & 4) != 0) {
            z = fetchCircuitsResponse.success;
        }
        if ((i4 & 8) != 0) {
            i = fetchCircuitsResponse.limit;
        }
        if ((i4 & 16) != 0) {
            i2 = fetchCircuitsResponse.skip;
        }
        if ((i4 & 32) != 0) {
            i3 = fetchCircuitsResponse.total;
        }
        int i5 = i2;
        int i6 = i3;
        return fetchCircuitsResponse.copy(list, str, z, i, i5, i6);
    }

    public final List<CircuitItemResponse> component1() {
        return this.circuits;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getLimit() {
        return this.limit;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getSkip() {
        return this.skip;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    public final FetchCircuitsResponse copy(List<CircuitItemResponse> circuits, String message, boolean success, int limit, int skip, int total) {
        Intrinsics.checkNotNullParameter(circuits, "circuits");
        Intrinsics.checkNotNullParameter(message, "message");
        return new FetchCircuitsResponse(circuits, message, success, limit, skip, total);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchCircuitsResponse)) {
            return false;
        }
        FetchCircuitsResponse fetchCircuitsResponse = (FetchCircuitsResponse) other;
        return Intrinsics.areEqual(this.circuits, fetchCircuitsResponse.circuits) && Intrinsics.areEqual(this.message, fetchCircuitsResponse.message) && this.success == fetchCircuitsResponse.success && this.limit == fetchCircuitsResponse.limit && this.skip == fetchCircuitsResponse.skip && this.total == fetchCircuitsResponse.total;
    }

    public int hashCode() {
        return (((((((((this.circuits.hashCode() * 31) + this.message.hashCode()) * 31) + Boolean.hashCode(this.success)) * 31) + Integer.hashCode(this.limit)) * 31) + Integer.hashCode(this.skip)) * 31) + Integer.hashCode(this.total);
    }

    public String toString() {
        return "FetchCircuitsResponse(circuits=" + this.circuits + ", message=" + this.message + ", success=" + this.success + ", limit=" + this.limit + ", skip=" + this.skip + ", total=" + this.total + Constants.CLOSER;
    }

    public FetchCircuitsResponse(List<CircuitItemResponse> circuits, String message, boolean z, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(circuits, "circuits");
        Intrinsics.checkNotNullParameter(message, "message");
        this.circuits = circuits;
        this.message = message;
        this.success = z;
        this.limit = i;
        this.skip = i2;
        this.total = i3;
    }

    public final List<CircuitItemResponse> getCircuits() {
        return this.circuits;
    }

    public final String getMessage() {
        return this.message;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final int getLimit() {
        return this.limit;
    }

    public final int getSkip() {
        return this.skip;
    }

    public final int getTotal() {
        return this.total;
    }
}

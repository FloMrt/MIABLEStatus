package com.piaggio.bike.data.model.response;

import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchCircuitDetailResponse.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/piaggio/bike/data/model/response/FetchCircuitDetailResponse;", "", "circuitDetail", "Lcom/piaggio/bike/data/model/response/CircuitDetailResponse;", "message", "", "success", "", "<init>", "(Lcom/piaggio/bike/data/model/response/CircuitDetailResponse;Ljava/lang/String;Z)V", "getCircuitDetail", "()Lcom/piaggio/bike/data/model/response/CircuitDetailResponse;", "getMessage", "()Ljava/lang/String;", "getSuccess", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FetchCircuitDetailResponse {

    @SerializedName("circuit_details")
    private final CircuitDetailResponse circuitDetail;
    private final String message;
    private final boolean success;

    public static /* synthetic */ FetchCircuitDetailResponse copy$default(FetchCircuitDetailResponse fetchCircuitDetailResponse, CircuitDetailResponse circuitDetailResponse, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            circuitDetailResponse = fetchCircuitDetailResponse.circuitDetail;
        }
        if ((i & 2) != 0) {
            str = fetchCircuitDetailResponse.message;
        }
        if ((i & 4) != 0) {
            z = fetchCircuitDetailResponse.success;
        }
        return fetchCircuitDetailResponse.copy(circuitDetailResponse, str, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CircuitDetailResponse getCircuitDetail() {
        return this.circuitDetail;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    public final FetchCircuitDetailResponse copy(CircuitDetailResponse circuitDetail, String message, boolean success) {
        Intrinsics.checkNotNullParameter(circuitDetail, "circuitDetail");
        Intrinsics.checkNotNullParameter(message, "message");
        return new FetchCircuitDetailResponse(circuitDetail, message, success);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchCircuitDetailResponse)) {
            return false;
        }
        FetchCircuitDetailResponse fetchCircuitDetailResponse = (FetchCircuitDetailResponse) other;
        return Intrinsics.areEqual(this.circuitDetail, fetchCircuitDetailResponse.circuitDetail) && Intrinsics.areEqual(this.message, fetchCircuitDetailResponse.message) && this.success == fetchCircuitDetailResponse.success;
    }

    public int hashCode() {
        return (((this.circuitDetail.hashCode() * 31) + this.message.hashCode()) * 31) + Boolean.hashCode(this.success);
    }

    public String toString() {
        return "FetchCircuitDetailResponse(circuitDetail=" + this.circuitDetail + ", message=" + this.message + ", success=" + this.success + Constants.CLOSER;
    }

    public FetchCircuitDetailResponse(CircuitDetailResponse circuitDetail, String message, boolean z) {
        Intrinsics.checkNotNullParameter(circuitDetail, "circuitDetail");
        Intrinsics.checkNotNullParameter(message, "message");
        this.circuitDetail = circuitDetail;
        this.message = message;
        this.success = z;
    }

    public final CircuitDetailResponse getCircuitDetail() {
        return this.circuitDetail;
    }

    public final String getMessage() {
        return this.message;
    }

    public final boolean getSuccess() {
        return this.success;
    }
}

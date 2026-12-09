package com.piaggio.bike.data.model.response;

import com.google.gson.annotations.SerializedName;
import com.piaggio.bike.data.model.AdvancedFeatureStatus;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CheckDashboardStatusResponse.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/piaggio/bike/data/model/response/CheckDashboardStatusResponse;", "", "status", "", "featureStatus", "", "Lcom/piaggio/bike/data/model/AdvancedFeatureStatus;", "<init>", "(ILjava/util/List;)V", "getStatus", "()I", "getFeatureStatus", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CheckDashboardStatusResponse {

    @SerializedName("feature_by_model")
    private final List<AdvancedFeatureStatus> featureStatus;
    private final int status;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckDashboardStatusResponse copy$default(CheckDashboardStatusResponse checkDashboardStatusResponse, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = checkDashboardStatusResponse.status;
        }
        if ((i2 & 2) != 0) {
            list = checkDashboardStatusResponse.featureStatus;
        }
        return checkDashboardStatusResponse.copy(i, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    public final List<AdvancedFeatureStatus> component2() {
        return this.featureStatus;
    }

    public final CheckDashboardStatusResponse copy(int status, List<AdvancedFeatureStatus> featureStatus) {
        Intrinsics.checkNotNullParameter(featureStatus, "featureStatus");
        return new CheckDashboardStatusResponse(status, featureStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckDashboardStatusResponse)) {
            return false;
        }
        CheckDashboardStatusResponse checkDashboardStatusResponse = (CheckDashboardStatusResponse) other;
        return this.status == checkDashboardStatusResponse.status && Intrinsics.areEqual(this.featureStatus, checkDashboardStatusResponse.featureStatus);
    }

    public int hashCode() {
        return (Integer.hashCode(this.status) * 31) + this.featureStatus.hashCode();
    }

    public String toString() {
        return "CheckDashboardStatusResponse(status=" + this.status + ", featureStatus=" + this.featureStatus + Constants.CLOSER;
    }

    public CheckDashboardStatusResponse(int i, List<AdvancedFeatureStatus> featureStatus) {
        Intrinsics.checkNotNullParameter(featureStatus, "featureStatus");
        this.status = i;
        this.featureStatus = featureStatus;
    }

    public final int getStatus() {
        return this.status;
    }

    public final List<AdvancedFeatureStatus> getFeatureStatus() {
        return this.featureStatus;
    }
}

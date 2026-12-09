package com.piaggio.bike.ui.user;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeleteAccountResult.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/piaggio/bike/ui/user/DeleteAccountResult;", "", "loading", "", "success", "Lcom/piaggio/bike/ui/user/DeleteAccountView;", "error", "", "<init>", "(ZLcom/piaggio/bike/ui/user/DeleteAccountView;Ljava/lang/String;)V", "getLoading", "()Z", "getSuccess", "()Lcom/piaggio/bike/ui/user/DeleteAccountView;", "getError", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeleteAccountResult {
    private final String error;
    private final boolean loading;
    private final DeleteAccountView success;

    public DeleteAccountResult() {
        this(false, null, null, 7, null);
    }

    public static /* synthetic */ DeleteAccountResult copy$default(DeleteAccountResult deleteAccountResult, boolean z, DeleteAccountView deleteAccountView, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = deleteAccountResult.loading;
        }
        if ((i & 2) != 0) {
            deleteAccountView = deleteAccountResult.success;
        }
        if ((i & 4) != 0) {
            str = deleteAccountResult.error;
        }
        return deleteAccountResult.copy(z, deleteAccountView, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getLoading() {
        return this.loading;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DeleteAccountView getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public final DeleteAccountResult copy(boolean loading, DeleteAccountView success, String error) {
        return new DeleteAccountResult(loading, success, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeleteAccountResult)) {
            return false;
        }
        DeleteAccountResult deleteAccountResult = (DeleteAccountResult) other;
        return this.loading == deleteAccountResult.loading && Intrinsics.areEqual(this.success, deleteAccountResult.success) && Intrinsics.areEqual(this.error, deleteAccountResult.error);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.loading) * 31;
        DeleteAccountView deleteAccountView = this.success;
        int iHashCode2 = (iHashCode + (deleteAccountView == null ? 0 : deleteAccountView.hashCode())) * 31;
        String str = this.error;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "DeleteAccountResult(loading=" + this.loading + ", success=" + this.success + ", error=" + this.error + Constants.CLOSER;
    }

    public DeleteAccountResult(boolean z, DeleteAccountView deleteAccountView, String str) {
        this.loading = z;
        this.success = deleteAccountView;
        this.error = str;
    }

    public /* synthetic */ DeleteAccountResult(boolean z, DeleteAccountView deleteAccountView, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : deleteAccountView, (i & 4) != 0 ? null : str);
    }

    public final boolean getLoading() {
        return this.loading;
    }

    public final DeleteAccountView getSuccess() {
        return this.success;
    }

    public final String getError() {
        return this.error;
    }
}

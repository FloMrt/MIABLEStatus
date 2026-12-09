package com.piaggio.bike.ui.user;

import com.piaggio.bike.data.remote.entity.response.DeleteAccountResponse;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeleteAccountView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/ui/user/DeleteAccountView;", "", "deleteAccountResponse", "Lcom/piaggio/bike/data/remote/entity/response/DeleteAccountResponse;", "<init>", "(Lcom/piaggio/bike/data/remote/entity/response/DeleteAccountResponse;)V", "getDeleteAccountResponse", "()Lcom/piaggio/bike/data/remote/entity/response/DeleteAccountResponse;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeleteAccountView {
    private final DeleteAccountResponse deleteAccountResponse;

    public static /* synthetic */ DeleteAccountView copy$default(DeleteAccountView deleteAccountView, DeleteAccountResponse deleteAccountResponse, int i, Object obj) {
        if ((i & 1) != 0) {
            deleteAccountResponse = deleteAccountView.deleteAccountResponse;
        }
        return deleteAccountView.copy(deleteAccountResponse);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DeleteAccountResponse getDeleteAccountResponse() {
        return this.deleteAccountResponse;
    }

    public final DeleteAccountView copy(DeleteAccountResponse deleteAccountResponse) {
        Intrinsics.checkNotNullParameter(deleteAccountResponse, "deleteAccountResponse");
        return new DeleteAccountView(deleteAccountResponse);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DeleteAccountView) && Intrinsics.areEqual(this.deleteAccountResponse, ((DeleteAccountView) other).deleteAccountResponse);
    }

    public int hashCode() {
        return this.deleteAccountResponse.hashCode();
    }

    public String toString() {
        return "DeleteAccountView(deleteAccountResponse=" + this.deleteAccountResponse + Constants.CLOSER;
    }

    public DeleteAccountView(DeleteAccountResponse deleteAccountResponse) {
        Intrinsics.checkNotNullParameter(deleteAccountResponse, "deleteAccountResponse");
        this.deleteAccountResponse = deleteAccountResponse;
    }

    public final DeleteAccountResponse getDeleteAccountResponse() {
        return this.deleteAccountResponse;
    }
}

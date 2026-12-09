package com.piaggio.bike.data.remote.entity.request;

import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TogglePrimaryConnectionRequest.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/piaggio/bike/data/remote/entity/request/TogglePrimaryConnectionRequest;", "", "recipientPhone", "", "primaryContact", "", "<init>", "(Ljava/lang/String;Z)V", "getRecipientPhone", "()Ljava/lang/String;", "getPrimaryContact", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TogglePrimaryConnectionRequest {

    @SerializedName("primaryContact")
    private final boolean primaryContact;

    @SerializedName("recipientPhone")
    private final String recipientPhone;

    public static /* synthetic */ TogglePrimaryConnectionRequest copy$default(TogglePrimaryConnectionRequest togglePrimaryConnectionRequest, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = togglePrimaryConnectionRequest.recipientPhone;
        }
        if ((i & 2) != 0) {
            z = togglePrimaryConnectionRequest.primaryContact;
        }
        return togglePrimaryConnectionRequest.copy(str, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRecipientPhone() {
        return this.recipientPhone;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getPrimaryContact() {
        return this.primaryContact;
    }

    public final TogglePrimaryConnectionRequest copy(String recipientPhone, boolean primaryContact) {
        return new TogglePrimaryConnectionRequest(recipientPhone, primaryContact);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TogglePrimaryConnectionRequest)) {
            return false;
        }
        TogglePrimaryConnectionRequest togglePrimaryConnectionRequest = (TogglePrimaryConnectionRequest) other;
        return Intrinsics.areEqual(this.recipientPhone, togglePrimaryConnectionRequest.recipientPhone) && this.primaryContact == togglePrimaryConnectionRequest.primaryContact;
    }

    public int hashCode() {
        String str = this.recipientPhone;
        return ((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.primaryContact);
    }

    public String toString() {
        return "TogglePrimaryConnectionRequest(recipientPhone=" + this.recipientPhone + ", primaryContact=" + this.primaryContact + Constants.CLOSER;
    }

    public TogglePrimaryConnectionRequest(String str, boolean z) {
        this.recipientPhone = str;
        this.primaryContact = z;
    }

    public final String getRecipientPhone() {
        return this.recipientPhone;
    }

    public final boolean getPrimaryContact() {
        return this.primaryContact;
    }
}

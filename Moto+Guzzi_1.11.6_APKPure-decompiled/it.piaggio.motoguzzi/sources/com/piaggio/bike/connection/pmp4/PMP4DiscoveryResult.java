package com.piaggio.bike.connection.pmp4;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PMP4DiscoveryResult.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/pmp4/PMP4DiscoveryResult;", "", "<init>", "()V", "Success", "Error", "Lcom/piaggio/bike/connection/pmp4/PMP4DiscoveryResult$Error;", "Lcom/piaggio/bike/connection/pmp4/PMP4DiscoveryResult$Success;", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PMP4DiscoveryResult {
    public /* synthetic */ PMP4DiscoveryResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PMP4DiscoveryResult() {
    }

    /* JADX INFO: compiled from: PMP4DiscoveryResult.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/connection/pmp4/PMP4DiscoveryResult$Success;", "Lcom/piaggio/bike/connection/pmp4/PMP4DiscoveryResult;", "deviceAddress", "", "<init>", "(Ljava/lang/String;)V", "getDeviceAddress", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success extends PMP4DiscoveryResult {
        private final String deviceAddress;

        public static /* synthetic */ Success copy$default(Success success, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = success.deviceAddress;
            }
            return success.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDeviceAddress() {
            return this.deviceAddress;
        }

        public final Success copy(String deviceAddress) {
            Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
            return new Success(deviceAddress);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.deviceAddress, ((Success) other).deviceAddress);
        }

        public int hashCode() {
            return this.deviceAddress.hashCode();
        }

        public String toString() {
            return "Success(deviceAddress=" + this.deviceAddress + Constants.CLOSER;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(String deviceAddress) {
            super(null);
            Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
            this.deviceAddress = deviceAddress;
        }

        public final String getDeviceAddress() {
            return this.deviceAddress;
        }
    }

    /* JADX INFO: compiled from: PMP4DiscoveryResult.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/connection/pmp4/PMP4DiscoveryResult$Error;", "Lcom/piaggio/bike/connection/pmp4/PMP4DiscoveryResult;", "errorType", "Lcom/piaggio/bike/connection/pmp4/PMP4Error;", "<init>", "(Lcom/piaggio/bike/connection/pmp4/PMP4Error;)V", "getErrorType", "()Lcom/piaggio/bike/connection/pmp4/PMP4Error;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Error extends PMP4DiscoveryResult {
        private final PMP4Error errorType;

        public static /* synthetic */ Error copy$default(Error error, PMP4Error pMP4Error, int i, Object obj) {
            if ((i & 1) != 0) {
                pMP4Error = error.errorType;
            }
            return error.copy(pMP4Error);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PMP4Error getErrorType() {
            return this.errorType;
        }

        public final Error copy(PMP4Error errorType) {
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            return new Error(errorType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && this.errorType == ((Error) other).errorType;
        }

        public int hashCode() {
            return this.errorType.hashCode();
        }

        public String toString() {
            return "Error(errorType=" + this.errorType + Constants.CLOSER;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(PMP4Error errorType) {
            super(null);
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            this.errorType = errorType;
        }

        public final PMP4Error getErrorType() {
            return this.errorType;
        }
    }
}

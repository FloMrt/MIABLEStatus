package com.piaggio.bike.ui.vehicle.features.purchase.detail;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.piaggio.bike.data.model.AdvancedFeature;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeaturePurchaseDetailContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract;", "", "Event", "State", "SideEffect", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FeaturePurchaseDetailContract {

    /* JADX INFO: compiled from: FeaturePurchaseDetailContract.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$Event;", "", "SetupAdvancedFeature", "PurchaseSuccess", "ConsumeProductSuccess", "UpdateAdvancedFeatureStatus", "Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$Event$ConsumeProductSuccess;", "Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$Event$PurchaseSuccess;", "Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$Event$SetupAdvancedFeature;", "Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$Event$UpdateAdvancedFeatureStatus;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Event {

        /* JADX INFO: compiled from: FeaturePurchaseDetailContract.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$Event$SetupAdvancedFeature;", "Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$Event;", "feature", "Lcom/piaggio/bike/data/model/AdvancedFeature;", "<init>", "(Lcom/piaggio/bike/data/model/AdvancedFeature;)V", "getFeature", "()Lcom/piaggio/bike/data/model/AdvancedFeature;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class SetupAdvancedFeature implements Event {
            private final AdvancedFeature feature;

            public static /* synthetic */ SetupAdvancedFeature copy$default(SetupAdvancedFeature setupAdvancedFeature, AdvancedFeature advancedFeature, int i, Object obj) {
                if ((i & 1) != 0) {
                    advancedFeature = setupAdvancedFeature.feature;
                }
                return setupAdvancedFeature.copy(advancedFeature);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final AdvancedFeature getFeature() {
                return this.feature;
            }

            public final SetupAdvancedFeature copy(AdvancedFeature feature) {
                Intrinsics.checkNotNullParameter(feature, "feature");
                return new SetupAdvancedFeature(feature);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SetupAdvancedFeature) && Intrinsics.areEqual(this.feature, ((SetupAdvancedFeature) other).feature);
            }

            public int hashCode() {
                return this.feature.hashCode();
            }

            public String toString() {
                return "SetupAdvancedFeature(feature=" + this.feature + Constants.CLOSER;
            }

            public SetupAdvancedFeature(AdvancedFeature feature) {
                Intrinsics.checkNotNullParameter(feature, "feature");
                this.feature = feature;
            }

            public final AdvancedFeature getFeature() {
                return this.feature;
            }
        }

        /* JADX INFO: compiled from: FeaturePurchaseDetailContract.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$Event$PurchaseSuccess;", "Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$Event;", "packageName", "", SDKConstants.PARAM_PURCHASE_TOKEN, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPackageName", "()Ljava/lang/String;", "getPurchaseToken", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class PurchaseSuccess implements Event {
            private final String packageName;
            private final String purchaseToken;

            public static /* synthetic */ PurchaseSuccess copy$default(PurchaseSuccess purchaseSuccess, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = purchaseSuccess.packageName;
                }
                if ((i & 2) != 0) {
                    str2 = purchaseSuccess.purchaseToken;
                }
                return purchaseSuccess.copy(str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getPackageName() {
                return this.packageName;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getPurchaseToken() {
                return this.purchaseToken;
            }

            public final PurchaseSuccess copy(String packageName, String purchaseToken) {
                Intrinsics.checkNotNullParameter(packageName, "packageName");
                Intrinsics.checkNotNullParameter(purchaseToken, "purchaseToken");
                return new PurchaseSuccess(packageName, purchaseToken);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PurchaseSuccess)) {
                    return false;
                }
                PurchaseSuccess purchaseSuccess = (PurchaseSuccess) other;
                return Intrinsics.areEqual(this.packageName, purchaseSuccess.packageName) && Intrinsics.areEqual(this.purchaseToken, purchaseSuccess.purchaseToken);
            }

            public int hashCode() {
                return (this.packageName.hashCode() * 31) + this.purchaseToken.hashCode();
            }

            public String toString() {
                return "PurchaseSuccess(packageName=" + this.packageName + ", purchaseToken=" + this.purchaseToken + Constants.CLOSER;
            }

            public PurchaseSuccess(String packageName, String purchaseToken) {
                Intrinsics.checkNotNullParameter(packageName, "packageName");
                Intrinsics.checkNotNullParameter(purchaseToken, "purchaseToken");
                this.packageName = packageName;
                this.purchaseToken = purchaseToken;
            }

            public final String getPackageName() {
                return this.packageName;
            }

            public final String getPurchaseToken() {
                return this.purchaseToken;
            }
        }

        /* JADX INFO: compiled from: FeaturePurchaseDetailContract.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$Event$ConsumeProductSuccess;", "Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$Event;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class ConsumeProductSuccess implements Event {
            public static final ConsumeProductSuccess INSTANCE = new ConsumeProductSuccess();

            private ConsumeProductSuccess() {
            }
        }

        /* JADX INFO: compiled from: FeaturePurchaseDetailContract.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$Event$UpdateAdvancedFeatureStatus;", "Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$Event;", "status", "", "purchaseOn", "", "<init>", "(ILjava/lang/String;)V", "getStatus", "()I", "getPurchaseOn", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class UpdateAdvancedFeatureStatus implements Event {
            private final String purchaseOn;
            private final int status;

            public static /* synthetic */ UpdateAdvancedFeatureStatus copy$default(UpdateAdvancedFeatureStatus updateAdvancedFeatureStatus, int i, String str, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = updateAdvancedFeatureStatus.status;
                }
                if ((i2 & 2) != 0) {
                    str = updateAdvancedFeatureStatus.purchaseOn;
                }
                return updateAdvancedFeatureStatus.copy(i, str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getStatus() {
                return this.status;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getPurchaseOn() {
                return this.purchaseOn;
            }

            public final UpdateAdvancedFeatureStatus copy(int status, String purchaseOn) {
                Intrinsics.checkNotNullParameter(purchaseOn, "purchaseOn");
                return new UpdateAdvancedFeatureStatus(status, purchaseOn);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof UpdateAdvancedFeatureStatus)) {
                    return false;
                }
                UpdateAdvancedFeatureStatus updateAdvancedFeatureStatus = (UpdateAdvancedFeatureStatus) other;
                return this.status == updateAdvancedFeatureStatus.status && Intrinsics.areEqual(this.purchaseOn, updateAdvancedFeatureStatus.purchaseOn);
            }

            public int hashCode() {
                return (Integer.hashCode(this.status) * 31) + this.purchaseOn.hashCode();
            }

            public String toString() {
                return "UpdateAdvancedFeatureStatus(status=" + this.status + ", purchaseOn=" + this.purchaseOn + Constants.CLOSER;
            }

            public UpdateAdvancedFeatureStatus(int i, String purchaseOn) {
                Intrinsics.checkNotNullParameter(purchaseOn, "purchaseOn");
                this.status = i;
                this.purchaseOn = purchaseOn;
            }

            public final String getPurchaseOn() {
                return this.purchaseOn;
            }

            public final int getStatus() {
                return this.status;
            }
        }
    }

    /* JADX INFO: compiled from: FeaturePurchaseDetailContract.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$State;", "", "feature", "Lcom/piaggio/bike/data/model/AdvancedFeature;", "<init>", "(Lcom/piaggio/bike/data/model/AdvancedFeature;)V", "getFeature", "()Lcom/piaggio/bike/data/model/AdvancedFeature;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class State {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final AdvancedFeature feature;

        public static /* synthetic */ State copy$default(State state, AdvancedFeature advancedFeature, int i, Object obj) {
            if ((i & 1) != 0) {
                advancedFeature = state.feature;
            }
            return state.copy(advancedFeature);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AdvancedFeature getFeature() {
            return this.feature;
        }

        public final State copy(AdvancedFeature feature) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            return new State(feature);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof State) && Intrinsics.areEqual(this.feature, ((State) other).feature);
        }

        public int hashCode() {
            return this.feature.hashCode();
        }

        public String toString() {
            return "State(feature=" + this.feature + Constants.CLOSER;
        }

        public State(AdvancedFeature feature) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            this.feature = feature;
        }

        public final AdvancedFeature getFeature() {
            return this.feature;
        }

        /* JADX INFO: compiled from: FeaturePurchaseDetailContract.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$State$Companion;", "", "<init>", "()V", "idle", "Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$State;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final State idle() {
                return new State(new AdvancedFeature("", "", "", "", 0, 0, 0, "", null, 256, null));
            }
        }
    }

    /* JADX INFO: compiled from: FeaturePurchaseDetailContract.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$SideEffect;", "", "PurchaseFeature", "Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$SideEffect$PurchaseFeature;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface SideEffect {

        /* JADX INFO: compiled from: FeaturePurchaseDetailContract.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$SideEffect$PurchaseFeature;", "Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$SideEffect;", "feature", "Lcom/piaggio/bike/data/model/AdvancedFeature;", "packageName", "", SDKConstants.PARAM_PURCHASE_TOKEN, "<init>", "(Lcom/piaggio/bike/data/model/AdvancedFeature;Ljava/lang/String;Ljava/lang/String;)V", "getFeature", "()Lcom/piaggio/bike/data/model/AdvancedFeature;", "getPackageName", "()Ljava/lang/String;", "getPurchaseToken", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class PurchaseFeature implements SideEffect {
            private final AdvancedFeature feature;
            private final String packageName;
            private final String purchaseToken;

            public static /* synthetic */ PurchaseFeature copy$default(PurchaseFeature purchaseFeature, AdvancedFeature advancedFeature, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    advancedFeature = purchaseFeature.feature;
                }
                if ((i & 2) != 0) {
                    str = purchaseFeature.packageName;
                }
                if ((i & 4) != 0) {
                    str2 = purchaseFeature.purchaseToken;
                }
                return purchaseFeature.copy(advancedFeature, str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final AdvancedFeature getFeature() {
                return this.feature;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getPackageName() {
                return this.packageName;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getPurchaseToken() {
                return this.purchaseToken;
            }

            public final PurchaseFeature copy(AdvancedFeature feature, String packageName, String purchaseToken) {
                Intrinsics.checkNotNullParameter(feature, "feature");
                Intrinsics.checkNotNullParameter(packageName, "packageName");
                Intrinsics.checkNotNullParameter(purchaseToken, "purchaseToken");
                return new PurchaseFeature(feature, packageName, purchaseToken);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PurchaseFeature)) {
                    return false;
                }
                PurchaseFeature purchaseFeature = (PurchaseFeature) other;
                return Intrinsics.areEqual(this.feature, purchaseFeature.feature) && Intrinsics.areEqual(this.packageName, purchaseFeature.packageName) && Intrinsics.areEqual(this.purchaseToken, purchaseFeature.purchaseToken);
            }

            public int hashCode() {
                return (((this.feature.hashCode() * 31) + this.packageName.hashCode()) * 31) + this.purchaseToken.hashCode();
            }

            public String toString() {
                return "PurchaseFeature(feature=" + this.feature + ", packageName=" + this.packageName + ", purchaseToken=" + this.purchaseToken + Constants.CLOSER;
            }

            public PurchaseFeature(AdvancedFeature feature, String packageName, String purchaseToken) {
                Intrinsics.checkNotNullParameter(feature, "feature");
                Intrinsics.checkNotNullParameter(packageName, "packageName");
                Intrinsics.checkNotNullParameter(purchaseToken, "purchaseToken");
                this.feature = feature;
                this.packageName = packageName;
                this.purchaseToken = purchaseToken;
            }

            public final AdvancedFeature getFeature() {
                return this.feature;
            }

            public final String getPackageName() {
                return this.packageName;
            }

            public final String getPurchaseToken() {
                return this.purchaseToken;
            }
        }
    }
}

package com.piaggio.bike.ui.vehicle.features.purchase.process;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.piaggio.bike.data.model.AdvancedFeature;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeaturePurchaseProcessContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessContract;", "", "Event", "State", "SideEffect", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FeaturePurchaseProcessContract {

    /* JADX INFO: compiled from: FeaturePurchaseProcessContract.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bv\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessContract$SideEffect;", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface SideEffect {
    }

    /* JADX INFO: compiled from: FeaturePurchaseProcessContract.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessContract$Event;", "", "SetupAdvancedFeature", "ConsumeProductSuccess", "RetryActivation", "Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessContract$Event$ConsumeProductSuccess;", "Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessContract$Event$RetryActivation;", "Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessContract$Event$SetupAdvancedFeature;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Event {

        /* JADX INFO: compiled from: FeaturePurchaseProcessContract.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessContract$Event$SetupAdvancedFeature;", "Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessContract$Event;", "feature", "Lcom/piaggio/bike/data/model/AdvancedFeature;", SDKConstants.PARAM_PURCHASE_TOKEN, "", "packageName", "<init>", "(Lcom/piaggio/bike/data/model/AdvancedFeature;Ljava/lang/String;Ljava/lang/String;)V", "getFeature", "()Lcom/piaggio/bike/data/model/AdvancedFeature;", "getPurchaseToken", "()Ljava/lang/String;", "getPackageName", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class SetupAdvancedFeature implements Event {
            private final AdvancedFeature feature;
            private final String packageName;
            private final String purchaseToken;

            public static /* synthetic */ SetupAdvancedFeature copy$default(SetupAdvancedFeature setupAdvancedFeature, AdvancedFeature advancedFeature, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    advancedFeature = setupAdvancedFeature.feature;
                }
                if ((i & 2) != 0) {
                    str = setupAdvancedFeature.purchaseToken;
                }
                if ((i & 4) != 0) {
                    str2 = setupAdvancedFeature.packageName;
                }
                return setupAdvancedFeature.copy(advancedFeature, str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final AdvancedFeature getFeature() {
                return this.feature;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getPurchaseToken() {
                return this.purchaseToken;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getPackageName() {
                return this.packageName;
            }

            public final SetupAdvancedFeature copy(AdvancedFeature feature, String purchaseToken, String packageName) {
                Intrinsics.checkNotNullParameter(feature, "feature");
                Intrinsics.checkNotNullParameter(purchaseToken, "purchaseToken");
                Intrinsics.checkNotNullParameter(packageName, "packageName");
                return new SetupAdvancedFeature(feature, purchaseToken, packageName);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SetupAdvancedFeature)) {
                    return false;
                }
                SetupAdvancedFeature setupAdvancedFeature = (SetupAdvancedFeature) other;
                return Intrinsics.areEqual(this.feature, setupAdvancedFeature.feature) && Intrinsics.areEqual(this.purchaseToken, setupAdvancedFeature.purchaseToken) && Intrinsics.areEqual(this.packageName, setupAdvancedFeature.packageName);
            }

            public int hashCode() {
                return (((this.feature.hashCode() * 31) + this.purchaseToken.hashCode()) * 31) + this.packageName.hashCode();
            }

            public String toString() {
                return "SetupAdvancedFeature(feature=" + this.feature + ", purchaseToken=" + this.purchaseToken + ", packageName=" + this.packageName + Constants.CLOSER;
            }

            public SetupAdvancedFeature(AdvancedFeature feature, String purchaseToken, String packageName) {
                Intrinsics.checkNotNullParameter(feature, "feature");
                Intrinsics.checkNotNullParameter(purchaseToken, "purchaseToken");
                Intrinsics.checkNotNullParameter(packageName, "packageName");
                this.feature = feature;
                this.purchaseToken = purchaseToken;
                this.packageName = packageName;
            }

            public final AdvancedFeature getFeature() {
                return this.feature;
            }

            public final String getPurchaseToken() {
                return this.purchaseToken;
            }

            public final String getPackageName() {
                return this.packageName;
            }
        }

        /* JADX INFO: compiled from: FeaturePurchaseProcessContract.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessContract$Event$ConsumeProductSuccess;", "Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessContract$Event;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class ConsumeProductSuccess implements Event {
            public static final ConsumeProductSuccess INSTANCE = new ConsumeProductSuccess();

            private ConsumeProductSuccess() {
            }
        }

        /* JADX INFO: compiled from: FeaturePurchaseProcessContract.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessContract$Event$RetryActivation;", "Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessContract$Event;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class RetryActivation implements Event {
            public static final RetryActivation INSTANCE = new RetryActivation();

            private RetryActivation() {
            }
        }
    }

    /* JADX INFO: compiled from: FeaturePurchaseProcessContract.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001a\u001bB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessContract$State;", "", "feature", "Lcom/piaggio/bike/data/model/AdvancedFeature;", "processState", "Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessContract$State$ProcessState;", "errorCode", "", "<init>", "(Lcom/piaggio/bike/data/model/AdvancedFeature;Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessContract$State$ProcessState;I)V", "getFeature", "()Lcom/piaggio/bike/data/model/AdvancedFeature;", "getProcessState", "()Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessContract$State$ProcessState;", "getErrorCode", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "ProcessState", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class State {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final int errorCode;
        private final AdvancedFeature feature;
        private final ProcessState processState;

        /* JADX INFO: compiled from: FeaturePurchaseProcessContract.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessContract$State$ProcessState;", "", "<init>", "(Ljava/lang/String;I)V", "idle", "purchasing", "purchaseSuccess", "purchaseFail", "unlocking", "unlockSuccess", "unlockFail", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public enum ProcessState {
            idle,
            purchasing,
            purchaseSuccess,
            purchaseFail,
            unlocking,
            unlockSuccess,
            unlockFail;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            public static EnumEntries<ProcessState> getEntries() {
                return $ENTRIES;
            }
        }

        public static /* synthetic */ State copy$default(State state, AdvancedFeature advancedFeature, ProcessState processState, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                advancedFeature = state.feature;
            }
            if ((i2 & 2) != 0) {
                processState = state.processState;
            }
            if ((i2 & 4) != 0) {
                i = state.errorCode;
            }
            return state.copy(advancedFeature, processState, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AdvancedFeature getFeature() {
            return this.feature;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ProcessState getProcessState() {
            return this.processState;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getErrorCode() {
            return this.errorCode;
        }

        public final State copy(AdvancedFeature feature, ProcessState processState, int errorCode) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            Intrinsics.checkNotNullParameter(processState, "processState");
            return new State(feature, processState, errorCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return Intrinsics.areEqual(this.feature, state.feature) && this.processState == state.processState && this.errorCode == state.errorCode;
        }

        public int hashCode() {
            return (((this.feature.hashCode() * 31) + this.processState.hashCode()) * 31) + Integer.hashCode(this.errorCode);
        }

        public String toString() {
            return "State(feature=" + this.feature + ", processState=" + this.processState + ", errorCode=" + this.errorCode + Constants.CLOSER;
        }

        public State(AdvancedFeature feature, ProcessState processState, int i) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            Intrinsics.checkNotNullParameter(processState, "processState");
            this.feature = feature;
            this.processState = processState;
            this.errorCode = i;
        }

        public final AdvancedFeature getFeature() {
            return this.feature;
        }

        public final ProcessState getProcessState() {
            return this.processState;
        }

        public final int getErrorCode() {
            return this.errorCode;
        }

        /* JADX INFO: compiled from: FeaturePurchaseProcessContract.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessContract$State$Companion;", "", "<init>", "()V", "idle", "Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessContract$State;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final State idle() {
                return new State(new AdvancedFeature("", "", "", "", 0, 0, 0, "", null, 256, null), ProcessState.idle, -1);
            }
        }
    }
}

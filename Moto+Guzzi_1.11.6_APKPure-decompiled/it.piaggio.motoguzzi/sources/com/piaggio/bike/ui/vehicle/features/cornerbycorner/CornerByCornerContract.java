package com.piaggio.bike.ui.vehicle.features.cornerbycorner;

import com.piaggio.bike.data.model.CircuitDetail;
import com.piaggio.bike.data.model.LapTime;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CornerByCornerContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract;", "", "Event", "State", "SideEffect", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CornerByCornerContract {

    /* JADX INFO: compiled from: CornerByCornerContract.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bv\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$SideEffect;", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface SideEffect {
    }

    /* JADX INFO: compiled from: CornerByCornerContract.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$Event;", "", "ShowCircuits", "ShowCircuitSettings", "UpdateCircuitDetail", "ShowCircuitHistory", "UpdateBestLap", "ShowCircuitUpload", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$Event$ShowCircuitHistory;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$Event$ShowCircuitSettings;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$Event$ShowCircuitUpload;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$Event$ShowCircuits;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$Event$UpdateBestLap;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$Event$UpdateCircuitDetail;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Event {

        /* JADX INFO: compiled from: CornerByCornerContract.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$Event$ShowCircuits;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$Event;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class ShowCircuits implements Event {
            public static final ShowCircuits INSTANCE = new ShowCircuits();

            private ShowCircuits() {
            }
        }

        /* JADX INFO: compiled from: CornerByCornerContract.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$Event$ShowCircuitSettings;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$Event;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class ShowCircuitSettings implements Event {
            public static final ShowCircuitSettings INSTANCE = new ShowCircuitSettings();

            private ShowCircuitSettings() {
            }
        }

        /* JADX INFO: compiled from: CornerByCornerContract.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$Event$UpdateCircuitDetail;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$Event;", "circuitDetail", "Lcom/piaggio/bike/data/model/CircuitDetail;", "<init>", "(Lcom/piaggio/bike/data/model/CircuitDetail;)V", "getCircuitDetail", "()Lcom/piaggio/bike/data/model/CircuitDetail;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class UpdateCircuitDetail implements Event {
            private final CircuitDetail circuitDetail;

            public static /* synthetic */ UpdateCircuitDetail copy$default(UpdateCircuitDetail updateCircuitDetail, CircuitDetail circuitDetail, int i, Object obj) {
                if ((i & 1) != 0) {
                    circuitDetail = updateCircuitDetail.circuitDetail;
                }
                return updateCircuitDetail.copy(circuitDetail);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final CircuitDetail getCircuitDetail() {
                return this.circuitDetail;
            }

            public final UpdateCircuitDetail copy(CircuitDetail circuitDetail) {
                Intrinsics.checkNotNullParameter(circuitDetail, "circuitDetail");
                return new UpdateCircuitDetail(circuitDetail);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UpdateCircuitDetail) && Intrinsics.areEqual(this.circuitDetail, ((UpdateCircuitDetail) other).circuitDetail);
            }

            public int hashCode() {
                return this.circuitDetail.hashCode();
            }

            public String toString() {
                return "UpdateCircuitDetail(circuitDetail=" + this.circuitDetail + Constants.CLOSER;
            }

            public UpdateCircuitDetail(CircuitDetail circuitDetail) {
                Intrinsics.checkNotNullParameter(circuitDetail, "circuitDetail");
                this.circuitDetail = circuitDetail;
            }

            public final CircuitDetail getCircuitDetail() {
                return this.circuitDetail;
            }
        }

        /* JADX INFO: compiled from: CornerByCornerContract.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$Event$ShowCircuitHistory;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$Event;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class ShowCircuitHistory implements Event {
            public static final ShowCircuitHistory INSTANCE = new ShowCircuitHistory();

            private ShowCircuitHistory() {
            }
        }

        /* JADX INFO: compiled from: CornerByCornerContract.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$Event$UpdateBestLap;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$Event;", "lapTime", "Lcom/piaggio/bike/data/model/LapTime;", "<init>", "(Lcom/piaggio/bike/data/model/LapTime;)V", "getLapTime", "()Lcom/piaggio/bike/data/model/LapTime;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class UpdateBestLap implements Event {
            private final LapTime lapTime;

            public static /* synthetic */ UpdateBestLap copy$default(UpdateBestLap updateBestLap, LapTime lapTime, int i, Object obj) {
                if ((i & 1) != 0) {
                    lapTime = updateBestLap.lapTime;
                }
                return updateBestLap.copy(lapTime);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final LapTime getLapTime() {
                return this.lapTime;
            }

            public final UpdateBestLap copy(LapTime lapTime) {
                Intrinsics.checkNotNullParameter(lapTime, "lapTime");
                return new UpdateBestLap(lapTime);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UpdateBestLap) && Intrinsics.areEqual(this.lapTime, ((UpdateBestLap) other).lapTime);
            }

            public int hashCode() {
                return this.lapTime.hashCode();
            }

            public String toString() {
                return "UpdateBestLap(lapTime=" + this.lapTime + Constants.CLOSER;
            }

            public UpdateBestLap(LapTime lapTime) {
                Intrinsics.checkNotNullParameter(lapTime, "lapTime");
                this.lapTime = lapTime;
            }

            public final LapTime getLapTime() {
                return this.lapTime;
            }
        }

        /* JADX INFO: compiled from: CornerByCornerContract.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$Event$ShowCircuitUpload;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$Event;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class ShowCircuitUpload implements Event {
            public static final ShowCircuitUpload INSTANCE = new ShowCircuitUpload();

            private ShowCircuitUpload() {
            }
        }
    }

    /* JADX INFO: compiled from: CornerByCornerContract.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$State;", "", "tabIndex", "", "circuitDetail", "Lcom/piaggio/bike/data/model/CircuitDetail;", "bestLap", "Lcom/piaggio/bike/data/model/LapTime;", "<init>", "(ILcom/piaggio/bike/data/model/CircuitDetail;Lcom/piaggio/bike/data/model/LapTime;)V", "getTabIndex", "()I", "getCircuitDetail", "()Lcom/piaggio/bike/data/model/CircuitDetail;", "getBestLap", "()Lcom/piaggio/bike/data/model/LapTime;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class State {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final LapTime bestLap;
        private final CircuitDetail circuitDetail;
        private final int tabIndex;

        public static /* synthetic */ State copy$default(State state, int i, CircuitDetail circuitDetail, LapTime lapTime, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = state.tabIndex;
            }
            if ((i2 & 2) != 0) {
                circuitDetail = state.circuitDetail;
            }
            if ((i2 & 4) != 0) {
                lapTime = state.bestLap;
            }
            return state.copy(i, circuitDetail, lapTime);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTabIndex() {
            return this.tabIndex;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CircuitDetail getCircuitDetail() {
            return this.circuitDetail;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LapTime getBestLap() {
            return this.bestLap;
        }

        public final State copy(int tabIndex, CircuitDetail circuitDetail, LapTime bestLap) {
            return new State(tabIndex, circuitDetail, bestLap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return this.tabIndex == state.tabIndex && Intrinsics.areEqual(this.circuitDetail, state.circuitDetail) && Intrinsics.areEqual(this.bestLap, state.bestLap);
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.tabIndex) * 31;
            CircuitDetail circuitDetail = this.circuitDetail;
            int iHashCode2 = (iHashCode + (circuitDetail == null ? 0 : circuitDetail.hashCode())) * 31;
            LapTime lapTime = this.bestLap;
            return iHashCode2 + (lapTime != null ? lapTime.hashCode() : 0);
        }

        public String toString() {
            return "State(tabIndex=" + this.tabIndex + ", circuitDetail=" + this.circuitDetail + ", bestLap=" + this.bestLap + Constants.CLOSER;
        }

        public State(int i, CircuitDetail circuitDetail, LapTime lapTime) {
            this.tabIndex = i;
            this.circuitDetail = circuitDetail;
            this.bestLap = lapTime;
        }

        public final int getTabIndex() {
            return this.tabIndex;
        }

        public final CircuitDetail getCircuitDetail() {
            return this.circuitDetail;
        }

        public final LapTime getBestLap() {
            return this.bestLap;
        }

        /* JADX INFO: compiled from: CornerByCornerContract.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$State$Companion;", "", "<init>", "()V", "idle", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$State;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final State idle() {
                return new State(-1, null, null);
            }
        }
    }
}
